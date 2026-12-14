// Make a game's Java run on MobiVM's older runtime class library (robovm-rt.jar, roughly Java 7).
//   java -cp asm.jar:<dir with Rewrite.class and lab/Compat.class> Rewrite <rt.jar> <core.jar> <report.md> <jdk-refs.txt> [<out.jar>]
// Scans every method call in core.jar whose target is a java.* / javax.* class, and checks it exists in the rt
// (looking through superclasses and interfaces). A call that is missing is listed. If lab.Compat has a static helper
// for it (named <owner with _>__<method>, instance methods take the receiver as first argument) and an out jar is
// given, the call is rewritten to the helper. Without an out jar it only reports (scan mode).
import org.objectweb.asm.*;
import java.io.*;
import java.util.*;
import java.util.zip.*;

public class Rewrite {
    static class Info { String sup; String[] ifs; Set<String> methods = new HashSet<>(); boolean iface; }
    static Map<String, Info> rt = new HashMap<>();
    static Map<String, Info> app = new HashMap<>();   // the app's own classes, to follow a call through them to a JDK supertype
    static Map<String, String> helpers = new HashMap<>();   // helper name + desc -> the class that holds it (lab/Compat, lab/j8/J8)
    static Map<String, Integer> missing = new TreeMap<>();   // missing call -> count
    static Map<String, Integer> missingClass = new TreeMap<>();
    static Set<String> refs = new TreeSet<>();

    static Info read(byte[] b) {
        ClassReader cr = new ClassReader(b); Info i = new Info();
        i.sup = cr.getSuperName(); i.ifs = cr.getInterfaces(); i.iface = (cr.getAccess() & Opcodes.ACC_INTERFACE) != 0;
        cr.accept(new ClassVisitor(Opcodes.ASM9) {
            public MethodVisitor visitMethod(int a, String n, String d, String s, String[] e) { i.methods.add(n + d); return null; }
        }, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        return i;
    }
    static String key(String o) { return o; }
    // 1 present, 0 missing, -1 unknown (hierarchy leaves the rt)
    static int has(String owner, String name, String desc, Set<String> seen) {
        if (!seen.add(owner)) return 0;
        Info i = rt.get(owner); if (i == null) i = app.get(owner);
        if (i == null) return -1;
        if (i.methods.contains(name + desc)) return 1;
        boolean unknown = false;
        List<String> up = new ArrayList<>(Arrays.asList(i.ifs)); if (i.sup != null) up.add(i.sup);
        for (String u : up) { int r = has(u, name, desc, seen); if (r == 1) return 1; if (r == -1) unknown = true; }
        return unknown ? -1 : 0;
    }
    static boolean isJdk(String o) { return o.startsWith("java/") || o.startsWith("javax/"); }

    public static void main(String[] a) throws Exception {
        try (ZipFile z = new ZipFile(a[0])) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements();) {
                ZipEntry en = e.nextElement();
                if (en.getName().endsWith(".class")) rt.put(en.getName().replace(".class", ""), read(z.getInputStream(en).readAllBytes()));
            }
        }
        // helpers in lab.Compat and lab.j8.J8
        for (final String hc : new String[] { "lab/Compat", "lab/j8/J8", "lab/bp/Time" })
            try (InputStream in = Rewrite.class.getResourceAsStream("/" + hc + ".class")) {
                if (in == null) continue;
                new ClassReader(in).accept(new ClassVisitor(Opcodes.ASM9) {
                    public MethodVisitor visitMethod(int acc, String n, String d, String s, String[] e) {
                        if ((acc & Opcodes.ACC_STATIC) != 0 && n.contains("__")) helpers.put(n + d, hc);
                        return null;
                    }
                }, ClassReader.SKIP_CODE);
            }
        // the backports' classes count as the runtime's, so calls into them are checked like any JDK call
        File base = new File(Rewrite.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        for (String[] b : BACKPORTS) {
            File j = new File(base, b[1]); if (!j.isFile()) continue;
            try (ZipFile z = new ZipFile(j)) {
                for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements();) {
                    ZipEntry en = e.nextElement();
                    if (!en.getName().endsWith(".class")) continue;
                    String n = en.getName().replace(".class", ""); backportClasses.add(n);
                    if (!rt.containsKey(n)) rt.put(n, read(z.getInputStream(en).readAllBytes()));
                }
            }
        }
        // the app's own class tree (after the class map, so supertypes read as the stand-ins)
        try (ZipFile z = new ZipFile(a[1])) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements();) {
                ZipEntry en = e.nextElement();
                if (!en.getName().endsWith(".class")) continue;
                try { Info i = read(z.getInputStream(en).readAllBytes()); i.sup = map(i.sup); for (int k = 0; k < i.ifs.length; k++) i.ifs[k] = map(i.ifs[k]); app.put(en.getName().replace(".class", ""), i); } catch (RuntimeException ignored) { }
            }
        }
        write = a.length > 4;
        int rewritten = 0;
        Map<String, Integer> done = new TreeMap<>();
        ZipOutputStream out = write ? new ZipOutputStream(new FileOutputStream(a[4])) : null;
        try (ZipFile z = new ZipFile(a[1])) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements();) {
                ZipEntry en = e.nextElement(); byte[] b = z.getInputStream(en).readAllBytes();
                if (en.getName().startsWith("lab/Compat") || en.getName().startsWith("lab/j8/")) continue;   // written below, current
                if (en.getName().endsWith(".class")) b = process(b, done);
                if (write) { out.putNextEntry(new ZipEntry(en.getName())); out.write(b); out.closeEntry(); }
            }
        }
        if (write) {
            // every class under lab/ next to this tool (lab.Compat and the lab.j8 stand-ins), so apps carry what they now call
            Set<String> written = new HashSet<>();
            try (ZipFile z = new ZipFile(a[1])) { for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements();) written.add(e.nextElement().getName()); }
            List<File> todo = new ArrayList<>(Collections.singletonList(new File(base, "lab")));
            while (!todo.isEmpty()) {
                File f = todo.remove(todo.size() - 1);
                File[] kids = f.listFiles(); if (kids == null) continue;
                for (File k : kids) {
                    if (k.isDirectory()) { todo.add(k); continue; }
                    if (!k.getName().endsWith(".class")) continue;
                    String name = base.toURI().relativize(k.toURI()).getPath();
                    boolean skip = false;   // a backport's helpers only go in with the backport
                    for (String[] b : BACKPORTS) if (name.startsWith(b[3]) && !backportsUsed.contains(b[0])) skip = true;
                    if (skip) continue;
                    out.putNextEntry(new ZipEntry(name)); out.write(java.nio.file.Files.readAllBytes(k.toPath())); out.closeEntry();
                }
            }
            // the backports the app now uses, unless it carries its own copy (ThreeTenABP apps have org.threeten.bp)
            for (String[] b : BACKPORTS) {
                if (!backportsUsed.contains(b[0]) || app.containsKey(b[2])) continue;
                File j = new File(base, b[1]); if (!j.isFile()) { System.out.println("compat: backport missing: " + b[1]); continue; }
                try (ZipFile z = new ZipFile(j)) {
                    for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements();) {
                        ZipEntry en = e.nextElement(); String n = en.getName();
                        if (en.isDirectory() || n.equals("META-INF/MANIFEST.MF") || n.startsWith("META-INF/maven/") || n.startsWith("META-INF/proguard/")) continue;
                        if (n.equals("META-INF/LICENSE.txt")) n = "META-INF/LICENSE-" + new File(b[1]).getName().replace(".jar", "") + ".txt";
                        if (!written.add(n)) continue;
                        out.putNextEntry(new ZipEntry(n)); out.write(z.getInputStream(en).readAllBytes()); out.closeEntry();
                    }
                }
            }
            out.close();
        }
        try (PrintWriter w = new PrintWriter(new FileWriter(a[2]))) {
            w.println("## Java calls MobiVM's runtime lacks (" + (write ? "rewritten where lab.Compat has a helper" : "scan only") + ")");
            w.println("rewritten to helpers: " + done.values().stream().mapToInt(x -> x).sum() + " calls, " + done.size() + " methods");
            for (String b : backportsUsed) w.println("- backport  " + b + (b.startsWith("org/threeten/") ? " (java.time: the ThreeTen backport, BSD licence)" : ""));
            for (Map.Entry<String, Integer> m : done.entrySet()) w.println("- fixed  " + m.getKey() + "  x" + m.getValue());
            for (Map.Entry<String, Integer> m : missing.entrySet()) w.println("- NO HELPER  " + m.getKey() + "  x" + m.getValue());
            for (Map.Entry<String, Integer> m : missingClass.entrySet()) w.println("- class not in rt  " + m.getKey() + "  x" + m.getValue());
        }
        try (PrintWriter w = new PrintWriter(new FileWriter(a[3]))) { for (String r : refs) w.println(r); }
        System.out.println("compat: " + done.size() + " missing methods rewritten, " + missing.size() + " without helper, " + missingClass.size() + " classes absent from the rt");
    }

    static String helperName(String owner, String name) { return owner.replace('/', '_') + "__" + name; }

    // JDK classes MobiVM's runtime lacks, replaced by stand-ins in lab.Compat (every mention: types, descriptors, frames)
    // (prefixes: java/util/Optional covers OptionalInt, java/util/Spliterator covers Spliterators and Spliterator$OfInt)
    static final String[][] CLASS_MAP = {
        { "java/util/Locale$Category", "lab/Compat$LocaleCategory" },
        { "java/util/function/", "lab/j8/function/" }, { "java/util/stream/", "lab/j8/stream/" },
        { "java/util/Optional", "lab/j8/Optional" }, { "java/util/StringJoiner", "lab/j8/StringJoiner" },
        { "java/util/Spliterator", "lab/j8/Spliterator" }, { "java/util/PrimitiveIterator", "lab/j8/PrimitiveIterator" },
        { "java/util/concurrent/CompletableFuture", "lab/j8/CompletableFuture" }, { "java/util/concurrent/CompletionStage", "lab/j8/CompletionStage" },
        { "java/util/concurrent/CompletionException", "lab/j8/CompletionException" },
        { "java/util/concurrent/ConcurrentHashMap$KeySetView", "lab/j8/KeySetView" },
        { "java/io/UncheckedIOException", "lab/j8/UncheckedIOException" }, { "java/util/Base64", "lab/j8/Base64" },
        { "java/util/Locale$Builder", "lab/j8/LocaleBuilder" },
        { "java/nio/file/", "lab/nio/file/" }, { "java/nio/channels/SeekableByteChannel", "lab/nio/channels/SeekableByteChannel" },
        { "java/lang/ClassValue!", "lab/j8/ClassValue" }, { "java/lang/ref/Cleaner", "lab/j8/Cleaner" },
        { "java/util/concurrent/Flow!", "lab/j8/Flow" }, { "java/util/concurrent/locks/StampedLock", "lab/j8/StampedLock" },
        { "java/util/concurrent/atomic/LongAdder!", "lab/j8/LongAdder" }, { "java/util/concurrent/atomic/LongAccumulator!", "lab/j8/LongAccumulator" },
        { "java/util/concurrent/atomic/DoubleAdder!", "lab/j8/DoubleAdder" }, { "java/util/concurrent/atomic/DoubleAccumulator!", "lab/j8/DoubleAccumulator" },
        { "java/lang/reflect/Parameter!", "lab/j8/Parameter" },
        // Method and Constructor's Java 8 superclass: MobiVM's Method and Constructor extend AccessibleObject, so a value
        // stays assignable; Executable's own methods go to java_lang_reflect_AccessibleObject__ helpers in lab.Compat
        { "java/lang/reflect/Executable!", "java/lang/reflect/AccessibleObject" },
        { "javax/net/ssl/SNIHostName!", "lab/j8/ssl/SNIHostName" }, { "javax/net/ssl/SNIServerName!", "lab/j8/ssl/SNIServerName" },
        { "javax/net/ssl/SNIMatcher!", "lab/j8/ssl/SNIMatcher" }, { "javax/net/ssl/StandardConstants!", "lab/j8/ssl/StandardConstants" },
        { "javax/net/ssl/X509ExtendedTrustManager!", "lab/j8/ssl/X509ExtendedTrustManager" },
        { "javax/net/ssl/ExtendedSSLSession!", "lab/j8/ssl/ExtendedSSLSession" },
        { "java/time/", "org/threeten/bp/" } };
    // libraries that stand in for whole JDK packages: { prefix the class map points at, jar next to this tool, a class the app
    // may already carry (then its own copy is used), the stand-in helpers that go with it }
    static final String[][] BACKPORTS = { { "org/threeten/bp/", "backports/threetenbp.jar", "org/threeten/bp/Instant", "lab/bp/" } };
    static Set<String> backportClasses = new HashSet<>();
    static Set<String> backportsUsed = new TreeSet<>();
    static String backportOf(String o) { for (String[] b : BACKPORTS) if (o != null && o.startsWith(b[0])) return b[0]; return null; }
    // an entry ending in ! names one class only (java/lang/reflect/Parameter, not ParameterizedType); nested classes
    // ($) still follow it. The others are prefixes.
    static String map(String s) {
        if (s == null) return null;
        for (String[] m : CLASS_MAP) {
            if (m[0].endsWith("!")) { String k = m[0].substring(0, m[0].length() - 1); if (s.contains(k)) s = replaceWhole(s, k, m[1]); }
            else if (s.contains(m[0])) s = s.replace(m[0], m[1]);
        }
        return s;
    }
    static String replaceWhole(String s, String k, String v) {
        StringBuilder b = new StringBuilder(); int from = 0, i;
        while ((i = s.indexOf(k, from)) >= 0) {
            int e = i + k.length();
            boolean whole = e == s.length() || !Character.isJavaIdentifierPart(s.charAt(e)) || s.charAt(e) == '$';
            b.append(s, from, i).append(whole ? v : k); from = e;
        }
        return b.append(s.substring(from)).toString();
    }
    static String key(String[] m) { return m[0].endsWith("!") ? m[0].substring(0, m[0].length() - 1) : m[0]; }
    /** whether a stand-in class is an interface, when the runtime, a backport or the app has it */
    static Boolean ifaceOf(String c) { Info i = rt.containsKey(c) ? rt.get(c) : app.get(c); return i == null ? null : i.iface; }
    static Object mapObj(Object o) {
        if (o instanceof String) return map((String) o);
        if (o instanceof Type) return Type.getType(map(((Type) o).getDescriptor()));
        if (o instanceof Handle) {
            Handle h = (Handle) o; String m = map(h.getOwner()); int tag = h.getTag(); boolean itf = h.isInterface();
            Boolean i = m.equals(h.getOwner()) ? null : ifaceOf(m);
            if (i != null) {
                if (tag == Opcodes.H_INVOKEINTERFACE && !i) tag = Opcodes.H_INVOKEVIRTUAL;
                else if (tag == Opcodes.H_INVOKEVIRTUAL && i) tag = Opcodes.H_INVOKEINTERFACE;
                if (tag != Opcodes.H_GETFIELD && tag != Opcodes.H_PUTFIELD && tag != Opcodes.H_GETSTATIC && tag != Opcodes.H_PUTSTATIC) itf = i;
            }
            return new Handle(tag, m, h.getName(), map(h.getDesc()), itf);
        }
        return o;
    }
    static Object[] mapAll(Object[] a) { if (a == null) return null; Object[] r = a.clone(); for (int i = 0; i < r.length; i++) r[i] = mapObj(r[i]); return r; }
    static boolean mentionsMapped(byte[] b) {
        String s = new String(b, java.nio.charset.StandardCharsets.ISO_8859_1);
        for (String[] m : CLASS_MAP) if (s.contains(key(m))) return true;
        return false;
    }

    static byte[] process(byte[] b, Map<String, Integer> done) {
        ClassReader cr = new ClassReader(b);
        ClassWriter cw = new ClassWriter(0);
        final boolean remap = mentionsMapped(b);
        if (remap) { String bs = new String(b, java.nio.charset.StandardCharsets.ISO_8859_1); for (String[] m : CLASS_MAP) { String bp = backportOf(m[1]); if (bp != null && bs.contains(key(m))) backportsUsed.add(bp); } }
        if (remap) done.merge("classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)", 1, Integer::sum);
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            public void visit(int v, int acc, String n, String sig, String sup, String[] ifs) {
                if (remap) { sig = map(sig); sup = map(sup); if (ifs != null) { ifs = ifs.clone(); for (int i = 0; i < ifs.length; i++) ifs[i] = map(ifs[i]); } }
                super.visit(v, acc, n, sig, sup, ifs);
            }
            public FieldVisitor visitField(int acc, String n, String d, String s, Object v) { return super.visitField(acc, n, remap ? map(d) : d, remap ? map(s) : s, v); }
            public void visitInnerClass(String n, String o, String in, int acc) {
                if (remap && map(n) != n && !map(n).equals(n)) return;   // the JDK's own nested class: no longer referenced
                super.visitInnerClass(n, o, in, acc);
            }
            public MethodVisitor visitMethod(int acc, String n, String d, String s, String[] e) {
                MethodVisitor mv = super.visitMethod(acc, n, remap ? map(d) : d, remap ? map(s) : s, e);
                if (remap) mv = new MethodVisitor(Opcodes.ASM9, mv) {
                    public void visitFieldInsn(int op, String o, String n2, String d2) { super.visitFieldInsn(op, map(o), n2, map(d2)); }
                    public void visitTypeInsn(int op, String t) { super.visitTypeInsn(op, map(t)); }
                    public void visitLdcInsn(Object v) { super.visitLdcInsn(mapObj(v)); }
                    public void visitMultiANewArrayInsn(String d2, int dims) { super.visitMultiANewArrayInsn(map(d2), dims); }
                    public void visitFrame(int t, int nl, Object[] l, int ns, Object[] st) { super.visitFrame(t, nl, mapAll(l), ns, mapAll(st)); }
                    public void visitLocalVariable(String n2, String d2, String s2, Label a, Label z, int i) { super.visitLocalVariable(n2, map(d2), map(s2), a, z, i); }
                    public void visitTryCatchBlock(Label a, Label z, Label h, String t) { super.visitTryCatchBlock(a, z, h, map(t)); }
                    public void visitInvokeDynamicInsn(String n2, String d2, Handle h, Object... args) { super.visitInvokeDynamicInsn(n2, map(d2), (Handle) mapObj(h), mapAll(args)); }
                    public void visitMethodInsn(int op, String o, String n2, String d2, boolean itf) {
                        String m = map(o);
                        // a JDK interface whose stand-in is a class (java.time.chrono.ChronoZonedDateTime is an abstract class in
                        // the ThreeTen backport), or the other way round: the call has to say which, or the VM refuses it
                        if (!m.equals(o) || backportClasses.contains(m)) { Boolean i = ifaceOf(m); if (i != null) {
                            if (op == Opcodes.INVOKEINTERFACE && !i) { op = Opcodes.INVOKEVIRTUAL; itf = false; }
                            else if (op == Opcodes.INVOKEVIRTUAL && i) { op = Opcodes.INVOKEINTERFACE; itf = true; }
                            else if (op == Opcodes.INVOKESTATIC || op == Opcodes.INVOKESPECIAL) itf = i;
                        } }
                        super.visitMethodInsn(op, m, n2, map(d2), itf);
                    }
                };
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    public void visitMethodInsn(int op, String owner, String name, String desc, boolean itf) {
                        String orig = owner;
                        if (remap) { owner = map(owner); desc = map(desc); }
                        // a JDK class now served by a backport: a method newer than the backport goes to a helper named for the JDK class
                        if (!orig.equals(owner) && isJdk(orig) && backportOf(owner) != null) {
                            refs.add(orig + " " + name + " " + desc);
                            if (has(owner, name, desc, new HashSet<>()) == 0) {
                                String hn = helperName(orig, name), hd = op == Opcodes.INVOKESTATIC ? desc : "(L" + owner + ";" + desc.substring(1);
                                String hc = helpers.get(hn + hd);
                                if (hc != null) { done.merge(orig + "." + name + " (newer than the backport)", 1, Integer::sum); if (write) { super.visitMethodInsn(Opcodes.INVOKESTATIC, hc, hn, hd, false); return; } }
                                else missing.merge(orig + "." + name + desc + " (newer than the backport)", 1, Integer::sum);
                            }
                            super.visitMethodInsn(op, owner, name, desc, itf); return;
                        }
                        if (isJdk(owner) || op != Opcodes.INVOKESTATIC && app.containsKey(owner)) {
                            boolean jdk = isJdk(owner);
                            if (jdk) refs.add(owner + " " + name + " " + desc);
                            String hn = helperName(owner, name);
                            String hd = op == Opcodes.INVOKESTATIC ? desc : "(L" + owner + ";" + desc.substring(1);
                            String what = owner + "." + name + desc;
                            boolean absent = (rt.containsKey(owner) || app.containsKey(owner)) && has(owner, name, desc, new HashSet<>()) == 0;
                            String hc = jdk ? helpers.get(hn + hd) : null;
                            // a call through a subtype (ArrayList.forEach, an app's HashMap subclass .merge): the helper of the
                            // JDK supertype that declares it, when the method is nowhere in the class tree
                            if (hc == null && absent && op != Opcodes.INVOKESTATIC) {
                                Deque<String> q = new ArrayDeque<>(); Set<String> seen = new HashSet<>(); q.add(owner);
                                while (!q.isEmpty() && hc == null) {
                                    String c = q.poll(); if (!seen.add(c)) continue;
                                    if (isJdk(c) && !c.equals(owner)) { String d2 = "(L" + c + ";" + desc.substring(1); String h2 = helpers.get(helperName(c, name) + d2); if (h2 != null) { hc = h2; hn = helperName(c, name); hd = d2; break; } }
                                    Info i = rt.containsKey(c) ? rt.get(c) : app.get(c); if (i == null) continue;
                                    q.addAll(Arrays.asList(i.ifs)); if (i.sup != null) q.add(i.sup);
                                }
                            }
                            // a helper is used whenever there is one: MobiVM can lack a method its rt jar lists (Locale.forLanguageTag)
                            if (hc != null) {
                                done.merge(what + (absent ? "" : " (in the rt jar, but missing at run time)"), 1, Integer::sum);
                                if (write) { super.visitMethodInsn(Opcodes.INVOKESTATIC, hc, hn, hd, false); return; }
                            } else if (!jdk) {
                                // an app class: nothing to say unless the call can't be found anywhere
                            } else if (!rt.containsKey(owner)) {
                                if (!owner.startsWith("java/lang/invoke/")) missingClass.merge(owner, 1, Integer::sum);
                            } else if (absent) missing.merge(what, 1, Integer::sum);
                        }
                        super.visitMethodInsn(op, owner, name, desc, itf);
                    }
                };
            }
        }, 0);
        // a method the rewrite makes too long for the class file format (huge icon tables): keep the class as it was
        try { return cw.toByteArray(); } catch (org.objectweb.asm.MethodTooLargeException | org.objectweb.asm.ClassTooLargeException e) { System.out.println("compat: " + e.getMessage() + ", class kept as it was"); return b; }
    }
    static boolean write = false;

}
