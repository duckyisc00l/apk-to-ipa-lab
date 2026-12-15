import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;

/**
 * Fills the gaps between what an app uses of Android and what the Android-lite runtime implements, at build time.
 *   java -cp asm.jar:. AutoStub <runtime classes dir (patched in place)> <app.jar> <android.jar> <robovm-rt.jar> <report.md>
 * For every android.* method, field or class the app reaches that the runtime lacks, the exact signature is copied from
 * android.jar and given a stand-in body: it logs "droid-missing: Class.member" once (Droid.missing) and returns a
 * neutral value (0, false, null). Missing classes are generated whole from android.jar (superclasses and interfaces
 * too), so app code that subclasses or calls them loads and runs. Constants keep their real values.
 * Nothing is hidden: the run log lists every stand-in actually used, which is the to-do list for real implementations.
 * Beside the report it writes <report>.tsv, one line per stand-in the app's code reaches (kind, class, member, descriptor,
 * static, filled, callers), which ci/droid/gaps.py and ci/droid/aifill.py read.
 * Fill-ins: a class lab/droid/fill/F_<class, / and $ as _> already in the runtime (compiled from ci/droid/aifill.py's
 * AI-written Java, never by default) supplies real bodies. A stand-in whose member has a matching public static method
 * there calls it instead of returning a neutral value: same name and descriptor for a static member, the instance first
 * for an instance member, and _init(instance, args) after the super call for a constructor. Classes under
 * lab/droid/fill are scanned like the app's own, so any Android class a fill-in uses is generated too.
 */
public class AutoStub {
    static final class M { final int access; final String name, desc, sig; final String[] ex; final Object value; M(int a, String n, String d, String s, String[] e, Object v) { access = a; name = n; desc = d; sig = s; ex = e; value = v; } }
    static final class Cls {
        String name, sup, sig; int access; String[] ifs = new String[0];
        final Map<String, M> methods = new LinkedHashMap<String, M>(), fields = new LinkedHashMap<String, M>();
        String outer; final List<String[]> inners = new ArrayList<String[]>();
    }
    static final Map<String, Cls> runtime = new HashMap<String, Cls>(), app = new HashMap<String, Cls>(), android = new HashMap<String, Cls>(), jdk = new HashMap<String, Cls>();

    static Cls read(byte[] b) { return read(b, false); }
    // Java 8 library types MobiVM lacks, as ci/libgdx/compat/Rewrite.java renames them in the app: android.jar's
    // signatures are read the same way, so a stand-in matches the call the app now makes (an IntConsumer argument
    // becomes lab.j8.function.IntConsumer)
    static final String[][] J8 = {
        { "java/util/function/", "lab/j8/function/" }, { "java/util/stream/", "lab/j8/stream/" },
        { "java/util/Optional", "lab/j8/Optional" }, { "java/util/StringJoiner", "lab/j8/StringJoiner" },
        { "java/util/Spliterator", "lab/j8/Spliterator" }, { "java/util/PrimitiveIterator", "lab/j8/PrimitiveIterator" } };
    static String j8(String s) { if (s == null) return null; for (String[] m : J8) if (s.contains(m[0])) s = s.replace(m[0], m[1]); return s; }
    static Cls read(byte[] b, final boolean map) {
        final Cls c = new Cls();
        new ClassReader(b).accept(new ClassVisitor(Opcodes.ASM9) {
            String m(String x) { return map ? j8(x) : x; }
            public void visit(int v, int acc, String name, String sig, String sup, String[] ifs) {
                c.name = name; c.sup = m(sup); c.access = acc; c.sig = m(sig); c.ifs = ifs == null ? new String[0] : ifs.clone();
                for (int i = 0; i < c.ifs.length; i++) c.ifs[i] = m(c.ifs[i]);
            }
            public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) { desc = m(desc); c.methods.put(name + desc, new M(acc, name, desc, m(sig), ex, null)); return null; }
            public FieldVisitor visitField(int acc, String name, String desc, String sig, Object v) { desc = m(desc); c.fields.put(name + ":" + desc, new M(acc, name, desc, m(sig), null, v)); return null; }
            public void visitInnerClass(String name, String outer, String inner, int acc) { c.inners.add(new String[] { name, outer, inner, String.valueOf(acc) }); }
            public void visitOuterClass(String owner, String n, String d) { c.outer = owner; }
        }, ClassReader.SKIP_CODE);
        return c;
    }
    static void load(File f, Map<String, Cls> into) throws IOException { load(f, into, false); }
    static void load(File f, Map<String, Cls> into, boolean map) throws IOException {
        if (f.isDirectory()) {
            for (Path p : (Iterable<Path>) Files.walk(f.toPath())::iterator)
                if (p.toString().endsWith(".class")) { Cls c = read(Files.readAllBytes(p)); into.put(c.name, c); }
            return;
        }
        try (ZipFile z = new ZipFile(f)) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
                ZipEntry en = e.nextElement();
                if (!en.getName().endsWith(".class")) continue;
                try (InputStream in = z.getInputStream(en)) { Cls c = read(readAll(in), map); into.put(c.name, c); } catch (Exception ex) { /* skip */ }
            }
        }
    }
    static byte[] readAll(InputStream in) throws IOException { ByteArrayOutputStream o = new ByteArrayOutputStream(); byte[] b = new byte[8192]; int n; while ((n = in.read(b)) > 0) o.write(b, 0, n); return o.toByteArray(); }

    static boolean framework(String n) { return n != null && (n.startsWith("android/") || n.startsWith("dalvik/")) && !n.startsWith("android/support/"); }
    static Cls rt(String n) { Cls c = runtime.get(n); return c != null ? c : jdk.get(n); }

    /** in the runtime (+JDK), does owner have member (inherited included)? */
    static boolean inRuntime(String owner, String member, Set<String> seen) {
        if (owner == null || !seen.add(owner)) return false;
        Cls c = rt(owner);
        if (c == null) {   // a class the runtime lacks (generated): look through its android.jar supers for a runtime class that has it
            Cls a = android.get(owner); if (a == null) return false;
            if (inRuntime(a.sup, member, seen)) return true;
            for (String i : a.ifs) if (inRuntime(i, member, seen)) return true;
            return false;
        }
        if ((member.indexOf(':') > 0 ? c.fields : c.methods).containsKey(member)) return true;
        if (inRuntime(c.sup, member, seen)) return true;
        for (String i : c.ifs) if (inRuntime(i, member, seen)) return true;
        return false;
    }
    /** the android.jar class that declares member, looking from owner up */
    static String declarer(String owner, String member, Set<String> seen) {
        if (owner == null || !seen.add(owner)) return null;
        Cls c = android.get(owner); if (c == null) return null;
        if ((member.indexOf(':') > 0 ? c.fields : c.methods).containsKey(member)) return owner;
        String d = declarer(c.sup, member, seen); if (d != null) return d;
        for (String i : c.ifs) { d = declarer(i, member, seen); if (d != null) return d; }
        return null;
    }

    // an app class reaches a framework member through itself (d8's API outlines call this.setRecentsScreenshotEnabled
    // on the app's Activity): true when the app's own classes up to the framework ancestor declare it
    static boolean appHas(String owner, String member) {
        for (int i = 0; owner != null && i < 40 && !framework(owner); i++) {
            Cls c = app.get(owner); if (c == null) return false;
            if ((member.indexOf(':') > 0 ? c.fields : c.methods).containsKey(member)) return true;
            owner = c.sup;
        }
        return false;
    }

    static final Set<String> genClasses = new TreeSet<String>();
    /** which app methods reach each framework member (owner/name+desc or owner/name:desc), a few per member */
    static final Map<String, Set<String>> callers = new HashMap<String, Set<String>>();
    static String curCaller = null;
    static void reached(String owner, String member) {
        if (curCaller == null) return;
        Set<String> s = callers.computeIfAbsent(owner + "." + member, k -> new LinkedHashSet<String>());
        if (s.size() < 4) s.add(curCaller);
    }
    static final Map<String, Map<String, M>> addMembers = new TreeMap<String, Map<String, M>>();

    /** make sure a framework class exists (generate it, and its missing supers, from android.jar) */
    static void needClass(String n) {
        if (n == null || !framework(n) || runtime.containsKey(n) || genClasses.contains(n)) return;
        Cls a = android.get(n); if (a == null) return;
        genClasses.add(n);
        needClass(a.sup); for (String i : a.ifs) needClass(i);
        if (a.outer != null) needClass(a.outer);
        for (String[] in : a.inners) if (in[1] != null && in[1].equals(n)) { /* nested classes are generated when used */ }
        // types in its signatures: generated classes must link (RoboVM resolves them lazily, the JVM too); keep it lazy
    }
    static void sigType(Type t) { if (t.getSort() == Type.ARRAY) t = t.getElementType(); if (t.getSort() == Type.OBJECT) needClass(t.getInternalName()); }
    static void needMember(String owner, String member) {
        if (inRuntime(owner, member, new HashSet<String>())) return;
        String d = declarer(owner, member, new HashSet<String>());
        if (d == null || !framework(d)) return;
        reached(d, member);
        if (!runtime.containsKey(d)) { needClass(d); return; }       // generated classes get every member
        // owner is a class the runtime lacks (it gets generated) but the declaring class is the runtime's and has it:
        // nothing to add (adding it again would put a second copy in the class, which MobiVM refuses)
        if (inRuntime(d, member, new HashSet<String>())) return;
        Cls a = android.get(d);
        M m = (member.indexOf(':') > 0 ? a.fields : a.methods).get(member);
        addMembers.computeIfAbsent(d, k -> new LinkedHashMap<String, M>()).put(member, m);
    }

    /** a class the app bundled but the runtime replaces with its own (org.lsposed.hiddenapibypass.HiddenApiBypass): the
     *  app's shrinker may have changed its copy's signatures (a result nobody used becomes void), so a call shaped like the
     *  app's copy gets a stand-in of that exact shape on the runtime's class */
    static boolean replaced(String n) { return n != null && !framework(n) && runtime.containsKey(n) && !n.startsWith("lab/") && !n.startsWith("java/") && !n.startsWith("javax/") && !jdk.containsKey(n); }
    static int replacedAdded = 0;
    static void needReplacedMember(String owner, String name, String desc, boolean isStatic) {
        boolean field = !desc.startsWith("(");
        String member = field ? name + ":" + desc : name + desc;
        if (inRuntime(owner, member, new HashSet<String>())) return;
        if (name.equals("<init>")) return;   // a constructor needs a real body; leave it to the run log
        M m = new M(Opcodes.ACC_PUBLIC | (isStatic ? Opcodes.ACC_STATIC : 0), name, desc, null, null, null);
        addMembers.computeIfAbsent(owner, k -> new LinkedHashMap<String, M>()).put(member, m);
    }

    static void scan(byte[] b) {
                new ClassReader(b).accept(new ClassVisitor(Opcodes.ASM9) {
                    String cls;
                    public void visit(int v, int acc, String name, String sig, String sup, String[] ifs) { cls = name; needClass(sup); if (ifs != null) for (String i : ifs) needClass(i); }
                    // framework types named only in the app's own signatures: reflection (getMethod / getDeclaredMethods,
                    // as AppCompat's ViewUtils does) resolves every one of them and fails on a class that doesn't exist
                    public FieldVisitor visitField(int acc, String name, String desc, String sig, Object v) { sigType(Type.getType(desc)); return null; }
                    public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                        curCaller = cls.replace('/', '.') + "." + name;
                        for (Type t : Type.getArgumentTypes(desc)) sigType(t);
                        sigType(Type.getReturnType(desc));
                        if (ex != null) for (String e2 : ex) needClass(e2);
                        return new MethodVisitor(Opcodes.ASM9) {
                            public void visitTryCatchBlock(Label a, Label b, Label h, String t) { if (t != null) needClass(t); }
                            String fw(String owner) { for (int i = 0; owner != null && i < 40; i++) { if (framework(owner)) return owner; Cls c = app.get(owner); if (c == null) return null; owner = c.sup; } return null; }
                            public void visitMethodInsn(int op, String owner, String n, String d, boolean itf) { if (owner.startsWith("[")) return; String f = fw(owner); if (f != null) { needClass(owner); needMember(owner, n + d); if (!f.equals(owner) && !appHas(owner, n + d)) needMember(f, n + d); } else if (replaced(owner)) needReplacedMember(owner, n, d, op == Opcodes.INVOKESTATIC); }
                            public void visitFieldInsn(int op, String owner, String n, String d) { String f = fw(owner); if (f != null) { needClass(owner); needMember(owner, n + ":" + d); if (!f.equals(owner) && !appHas(owner, n + ":" + d)) needMember(f, n + ":" + d); } else if (replaced(owner)) needReplacedMember(owner, n, d, op == Opcodes.GETSTATIC || op == Opcodes.PUTSTATIC); }
                            public void visitTypeInsn(int op, String t) { if (!t.startsWith("[")) needClass(t); }
                            public void visitLdcInsn(Object v) { if (v instanceof Type && ((Type) v).getSort() == Type.OBJECT) needClass(((Type) v).getInternalName()); }
                        };
                    }
                }, ClassReader.SKIP_FRAMES);
    }

    public static void main(String[] args) throws Exception {
        File rtDir = new File(args[0]);
        load(rtDir, runtime); load(new File(args[1]), app); load(new File(args[2]), android, true); load(new File(args[3]), jdk);
        // 1. what the app reaches: calls, field uses, new, casts, and its own classes' supers and interfaces;
        //    then the same for AI fill-ins already in the runtime (lab/droid/fill), which may use Android classes too
        try (ZipFile z = new ZipFile(args[1])) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
                ZipEntry en = e.nextElement(); if (!en.getName().endsWith(".class")) continue;
                try (InputStream in = z.getInputStream(en)) { scan(readAll(in)); }
            }
        }
        File fillDir = new File(rtDir, "lab/droid/fill");
        if (fillDir.isDirectory()) for (Path p : (Iterable<Path>) Files.walk(fillDir.toPath())::iterator)
            if (p.toString().endsWith(".class")) scan(Files.readAllBytes(p));
        curCaller = null;
        // generated classes' own supers may need members their subclasses call on them: covered by "every member"
        // 2. generate missing classes
        int genMethods = 0;
        for (String n : genClasses) {
            Cls a = android.get(n);
            byte[] b = generate(a);
            File f = new File(rtDir, n + ".class"); f.getParentFile().mkdirs();
            Files.write(f.toPath(), b); genMethods += a.methods.size();
        }
        // 3. add missing members to runtime classes
        int added = 0;
        for (Map.Entry<String, Map<String, M>> e : addMembers.entrySet()) {
            File f = new File(rtDir, e.getKey() + ".class");
            byte[] patched = patch(Files.readAllBytes(f.toPath()), e.getKey(), e.getValue().values());
            Files.write(f.toPath(), patched); added += e.getValue().size();
        }
        try (PrintWriter w = new PrintWriter(new FileWriter(args[4]))) {
            w.printf("AUTOSTUB: %d classes generated from android.jar (%d members, %d overrides left to the runtime superclass), %d members added to runtime classes%n%n", genClasses.size(), genMethods - inherited, inherited, added);
            w.println("## Generated classes"); for (String n : genClasses) w.println("- " + n.replace('/', '.'));
            w.println("\n## Added members");
            for (Map.Entry<String, Map<String, M>> e : addMembers.entrySet()) for (String m : e.getValue().keySet()) w.println("- " + e.getKey().replace('/', '.') + "." + m);
        }
        // one line per stand-in method the app's code reaches: the to-do list in a form scripts read
        String tsv = args[4].replaceAll("\\.md$", "") + ".tsv";
        try (PrintWriter w = new PrintWriter(new FileWriter(tsv))) {
            w.println("kind\tclass\tname\tdesc\tstatic\tfilled\tcallers");
            for (String n : genClasses) {
                Cls a = android.get(n);
                for (M m : a.methods.values()) {
                    Set<String> cs = callers.get(n + "." + m.name + m.desc);
                    if (cs == null || (m.access & Opcodes.ACC_PRIVATE) != 0) continue;
                    row(w, "class", n, m, cs);
                }
            }
            for (Map.Entry<String, Map<String, M>> e : addMembers.entrySet())
                for (M m : e.getValue().values()) if (m.desc.startsWith("(")) row(w, "member", e.getKey(), m, callers.get(e.getKey() + "." + m.name + m.desc));
        }
        System.out.printf("autostub: %d classes generated (%d overrides inherited from the runtime), %d members added, %d filled in%n", genClasses.size(), inherited, added, filled.size());
    }

    static void row(PrintWriter w, String kind, String owner, M m, Set<String> cs) {
        String c = cs == null ? "" : String.join(",", cs);
        w.println(kind + "\t" + owner.replace('/', '.') + "\t" + m.name + "\t" + m.desc + "\t" + ((m.access & Opcodes.ACC_STATIC) != 0 ? 1 : 0)
            + "\t" + (filled.contains(owner + "." + m.name + m.desc) ? 1 : 0) + "\t" + c);
    }

    // ---- bytecode ----
    static ClassWriter writer() {
        return new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS) {
            @Override protected String getCommonSuperClass(String a, String b) { return "java/lang/Object"; }
        };
    }
    /** a stand-in body: log once, return a neutral value (constructors call a super constructor that exists) */
    static final Set<String> filled = new HashSet<String>();
    static String fillClass(String owner) { return "lab/droid/fill/F_" + owner.replace('/', '_').replace('$', '_'); }
    /** a fill-in for this member (see the class comment): call it and return its result; false when there is none */
    static boolean fill(MethodVisitor mv, String owner, M m, boolean ctor) {
        String fc = fillClass(owner); Cls c = runtime.get(fc); if (c == null) return false;
        boolean st = (m.access & Opcodes.ACC_STATIC) != 0;
        String name = ctor ? "_init" : m.name;
        String desc = st ? m.desc : "(L" + owner + ";" + m.desc.substring(1);
        if (ctor) desc = desc.substring(0, desc.lastIndexOf(')') + 1) + "V";
        M f = c.methods.get(name + desc);
        if (f == null || (f.access & Opcodes.ACC_STATIC) == 0 || (f.access & Opcodes.ACC_PUBLIC) == 0) return false;
        mv.visitLdcInsn(owner.replace('/', '.') + "." + m.name + (ctor ? "" : "()"));
        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "lab/droid/fill/Fill", "used", "(Ljava/lang/String;)V", false);
        int slot = 0;
        if (!st) { mv.visitVarInsn(Opcodes.ALOAD, 0); slot = 1; }
        for (Type t : Type.getArgumentTypes(m.desc)) { mv.visitVarInsn(t.getOpcode(Opcodes.ILOAD), slot); slot += t.getSize(); }
        mv.visitMethodInsn(Opcodes.INVOKESTATIC, fc, name, desc, false);
        Type r = ctor ? Type.VOID_TYPE : Type.getReturnType(m.desc);
        mv.visitInsn(r.getOpcode(Opcodes.IRETURN));
        mv.visitMaxs(0, 0); mv.visitEnd();
        filled.add(owner + "." + m.name + m.desc);
        return true;
    }
    static void body(MethodVisitor mv, String owner, String sup, M m, boolean ctor) {
        mv.visitCode();
        if (ctor) superCall(mv, owner, sup, m);
        if (fill(mv, owner, m, ctor)) return;
        mv.visitLdcInsn(owner.replace('/', '.') + "." + m.name + (ctor ? "" : "()"));
        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "lab/droid/Droid", "missing", "(Ljava/lang/String;)V", false);
        Type r = Type.getReturnType(m.desc);
        switch (r.getSort()) {
            case Type.VOID: mv.visitInsn(Opcodes.RETURN); break;
            case Type.BOOLEAN: case Type.CHAR: case Type.BYTE: case Type.SHORT: case Type.INT: mv.visitInsn(Opcodes.ICONST_0); mv.visitInsn(Opcodes.IRETURN); break;
            case Type.LONG: mv.visitInsn(Opcodes.LCONST_0); mv.visitInsn(Opcodes.LRETURN); break;
            case Type.FLOAT: mv.visitInsn(Opcodes.FCONST_0); mv.visitInsn(Opcodes.FRETURN); break;
            case Type.DOUBLE: mv.visitInsn(Opcodes.DCONST_0); mv.visitInsn(Opcodes.DRETURN); break;
            default:
                String rd = r.getDescriptor();
                if (rd.equals("Ljava/lang/String;") || rd.equals("Ljava/lang/CharSequence;")) mv.visitLdcInsn("");
                // a builder's setter hands back the builder, so a chain like b.setX().setY().build() keeps going
                else if (!ctor && (m.access & Opcodes.ACC_STATIC) == 0 && r.getSort() == Type.OBJECT && selfType(owner, r.getInternalName())) mv.visitVarInsn(Opcodes.ALOAD, 0);
                // an empty collection rather than null, as Android itself almost never returns a null list
                else if (rd.equals("Ljava/util/List;") || rd.equals("Ljava/util/Collection;")) mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/Collections", "emptyList", "()Ljava/util/List;", false);
                else if (rd.equals("Ljava/util/Set;")) mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/Collections", "emptySet", "()Ljava/util/Set;", false);
                else if (rd.equals("Ljava/util/Map;")) mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/Collections", "emptyMap", "()Ljava/util/Map;", false);
                else mv.visitInsn(Opcodes.ACONST_NULL);
                mv.visitInsn(Opcodes.ARETURN);
        }
        mv.visitMaxs(0, 0); mv.visitEnd();
    }
    /** true when the method returns its own class or one of its superclasses (the builder pattern) */
    static boolean selfType(String owner, String ret) {
        for (int i = 0; owner != null && i < 40; i++) {
            if (owner.equals(ret)) return !ret.equals("java/lang/Object");
            Cls c = rt(owner); if (c == null) c = android.get(owner); if (c == null) return false; owner = c.sup;
        }
        return false;
    }
    /** call the super constructor with the same arguments if the superclass has it, else the simplest one, with neutral values */
    static void superCall(MethodVisitor mv, String owner, String sup, M m) {
        Cls s = rt(sup); if (s == null) s = android.get(sup);
        String chosen = null;
        if (s != null) {
            if (s.methods.containsKey("<init>" + m.desc)) chosen = m.desc;
            else {
                int best = Integer.MAX_VALUE;
                for (M c : s.methods.values()) if (c.name.equals("<init>") && (c.access & Opcodes.ACC_PRIVATE) == 0) { int n = Type.getArgumentTypes(c.desc).length; if (n < best) { best = n; chosen = c.desc; } }
            }
        }
        if (chosen == null) chosen = "()V";
        mv.visitVarInsn(Opcodes.ALOAD, 0);
        if (chosen.equals(m.desc)) {
            int slot = 1; for (Type t : Type.getArgumentTypes(m.desc)) { mv.visitVarInsn(t.getOpcode(Opcodes.ILOAD), slot); slot += t.getSize(); }
        } else for (Type t : Type.getArgumentTypes(chosen)) neutral(mv, t);
        mv.visitMethodInsn(Opcodes.INVOKESPECIAL, sup, "<init>", chosen, false);
    }
    static void neutral(MethodVisitor mv, Type t) {
        switch (t.getSort()) {
            case Type.LONG: mv.visitInsn(Opcodes.LCONST_0); break;
            case Type.FLOAT: mv.visitInsn(Opcodes.FCONST_0); break;
            case Type.DOUBLE: mv.visitInsn(Opcodes.DCONST_0); break;
            case Type.OBJECT: case Type.ARRAY: mv.visitInsn(Opcodes.ACONST_NULL); break;
            default: mv.visitInsn(Opcodes.ICONST_0);
        }
    }
    static boolean isInterface(Cls c) { return (c.access & Opcodes.ACC_INTERFACE) != 0; }

    static byte[] generate(Cls a) {
        ClassWriter cw = writer();
        int acc = a.access & ~Opcodes.ACC_FINAL;
        cw.visit(Opcodes.V1_8, acc, a.name, a.sig, a.sup, a.ifs);
        for (String[] in : a.inners) cw.visitInnerClass(in[0], in[1], in[2], Integer.parseInt(in[3]) & ~Opcodes.ACC_FINAL);
        List<M> statics = new ArrayList<M>();
        for (M f : a.fields.values()) {
            if ((f.access & Opcodes.ACC_PRIVATE) != 0) continue;
            int fa = f.access; Object v = f.value;
            if ((fa & Opcodes.ACC_STATIC) != 0 && v == null) fa &= ~Opcodes.ACC_FINAL;   // non-constant statics stay null
            cw.visitField(fa, f.name, f.desc, f.sig, v).visitEnd();
        }
        boolean iface = isInterface(a);
        for (M m : a.methods.values()) {
            if ((m.access & Opcodes.ACC_PRIVATE) != 0 || m.name.equals("<clinit>")) continue;
            // an override of something a runtime superclass already does (onMeasure, setVisibility...): inherit the real one
            if (!iface && !m.name.equals("<init>") && (m.access & (Opcodes.ACC_STATIC | Opcodes.ACC_ABSTRACT)) == 0 && inherits(a, m.name + m.desc)) { inherited++; continue; }
            int ma = m.access & ~Opcodes.ACC_NATIVE & ~Opcodes.ACC_FINAL;
            MethodVisitor mv = cw.visitMethod(ma, m.name, m.desc, m.sig, m.ex);
            if ((ma & Opcodes.ACC_ABSTRACT) != 0) { mv.visitEnd(); continue; }
            body(mv, a.name, a.sup, m, m.name.equals("<init>"));
        }
        if (!iface && !a.methods.containsKey("<init>()V") && (a.access & Opcodes.ACC_ABSTRACT) == 0 && countCtors(a) == 0) {
            MethodVisitor mv = cw.visitMethod(Opcodes.ACC_PUBLIC, "<init>", "()V", null, null);
            body(mv, a.name, a.sup, new M(Opcodes.ACC_PUBLIC, "<init>", "()V", null, null, null), true);
        }
        cw.visitEnd();
        return cw.toByteArray();
    }
    static int inherited = 0;
    /** does a runtime superclass of this android.jar class implement member (a body, not abstract)? */
    static boolean inherits(Cls a, String member) {
        for (String s = a.sup; s != null; ) {
            Cls c = rt(s);
            if (c != null) { M m = c.methods.get(member); if (m != null) return (m.access & Opcodes.ACC_ABSTRACT) == 0; s = c.sup; }
            else { Cls x = android.get(s); if (x == null) return false; s = x.sup; }
        }
        return false;
    }
    static int countCtors(Cls a) { int n = 0; for (M m : a.methods.values()) if (m.name.equals("<init>")) n++; return n; }

    /** a constructor the runtime class lacks: run its own constructor with the longest matching leading arguments */
    static void ownCtor(MethodVisitor mv, String owner, M m) {
        Type[] want = Type.getArgumentTypes(m.desc); Cls c = runtime.get(owner);
        String best = null; int bestN = -1;
        for (M k : c.methods.values()) {
            if (!k.name.equals("<init>")) continue;
            Type[] have = Type.getArgumentTypes(k.desc); if (have.length > want.length) continue;
            boolean prefix = true; for (int i = 0; i < have.length; i++) if (!have[i].equals(want[i])) { prefix = false; break; }
            if (prefix && have.length > bestN) { bestN = have.length; best = k.desc; }
        }
        if (best == null) { body(mv, owner, c.sup, m, true); return; }
        mv.visitCode(); mv.visitVarInsn(Opcodes.ALOAD, 0);
        int slot = 1; for (int i = 0; i < bestN; i++) { mv.visitVarInsn(want[i].getOpcode(Opcodes.ILOAD), slot); slot += want[i].getSize(); }
        mv.visitMethodInsn(Opcodes.INVOKESPECIAL, owner, "<init>", best, false);
        mv.visitInsn(Opcodes.RETURN); mv.visitMaxs(0, 0); mv.visitEnd();
    }
    static byte[] patch(byte[] b, final String owner, final Collection<M> add) {
        ClassReader cr = new ClassReader(b);
        final Cls have = read(b);
        final String[] sup = new String[1]; final boolean[] iface = new boolean[1];
        ClassWriter cw = writer();
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            public void visit(int v, int acc, String name, String sig, String s, String[] ifs) { sup[0] = s; iface[0] = (acc & Opcodes.ACC_INTERFACE) != 0; super.visit(Math.max(v, Opcodes.V1_8), acc, name, sig, s, ifs); }
            public void visitEnd() {
                for (M m : add) {
                    if ((m.desc.startsWith("(") ? have.methods : have.fields).containsKey(m.desc.startsWith("(") ? m.name + m.desc : m.name + ":" + m.desc)) continue;
                    if (m.desc.startsWith("(")) {
                        int ma = m.access & ~Opcodes.ACC_NATIVE & ~Opcodes.ACC_FINAL & ~Opcodes.ACC_ABSTRACT;
                        MethodVisitor mv = cv.visitMethod(ma, m.name, m.desc, m.sig, m.ex);
                        if (m.name.equals("<init>")) ownCtor(mv, owner, m);
                        else body(mv, owner, sup[0], m, false);
                    } else {
                        int fa = m.access; if ((fa & Opcodes.ACC_STATIC) != 0 && m.value == null) fa &= ~Opcodes.ACC_FINAL;
                        cv.visitField(fa, m.name, m.desc, m.sig, m.value).visitEnd();
                    }
                }
                super.visitEnd();
            }
        }, 0);
        return cw.toByteArray();
    }
}
