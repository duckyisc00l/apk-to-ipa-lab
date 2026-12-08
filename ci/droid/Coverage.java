import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;

/**
 * How much of the Android framework an app uses that the Android-lite runtime provides.
 *   java -cp asm.jar:. Coverage <runtime classes dir or jar> <app.jar> <out.md> [android.jar] [robovm-rt.jar]
 * Every call and field use the app makes on android.* (directly, or through its own subclasses of android classes) is
 * resolved through the class hierarchy against the runtime. Missing ones are listed, most-used first, with a coverage %.
 * With android.jar, references to things that aren't in Android either (dead library code) are left out of the count.
 */
public class Coverage {
    static final class Cls { String name, sup; String[] ifs = new String[0]; final Set<String> members = new HashSet<String>(); }
    static final Map<String, Cls> runtime = new HashMap<String, Cls>(), app = new HashMap<String, Cls>(), android = new HashMap<String, Cls>();

    static void read(InputStream in, Map<String, Cls> into) throws IOException {
        ClassReader r = new ClassReader(in);
        final Cls c = new Cls();
        r.accept(new ClassVisitor(Opcodes.ASM9) {
            public void visit(int v, int acc, String name, String sig, String sup, String[] ifs) { c.name = name; c.sup = sup; c.ifs = ifs == null ? new String[0] : ifs; }
            public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) { c.members.add(name + desc); return null; }
            public FieldVisitor visitField(int acc, String name, String desc, String sig, Object v) { c.members.add(name + ":" + desc); return null; }
        }, ClassReader.SKIP_CODE);
        into.put(c.name, c);
    }
    static void load(File f, Map<String, Cls> into) throws IOException {
        if (f.isDirectory()) {
            for (Path p : (Iterable<Path>) Files.walk(f.toPath())::iterator)
                if (p.toString().endsWith(".class")) try (InputStream in = Files.newInputStream(p)) { read(in, into); }
            return;
        }
        try (ZipFile z = new ZipFile(f)) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
                ZipEntry en = e.nextElement();
                if (en.getName().endsWith(".class")) try (InputStream in = z.getInputStream(en)) { read(in, into); } catch (Exception ex) { /* skip unreadable */ }
            }
        }
    }

    /** does the member resolve, walking supers and interfaces through app and runtime classes? null = can't tell (left the known world) */
    static Boolean resolves(String owner, String member, Map<String, Cls> fw, Set<String> seen) {
        if (owner == null || !seen.add(owner)) return false;
        Cls c = app.get(owner); if (c == null) c = fw.get(owner);
        if (c == null) return isFramework(owner) ? Boolean.FALSE : null;
        if (c.members.contains(member)) return true;
        Boolean any = false;
        Boolean s = resolves(c.sup, member, fw, seen); if (s == null) any = null; else if (s) return true;
        for (String i : c.ifs) { Boolean b = resolves(i, member, fw, seen); if (b == null) any = null; else if (b) return true; }
        return any;
    }
    static boolean isFramework(String owner) { return owner.startsWith("android/") || owner.startsWith("dalvik/") || owner.startsWith("com/android/internal/"); }
    /** the first framework class the reference reaches (for reporting) */
    static String frameworkOwner(String owner) {
        for (int i = 0; owner != null && i < 40; i++) { if (isFramework(owner)) return owner; Cls c = app.get(owner); if (c == null) return null; owner = c.sup; }
        return null;
    }

    public static void main(String[] a) throws Exception {
        load(new File(a[0]), runtime);
        if (a.length > 4 && new File(a[4]).exists()) load(new File(a[4]), runtime);   // the Java library the app runs on (robovm-rt.jar)
        load(new File(a[1]), app);
        if (a.length > 3 && new File(a[3]).exists()) load(new File(a[3]), android);
        final Map<String, Integer> missing = new TreeMap<String, Integer>(), missingClasses = new TreeMap<String, Integer>();
        final int[] total = new int[1], ok = new int[1];
        final Map<String, Integer> byArea = new TreeMap<String, Integer>();
        try (ZipFile z = new ZipFile(a[1])) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
                ZipEntry en = e.nextElement(); if (!en.getName().endsWith(".class")) continue;
                ClassReader r; try (InputStream in = z.getInputStream(en)) { r = new ClassReader(in); } catch (Exception ex) { continue; }
                r.accept(new ClassVisitor(Opcodes.ASM9) {
                    public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                        return new MethodVisitor(Opcodes.ASM9) {
                            void ref(String owner, String member) {
                                if (owner.startsWith("[")) return;
                                String fo = frameworkOwner(owner); if (fo == null) return;
                                if (!android.isEmpty()) { Boolean inAndroid = resolves(owner, member, android, new HashSet<String>()); if (inAndroid != null && !inAndroid) return; }
                                total[0]++;
                                Boolean r = resolves(owner, member, runtime, new HashSet<String>());
                                if (r == null || r) { ok[0]++; return; }
                                String cls = fo.replace('/', '.');
                                if (!runtime.containsKey(fo)) missingClasses.merge(cls, 1, Integer::sum);
                                else missing.merge(cls + "." + member, 1, Integer::sum);
                                String area = cls.substring(0, cls.lastIndexOf('.'));
                                byArea.merge(area, 1, Integer::sum);
                            }
                            public void visitMethodInsn(int op, String owner, String n, String d, boolean itf) { ref(owner, n + d); }
                            public void visitFieldInsn(int op, String owner, String n, String d) { ref(owner, n + ":" + d); }
                        };
                    }
                }, 0);
            }
        }
        double pct = total[0] == 0 ? 100 : 100.0 * ok[0] / total[0];
        try (PrintWriter w = new PrintWriter(new FileWriter(a[2]))) {
            w.printf("COVERAGE: %.1f%% of the app's %d uses of the Android framework are provided by the runtime%n%n", pct, total[0]);
            w.println("## Missing Android classes (uses)");
            sorted(missingClasses).forEach(en -> w.println("- " + en.getKey() + " (" + en.getValue() + ")"));
            w.println("\n## Missing methods and fields in classes the runtime has (uses)");
            sorted(missing).stream().limit(300).forEach(en -> w.println("- " + en.getKey() + " (" + en.getValue() + ")"));
            w.println("\n## Missing uses by package");
            sorted(byArea).forEach(en -> w.println("- " + en.getKey() + ": " + en.getValue()));
        }
        System.out.printf("coverage: %.1f%% (%d of %d framework uses), %d missing classes, %d missing members%n", pct, ok[0], total[0], missingClasses.size(), missing.size());
    }
    static List<Map.Entry<String, Integer>> sorted(Map<String, Integer> m) {
        List<Map.Entry<String, Integer>> l = new ArrayList<Map.Entry<String, Integer>>(m.entrySet());
        l.sort((x, y) -> y.getValue() - x.getValue());
        return l;
    }
}
