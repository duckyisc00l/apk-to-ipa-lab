import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.tree.analysis.*;

/**
 * Repairs local and stack types that dex2jar gets wrong. A dex register holding the constant 0 is both the int 0 and
 * null, and dex reuses one register for values of different kinds; dex2jar sometimes keeps that, so a JVM slot holds an
 * int on one path and an object on another, or an int 0 is passed where an object is wanted. The bench runs with the
 * verifier off, so the class loads, and HotSpot later dies in the garbage collector ("Illegal class file encountered"
 * / "Rewriting method not allowed") when it maps that method's frame. For every method that ASM's kind checker
 * rejects: each slot used with more than one kind gets one slot per kind, a stored constant 0 is copied to every kind
 * (0, 0L, 0f, 0d, null), the new slots start out at their zero value, and a constant 0 / null on the stack takes the
 * kind its user expects.
 */
public class TypeFix {
    static int fixed, failed, stackFixed, arraysSplit; static final List<String> report = new ArrayList<String>();

    static byte[] fix(byte[] b) {
        ClassReader cr = new ClassReader(b);
        ClassNode cn = new ClassNode(); cr.accept(cn, 0);
        boolean changed = false;
        for (MethodNode m : cn.methods) {
            if (m.instructions.size() == 0) continue;
            stackGrown = false;
            if (splitNewArrays(cn.name, m)) changed = true;
            String err = check(cn.name, m);
            if (stackGrown) { changed = true; stackFixed++; }
            if (err == null) continue;
            String first = err;
            for (int round = 0; round < 12 && err != null; round++) {
                if (!repair(cn.name, m, round)) break;
                changed = true; err = check(cn.name, m);
            }
            if (err == null) fixed++; else { failed++; if (report.size() < 40) report.add(cn.name + "." + m.name + m.desc + ": " + err + " (was: " + first + ")"); }
        }
        if (!changed) return b;
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cn.accept(cw);
        return slotStacks(cw.toByteArray());
    }

    /** ASM's COMPUTE_MAXS can still come out short of the stack the method really needs in slots (seen on dex2jar
     *  output with long arithmetic), so the written class is measured again and any short max stack raised. */
    static byte[] slotStacks(byte[] b) {
        ClassNode cn = new ClassNode(); new ClassReader(b).accept(cn, 0);
        boolean raised = false;
        for (MethodNode m : cn.methods) {
            if (m.instructions.size() == 0) continue;
            int need = need(cn.name, m);
            if (need > m.maxStack) { m.maxStack = need; raised = true; }
        }
        if (!raised) return b;
        ClassWriter cw = new ClassWriter(0); cn.accept(cw);
        return cw.toByteArray();
    }

    static int slots(Frame<BasicValue>[] fs) {
        int need = 0;
        for (Frame<BasicValue> f : fs) {
            if (f == null) continue;
            int s = 0; for (int j = 0; j < f.getStackSize(); j++) s += f.getStack(j).getSize();
            if (s > need) need = s;
        }
        return need;
    }

    static int need(String owner, MethodNode m) {
        int keep = m.maxStack;
        try {
            for (int cap = keep * 2 + 8; cap <= 0xffff; cap *= 2) {
                m.maxStack = cap;
                Frame<BasicValue>[] fs;
                try { fs = new Analyzer<BasicValue>(new BasicInterpreter()).analyze(owner, m); }
                catch (AnalyzerException e) { if (String.valueOf(e.getMessage()).contains("Insufficient maximum stack size")) continue; return 0; }
                return slots(fs);
            }
            return 0;
        } catch (Throwable t) { return 0; } finally { m.maxStack = keep; }
    }

    static boolean stackGrown;
    static String check(String owner, MethodNode m) {
        for (int tries = 0; ; tries++) {
            try {
                Frame<BasicValue>[] fs = new Analyzer<BasicValue>(new BasicVerifier()).analyze(owner, m);
                // ASM counts a long or double as one stack entry, HotSpot as two: dex2jar's max stack can pass ASM's
                // check and still be too small for the GC's frame mapper, so measure the stack in slots as well
                int need = slots(fs);
                if (need > m.maxStack) { m.maxStack = need; stackGrown = true; }
                return null;
            }
            catch (AnalyzerException e) {
                // dex2jar sometimes records too small a max stack; the class is then rewritten with it recomputed
                if (tries < 8 && String.valueOf(e.getMessage()).contains("Insufficient maximum stack size")) { m.maxStack = m.maxStack * 2 + 4; stackGrown = true; continue; }
                int at = e.node == null ? -1 : m.instructions.indexOf(e.node); return "#" + at + " " + e.getMessage();
            }
            catch (Throwable t) { return t.toString(); }
        }
    }

    static char kind(int op) {
        switch (op) {
            case Opcodes.ILOAD: case Opcodes.ISTORE: case Opcodes.IINC: return 'I';
            case Opcodes.LLOAD: case Opcodes.LSTORE: return 'J';
            case Opcodes.FLOAD: case Opcodes.FSTORE: return 'F';
            case Opcodes.DLOAD: case Opcodes.DSTORE: return 'D';
            default: return 'A';
        }
    }
    static boolean isZero(AbstractInsnNode n) {
        if (n == null) return false;
        int op = n.getOpcode();
        if (op == Opcodes.ICONST_0 || op == Opcodes.ACONST_NULL || op == Opcodes.LCONST_0 || op == Opcodes.FCONST_0 || op == Opcodes.DCONST_0) return true;
        if (op == Opcodes.LDC) { Object c = ((LdcInsnNode) n).cst; return c instanceof Number && ((Number) c).doubleValue() == 0 && !(c instanceof Float && 1 / (Float) c < 0) && !(c instanceof Double && 1 / (Double) c < 0); }
        if (op == Opcodes.BIPUSH || op == Opcodes.SIPUSH) return ((IntInsnNode) n).operand == 0;
        return false;
    }
    static AbstractInsnNode zero(char k) {
        switch (k) { case 'I': return new InsnNode(Opcodes.ICONST_0); case 'J': return new InsnNode(Opcodes.LCONST_0);
            case 'F': return new InsnNode(Opcodes.FCONST_0); case 'D': return new InsnNode(Opcodes.DCONST_0); default: return new InsnNode(Opcodes.ACONST_NULL); }
    }
    static int store(char k) { return k == 'I' ? Opcodes.ISTORE : k == 'J' ? Opcodes.LSTORE : k == 'F' ? Opcodes.FSTORE : k == 'D' ? Opcodes.DSTORE : Opcodes.ASTORE; }
    static int size(char k) { return k == 'J' || k == 'D' ? 2 : 1; }
    static char kindOf(Type t) {
        switch (t.getSort()) { case Type.LONG: return 'J'; case Type.FLOAT: return 'F'; case Type.DOUBLE: return 'D';
            case Type.OBJECT: case Type.ARRAY: return 'A'; default: return 'I'; }
    }

    /** round 0: split slots by kind; later rounds: fix the constant feeding the rejected instruction */
    static boolean repair(String owner, MethodNode m, int round) {
        if (round == 0) return split(m) | fixConsts(owner, m);
        return fixConsts(owner, m);
    }

    static boolean split(MethodNode m) {
        // parameters keep their slot for their own kind
        Map<Integer, Character> params = new HashMap<Integer, Character>();
        int slot = 0;
        if ((m.access & Opcodes.ACC_STATIC) == 0) params.put(slot++, 'A');
        for (Type t : Type.getArgumentTypes(m.desc)) { params.put(slot, kindOf(t)); slot += t.getSize(); }
        Map<Integer, Set<Character>> kinds = new TreeMap<Integer, Set<Character>>();
        for (AbstractInsnNode n : m.instructions) {
            int v = n instanceof VarInsnNode ? ((VarInsnNode) n).var : n instanceof IincInsnNode ? ((IincInsnNode) n).var : -1;
            if (v < 0 || n.getOpcode() == Opcodes.RET) continue;
            kinds.computeIfAbsent(v, x -> new TreeSet<Character>()).add(kind(n.getOpcode()));
        }
        Map<String, Integer> remap = new HashMap<String, Integer>();
        Map<Integer, Character> plain = new TreeMap<Integer, Character>();   // one-kind locals: start them at zero too
        int next = m.maxLocals;
        for (Map.Entry<Integer, Set<Character>> e : kinds.entrySet()) {
            Set<Character> ks = new TreeSet<Character>(e.getValue());
            Character p = params.get(e.getKey());
            if (p != null) ks.add(p);
            if (ks.size() < 2) { if (p == null) plain.put(e.getKey(), ks.iterator().next()); continue; }
            for (char k : ks) {
                if (p != null && p == k) continue;
                remap.put(e.getKey() + "" + k, next); next += size(k);
            }
        }
        if (remap.isEmpty() && plain.isEmpty()) return false;
        for (AbstractInsnNode n : m.instructions.toArray()) {
            if (n instanceof VarInsnNode && n.getOpcode() != Opcodes.RET) {
                VarInsnNode vn = (VarInsnNode) n; char k = kind(vn.getOpcode()); int old = vn.var;
                Integer to = remap.get(old + "" + k); if (to != null) vn.var = to;
                // a stored constant 0 is also the zero of every other kind this slot is used with
                if (vn.getOpcode() >= Opcodes.ISTORE && vn.getOpcode() <= Opcodes.ASTORE && isZero(vn.getPrevious())) {
                    for (char o : new char[]{'I', 'J', 'F', 'D', 'A'}) {
                        if (o == k) continue;
                        Integer t = remap.get(old + "" + o); Character p = params.get(old);
                        int target = t != null ? t : (p != null && p == o && remap.containsKey(old + "" + k) ? old : -1);
                        if (target < 0) continue;
                        InsnList z = new InsnList(); z.add(zero(o)); z.add(new VarInsnNode(store(o), target));
                        m.instructions.insert(vn, z);
                    }
                }
            } else if (n instanceof IincInsnNode) {
                Integer to = remap.get(((IincInsnNode) n).var + "I"); if (to != null) ((IincInsnNode) n).var = to;
            }
        }
        // every new slot holds its zero from the start, so no path reads it unset
        InsnList init = new InsnList();
        for (Map.Entry<String, Integer> r : remap.entrySet()) { char k = r.getKey().charAt(r.getKey().length() - 1); init.add(zero(k)); init.add(new VarInsnNode(store(k), r.getValue())); }
        for (Map.Entry<Integer, Character> r : plain.entrySet()) { init.add(zero(r.getValue())); init.add(new VarInsnNode(store(r.getValue()), r.getKey())); }
        m.instructions.insert(init);
        m.maxLocals = next;
        if (m.localVariables != null) m.localVariables.clear();
        stripFrames(m);
        return true;
    }

    /** a constant 0 or null on the stack whose user wants the other kind: give it that kind */
    static boolean fixConsts(String owner, MethodNode m) {
        Frame<SourceValue>[] src; Frame<BasicValue>[] kinds;
        try { src = new Analyzer<SourceValue>(new SourceInterpreter()).analyze(owner, m); kinds = new Analyzer<BasicValue>(new BasicInterpreter()).analyze(owner, m); }
        catch (Throwable t) { return false; }
        boolean changed = false;
        AbstractInsnNode[] insns = m.instructions.toArray();
        for (int i = 0; i < insns.length; i++) {
            Frame<SourceValue> f = src[i]; if (f == null) continue;
            char[] want = wants(insns[i]); if (want == null) continue;
            int depth = f.getStackSize();
            for (int a = 0; a < want.length; a++) {
                int pos = depth - want.length + a; if (pos < 0) break;
                SourceValue sv = f.getStack(pos);
                for (AbstractInsnNode s : sv.insns) {
                    if (!isZero(s)) continue;
                    char have = constKind(s); char w = want[a];
                    if (have == w || w == '?' || size(have) != size(w)) continue;
                    m.instructions.set(s, zero(w)); changed = true;
                }
            }
        }
        if (changed) stripFrames(m);
        return changed;
    }
    static char constKind(AbstractInsnNode n) {
        int op = n.getOpcode();
        if (op == Opcodes.ACONST_NULL) return 'A'; if (op == Opcodes.LCONST_0) return 'J'; if (op == Opcodes.FCONST_0) return 'F'; if (op == Opcodes.DCONST_0) return 'D';
        if (op == Opcodes.LDC) { Object c = ((LdcInsnNode) n).cst; return c instanceof Long ? 'J' : c instanceof Float ? 'F' : c instanceof Double ? 'D' : 'I'; }
        return 'I';
    }
    /** the kinds an instruction pops, bottom of stack first; null if it is not one we can tell, '?' for any */
    static char[] wants(AbstractInsnNode n) {
        int op = n.getOpcode();
        if (n instanceof MethodInsnNode) {
            MethodInsnNode mi = (MethodInsnNode) n; Type[] args = Type.getArgumentTypes(mi.desc);
            boolean recv = op != Opcodes.INVOKESTATIC; char[] w = new char[args.length + (recv ? 1 : 0)]; int i = 0;
            if (recv) w[i++] = 'A'; for (Type t : args) w[i++] = kindOf(t); return w;
        }
        if (n instanceof InvokeDynamicInsnNode) { Type[] args = Type.getArgumentTypes(((InvokeDynamicInsnNode) n).desc); char[] w = new char[args.length]; for (int i = 0; i < w.length; i++) w[i] = kindOf(args[i]); return w; }
        if (n instanceof FieldInsnNode) {
            char k = kindOf(Type.getType(((FieldInsnNode) n).desc));
            switch (op) { case Opcodes.PUTFIELD: return new char[]{'A', k}; case Opcodes.PUTSTATIC: return new char[]{k}; case Opcodes.GETFIELD: return new char[]{'A'}; default: return null; }
        }
        switch (op) {
            case Opcodes.ARETURN: case Opcodes.ATHROW: case Opcodes.MONITORENTER: case Opcodes.MONITOREXIT: case Opcodes.ARRAYLENGTH:
            case Opcodes.IFNULL: case Opcodes.IFNONNULL: case Opcodes.CHECKCAST: case Opcodes.INSTANCEOF: case Opcodes.ASTORE: return new char[]{'A'};
            case Opcodes.IF_ACMPEQ: case Opcodes.IF_ACMPNE: return new char[]{'A', 'A'};
            case Opcodes.IRETURN: case Opcodes.ISTORE: case Opcodes.IFEQ: case Opcodes.IFNE: case Opcodes.IFLT: case Opcodes.IFGE: case Opcodes.IFGT: case Opcodes.IFLE:
            case Opcodes.TABLESWITCH: case Opcodes.LOOKUPSWITCH: case Opcodes.NEWARRAY: case Opcodes.ANEWARRAY: return new char[]{'I'};
            case Opcodes.IF_ICMPEQ: case Opcodes.IF_ICMPNE: case Opcodes.IF_ICMPLT: case Opcodes.IF_ICMPGE: case Opcodes.IF_ICMPGT: case Opcodes.IF_ICMPLE: return new char[]{'I', 'I'};
            case Opcodes.FRETURN: case Opcodes.FSTORE: return new char[]{'F'};
            case Opcodes.AASTORE: return new char[]{'A', 'I', 'A'};
            case Opcodes.IASTORE: case Opcodes.BASTORE: case Opcodes.CASTORE: case Opcodes.SASTORE: return new char[]{'A', 'I', 'I'};
            case Opcodes.FASTORE: return new char[]{'A', 'I', 'F'};
            case Opcodes.IALOAD: case Opcodes.LALOAD: case Opcodes.FALOAD: case Opcodes.DALOAD: case Opcodes.AALOAD: case Opcodes.BALOAD: case Opcodes.CALOAD: case Opcodes.SALOAD: return new char[]{'A', 'I'};
            case Opcodes.IADD: case Opcodes.ISUB: case Opcodes.IMUL: case Opcodes.IDIV: case Opcodes.IREM: case Opcodes.IAND: case Opcodes.IOR: case Opcodes.IXOR:
            case Opcodes.ISHL: case Opcodes.ISHR: case Opcodes.IUSHR: return new char[]{'I', 'I'};
            case Opcodes.FADD: case Opcodes.FSUB: case Opcodes.FMUL: case Opcodes.FDIV: case Opcodes.FREM: case Opcodes.FCMPL: case Opcodes.FCMPG: return new char[]{'F', 'F'};
            case Opcodes.INEG: case Opcodes.I2L: case Opcodes.I2F: case Opcodes.I2D: case Opcodes.I2B: case Opcodes.I2C: case Opcodes.I2S: return new char[]{'I'};
            case Opcodes.FNEG: case Opcodes.F2I: case Opcodes.F2L: case Opcodes.F2D: return new char[]{'F'};
            default: return null;
        }
    }
    /**
     * dex reuses a register for a new array and, on another path, for some other object (CPU Info, fg0.a: one slot is
     * an Object, a boolean[] that gets a BASTORE, and an Object[]). The JVM doesn't mind, but MobiVM's compiler (Soot)
     * types the slot as one variable and gives up on the array store ("InternalTypingException", and MobiVM then
     * stops the whole build). So a load whose only value is a freshly made array, from a slot that is also stored
     * from elsewhere, reads a slot of its own instead, filled with the same array where it is made.
     */
    static boolean splitNewArrays(String owner, MethodNode m) {
        Map<Integer, Integer> stores = new HashMap<Integer, Integer>();
        for (AbstractInsnNode n : m.instructions.toArray())
            if (n.getOpcode() == Opcodes.ASTORE) stores.merge(((VarInsnNode) n).var, 1, Integer::sum);
        boolean any = false; for (int c : stores.values()) if (c > 1) { any = true; break; }
        if (!any) return false;
        Frame<SourceValue>[] fs;
        try { fs = new Analyzer<SourceValue>(new SourceInterpreter()).analyze(owner, m); } catch (Throwable t) { return false; }
        Map<AbstractInsnNode, List<VarInsnNode>> loads = new LinkedHashMap<AbstractInsnNode, List<VarInsnNode>>();
        AbstractInsnNode[] insns = m.instructions.toArray();
        for (int i = 0; i < insns.length; i++) {
            if (insns[i].getOpcode() != Opcodes.ALOAD || fs[i] == null) continue;
            VarInsnNode ld = (VarInsnNode) insns[i];
            if (stores.getOrDefault(ld.var, 0) < 2) continue;
            Set<AbstractInsnNode> src = fs[i].getLocal(ld.var).insns;
            if (src.size() != 1) continue;
            AbstractInsnNode st = src.iterator().next();
            if (st.getOpcode() != Opcodes.ASTORE) continue;
            Frame<SourceValue> at = fs[m.instructions.indexOf(st)];
            if (at == null || at.getStackSize() == 0) continue;
            Set<AbstractInsnNode> made = at.getStack(at.getStackSize() - 1).insns;
            if (made.size() != 1) continue;
            int op = made.iterator().next().getOpcode();
            if (op != Opcodes.NEWARRAY && op != Opcodes.ANEWARRAY && op != Opcodes.MULTIANEWARRAY) continue;
            loads.computeIfAbsent(st, k -> new ArrayList<VarInsnNode>()).add(ld);
        }
        if (loads.isEmpty()) return false;
        for (Map.Entry<AbstractInsnNode, List<VarInsnNode>> e : loads.entrySet()) {
            int fresh = m.maxLocals++;
            InsnList pre = new InsnList(); pre.add(new InsnNode(Opcodes.DUP)); pre.add(new VarInsnNode(Opcodes.ASTORE, fresh));
            m.instructions.insertBefore(e.getKey(), pre);
            for (VarInsnNode ld : e.getValue()) ld.var = fresh;
            arraysSplit++;
        }
        stripFrames(m);
        m.maxStack++;
        return true;
    }

    static void stripFrames(MethodNode m) { for (AbstractInsnNode n : m.instructions.toArray()) if (n instanceof FrameNode) m.instructions.remove(n); }
}
