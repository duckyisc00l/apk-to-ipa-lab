import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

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
    static final Map<String, String[]> direct = new HashMap<String, String[]>();   // app class -> its direct interfaces
    static final Set<String> superCalls = new HashSet<String>();   // "class owner" of invokespecial calls on interface methods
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
                public void visit(int v, int acc, String name, String sig, String s, String[] ifs) { me = name; sup.put(name, s); direct.put(name, ifs == null ? new String[0] : ifs); ctors.put(name, new HashSet<String>()); if ((acc & Opcodes.ACC_INTERFACE) != 0) ifaces.add(name); anno = (acc & Opcodes.ACC_ANNOTATION) != 0; }
                public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                    if (name.equals("<init>")) ctors.get(me).add(desc);
                    else if ((acc & Opcodes.ACC_PRIVATE) == 0 && (acc & Opcodes.ACC_STATIC) == 0) open.add(me + " " + name + desc);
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
                            if (op == Opcodes.INVOKESPECIAL && !n.equals("<init>") && !owner.equals(me)) superCalls.add(me + " " + owner);   // dex2jar may not mark itf yet
                            if (op == Opcodes.INVOKESPECIAL && !n.equals("<init>") && owner.equals(me)) selfSuper.add(me);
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
        // dex allows invoke-super on a default method of any superinterface; the JVM only on a direct one
        // ("IncompatibleClassChangeError: Interface method reference ... is in an indirect superinterface"). Such a
        // call is sent through the direct superinterface that inherits it, or the superclass when that is the route.
        Map<String, Map<String, String[]>> via = new HashMap<String, Map<String, String[]>>();
        for (String c : superCalls) {
            String[] p = c.split(" "); String me = p[0], owner = p[1];
            String[] ds = direct.get(me); if (ds == null || !ifaces.contains(owner) || Arrays.asList(ds).contains(owner)) continue;
            String[] to = null;
            for (String d : ds) if (inherits(d, owner, new HashSet<String>())) { to = new String[] { d, "true" }; break; }
            if (to == null) for (String k = sup.get(me); k != null && direct.containsKey(k); k = sup.get(k))
                if (inherits(k, owner, new HashSet<String>())) { to = new String[] { sup.get(me), "false" }; break; }
            if (to != null) via.computeIfAbsent(me, k -> new HashMap<String, String[]>()).put(owner, to);
        }
        int sc = 0;
        for (Map.Entry<String, Map<String, String[]>> e : via.entrySet()) { int[] k = {0}; files.put(e.getKey() + ".class", fixSuper(files.get(e.getKey() + ".class"), e.getValue(), k)); sc += k[0]; }
        if (sc > 0) System.out.println("ctorfix: " + sc + " super calls on indirect superinterfaces routed through a direct one in " + via.size() + " classes");
        // dex's invoke-super may name the calling class itself (Play's PairIP wrapper does: Application.attachBaseContext
        // calls super.attachBaseContext through its own class). ART looks the method up from the superclass; the JVM,
        // given an invokespecial on its own class, finds the class's own method and calls itself forever
        // (StackOverflowError). invoke-direct only ever reaches private methods, so such a call on a non-private
        // method of the class is a super call: name the superclass.
        int ss = 0;
        for (String c : selfSuper) { int[] k = {0}; byte[] b = fixSelfSuper(files.get(c + ".class"), c, sup.get(c), k); if (k[0] > 0) { files.put(c + ".class", b); ss += k[0]; } }
        if (ss > 0) System.out.println("ctorfix: " + ss + " super calls that named their own class pointed at the superclass");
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
        int n = 0, marked = 0;
        Set<String> markers = new TreeSet<String>();
        for (Set<String> ds : add.values()) for (String d : ds) if (markerTarget(d) != null) { marked++; markers.add(d.substring(d.lastIndexOf(MARK) + 1, d.length() - 3)); }
        for (String m : markers) files.put(m + ".class", markerClass(m));
        if (marked > 0) System.out.println("ctorfix: " + marked + " pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)");
        for (Map.Entry<String, Set<String>> e : add.entrySet()) {
            String file = e.getKey() + ".class";
            files.put(file, addCtors(files.get(file), e.getKey(), sup.get(e.getKey()), e.getValue()));
            n += e.getValue().size();
        }
        if (toObject > 0) System.out.println("ctorfix: " + toObject + " added constructors call Object() (their superclass is Object, which takes no arguments)");
        // ART lets code store an object in a field typed as an interface the object's class does not implement (no check
        // on stores to interface types); R8 drops "implements" of empty marker interfaces, and old Play Games code then
        // stores games.internal.api.zzo into a zzcbd field (Unreal games, Dec 22). MobiVM checks it and throws
        // ClassCastException in Games.<clinit>. Give such a class the empty interface it is stored as.
        int ifx = ifaceFix(files);
        if (ifx > 0) System.out.println("ctorfix: " + ifx + " classes given the empty interface they are stored as (R8 dropped it, ART does not check)");
        // locals and stack values whose kind dex2jar got wrong (int 0 vs null, one register for two kinds): see TypeFix
        for (Map.Entry<String, byte[]> f : files.entrySet()) {
            if (!f.getKey().endsWith(".class")) continue;
            try { f.setValue(TypeFix.fix(f.getValue())); } catch (Throwable t) { TypeFix.report.add(f.getKey() + ": " + t); }
        }
        // a shared "return this slot" tail where many kinds of object meet: each path gets its own copy (see TailFix)
        for (Map.Entry<String, byte[]> f : files.entrySet()) {
            if (!f.getKey().endsWith(".class")) continue;
            try { f.setValue(TailFix.fix(f.getValue())); } catch (Throwable t) { TypeFix.report.add(f.getKey() + " (tail copies): " + t); }
            try { f.setValue(BypassFix.fix(f.getValue())); } catch (Throwable t) { TypeFix.report.add(f.getKey() + " (hidden-API bypass): " + t); }
        }
        for (String c : BypassFix.classes) System.out.println("ctorfix: " + c.replace('/', '.') + " is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does");
        if (TailFix.copies > 0) System.out.println("ctorfix: " + TailFix.copies + " shared return tails copied onto their paths in " + TailFix.methods + " methods");
        System.out.println("ctorfix: " + TypeFix.fixed + " methods with mixed-up value kinds repaired, " + TypeFix.stackFixed + " with too small a max stack, " + TypeFix.arraysSplit + " new arrays given a slot of their own" + (TypeFix.failed > 0 ? ", " + TypeFix.failed + " still rejected" : ""));
        for (String r : TypeFix.report) System.out.println("ctorfix:   " + r);
        // dex keeps no InnerClasses access, so a public nested class can come back package-private; ART lets other
        // packages use it (catch types included), MobiVM links strictly and throws IllegalAccessError. Make a
        // package-private app class public when another package refers to it: nothing else can tell the difference.
        Map<String, Integer> access = new HashMap<String, Integer>();
        for (Map.Entry<String, byte[]> f : files.entrySet()) if (f.getKey().endsWith(".class")) access.put(f.getKey().substring(0, f.getKey().length() - 6), new ClassReader(f.getValue()).getAccess());
        Set<String> widen = new TreeSet<String>();
        for (Map.Entry<String, byte[]> f : files.entrySet()) {
            if (!f.getKey().endsWith(".class")) continue;
            String me = f.getKey().substring(0, f.getKey().length() - 6), pkg = pkg(me);
            ClassReader cr = new ClassReader(f.getValue()); char[] buf = new char[cr.getMaxStringLength()];
            for (int i = 1; i < cr.getItemCount(); i++) {
                int off = cr.getItem(i);
                if (off == 0 || cr.b[off - 1] != 7) continue;   // CONSTANT_Class
                String ref = cr.readUTF8(off, buf);
                while (ref.startsWith("[")) ref = ref.substring(1);
                if (ref.startsWith("L") && ref.endsWith(";")) ref = ref.substring(1, ref.length() - 1);
                Integer acc = access.get(ref);
                if (acc != null && (acc & Opcodes.ACC_PUBLIC) == 0 && !pkg(ref).equals(pkg)) widen.add(ref);
            }
        }
        for (String c : widen) files.put(c + ".class", makePublic(files.get(c + ".class")));
        if (!widen.isEmpty()) System.out.println("ctorfix: " + widen.size() + " package-private classes used from other packages made public");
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
        if (!add.computeIfAbsent(c, k -> new TreeSet<String>()).add(d)) return;
        String target = markerTarget(d), s = sup.get(c);
        if (target != null && (target.equals(s) || !ctors.containsKey(s))) return;   // this one calls the real target
        need(s, d, add);
    }
    // R8 can skip a class's constructor and run only an ancestor's on the new object (then fill the fields itself);
    // the patched dex2jar (ci/droid/d2j) writes that as X.<init>(args, lab.r8.<ancestor> marker) so X's own
    // constructor body, which may do something else entirely (R8 merges unrelated classes), is never run.
    // Each class up to that ancestor gets a constructor that only passes the call on.
    static final String MARK = "Llab/r8/";
    static String markerTarget(String d) {
        int i = d.lastIndexOf(MARK); if (i < 0 || !d.endsWith(";)V") || d.indexOf(';', i) != d.length() - 3) return null;
        String e = d.substring(i + MARK.length(), d.length() - 3);
        StringBuilder b = new StringBuilder();
        for (int k = 0; k < e.length(); k++) {
            char ch = e.charAt(k);
            if (ch == '_' && k + 1 < e.length()) { char n = e.charAt(++k); b.append(n == 's' ? '/' : n == 'd' ? '$' : '_'); } else b.append(ch);
        }
        return b.toString();
    }
    static String unmarked(String d) { return d.substring(0, d.lastIndexOf(MARK)) + ")V"; }
    static byte[] markerClass(String name) {
        ClassWriter cw = new ClassWriter(0);
        cw.visit(Opcodes.V1_8, Opcodes.ACC_PUBLIC | Opcodes.ACC_FINAL | Opcodes.ACC_SUPER, name, null, "java/lang/Object", null);
        cw.visitEnd(); return cw.toByteArray();
    }
    static final Set<String> calls = new HashSet<String>();
    static final Set<String> open = new HashSet<String>();       // "class name+desc" of every non-private instance method
    static final Set<String> selfSuper = new TreeSet<String>();  // classes with an invokespecial naming their own class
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
    /** whether app type t is, or extends/implements, interface target (app types only; unknown types end the walk) */
    static boolean inherits(String t, String target, Set<String> seen) {
        if (t == null || !seen.add(t)) return false;
        if (t.equals(target)) return true;
        String[] ds = direct.get(t); if (ds == null) return false;
        for (String d : ds) if (inherits(d, target, seen)) return true;
        return !ifaces.contains(t) && inherits(sup.get(t), target, seen);
    }
    static byte[] fixSelfSuper(byte[] b, final String me, final String up, final int[] k) {
        if (up == null) return b;
        ClassReader cr = new ClassReader(b);
        ClassWriter cw = new ClassWriter(cr, 0);
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                return new MethodVisitor(Opcodes.ASM9, super.visitMethod(acc, name, desc, sig, ex)) {
                    public void visitMethodInsn(int op, String owner, String n, String d, boolean itf) {
                        if (op == Opcodes.INVOKESPECIAL && !itf && owner.equals(me) && !n.equals("<init>") && open.contains(me + " " + n + d)) { k[0]++; owner = up; }
                        super.visitMethodInsn(op, owner, n, d, itf);
                    }
                };
            }
        }, 0);
        return cw.toByteArray();
    }
    static byte[] fixSuper(byte[] b, final Map<String, String[]> to, final int[] k) {
        ClassReader cr = new ClassReader(b);
        ClassWriter cw = new ClassWriter(cr, 0);
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                return new MethodVisitor(Opcodes.ASM9, super.visitMethod(acc, name, desc, sig, ex)) {
                    public void visitMethodInsn(int op, String owner, String n, String d, boolean itf) {
                        String[] r = op == Opcodes.INVOKESPECIAL && !n.equals("<init>") ? to.get(owner) : null;
                        if (r != null) { k[0]++; owner = r[0]; itf = Boolean.parseBoolean(r[1]); }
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
                    String target = markerTarget(d), call = d;
                    if (target != null && (target.equals(s) || !ctors.containsKey(s))) call = unmarked(d);   // the ancestor R8 meant
                    // Object has only Object(): a call that would reach it with arguments (an R8-merged class whose
                    // superclass is Object) runs Object() instead, rather than a call no VM accepts
                    if (s.equals("java/lang/Object") && !call.startsWith("()")) { call = "()V"; toObject++; }
                    Type[] args = Type.getArgumentTypes(call);
                    int slot = 1; for (Type t : args) { mv.visitVarInsn(t.getOpcode(Opcodes.ILOAD), slot); slot += t.getSize(); }
                    mv.visitMethodInsn(Opcodes.INVOKESPECIAL, s, "<init>", call, false);
                    mv.visitInsn(Opcodes.RETURN); mv.visitMaxs(0, 0); mv.visitEnd();
                }
                super.visitEnd();
            }
        }, 0);
        return cw.toByteArray();
    }
    static int toObject;
    static String pkg(String c) { int i = c.lastIndexOf('/'); return i < 0 ? "" : c.substring(0, i); }
    static byte[] makePublic(byte[] b) {
        ClassReader cr = new ClassReader(b);
        ClassWriter cw = new ClassWriter(cr, 0);
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            public void visit(int v, int acc, String name, String sig, String s, String[] ifs) { super.visit(v, (acc & ~(Opcodes.ACC_PRIVATE | Opcodes.ACC_PROTECTED)) | Opcodes.ACC_PUBLIC, name, sig, s, ifs); }
        }, 0);
        return cw.toByteArray();
    }
    static byte[] readAll(InputStream in) throws IOException { ByteArrayOutputStream o = new ByteArrayOutputStream(); byte[] b = new byte[8192]; int k; while ((k = in.read(b)) > 0) o.write(b, 0, k); return o.toByteArray(); }

    /** see the call: NEW C ... C.<init> straight into a field (or a return) typed as an app interface without methods */
    static int ifaceFix(Map<String, byte[]> files) {
        Map<String, ClassNode> nodes = new HashMap<String, ClassNode>();
        for (Map.Entry<String, byte[]> f : files.entrySet()) {
            if (!f.getKey().endsWith(".class")) continue;
            try { ClassNode cn = new ClassNode(); new ClassReader(f.getValue()).accept(cn, ClassReader.SKIP_FRAMES); nodes.put(cn.name, cn); } catch (Throwable t) { }
        }
        Set<String> empty = new HashSet<String>();
        for (ClassNode cn : nodes.values()) if ((cn.access & Opcodes.ACC_INTERFACE) != 0 && emptyIface(cn.name, nodes, 0)) empty.add(cn.name);
        Map<String, Set<String>> add = new TreeMap<String, Set<String>>();
        for (ClassNode cn : nodes.values()) for (MethodNode m : cn.methods) {
            for (AbstractInsnNode in = m.instructions.getFirst(); in != null; in = in.getNext()) {
                if (in.getOpcode() != Opcodes.INVOKESPECIAL) continue;
                MethodInsnNode mi = (MethodInsnNode) in;
                if (!mi.name.equals("<init>") || !nodes.containsKey(mi.owner)) continue;
                AbstractInsnNode nx = in.getNext();
                while (nx != null && nx.getOpcode() < 0) nx = nx.getNext();
                if (nx == null) continue;
                String want = null;
                if (nx.getOpcode() == Opcodes.PUTSTATIC || nx.getOpcode() == Opcodes.PUTFIELD) want = ((FieldInsnNode) nx).desc;
                else if (nx.getOpcode() == Opcodes.ARETURN) want = Type.getReturnType(m.desc).getDescriptor();
                if (want == null || !want.startsWith("L")) continue;
                String i = want.substring(1, want.length() - 1);
                if (!empty.contains(i) || implementsIface(mi.owner, i, nodes, 0)) continue;
                if ((nodes.get(mi.owner).access & Opcodes.ACC_INTERFACE) != 0) continue;
                Set<String> s = add.get(mi.owner); if (s == null) add.put(mi.owner, s = new TreeSet<String>()); s.add(i);
            }
        }
        for (Map.Entry<String, Set<String>> e : add.entrySet()) {
            ClassNode cn = nodes.get(e.getKey());
            for (String i : e.getValue()) if (!cn.interfaces.contains(i)) cn.interfaces.add(i);
            ClassWriter cw = new ClassWriter(0);
            ClassReader cr = new ClassReader(files.get(e.getKey() + ".class"));
            ClassNode full = new ClassNode(); cr.accept(full, 0);
            for (String i : e.getValue()) if (!full.interfaces.contains(i)) full.interfaces.add(i);
            full.accept(cw);
            files.put(e.getKey() + ".class", cw.toByteArray());
            System.out.println("ctorfix:   " + e.getKey().replace('/', '.') + " implements " + e.getValue());
        }
        return add.size();
    }
    static boolean emptyIface(String i, Map<String, ClassNode> nodes, int depth) {
        ClassNode cn = nodes.get(i);
        if (cn == null || depth > 20) return false;
        for (MethodNode m : cn.methods) if ((m.access & Opcodes.ACC_ABSTRACT) != 0) return false;
        for (String s : cn.interfaces) if (!emptyIface(s, nodes, depth + 1)) return false;
        return true;
    }
    static boolean implementsIface(String c, String i, Map<String, ClassNode> nodes, int depth) {
        ClassNode cn = nodes.get(c);
        if (cn == null || depth > 40) return true;   // outside the app: cannot tell, leave it
        if (c.equals(i)) return true;
        for (String s : cn.interfaces) if (implementsIface(s, i, nodes, depth + 1)) return true;
        return cn.superName != null && !cn.superName.equals("java/lang/Object") && implementsIface(cn.superName, i, nodes, depth + 1);
    }
}
