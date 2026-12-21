import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

/**
 * Gives classes whose names differ only in upper and lower case (j$/time/A and j$/time/a) names that differ otherwise.
 * MobiVM writes one compiled file per class into its cache folder, and a Mac's disk ignores case, so one of each pair
 * overwrote the other and the link failed with "Undefined symbols" (Package Manager, Dec 21: 14 such pairs in its copy of
 * the java.time backport, which R8 named with both cases). The renamed class gets "_" added to its name, and its nested
 * classes follow; every reference in the app is rewritten to match. A class whose name the app writes out as a string
 * (Class.forName), or one with native methods (JNI finds them by name), keeps its name, and its partner is renamed.
 *
 *   java -cp ASM:asm-commons:. CaseFix in.jar out.jar      (out.jar is not written when nothing needs renaming: exit 3)
 */
public class CaseFix {
    public static void main(String[] a) throws Exception {
        Map<String, byte[]> files = new LinkedHashMap<>(); List<String> classes = new ArrayList<>();
        try (ZipFile z = new ZipFile(a[0])) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
                ZipEntry en = e.nextElement(); if (en.isDirectory()) continue;
                files.put(en.getName(), readAll(z.getInputStream(en)));
                if (en.getName().endsWith(".class")) classes.add(en.getName().substring(0, en.getName().length() - 6));
            }
        }
        Set<String> strings = new HashSet<>();   // class names the app writes out as strings
        for (String c : classes) {
            final String cls = c;
            new ClassReader(files.get(c + ".class")).accept(new ClassVisitor(Opcodes.ASM9) {
                @Override public MethodVisitor visitMethod(int acc, String n, String d, String s, String[] x) {
                    if ((acc & Opcodes.ACC_NATIVE) != 0) strings.add(cls);   // JNI finds its code by the class's name
                    return new MethodVisitor(Opcodes.ASM9) { @Override public void visitLdcInsn(Object v) { if (v instanceof String) strings.add(((String) v).replace('.', '/')); } };
                }
            }, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        }
        Map<String, List<String>> byLower = new TreeMap<>();
        for (String c : classes) byLower.computeIfAbsent(c.toLowerCase(Locale.ROOT), k -> new ArrayList<>()).add(c);
        Set<String> taken = new HashSet<>(byLower.keySet());
        Map<String, String> map = new HashMap<>(); List<String> kept = new ArrayList<>(), note = new ArrayList<>();
        for (List<String> g : byLower.values()) {
            if (g.size() < 2) continue;
            g.sort(Comparator.comparing((String c) -> !strings.contains(c)).thenComparing(c -> c.equals(c.toLowerCase(Locale.ROOT)) ? 0 : 1).thenComparing(c -> c));
            if (g.size() > 1 && strings.contains(g.get(1))) note.add(String.join(" and ", g) + " are both named as strings; renamed all but " + g.get(0));
            for (String c : g.subList(1, g.size())) {
                String n = c + "_"; while (taken.contains(n.toLowerCase(Locale.ROOT))) n += "_";
                taken.add(n.toLowerCase(Locale.ROOT)); map.put(c, n);
            }
        }
        if (map.isEmpty()) { System.out.println("case fix: no class names that differ only in case"); System.exit(3); }
        for (String c : classes) {   // nested classes follow their outer class: A$1 -> A_$1
            if (map.containsKey(c)) continue;
            int i = c.indexOf('$', c.lastIndexOf('/') + 1);
            while (i > 0) { String outer = c.substring(0, i); if (map.containsKey(outer)) { map.put(c, map.get(outer) + c.substring(i)); break; } i = c.indexOf('$', i + 1); }
        }
        Remapper r = new SimpleRemapper(map);
        try (ZipOutputStream out = new ZipOutputStream(new FileOutputStream(a[1]))) {
            for (Map.Entry<String, byte[]> f : files.entrySet()) {
                String name = f.getKey(); byte[] b = f.getValue();
                if (name.endsWith(".class")) {
                    ClassReader cr = new ClassReader(b); ClassWriter cw = new ClassWriter(0);
                    cr.accept(new ClassRemapper(cw, r), 0); b = cw.toByteArray();
                    String c = name.substring(0, name.length() - 6); if (map.containsKey(c)) name = map.get(c) + ".class";
                }
                out.putNextEntry(new ZipEntry(name)); out.write(b); out.closeEntry();
            }
        }
        System.out.println("case fix: " + map.size() + " classes renamed so no two names differ only in case (a Mac's disk ignores case)");
        for (String s : note) System.out.println("  " + s);
    }

    static byte[] readAll(InputStream in) throws IOException {
        ByteArrayOutputStream o = new ByteArrayOutputStream(); byte[] buf = new byte[65536]; int n;
        while ((n = in.read(buf)) > 0) o.write(buf, 0, n); in.close(); return o.toByteArray();
    }
}
