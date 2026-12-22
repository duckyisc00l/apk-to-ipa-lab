import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;

/**
 * MobiVM's compiler types each method's locals with Soot's newer type assigner, which can run for hours on a big method
 * whose locals each hold several kinds of object (typing/LabTypeGuard.java). This adds LabTypeGuard to the compiler and
 * has TypeAssigner ask it whether to use Soot's older assigner: yes for a big method the older one can type, as before
 * for every other method.
 *
 *   java -cp ASM:. TypeLimit robovm-dist-compiler.jar LabTypeGuard.class   (rewrites the jar in place; a second run is harmless)
 */
public class TypeLimit {
    static final String CLS = "soot/jimple/toolkits/typing/TypeAssigner.class";
    static final String GUARD = "soot/jimple/toolkits/typing/LabTypeGuard";
    static final String MARK = "lab$typeLimit";

    public static void main(String[] a) throws Exception {
        File jar = new File(a[0]); byte[] guard = AbcLimit.readAll(new FileInputStream(a[1]));
        File tmp = new File(jar.getPath() + ".tmp");
        boolean done = false, already = false;
        try (ZipFile z = new ZipFile(jar); ZipOutputStream out = new ZipOutputStream(new FileOutputStream(tmp))) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
                ZipEntry en = e.nextElement();
                byte[] b = AbcLimit.readAll(z.getInputStream(en));
                if (en.getName().equals(CLS)) {
                    if (new String(b, "ISO-8859-1").contains(MARK)) already = true;
                    else { byte[] p = patch(b); done = p != null; if (p != null) b = p; }
                }
                if (en.getName().equals(GUARD + ".class")) continue;
                ZipEntry ne = new ZipEntry(en.getName()); ne.setTime(en.getTime());
                out.putNextEntry(ne); out.write(b); out.closeEntry();
            }
            if (!already && done) { out.putNextEntry(new ZipEntry(GUARD + ".class")); out.write(guard); out.closeEntry(); }
        }
        if (already) { tmp.delete(); System.out.println("type limit: already in MobiVM's compiler"); return; }
        if (!done) { tmp.delete(); System.out.println("type limit: TypeAssigner not as expected, compiler left as it is"); return; }
        long t = jar.lastModified();   // MobiVM's cache of compiled classes stays valid
        if (!tmp.renameTo(jar)) throw new IOException("could not replace " + jar);
        jar.setLastModified(t);
        System.out.println("type limit: big methods are typed with Soot's older type assigner when it can");
    }

    /** after the use_older_type_assigner() that picks the typing path (not the one passed to compareTypeAssigners) */
    static byte[] patch(byte[] b) {
        ClassReader cr = new ClassReader(b);
        ClassWriter cw = new ClassWriter(cr, 0);
        final int[] hits = { 0 };
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            @Override public void visitEnd() {
                cv.visitField(Opcodes.ACC_PRIVATE | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL, MARK, "I", null, 1).visitEnd();
                super.visitEnd();
            }
            @Override public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(acc, name, desc, sig, ex);
                if (!name.equals("internalTransform") || !desc.equals("(Lsoot/Body;Ljava/lang/String;Ljava/util/Map;)V")) return mv;
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    int seen = 0;
                    @Override public void visitMethodInsn(int op, String owner, String n, String d, boolean itf) {
                        super.visitMethodInsn(op, owner, n, d, itf);
                        if (n.equals("use_older_type_assigner") && ++seen == 2) {
                            mv.visitVarInsn(Opcodes.ALOAD, 1);
                            mv.visitMethodInsn(Opcodes.INVOKESTATIC, GUARD, "older", "(ZLsoot/Body;)Z", false);
                            hits[0]++;
                        }
                    }
                    @Override public void visitMaxs(int stack, int locals) { super.visitMaxs(Math.max(stack, 3), locals); }
                };
            }
        }, 0);
        return hits[0] == 1 ? cw.toByteArray() : null;
    }
}
