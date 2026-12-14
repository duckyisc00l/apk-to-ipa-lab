package android.os;

import java.io.File;

public class StatFs {
    private final File mPath;
    public StatFs(String path) { mPath = new File(path); }
    public void restat(String path) {}
    public long getBlockSizeLong() { return 4096; }
    public long getBlockCountLong() { return mPath.getTotalSpace() / 4096; }
    public long getAvailableBlocksLong() { return mPath.getUsableSpace() / 4096; }
    public long getFreeBlocksLong() { return mPath.getFreeSpace() / 4096; }
    public long getAvailableBytes() { return mPath.getUsableSpace(); }
    public long getFreeBytes() { return mPath.getFreeSpace(); }
    public long getTotalBytes() { return mPath.getTotalSpace(); }
    @Deprecated public int getBlockSize() { return 4096; }
    @Deprecated public int getBlockCount() { return (int) Math.min(Integer.MAX_VALUE, getBlockCountLong()); }
    @Deprecated public int getAvailableBlocks() { return (int) Math.min(Integer.MAX_VALUE, getAvailableBlocksLong()); }
    @Deprecated public int getFreeBlocks() { return (int) Math.min(Integer.MAX_VALUE, getFreeBlocksLong()); }
}
