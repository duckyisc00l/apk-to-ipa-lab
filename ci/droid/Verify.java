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
 *   java -cp asm.jar:asm-tree.jar:asm-analysis.jar:asm-util.jar:. Verify <app.jar> <out.md>
 */
public class Verify {
    public static void main(String[] a) throws Exception {
        Map<String, Integer> kinds = new TreeMap<String, Integer>();
        StringBuilder detail = new StringBuilder();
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
                                  .append(x.getMessage()).append(" (instruction ").append(at).append(")\n\n```\n");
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
        String head = "verify: " + bad + " of " + all + " app methods have code the JVM cannot map" + (bad == 0 ? "" : " (see verify.md)");
        System.out.println(head);
        try (PrintWriter o = new PrintWriter(a[1], "UTF-8")) {
            o.println("# Bytecode check\n\n" + head + "\n");
            for (Map.Entry<String, Integer> k : kinds.entrySet()) o.println("- " + k.getValue() + " × " + k.getKey());
            o.print(detail);
        }
    }
}
