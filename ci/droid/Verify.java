import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.tree.analysis.*;
import org.objectweb.asm.util.*;

/**
 * Checks every method of the converted app the way the JVM's own map of live references does (stack heights, an int
 * where an object belongs, a local read before it is set). The bench runs without the JVM's verifier, so a method
 * dex2jar or a later pass got wrong only shows up as a crash in garbage collection; this names it before that.
 * Classes whose methods declare too small a stack (dex2jar's count can fall short when it rebuilds "new X(...)") are
 * rewritten with the sizes recomputed, in place in the jar.
 *   java -cp asm.jar:asm-tree.jar:asm-analysis.jar:asm-util.jar:. Verify <app.jar> <out.md>
 */
public class Verify {
    public static void main(String[] a) throws Exception {
        int fixed = fixSizes(a[0]);
        if (fixed > 0) System.out.println("verify: stack sizes recomputed in " + fixed + " classes");
        Map<String, Integer> kinds = new TreeMap<String, Integer>();
        StringBuilder detail = new StringBuilder(), classes = new StringBuilder();
        int bad = 0, all = 0, shown = 0;
        try (ZipFile z = new ZipFile(a[0])) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
                ZipEntry en = e.nextElement(); if (!en.getName().endsWith(".class")) continue;
                byte[] b; try (InputStream in = z.getInputStream(en)) { b = in.readAllBytes(); }
                ClassNode cn = new ClassNode();
                try { new ClassReader(b).accept(cn, ClassReader.SKIP_FRAMES); } catch (Throwable t) { kinds.merge("unreadable class", 1, Integer::sum); continue; }
                for (MethodNode m : cn.methods) {
                    if (m.instructions.size() == 0) continue; all++;
                    try { new Analyzer<BasicValue>(new BasicVerifier()).analyze(cn.name, m); }
                    catch (AnalyzerException x) {
                        bad++;
                        String k = String.valueOf(x.getMessage()).replaceAll("^Error at instruction \\d+: ", "").replaceAll("L[\\w/$]+;", "L;").replaceAll("\\d+", "N");
                        kinds.merge(k, 1, Integer::sum);
                        if (shown++ < 6) {
                            int at = x.node == null ? -1 : m.instructions.indexOf(x.node);
                            detail.append("\n### ").append(cn.name).append('.').append(m.name).append(m.desc).append("\n\n")
                                  .append(x.getMessage()).append(" (instruction ").append(at).append("; declared stack ").append(m.maxStack).append(", locals ").append(m.maxLocals).append(")\n\n```\n");
                            if (shown <= 2 && b.length < 60000) classes.append("\n<!-- class ").append(cn.name).append(" base64\n").append(Base64.getMimeEncoder().encodeToString(b)).append("\n-->\n");
                            Textifier t = new Textifier(); TraceMethodVisitor tv = new TraceMethodVisitor(t);
                            int i = 0; StringWriter sw = new StringWriter(); PrintWriter pw = new PrintWriter(sw);
                            for (AbstractInsnNode n : m.instructions) {
                                n.accept(tv); 
                                if (Math.abs(i - at) <= 40 || at < 0 && i < 80) { for (Object o : t.getText()) pw.print((i == at ? ">>" : "  ") + i + o); }
                                t.getText().clear(); i++;
                            }
                            pw.flush(); detail.append(sw).append("```\n");
                        }
                    } catch (Throwable t) { bad++; kinds.merge("analyzer: " + t, 1, Integer::sum); }
                }
            }
        }
        String head = (fixed > 0 ? "stack sizes recomputed in " + fixed + " classes; " : "") + "verify: " + bad + " of " + all + " app methods have code the JVM cannot map" + (bad == 0 ? "" : " (see verify.md)");
        System.out.println(head);
        try (PrintWriter o = new PrintWriter(a[1], "UTF-8")) {
            o.println("# Bytecode check\n\n" + head + "\n");
            for (Map.Entry<String, Integer> k : kinds.entrySet()) o.println("- " + k.getValue() + " × " + k.getKey());
            o.print(detail); o.print(classes);
        }
    }

    /** Recomputes max stack and locals for every class with a method whose declared sizes are too small. */
    static int fixSizes(String jar) throws Exception {
        Map<String, byte[]> files = new LinkedHashMap<String, byte[]>();
        try (ZipFile z = new ZipFile(jar)) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
                ZipEntry en = e.nextElement(); if (en.isDirectory()) continue;
                try (InputStream in = z.getInputStream(en)) { files.put(en.getName(), in.readAllBytes()); }
            }
        }
        int n = 0;
        for (Map.Entry<String, byte[]> f : files.entrySet()) {
            if (!f.getKey().endsWith(".class")) continue;
            ClassNode cn = new ClassNode();
            try { new ClassReader(f.getValue()).accept(cn, ClassReader.SKIP_FRAMES); } catch (Throwable t) { continue; }
            boolean small = false;
            for (MethodNode m : cn.methods) {
                if (m.instructions.size() == 0) continue;
                try { new Analyzer<BasicValue>(new BasicInterpreter()).analyze(cn.name, m); }
                catch (Throwable x) { String msg = String.valueOf(x.getMessage()) + " " + x.getCause(); if (msg.contains("maximum stack size") || msg.contains("maximum locals") || x instanceof IndexOutOfBoundsException) { small = true; break; } }
            }
            if (!small) continue;
            try {
                ClassNode full = new ClassNode(); new ClassReader(f.getValue()).accept(full, 0);
                for (MethodNode m : full.methods) if (m.instructions.size() > 0) resize(full.name, m);
                ClassWriter cw = new ClassWriter(0);   // sizes set by resize(); ASM's own COMPUTE_MAXS undercounts some d2j code
                full.accept(cw);
                f.setValue(cw.toByteArray()); n++;
            } catch (Throwable t) { System.out.println("verify: could not resize " + f.getKey() + ": " + t); }
        }
        if (n == 0) return 0;
        File tmp = new File(jar + ".tmp");
        try (ZipOutputStream o = new ZipOutputStream(new FileOutputStream(tmp))) {
            for (Map.Entry<String, byte[]> f : files.entrySet()) { o.putNextEntry(new ZipEntry(f.getKey())); o.write(f.getValue()); o.closeEntry(); }
        }
        if (!tmp.renameTo(new File(jar))) throw new IOException("could not replace " + jar);
        return n;
    }

    /** Sets max locals from the variables the code uses and max stack from the deepest stack the analyzer sees. */
    static void resize(String owner, MethodNode m) {
        int locals = Type.getArgumentsAndReturnSizes(m.desc) >> 2; if ((m.access & Opcodes.ACC_STATIC) != 0) locals--;
        for (AbstractInsnNode n : m.instructions) {
            if (n instanceof VarInsnNode) { int op = n.getOpcode(); int w = op == Opcodes.LLOAD || op == Opcodes.DLOAD || op == Opcodes.LSTORE || op == Opcodes.DSTORE ? 2 : 1; locals = Math.max(locals, ((VarInsnNode) n).var + w); }
            else if (n instanceof IincInsnNode) locals = Math.max(locals, ((IincInsnNode) n).var + 1);
        }
        int oldStack = m.maxStack, oldLocals = m.maxLocals;
        m.maxLocals = Math.max(m.maxLocals, locals);
        for (int room = 64; room <= 65535; room *= 4) {
            m.maxStack = Math.min(65535, oldStack + room);
            try {
                Frame<BasicValue>[] fr = new Analyzer<BasicValue>(new BasicInterpreter()).analyze(owner, m);
                int deep = 0;
                for (Frame<BasicValue> f : fr) if (f != null) { int h = 0; for (int i = 0; i < f.getStackSize(); i++) h += f.getStack(i).getSize(); deep = Math.max(deep, h); }
                m.maxStack = Math.max(deep, 1); return;
            } catch (AnalyzerException x) {
                if (!String.valueOf(x.getMessage()).contains("maximum stack size")) break;
            }
        }
        m.maxStack = oldStack; m.maxLocals = oldLocals;   // not a size problem: leave it as it was
    }
}
