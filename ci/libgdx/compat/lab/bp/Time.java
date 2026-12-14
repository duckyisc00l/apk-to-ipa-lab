package lab.bp;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import org.threeten.bp.*;
import org.threeten.bp.temporal.ChronoUnit;

/** java.time on the iPhone: MobiVM's runtime has no java.time, so Rewrite points apps' java.time at the ThreeTen backport
 *  (org.threeten.bp, the same API) and the Java 8+ methods of older JDK classes that take or give java.time types here,
 *  by lab.Compat's name rule: <owner with _>__<method>, an instance method taking its receiver first.
 *  The java_time_* helpers are java.time methods newer than the backport. Only Java 7 APIs and the backport are used. */
public final class Time {
    private Time() {}

    public static Instant java_util_Date__toInstant(Date d) { return DateTimeUtils.toInstant(d); }
    public static Date java_util_Date__from(Instant i) { return DateTimeUtils.toDate(i); }
    public static Instant java_util_Calendar__toInstant(Calendar c) { return DateTimeUtils.toInstant(c); }
    public static ZonedDateTime java_util_GregorianCalendar__toZonedDateTime(GregorianCalendar c) { return DateTimeUtils.toZonedDateTime(c); }
    public static GregorianCalendar java_util_GregorianCalendar__from(ZonedDateTime z) { return DateTimeUtils.toGregorianCalendar(z); }
    public static ZoneId java_util_TimeZone__toZoneId(TimeZone t) { return DateTimeUtils.toZoneId(t); }
    public static TimeZone java_util_TimeZone__getTimeZone(ZoneId z) { return DateTimeUtils.toTimeZone(z); }
    public static Instant java_sql_Timestamp__toInstant(java.sql.Timestamp t) { return DateTimeUtils.toInstant(t); }
    public static java.sql.Timestamp java_sql_Timestamp__from(Instant i) { return DateTimeUtils.toSqlTimestamp(i); }
    public static LocalDateTime java_sql_Timestamp__toLocalDateTime(java.sql.Timestamp t) { return DateTimeUtils.toLocalDateTime(t); }
    public static java.sql.Timestamp java_sql_Timestamp__valueOf(LocalDateTime t) { return DateTimeUtils.toSqlTimestamp(t); }
    public static LocalDate java_sql_Date__toLocalDate(java.sql.Date d) { return DateTimeUtils.toLocalDate(d); }
    public static java.sql.Date java_sql_Date__valueOf(LocalDate d) { return DateTimeUtils.toSqlDate(d); }
    public static LocalTime java_sql_Time__toLocalTime(java.sql.Time t) { return DateTimeUtils.toLocalTime(t); }
    public static java.sql.Time java_sql_Time__valueOf(LocalTime t) { return DateTimeUtils.toSqlTime(t); }

    public static ChronoUnit java_util_concurrent_TimeUnit__toChronoUnit(TimeUnit u) {
        switch (u) {
            case NANOSECONDS: return ChronoUnit.NANOS;
            case MICROSECONDS: return ChronoUnit.MICROS;
            case MILLISECONDS: return ChronoUnit.MILLIS;
            case SECONDS: return ChronoUnit.SECONDS;
            case MINUTES: return ChronoUnit.MINUTES;
            case HOURS: return ChronoUnit.HOURS;
            default: return ChronoUnit.DAYS;
        }
    }
    public static TimeUnit java_util_concurrent_TimeUnit__of(ChronoUnit u) {
        switch (u) {
            case NANOS: return TimeUnit.NANOSECONDS;
            case MICROS: return TimeUnit.MICROSECONDS;
            case MILLIS: return TimeUnit.MILLISECONDS;
            case SECONDS: return TimeUnit.SECONDS;
            case MINUTES: return TimeUnit.MINUTES;
            case HOURS: return TimeUnit.HOURS;
            case DAYS: return TimeUnit.DAYS;
            default: throw new IllegalArgumentException("No TimeUnit equivalent for " + u);
        }
    }
    public static long java_util_concurrent_TimeUnit__convert(TimeUnit u, Duration d) {
        long s = d.getSeconds(); int n = d.getNano();
        if (s < 0 && n > 0) { s++; n -= 1000000000; }   // round toward zero, as TimeUnit.convert(Duration) does
        long a = u.convert(s, TimeUnit.SECONDS), b = u.convert(n, TimeUnit.NANOSECONDS);
        long r = a + b;
        if (((a ^ r) & (b ^ r)) < 0) return a < 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
        return r;
    }

    // java.time methods newer than the backport (Java 9 to 17)
    public static long java_time_Duration__toSeconds(Duration d) { return d.getSeconds(); }
    public static long java_time_Duration__dividedBy(Duration d, Duration by) {
        java.math.BigDecimal a = java.math.BigDecimal.valueOf(d.getSeconds()).add(java.math.BigDecimal.valueOf(d.getNano(), 9));
        java.math.BigDecimal b = java.math.BigDecimal.valueOf(by.getSeconds()).add(java.math.BigDecimal.valueOf(by.getNano(), 9));
        return a.divideToIntegralValue(b).longValueExact();
    }
    public static boolean java_time_Duration__isPositive(Duration d) { return !d.isNegative() && !d.isZero(); }
    public static LocalDate java_time_LocalDate__ofInstant(Instant i, ZoneId z) { return LocalDateTime.ofInstant(i, z).toLocalDate(); }
    public static LocalTime java_time_LocalTime__ofInstant(Instant i, ZoneId z) { return LocalDateTime.ofInstant(i, z).toLocalTime(); }
    public static long java_time_LocalDate__toEpochSecond(LocalDate d, LocalTime t, ZoneOffset o) { return LocalDateTime.of(d, t).toEpochSecond(o); }
    public static long java_time_LocalTime__toEpochSecond(LocalTime t, LocalDate d, ZoneOffset o) { return LocalDateTime.of(d, t).toEpochSecond(o); }
    public static Duration java_time_Duration__truncatedTo(Duration d, org.threeten.bp.temporal.TemporalUnit u) {
        if (u == ChronoUnit.SECONDS && (d.getSeconds() >= 0 || d.getNano() == 0)) return Duration.ofSeconds(d.getSeconds());
        if (u == ChronoUnit.NANOS) return d;
        Duration ud = u.getDuration();
        if (ud.getSeconds() > 86400) throw new org.threeten.bp.temporal.UnsupportedTemporalTypeException("Unit is too large to be used for truncation");
        long dur = ud.getSeconds() * 1000000000L + ud.getNano();
        if (86400000000000L % dur != 0) throw new org.threeten.bp.temporal.UnsupportedTemporalTypeException("Unit must divide into a standard day without remainder");
        long nod = (d.getSeconds() % 86400) * 1000000000L + d.getNano();
        long result = (nod / dur) * dur;
        return d.plusNanos(result - nod);
    }
}
