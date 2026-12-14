package lab.nio.file.attribute;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;

/** java.nio.file.attribute.FileTime, which MobiVM's runtime lacks (Rewrite points apps here). */
public final class FileTime implements Comparable<FileTime> {
    private final long nanos;   // since the epoch; enough for any file's time (about 292 years either side of 1970)
    private FileTime(long nanos) { this.nanos = nanos; }
    public static FileTime from(long value, TimeUnit unit) { return new FileTime(sat(unit.toNanos(value))); }
    public static FileTime fromMillis(long value) { return new FileTime(sat(TimeUnit.MILLISECONDS.toNanos(value))); }
    public static FileTime from(org.threeten.bp.Instant instant) { return new FileTime(instant.getEpochSecond() * 1000000000L + instant.getNano()); }
    static long sat(long n) { return n; }
    static long fd(long a, long b) { long q = a / b; if ((a % b != 0) && ((a ^ b) < 0)) q--; return q; }
    static long fm(long a, long b) { return a - fd(a, b) * b; }
    public long to(TimeUnit unit) { return unit.convert(nanos, TimeUnit.NANOSECONDS); }
    public long toMillis() { return fd(nanos, 1000000L); }
    public org.threeten.bp.Instant toInstant() { return org.threeten.bp.Instant.ofEpochSecond(fd(nanos, 1000000000L), fm(nanos, 1000000000L)); }
    @Override public boolean equals(Object o) { return o instanceof FileTime && ((FileTime) o).nanos == nanos; }
    @Override public int hashCode() { return (int) (nanos ^ nanos >>> 32); }
    public int compareTo(FileTime o) { return nanos < o.nanos ? -1 : nanos == o.nanos ? 0 : 1; }
    @Override public String toString() {
        SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ROOT); f.setTimeZone(TimeZone.getTimeZone("UTC"));
        long ms = fd(nanos, 1000000L); int frac = (int) fm(nanos, 1000000000L);
        StringBuilder sb = new StringBuilder(f.format(new Date(fd(ms, 1000L) * 1000L)));
        if (frac != 0) { String s = String.format(Locale.ROOT, "%09d", frac); int e = s.length(); while (s.charAt(e - 1) == '0') e--; sb.append('.').append(s, 0, e); }
        return sb.append('Z').toString();
    }
}
