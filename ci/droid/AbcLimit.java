import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;

/**
 * MobiVM's compiler runs Soot's array-bounds analysis (jap.abc) on every method, to drop the bounds checks it can prove
 * unneeded. On a method that fills big arrays the analysis never ends in practice: Package Manager's copy of the java.time
 * backport (j$.time.chrono.p.S(), 4,467 statements and 253 locals building an int[][] table) kept it busy for more than
 * 90 minutes in each build (Dec 21), so no IPA came out. This adds LabAbcGuard (abc/LabAbcGuard.java) to the compiler
 * and has ArrayBoundsChecker ask it first: a method it calls too big keeps all its bounds checks (as every method would
 * with the analysis off); the rest are analysed as before.
 *
 *   java -cp ASM:. AbcLimit robovm-dist-compiler.jar LabAbcGuard.class   (rewrites the jar in place; a second run is harmless)
 */
public class AbcLimit {
    static final String CLS = "soot/jimple/toolkits/annotation/arraycheck/ArrayBoundsChecker.class";
    static final String MARK = "lab$abcLimit";

    public static void main(String[] a) throws Exception {
        File jar = new File(a[0]); byte[] guard = readAll(new FileInputStream(a[1]));
        String guardName = "soot/jimple/toolkits/annotation/arraycheck/LabAbcGuard.class";
        File tmp = new File(jar.getPath() + ".tmp");
        boolean done = false, already = false;
        try (ZipFile z = new ZipFile(jar); ZipOutputStream out = new ZipOutputStream(new FileOutputStream(tmp))) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
                ZipEntry en = e.nextElement();
                byte[] b = readAll(z.getInputStream(en));
                if (en.getName().equals(CLS)) {
                    if (new String(b, "ISO-8859-1").contains(MARK)) already = true;
                    else { b = patch(b); done = true; }
                }
                if (en.getName().equals(guardName)) continue;
                ZipEntry ne = new ZipEntry(en.getName()); ne.setTime(en.getTime());
                out.putNextEntry(ne); out.write(b); out.closeEntry();
            }
            if (!already && done) { out.putNextEntry(new ZipEntry(guardName)); out.write(guard); out.closeEntry(); }
        }
        if (already) { tmp.delete(); System.out.println("abc limit: already in MobiVM's compiler"); return; }
        if (!done) { tmp.delete(); System.out.println("abc limit: ArrayBoundsChecker not found, compiler left as it is"); return; }
        long t = jar.lastModified();   // MobiVM's cache of compiled classes stays valid: the same compiler, one limit added
        if (!tmp.renameTo(jar)) throw new IOException("could not replace " + jar);
        jar.setLastModified(t);
        System.out.println("abc limit: methods too big for MobiVM's array-bounds analysis keep their bounds checks");
    }

    static byte[] patch(byte[] b) {
        ClassReader cr = new ClassReader(b);
        ClassWriter cw = new ClassWriter(cr, 0);
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            @Override public void visitEnd() {   // a marker, so a second run sees the patch
                cv.visitField(Opcodes.ACC_PRIVATE | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL, MARK, "I", null, 1).visitEnd();
                super.visitEnd();
            }
            @Override public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(acc, name, desc, sig, ex);
                if (!name.equals("internalTransform") || !desc.equals("(Lsoot/Body;Ljava/lang/String;Ljava/util/Map;)V")) return mv;
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    @Override public void visitCode() {
                        super.visitCode();
                        Label go = new Label();
                        mv.visitVarInsn(Opcodes.ALOAD, 1);
                        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "soot/jimple/toolkits/annotation/arraycheck/LabAbcGuard", "skip", "(Lsoot/Body;)Z", false);
                        mv.visitJumpInsn(Opcodes.IFEQ, go);
                        mv.visitInsn(Opcodes.RETURN);
                        mv.visitLabel(go);
                        mv.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
                    }
                    @Override public void visitMaxs(int stack, int locals) { super.visitMaxs(Math.max(stack, 2), locals); }
                };
            }
        }, 0);
        return cw.toByteArray();
    }

    static byte[] readAll(InputStream in) throws IOException {
        ByteArrayOutputStream o = new ByteArrayOutputStream(); byte[] buf = new byte[65536]; int n;
        while ((n = in.read(buf)) > 0) o.write(buf, 0, n); in.close(); return o.toByteArray();
    }
}
