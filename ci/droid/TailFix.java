import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * Gives each path its own "return the object in this slot" (a copy of "aload n; areturn" in place of each jump to the
 * shared one), so a slot no longer holds several kinds of object where paths meet only to be returned.
 *
 * MobiVM's compiler types every slot (Soot's fast type resolver), and a slot that holds, say, an ArrayList on one path
 * and an EmptyList on another has several equally good types (List, RandomAccess, Serializable...). Where R8 has merged
 * classes, one method has many such slots side by side, and the resolver tries every combination: FlorisBoard's
 * androidx.navigation.IntListNavType.serializeAsValues (nine list kinds, each returned through a shared tail) never
 * finished, so the app's iPhone build and the lab's MobiVM read check both stalled (Dec 21). With its own return on
 * each path, each slot holds one kind of object and is typed at once. Run once on every class by CtorFix.
 */
public final class TailFix {
    static int methods, copies;

    static byte[] fix(byte[] b) {
        ClassNode cn = new ClassNode();
        new ClassReader(b).accept(cn, 0);
        boolean any = false;
        for (MethodNode m : cn.methods) if (m.instructions.size() > 0 && fix(m)) any = true;
        if (!any) return b;
        ClassWriter cw = new ClassWriter(0);
        cn.accept(cw);
        return cw.toByteArray();
    }

    static AbstractInsnNode real(AbstractInsnNode n) { while (n != null && n.getOpcode() < 0) n = n.getNext(); return n; }
    static AbstractInsnNode realBefore(AbstractInsnNode n) { n = n.getPrevious(); while (n != null && n.getOpcode() < 0) n = n.getPrevious(); return n; }
    static boolean ends(AbstractInsnNode n) {
        int o = n.getOpcode();
        return o == Opcodes.GOTO || (o >= Opcodes.IRETURN && o <= Opcodes.RETURN) || o == Opcodes.ATHROW || o == Opcodes.TABLESWITCH || o == Opcodes.LOOKUPSWITCH;
    }

    static boolean fix(MethodNode m) {
        // the shared tails: a label followed straight away by "aload n; areturn"
        Map<LabelNode, Integer> tails = new HashMap<LabelNode, Integer>();
        for (AbstractInsnNode n = m.instructions.getFirst(); n != null; n = n.getNext()) {
            if (!(n instanceof LabelNode)) continue;
            AbstractInsnNode a = real(n);
            if (a == null || a.getOpcode() != Opcodes.ALOAD) continue;
            AbstractInsnNode r = real(a.getNext());
            if (r == null || r.getOpcode() != Opcodes.ARETURN) continue;
            tails.put((LabelNode) n, ((VarInsnNode) a).var);
        }
        if (tails.isEmpty()) return false;
        // how many ways in: jumps (gotos, branches, switches, handlers) and falling in from the instruction before
        Map<LabelNode, Integer> ways = new HashMap<LabelNode, Integer>();
        for (AbstractInsnNode n = m.instructions.getFirst(); n != null; n = n.getNext()) {
            if (n instanceof JumpInsnNode) bump(ways, ((JumpInsnNode) n).label, tails);
            else if (n instanceof TableSwitchInsnNode) { TableSwitchInsnNode t = (TableSwitchInsnNode) n; bump(ways, t.dflt, tails); for (LabelNode l : t.labels) bump(ways, l, tails); }
            else if (n instanceof LookupSwitchInsnNode) { LookupSwitchInsnNode t = (LookupSwitchInsnNode) n; bump(ways, t.dflt, tails); for (LabelNode l : t.labels) bump(ways, l, tails); }
        }
        for (TryCatchBlockNode t : m.tryCatchBlocks) bump(ways, t.handler, tails);
        int before = copies;
        for (Map.Entry<LabelNode, Integer> e : tails.entrySet()) {
            LabelNode l = e.getKey(); int slot = e.getValue();
            AbstractInsnNode prev = realBefore(l);
            // a label sitting between other labels: find the first label of its group (jumps may name any of them)
            boolean fallIn = prev != null && !ends(prev);
            int in = (ways.containsKey(l) ? ways.get(l) : 0) + (fallIn ? 1 : 0);
            if (in < 2) continue;
            for (AbstractInsnNode n = m.instructions.getFirst(); n != null; n = n.getNext()) {
                if (n.getOpcode() == Opcodes.GOTO && ((JumpInsnNode) n).label == l) {
                    InsnList c = new InsnList(); c.add(new VarInsnNode(Opcodes.ALOAD, slot)); c.add(new InsnNode(Opcodes.ARETURN));
                    AbstractInsnNode next = n.getNext();
                    m.instructions.insertBefore(n, c); m.instructions.remove(n); copies++;
                    n = next == null ? m.instructions.getLast() : next.getPrevious();
                }
            }
            if (fallIn && sameGroup(prev, l)) {
                InsnList c = new InsnList(); c.add(new VarInsnNode(Opcodes.ALOAD, slot)); c.add(new InsnNode(Opcodes.ARETURN));
                m.instructions.insert(prev, c); copies++;
            }
        }
        if (copies == before) return false;
        methods++;
        m.maxStack = Math.max(m.maxStack, 1);
        return true;
    }

    /** falling in from prev reaches l with nothing but labels, line numbers and frames between them */
    static boolean sameGroup(AbstractInsnNode prev, LabelNode l) {
        for (AbstractInsnNode n = prev.getNext(); n != null; n = n.getNext()) { if (n == l) return true; if (n.getOpcode() >= 0) return false; }
        return false;
    }

    static void bump(Map<LabelNode, Integer> ways, LabelNode l, Map<LabelNode, Integer> tails) {
        if (tails.containsKey(l)) ways.put(l, (ways.containsKey(l) ? ways.get(l) : 0) + 1);
    }

    private TailFix() {}
}
