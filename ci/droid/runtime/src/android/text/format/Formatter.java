package android.text.format;

public final class Formatter {
    public static String formatFileSize(android.content.Context c, long bytes) {
        double v = bytes; String[] u = { "B", "kB", "MB", "GB", "TB", "PB" }; int i = 0;
        while (v >= 900 && i < u.length - 1) { v /= 1000; i++; }
        return (i == 0 || v >= 100 ? String.format("%.0f", v) : v >= 10 ? String.format("%.1f", v) : String.format("%.2f", v)) + " " + u[i];
    }
    public static String formatShortFileSize(android.content.Context c, long bytes) { return formatFileSize(c, bytes); }
    @Deprecated public static String formatIpAddress(int ip) { return (ip & 0xff) + "." + ((ip >> 8) & 0xff) + "." + ((ip >> 16) & 0xff) + "." + ((ip >> 24) & 0xff); }
}
