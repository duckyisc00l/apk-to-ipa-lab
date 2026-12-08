import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;

/**
 * Puts back the constructors R8 removed. R8 deletes a subclass constructor that only calls its superclass's one with
 * the same arguments, and calls the superclass constructor on the subclass instance instead: fine for Android, not for
 * the JVM / MobiVM. With dex2jar keeping the NEW's class (ci/droid/d2j), the recovered code calls X.<init>(args) on a
 * class X that has no such constructor; this adds it back exactly as the source had it: X(args) { super(args); }.
 *   java -cp asm.jar:. CtorFix <in.jar> <out.jar>
 */
public class CtorFix {
    static final Map<String, String> sup = new HashMap<String, String>();
    static final Map<String, Set<String>> ctors = new HashMap<String, Set<String>>();
    static final Map<String, Set<String>> want = new TreeMap<String, Set<String>>();

    public static void main(String[] a) throws Exception {
        Map<String, byte[]> files = new LinkedHashMap<String, byte[]>();
        try (ZipFile z = new ZipFile(a[0])) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
                ZipEntry en = e.nextElement(); if (en.isDirectory()) continue;
                try (InputStream in = z.getInputStream(en)) { files.put(en.getName(), readAll(in)); }
            }
        }
        for (Map.Entry<String, byte[]> f : files.entrySet()) {
            if (!f.getKey().endsWith(".class")) continue;
            new ClassReader(f.getValue()).accept(new ClassVisitor(Opcodes.ASM9) {
                String me;
                public void visit(int v, int acc, String name, String sig, String s, String[] ifs) { me = name; sup.put(name, s); ctors.put(name, new HashSet<String>()); }
                public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                    if (name.equals("<init>")) ctors.get(me).add(desc);
                    return new MethodVisitor(Opcodes.ASM9) {
                        public void visitMethodInsn(int op, String owner, String n, String d, boolean itf) {
                            if (op == Opcodes.INVOKESPECIAL && n.equals("<init>")) want.computeIfAbsent(owner, k -> new TreeSet<String>()).add(d);
                        }
                    };
                }
            }, ClassReader.SKIP_FRAMES);
        }
        // which app classes lack a constructor someone calls (and their app superclasses down the chain)
        Map<String, Set<String>> add = new TreeMap<String, Set<String>>();
        for (Map.Entry<String, Set<String>> w : want.entrySet())
            for (String d : w.getValue()) need(w.getKey(), d, add);
        int n = 0;
        for (Map.Entry<String, Set<String>> e : add.entrySet()) {
            String file = e.getKey() + ".class";
            files.put(file, addCtors(files.get(file), e.getKey(), sup.get(e.getKey()), e.getValue()));
            n += e.getValue().size();
        }
        try (ZipOutputStream out = new ZipOutputStream(new FileOutputStream(a[1]))) {
            for (Map.Entry<String, byte[]> f : files.entrySet()) { out.putNextEntry(new ZipEntry(f.getKey())); out.write(f.getValue()); out.closeEntry(); }
        }
        System.out.println("ctorfix: " + n + " constructors put back in " + add.size() + " classes");
    }
    /** class c (if it is the app's) must have <init>desc; if it is added, its superclass must have it too */
    static void need(String c, String d, Map<String, Set<String>> add) {
        Set<String> have = ctors.get(c);
        if (have == null || have.contains(d)) return;                         // not the app's (framework/JDK), or present
        if (add.computeIfAbsent(c, k -> new TreeSet<String>()).add(d)) need(sup.get(c), d, add);
    }
    static byte[] addCtors(byte[] b, final String owner, final String s, final Set<String> descs) {
        ClassReader cr = new ClassReader(b);
        ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            public void visitEnd() {
                for (String d : descs) {
                    MethodVisitor mv = cv.visitMethod(Opcodes.ACC_PUBLIC, "<init>", d, null, null);
                    mv.visitCode(); mv.visitVarInsn(Opcodes.ALOAD, 0);
                    int slot = 1; for (Type t : Type.getArgumentTypes(d)) { mv.visitVarInsn(t.getOpcode(Opcodes.ILOAD), slot); slot += t.getSize(); }
                    mv.visitMethodInsn(Opcodes.INVOKESPECIAL, s, "<init>", d, false);
                    mv.visitInsn(Opcodes.RETURN); mv.visitMaxs(0, 0); mv.visitEnd();
                }
                super.visitEnd();
            }
        }, 0);
        return cw.toByteArray();
    }
    static byte[] readAll(InputStream in) throws IOException { ByteArrayOutputStream o = new ByteArrayOutputStream(); byte[] b = new byte[8192]; int k; while ((k = in.read(b)) > 0) o.write(b, 0, k); return o.toByteArray(); }
}
