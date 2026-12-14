import org.objectweb.asm.*; import java.io.*; import java.util.*; import java.util.zip.*;
/** TEST ONLY (droid-media-try): drop <clinit> from annotation types, which MobiVM's annotation plugin can't compile.
 *  The real fix (keeps the field values) is CtorFix on droid-wide. java AnnTry in.jar out.jar */
public class AnnTry {
    public static void main(String[] a) throws Exception {
        int n = 0;
        try (ZipFile z = new ZipFile(a[0]); ZipOutputStream o = new ZipOutputStream(new FileOutputStream(a[1]))) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements();) {
                ZipEntry en = e.nextElement(); byte[] b; try (InputStream in = z.getInputStream(en)) { b = in.readAllBytes(); }
                if (en.getName().endsWith(".class")) {
                    ClassReader r = new ClassReader(b);
                    if ((r.getAccess() & Opcodes.ACC_ANNOTATION) != 0) {
                        final boolean[] hit = { false };
                        ClassWriter w = new ClassWriter(0);
                        r.accept(new ClassVisitor(Opcodes.ASM9, w) {
                            public MethodVisitor visitMethod(int acc, String name, String d, String s, String[] x) { if ((acc & Opcodes.ACC_STATIC) != 0) { hit[0] = true; return null; } return super.visitMethod(acc, name, d, s, x); }
                        }, 0);
                        if (hit[0]) { b = w.toByteArray(); n++; }
                    }
                }
                o.putNextEntry(new ZipEntry(en.getName())); o.write(b); o.closeEntry();
            }
        }
        System.out.println("anntry: static code taken out of " + n + " annotation types");
    }
}
