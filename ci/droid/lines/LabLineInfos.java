package org.robovm.llvm;

import java.util.ArrayList;
import java.util.List;
import org.robovm.llvm.binding.IntOut;
import org.robovm.llvm.binding.LLVM;
import org.robovm.llvm.binding.LongArray;
import org.robovm.llvm.binding.LongArrayOut;

/**
 * ObjectFile.getLineInfos for MobiVM's Linux library, put in front of MobiVM's own by ../LineFix.java (which says why).
 */
public final class LabLineInfos {
    private LabLineInfos() {}
    /** the Linux library is the older one: without DumpDwarfDebugData, and with two numbers an entry instead of three */
    public static boolean two() { return System.getProperty("os.name", "").startsWith("Linux"); }
    public static List<LineInfo> get(ObjectFile f, Symbol s) {
        List<LineInfo> r = new ArrayList<LineInfo>(); IntOut n = new IntOut(); LongArrayOut out = new LongArrayOut();
        LLVM.GetLineInfoForAddressRange(f.getRef(), s.getAddress(), s.getSize(), n, out);
        int count = n.getValue();
        if (count > 0) {
            LongArray a = out.getValue();
            for (int i = 0; i < count; i++) r.add(new LineInfo(a.get(i * 2), (int) a.get(i * 2 + 1), 0));   // no column
            a.delete();
        }
        out.delete();
        return r;
    }
}
