import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * Gives an app's JNI methods Java bodies where the runtime stands in for the native library. For each native method
 * of app class a/b/C whose stand-in class lab/natives/a_b_C exists in the compiled runtime with a static method of
 * the same name (descriptor: the native's, with the object first for an instance method), the method loses its
 * native flag and calls that. Every System.loadLibrary / System.load call goes through lab.natives.Natives, which
 * skips the libraries stood in for. Usage: NativeFix in.jar runtime-classes-dir out.jar
 */
public class NativeFix {
    public static void main(String[] a) throws Exception {
        File rt = new File(a[1]);
        Map<String, byte[]> files = new LinkedHashMap<String, byte[]>();
        try (ZipFile z = new ZipFile(a[0])) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
                ZipEntry en = e.nextElement(); if (en.isDirectory()) continue;
                try (InputStream in = z.getInputStream(en)) { files.put(en.getName(), readAll(in)); }
            }
        }
        boolean haveNatives = new File(rt, "lab/natives/Natives.class").isFile();
        Map<String, Set<String>> bridges = new HashMap<String, Set<String>>();   // stand-in class -> its static methods (name+desc)
        int bodies = 0, loads = 0; Set<String> unbridged = new TreeSet<String>();
        for (Map.Entry<String, byte[]> f : files.entrySet()) {
            if (!f.getKey().endsWith(".class")) continue;
            ClassNode cn = new ClassNode(); new ClassReader(f.getValue()).accept(cn, 0);
            boolean changed = false;
            String bridge = "lab/natives/" + cn.name.replace('/', '_').replace('$', '_');
            for (MethodNode m : cn.methods) {
                if ((m.access & Opcodes.ACC_NATIVE) != 0) {
                    boolean stat = (m.access & Opcodes.ACC_STATIC) != 0;
                    String desc = stat ? m.desc : "(L" + cn.name + ";" + m.desc.substring(1);
                    Set<String> have = bridges.computeIfAbsent(bridge, k -> methods(rt, k));
                    if (!have.contains(m.name + desc)) { unbridged.add(cn.name.replace('/', '.') + "." + m.name); continue; }
                    m.access &= ~Opcodes.ACC_NATIVE;
                    InsnList in = new InsnList(); int slot = 0;
                    if (!stat) { in.add(new VarInsnNode(Opcodes.ALOAD, 0)); slot = 1; }
                    for (Type t : Type.getArgumentTypes(m.desc)) { in.add(new VarInsnNode(t.getOpcode(Opcodes.ILOAD), slot)); slot += t.getSize(); }
                    in.add(new MethodInsnNode(Opcodes.INVOKESTATIC, bridge, m.name, desc, false));
                    in.add(new InsnNode(Type.getReturnType(m.desc).getOpcode(Opcodes.IRETURN)));
                    m.instructions = in; m.tryCatchBlocks = new ArrayList<TryCatchBlockNode>(); m.localVariables = null;
                    changed = true; bodies++;
                    continue;
                }
                if (!haveNatives) continue;
                for (AbstractInsnNode i : m.instructions.toArray()) {
                    if (i.getOpcode() != Opcodes.INVOKESTATIC) continue;
                    MethodInsnNode mi = (MethodInsnNode) i;
                    if (mi.owner.equals("java/lang/System") && (mi.name.equals("loadLibrary") || mi.name.equals("load")) && mi.desc.equals("(Ljava/lang/String;)V")) {
                        mi.owner = "lab/natives/Natives"; changed = true; loads++;
                    }
                }
            }
            if (changed) { ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS); cn.accept(cw); f.setValue(cw.toByteArray()); }
        }
        File out = new File(a[2]), tmp = new File(a[2] + ".tmp");
        try (ZipOutputStream zo = new ZipOutputStream(new FileOutputStream(tmp))) {
            for (Map.Entry<String, byte[]> f : files.entrySet()) { zo.putNextEntry(new ZipEntry(f.getKey())); zo.write(f.getValue()); zo.closeEntry(); }
        }
        if (out.exists() && !out.delete()) throw new IOException("can't replace " + out);
        if (!tmp.renameTo(out)) throw new IOException("can't write " + out);
        System.out.println("native methods given Java bodies: " + bodies + "; library loads routed: " + loads
            + (unbridged.isEmpty() ? "" : "; native methods with no stand-in: " + unbridged.size()));
    }
    static Set<String> methods(File rt, String cls) {
        Set<String> s = new HashSet<String>();
        File f = new File(rt, cls + ".class"); if (!f.isFile()) return s;
        try (InputStream in = new FileInputStream(f)) {
            ClassNode cn = new ClassNode(); new ClassReader(readAll(in)).accept(cn, ClassReader.SKIP_CODE);
            for (MethodNode m : cn.methods) if ((m.access & Opcodes.ACC_STATIC) != 0 && (m.access & Opcodes.ACC_PUBLIC) != 0) s.add(m.name + m.desc);
        } catch (IOException e) { /* no stand-in */ }
        return s;
    }
    static byte[] readAll(InputStream in) throws IOException { ByteArrayOutputStream b = new ByteArrayOutputStream(); byte[] buf = new byte[65536]; int n; while ((n = in.read(buf)) > 0) b.write(buf, 0, n); return b.toByteArray(); }
}
