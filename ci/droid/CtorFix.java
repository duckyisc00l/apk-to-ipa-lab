import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;

/**
 * Puts back the constructors R8 removed. R8 deletes a subclass constructor that only calls its superclass's one with
 * the same arguments, and calls the superclass constructor on the subclass instance instead: fine for Android, not for
 * the JVM / MobiVM. With dex2jar keeping the NEW's class (ci/droid/d2j), the recovered code calls X.<init>(args) on a
 * class X that has no such constructor; this adds it back exactly as the source had it: X(args) { super(args); }.
 * Also takes the static initialiser out of annotation types (Kotlin puts a Companion object there, as androidx.annotation
 * does): MobiVM's annotation plugin treats every method of an annotation as a member and fails on <clinit>
 * ("robovm: -1"). Reads of a field the initialiser copied from another class (Companion = Companion.$$INSTANCE) are
 * pointed at that field instead, so the field keeps its value.
 *   java -cp asm.jar:. CtorFix <in.jar> <out.jar>
 */
public class CtorFix {
    static final Map<String, String> sup = new HashMap<String, String>();
    static final Map<String, Set<String>> ctors = new HashMap<String, Set<String>>();
    static final Map<String, Set<String>> want = new TreeMap<String, Set<String>>();
    static final Set<String> ifaces = new HashSet<String>();
    static final Set<String> badRef = new HashSet<String>();   // app classes holding a call whose interface flag is wrong
    static final Set<String> annoInit = new TreeSet<String>();  // annotation types with a static initialiser
    static final Map<String, String> alias = new HashMap<String, String>();   // "Anno.f desc" -> "Other f" it was set from
    static final Set<String> annoReaders = new HashSet<String>();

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
                boolean anno;
                public void visit(int v, int acc, String name, String sig, String s, String[] ifs) { me = name; sup.put(name, s); ctors.put(name, new HashSet<String>()); if ((acc & Opcodes.ACC_INTERFACE) != 0) ifaces.add(name); anno = (acc & Opcodes.ACC_ANNOTATION) != 0; }
                public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                    if (name.equals("<init>")) ctors.get(me).add(desc);
                    final boolean clinit = anno && name.equals("<clinit>");
                    if (clinit) annoInit.add(me);
                    return new MethodVisitor(Opcodes.ASM9) {
                        String[] last;
                        public void visitInsn(int op) { last = null; }
                        public void visitIntInsn(int op, int v) { last = null; }
                        public void visitVarInsn(int op, int v) { last = null; }
                        public void visitTypeInsn(int op, String t) { last = null; }
                        public void visitLdcInsn(Object v) { last = null; }
                        public void visitJumpInsn(int op, Label l) { last = null; }
                        public void visitFieldInsn(int op, String owner, String n, String d) {
                            if (clinit && op == Opcodes.GETSTATIC) { last = new String[] { owner, n }; return; }
                            if (clinit && op == Opcodes.PUTSTATIC && owner.equals(me) && last != null) alias.put(me + "." + n + " " + d, last[0] + " " + last[1]);
                            last = null;
                        }
                        public void visitMethodInsn(int op, String owner, String n, String d, boolean itf) {
                            if (op == Opcodes.INVOKESPECIAL && n.equals("<init>")) want.computeIfAbsent(owner, k -> new TreeSet<String>()).add(d);
                            calls.add(me + " " + owner + " " + itf);
                            last = null;
                        }
                    };
                }
            }, ClassReader.SKIP_FRAMES);
        }
        // dex has one method-reference kind; dex2jar marks some calls on an interface (Kotlin default methods, statics)
        // as class Methodrefs, which the JVM rejects with IncompatibleClassChangeError. Set the flag from the owner.
        for (String c : calls) { String[] p = c.split(" "); Boolean i = isIface(p[1]); if (i == null) continue;
            if (i != Boolean.parseBoolean(p[2])) badRef.add(p[0]); }
        int fixedRefs = 0;
        for (String c : badRef) { int[] k = {0}; files.put(c + ".class", fixItf(files.get(c + ".class"), k)); fixedRefs += k[0]; }
        if (fixedRefs > 0) System.out.println("ctorfix: " + fixedRefs + " interface-method calls fixed in " + badRef.size() + " classes");
        if (!annoInit.isEmpty()) {
            int reads = 0;
            for (Map.Entry<String, byte[]> f : files.entrySet()) {
                if (!f.getKey().endsWith(".class")) continue;
                String c = f.getKey().substring(0, f.getKey().length() - 6);
                int[] k = {0}; byte[] b = fixAnno(f.getValue(), annoInit.contains(c), k);
                if (b != null) { f.setValue(b); reads += k[0]; }
            }
            System.out.println("ctorfix: static initialiser taken out of " + annoInit.size() + " annotation types (" + reads + " reads of their fields redirected)");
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
    /** drops <clinit> from an annotation type; points reads of an aliased annotation field at its source; null = unchanged */
    static byte[] fixAnno(byte[] b, final boolean strip, final int[] k) {
        final boolean[] touched = { strip };
        ClassReader cr = new ClassReader(b);
        ClassWriter cw = new ClassWriter(cr, 0);
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                if (strip && name.equals("<clinit>")) return null;
                return new MethodVisitor(Opcodes.ASM9, super.visitMethod(acc, name, desc, sig, ex)) {
                    public void visitFieldInsn(int op, String owner, String n, String d) {
                        String to = op == Opcodes.GETSTATIC ? alias.get(owner + "." + n + " " + d) : null;
                        if (to != null) { String[] p = to.split(" "); owner = p[0]; n = p[1]; k[0]++; touched[0] = true; }
                        super.visitFieldInsn(op, owner, n, d);
                    }
                };
            }
        }, 0);
        return touched[0] ? cw.toByteArray() : null;
    }
    /** class c (if it is the app's) must have <init>desc; if it is added, its superclass must have it too */
    static void need(String c, String d, Map<String, Set<String>> add) {
        Set<String> have = ctors.get(c);
        if (have == null || have.contains(d)) return;                         // not the app's (framework/JDK), or present
        if (add.computeIfAbsent(c, k -> new TreeSet<String>()).add(d)) need(sup.get(c), d, add);
    }
    static final Set<String> calls = new HashSet<String>();
    static final Map<String, Boolean> jdk = new HashMap<String, Boolean>();
    /** whether owner is an interface: the app's own classes, and the JDK's java.* / javax.* (same on MobiVM); else unknown */
    static Boolean isIface(String owner) {
        if (ctors.containsKey(owner)) return ifaces.contains(owner);
        if (!owner.startsWith("java/") && !owner.startsWith("javax/")) return null;
        if (!jdk.containsKey(owner)) {
            Boolean r = null;
            try { r = Class.forName(owner.replace('/', '.'), false, ClassLoader.getSystemClassLoader()).isInterface(); } catch (Throwable t) {}
            jdk.put(owner, r);
        }
        return jdk.get(owner);
    }
    static byte[] fixItf(byte[] b, final int[] k) {
        ClassReader cr = new ClassReader(b);
        ClassWriter cw = new ClassWriter(cr, 0);
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                return new MethodVisitor(Opcodes.ASM9, super.visitMethod(acc, name, desc, sig, ex)) {
                    public void visitMethodInsn(int op, String owner, String n, String d, boolean itf) {
                        Boolean known = isIface(owner);
                        if (known != null) {
                            boolean i = known;
                            if (i != itf) { k[0]++; itf = i;
                                if (i && op == Opcodes.INVOKEVIRTUAL) op = Opcodes.INVOKEINTERFACE;
                                else if (!i && op == Opcodes.INVOKEINTERFACE) op = Opcodes.INVOKEVIRTUAL; }
                        }
                        super.visitMethodInsn(op, owner, n, d, itf);
                    }
                };
            }
        }, 0);
        return cw.toByteArray();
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
