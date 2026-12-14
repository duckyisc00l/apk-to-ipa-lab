package android.system;

public final class StructStatVfs {
    public final long f_bsize, f_frsize, f_blocks, f_bfree, f_bavail, f_files, f_ffree, f_favail, f_fsid, f_flag, f_namemax;
    public StructStatVfs(long bsize, long frsize, long blocks, long bfree, long bavail, long files, long ffree, long favail, long fsid, long flag, long namemax) {
        f_bsize = bsize; f_frsize = frsize; f_blocks = blocks; f_bfree = bfree; f_bavail = bavail; f_files = files; f_ffree = ffree; f_favail = favail; f_fsid = fsid; f_flag = flag; f_namemax = namemax;
    }
}
