import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;

/**
 * MobiVM's Java class library is Android 4.4's. An app's own Java calls to newer members are rewritten to stand-ins
 * (../libgdx/compat), but native code looks members up by name, in the class itself. This adds them there: for a
 * compiled helper DIR/java/util/LabLocale.class, each of its public static methods is added to java/util/Locale (one
 * whose first parameter is a Locale as an instance method), unless Locale has it already; the helper goes in beside it.
 * A helper method named open$over takes the place of the class's own open.
 *
 *   java -cp ASM:. RtAdd robovm-rt.jar DIR     (rewrites the jar in place, keeping its date; a second run is harmless)
 */
public class RtAdd {
    public static void main(String[] a) throws Exception {
        File jar = new File(a[0]), dir = new File(a[1]); final Map<String, byte[]> help = new TreeMap<String, byte[]>(); walk(dir, "", help);
        Map<String, List<String[]>> add = new TreeMap<String, List<String[]>>();   // target class -> {name, desc, helper}
        for (Map.Entry<String, byte[]> e : help.entrySet()) {
            final String h = e.getKey(); int s = h.lastIndexOf('/'); if (h.indexOf('$') >= 0 || !h.startsWith("Lab", s + 1)) continue;
            final List<String[]> m = new ArrayList<String[]>(); add.put(h.substring(0, s + 1) + h.substring(s + 4), m);
            new ClassReader(e.getValue()).accept(new ClassVisitor(Opcodes.ASM9) {
                @Override public MethodVisitor visitMethod(int acc, String n, String d, String sig, String[] ex) { if ((acc & 9) == 9) m.add(new String[] { n, d, h }); return null; }
            }, ClassReader.SKIP_CODE);
        }
        File tmp = new File(jar.getPath() + ".tmp"); int added = 0, same = 0; Set<String> seen = new HashSet<String>();
        ZipFile z = new ZipFile(jar); ZipOutputStream out = new ZipOutputStream(new FileOutputStream(tmp));
        for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
            ZipEntry en = e.nextElement(); String n = en.getName(), c = n.endsWith(".class") ? n.substring(0, n.length() - 6) : null;
            byte[] b = read(z.getInputStream(en));
            if (c != null && help.containsKey(c)) { if (Arrays.equals(b, help.get(c))) same++; continue; }
            if (c != null && add.containsKey(c)) { int[] k = new int[1]; b = patch(b, c, add.get(c), k); added += k[0]; seen.add(c); }
            if ("org/robovm/rt/bro/Runtime".equals(c)) { int[] k = new int[1]; b = lock(b, k); added += k[0]; }
            if ("com/android/org/conscrypt/OpenSSLSocketImpl".equals(c)) { int[] k = new int[1]; b = sni(b, k); added += k[0]; }
            ZipEntry ne = new ZipEntry(n); ne.setTime(en.getTime()); out.putNextEntry(ne); out.write(b); out.closeEntry();
        }
        long t = jar.lastModified();
        for (Map.Entry<String, byte[]> e : help.entrySet()) { ZipEntry ne = new ZipEntry(e.getKey() + ".class"); ne.setTime(t); out.putNextEntry(ne); out.write(e.getValue()); out.closeEntry(); }
        out.close(); z.close();
        for (String c : add.keySet()) if (!seen.contains(c)) System.out.println("java library: no class " + c + " to add to");
        if (added == 0 && same == help.size()) { tmp.delete(); return; }
        if (!tmp.renameTo(jar)) throw new IOException("could not replace " + jar);
        jar.setLastModified(t);   // the other classes' compiled copies stay valid
        System.out.println("java library: " + added + " newer members added to " + String.join(", ", add.keySet()));
    }
    static byte[] patch(byte[] in, final String cls, final List<String[]> want, final int[] k) {
        ClassReader r = new ClassReader(in); ClassWriter w = new ClassWriter(ClassWriter.COMPUTE_MAXS); final Set<String> have = new HashSet<String>();
        r.accept(new ClassVisitor(Opcodes.ASM9, w) {
            @Override public MethodVisitor visitMethod(int acc, String n, String d, String s, String[] ex) {
                for (String[] m : want) if (m[0].equals(n + "$over") && added(m).equals(d)) return null;   // replaced below
                have.add(n + d); return super.visitMethod(acc, n, d, s, ex); }
            private String added(String[] m) { Type[] p = Type.getArgumentTypes(m[1]); return p.length > 0 && p[0].getSort() == Type.OBJECT && p[0].getInternalName().equals(cls) ? Type.getMethodDescriptor(Type.getReturnType(m[1]), Arrays.copyOfRange(p, 1, p.length)) : m[1]; }
            @Override public void visitEnd() {
                for (String[] m : want) {
                    Type[] p = Type.getArgumentTypes(m[1]); boolean inst = p.length > 0 && p[0].getSort() == Type.OBJECT && p[0].getInternalName().equals(cls);
                    String d = inst ? Type.getMethodDescriptor(Type.getReturnType(m[1]), Arrays.copyOfRange(p, 1, p.length)) : m[1];
                    String name = m[0].endsWith("$over") ? m[0].substring(0, m[0].length() - 5) : m[0];
                    if (!have.add(name + d)) continue;
                    MethodVisitor v = super.visitMethod(Opcodes.ACC_PUBLIC | (inst ? 0 : Opcodes.ACC_STATIC), name, d, null, null); v.visitCode(); int at = 0;
                    for (Type q : p) { v.visitVarInsn(q.getOpcode(Opcodes.ILOAD), at); at += q.getSize(); }
                    v.visitMethodInsn(Opcodes.INVOKESTATIC, m[2], m[0], m[1], false); v.visitInsn(Type.getReturnType(m[1]).getOpcode(Opcodes.IRETURN)); v.visitMaxs(0, 0); v.visitEnd(); k[0]++;
                }
                super.visitEnd();
            }
        }, 0);
        return w.toByteArray();
    }
    // MobiVM's native-library lookup keeps its search paths in a plain ArrayList that addSearchPath changes unlocked while
    // getHandle (locked on its handle map only) walks it: two threads binding at once (an app's background database thread
    // and the main thread, Jump Ball on a real iPhone) threw ConcurrentModificationException. The list becomes a
    // CopyOnWriteArrayList in Runtime's static block; the methods themselves stay as they are (making them synchronized
    // changed their compiled names and broke the link).
    static byte[] lock(byte[] in, final int[] k) {
        boolean has = false; try { has = new String(in, "ISO-8859-1").contains("java/util/concurrent/CopyOnWriteArrayList"); } catch (UnsupportedEncodingException e) { }
        final boolean cow = !has;
        ClassReader r = new ClassReader(in); ClassWriter w = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        r.accept(new ClassVisitor(Opcodes.ASM9, w) {
            @Override public MethodVisitor visitMethod(int acc, String n, String d, String s, String[] ex) {
                // a jar patched by the Dec 30 try (methods made synchronized) can come back from a build cache: undone here
                if ((acc & Opcodes.ACC_SYNCHRONIZED) != 0 && (n.equals("addSearchPath") || n.equals("getHandle") || n.equals("loadLibrary"))) { acc &= ~Opcodes.ACC_SYNCHRONIZED; k[0]++; }
                MethodVisitor v = super.visitMethod(acc, n, d, s, ex);
                if (!cow || !n.equals("<clinit>")) return v;
                return new MethodVisitor(Opcodes.ASM9, v) {
                    @Override public void visitFieldInsn(int op, String o, String f, String fd) {
                        if (op == Opcodes.PUTSTATIC && f.equals("searchPaths") && fd.equals("Ljava/util/List;")) {
                            String c = "java/util/concurrent/CopyOnWriteArrayList";   // list -> new CopyOnWriteArrayList(list)
                            super.visitTypeInsn(Opcodes.NEW, c); super.visitInsn(Opcodes.DUP_X1); super.visitInsn(Opcodes.SWAP);
                            super.visitMethodInsn(Opcodes.INVOKESPECIAL, c, "<init>", "(Ljava/util/Collection;)V", false); k[0]++;
                        }
                        super.visitFieldInsn(op, o, f, fd);
                    }
                };
            }
        }, 0);
        return k[0] > 0 ? w.toByteArray() : in;
    }
    // MobiVM's TLS sends SNI only after setHostname (com/android/org/conscrypt/SniDefault.java says why): startHandshake
    // calls SniDefault.fill(this) first
    static byte[] sni(byte[] in, final int[] k) {
        try { if (new String(in, "ISO-8859-1").contains("com/android/org/conscrypt/SniDefault")) return in; } catch (UnsupportedEncodingException e) { }
        ClassReader r = new ClassReader(in); ClassWriter w = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        r.accept(new ClassVisitor(Opcodes.ASM9, w) {
            @Override public MethodVisitor visitMethod(int acc, String n, String d, String s, String[] ex) {
                MethodVisitor v = super.visitMethod(acc, n, d, s, ex);
                if (!n.equals("startHandshake") || !d.equals("()V")) return v;
                return new MethodVisitor(Opcodes.ASM9, v) {
                    @Override public void visitCode() {
                        super.visitCode(); super.visitVarInsn(Opcodes.ALOAD, 0);
                        super.visitMethodInsn(Opcodes.INVOKESTATIC, "com/android/org/conscrypt/SniDefault", "fill", "(Lcom/android/org/conscrypt/OpenSSLSocketImpl;)V", false); k[0]++;
                    }
                };
            }
        }, 0);
        return k[0] > 0 ? w.toByteArray() : in;
    }
    static void walk(File d, String at, Map<String, byte[]> o) throws IOException {
        File[] l = d.listFiles(); if (l == null) return;
        for (File f : l) if (f.isDirectory()) walk(f, at + f.getName() + "/", o); else if (f.getName().endsWith(".class")) o.put(at + f.getName().substring(0, f.getName().length() - 6), read(new FileInputStream(f)));
    }
    static byte[] read(InputStream i) throws IOException { ByteArrayOutputStream o = new ByteArrayOutputStream(); byte[] b = new byte[65536]; int n; while ((n = i.read(b)) > 0) o.write(b, 0, n); i.close(); return o.toByteArray(); }
}
