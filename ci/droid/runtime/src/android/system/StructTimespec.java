package android.system;

public final class StructTimespec implements Comparable<StructTimespec> {
    public final long tv_sec, tv_nsec;
    public StructTimespec(long sec, long nsec) { tv_sec = sec; tv_nsec = nsec; }
    public int compareTo(StructTimespec o) { return tv_sec != o.tv_sec ? (tv_sec < o.tv_sec ? -1 : 1) : (tv_nsec < o.tv_nsec ? -1 : tv_nsec == o.tv_nsec ? 0 : 1); }
    @Override public boolean equals(Object o) { return o instanceof StructTimespec && compareTo((StructTimespec) o) == 0; }
    @Override public int hashCode() { return (int) (tv_sec * 31 + tv_nsec); }
}
