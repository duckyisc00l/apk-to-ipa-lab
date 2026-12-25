import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;

/**
 * MobiVM 2.3.24's compiler asks its LLVM library for each method's line table. The Mac libraries answer with three numbers
 * an entry (address, line, column) and the Java side reads three; the Linux library is an older build that answers with
 * two. So on Linux every method's lines were read past the end of the list: rubbish line numbers in the app's stack traces
 * ("Looper.java:65579") and, when the list lay at the end of a piece of memory, the compiler crashed ("SIGSEGV ...
 * LLVMJNI_LongArray_1get", exit 134: Unity Horse Poker's IPA and the Windows app's LabCheck within an hour, Dec 24).
 * This puts LabLineInfos (lines/LabLineInfos.java), which reads two, in front of ObjectFile.getLineInfos on Linux.
 *
 *   java -cp ASM:. LineFix robovm-dist-compiler.jar LabLineInfos.class   (rewrites the jar in place; a second run is harmless)
 */
public class LineFix {
    static final String CLS = "org/robovm/llvm/ObjectFile.class", HELP = "org/robovm/llvm/LabLineInfos", MARK = "lab$lineFix";

    public static void main(String[] a) throws Exception {
        File jar = new File(a[0]), tmp = new File(jar.getPath() + ".tmp"); byte[] help = AbcLimit.readAll(new FileInputStream(a[1]));
        boolean done = false, already = false;
        try (ZipFile z = new ZipFile(jar); ZipOutputStream out = new ZipOutputStream(new FileOutputStream(tmp))) {
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
                ZipEntry en = e.nextElement(); byte[] b = AbcLimit.readAll(z.getInputStream(en));
                if (en.getName().equals(CLS)) { if (new String(b, "ISO-8859-1").contains(MARK)) already = true; else { b = patch(b); done = true; } }
                if (en.getName().equals(HELP + ".class")) continue;
                ZipEntry ne = new ZipEntry(en.getName()); ne.setTime(en.getTime()); out.putNextEntry(ne); out.write(b); out.closeEntry();
            }
            if (!already && done) { out.putNextEntry(new ZipEntry(HELP + ".class")); out.write(help); out.closeEntry(); }
        }
        if (already) { tmp.delete(); System.out.println("line fix: already in MobiVM's compiler"); return; }
        if (!done) { tmp.delete(); System.out.println("line fix: ObjectFile not found, compiler left as it is"); return; }
        long t = jar.lastModified(); if (!tmp.renameTo(jar)) throw new IOException("could not replace " + jar); jar.setLastModified(t);
        System.out.println("line fix: line numbers read as MobiVM's Linux library writes them");
    }

    static byte[] patch(byte[] b) {
        ClassReader cr = new ClassReader(b); ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            @Override public void visitEnd() {   // a marker, so a second run sees the patch
                cv.visitField(Opcodes.ACC_PRIVATE | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL, MARK, "I", null, 1).visitEnd(); super.visitEnd();
            }
            @Override public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(acc, name, desc, sig, ex);
                if (!name.equals("getLineInfos") || !desc.equals("(Lorg/robovm/llvm/Symbol;)Ljava/util/List;")) return mv;
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    @Override public void visitCode() {
                        super.visitCode(); Label own = new Label();
                        mv.visitMethodInsn(Opcodes.INVOKESTATIC, HELP, "two", "()Z", false); mv.visitJumpInsn(Opcodes.IFEQ, own);
                        mv.visitVarInsn(Opcodes.ALOAD, 0); mv.visitVarInsn(Opcodes.ALOAD, 1);
                        mv.visitMethodInsn(Opcodes.INVOKESTATIC, HELP, "get", "(Lorg/robovm/llvm/ObjectFile;Lorg/robovm/llvm/Symbol;)Ljava/util/List;", false);
                        mv.visitInsn(Opcodes.ARETURN);
                        mv.visitLabel(own); mv.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
                    }
                };
            }
        }, 0);
        return cw.toByteArray();
    }
}
