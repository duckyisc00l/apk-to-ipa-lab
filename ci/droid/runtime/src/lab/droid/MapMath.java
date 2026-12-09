package lab.droid;

/**
 * Web Mercator sums for map views, in Google's terms: zoom z shows the world 256 x 2^z dp wide, a camera's bearing is
 * the compass direction at the top of the screen. Screen points are pixels; d is pixels per dp. Tilt is left out
 * (a tilted map's points come from the platform's own map where it has one).
 */
public final class MapMath {
    private MapMath() {}
    public static final double TILE = 256, MAX_LAT = 85.05112878, EARTH = 6378137, M_PER_DP_Z0 = 2 * Math.PI * EARTH / TILE;

    public static double world(double z) { return TILE * Math.pow(2, z); }
    public static double wx(double lng, double z) { return (lng + 180) / 360 * world(z); }
    public static double wy(double lat, double z) {
        double s = Math.sin(Math.toRadians(Math.max(-MAX_LAT, Math.min(MAX_LAT, lat))));
        return (0.5 - Math.log((1 + s) / (1 - s)) / (4 * Math.PI)) * world(z);
    }
    public static double lng(double x, double z) { return wrap(x / world(z) * 360 - 180); }
    public static double lat(double y, double z) { return Math.toDegrees(Math.atan(Math.sinh(Math.PI - 2 * Math.PI * y / world(z)))); }
    public static double wrap(double lng) { lng = ((lng + 180) % 360 + 360) % 360 - 180; return lng == -180 ? 180 : lng; }

    /** the pixel of (lat, lng) for a camera on (clat, clng) at zoom z and bearing, the camera's target at pixel (cx, cy) */
    public static void toScreen(double lat, double lng, double clat, double clng, double z, double bearing, float cx, float cy, float d, float[] out) {
        double dx = wx(lng, z) - wx(clng, z), dy = wy(lat, z) - wy(clat, z), ww = world(z);
        if (dx > ww / 2) dx -= ww; else if (dx < -ww / 2) dx += ww;
        double b = Math.toRadians(bearing), c = Math.cos(b), s = Math.sin(b);
        out[0] = (float) (cx + (dx * c + dy * s) * d);
        out[1] = (float) (cy + (-dx * s + dy * c) * d);
    }
    /** the place at pixel (x, y): out = {lat, lng} */
    public static void fromScreen(float x, float y, double clat, double clng, double z, double bearing, float cx, float cy, float d, double[] out) {
        double px = (x - cx) / d, py = (y - cy) / d, b = Math.toRadians(bearing), c = Math.cos(b), s = Math.sin(b);
        double dx = px * c - py * s, dy = px * s + py * c;
        out[0] = lat(wy(clat, z) + dy, z);
        out[1] = lng(wx(clng, z) + dx, z);
    }
    /** metres one dp covers at a latitude and zoom */
    public static double metersPerDp(double lat, double z) { return M_PER_DP_Z0 * Math.cos(Math.toRadians(lat)) / Math.pow(2, z); }
    public static double zoomFor(double lat, double metersPerDp) { return Math.log(M_PER_DP_Z0 * Math.cos(Math.toRadians(lat)) / metersPerDp) / Math.log(2); }
    /** the camera that fits a box (south-west, north-east) into wDp x hDp: {lat, lng, zoom} */
    public static double[] fit(double sLat, double wLng, double nLat, double eLng, double wDp, double hDp) {
        if (eLng < wLng) eLng += 360;
        double x0 = wx(wLng, 0), x1 = wx(eLng, 0), y0 = wy(nLat, 0), y1 = wy(sLat, 0);
        double zx = (x1 - x0) <= 0 ? 21 : Math.log(Math.max(1, wDp) / (x1 - x0)) / Math.log(2);
        double zy = (y1 - y0) <= 0 ? 21 : Math.log(Math.max(1, hDp) / (y1 - y0)) / Math.log(2);
        double z = Math.max(0, Math.min(21, Math.min(zx, zy)));
        return new double[] { lat((y0 + y1) / 2, 0), lng((x0 + x1) / 2, 0), z };
    }
    /** metres between two places (great circle) */
    public static double distance(double lat1, double lng1, double lat2, double lng2) {
        double p1 = Math.toRadians(lat1), p2 = Math.toRadians(lat2), dp = p2 - p1, dl = Math.toRadians(lng2 - lng1);
        double a = Math.sin(dp / 2) * Math.sin(dp / 2) + Math.cos(p1) * Math.cos(p2) * Math.sin(dl / 2) * Math.sin(dl / 2);
        return 2 * EARTH * Math.asin(Math.min(1, Math.sqrt(a)));
    }
    /** Google's marker hue (0..360) as an ARGB color */
    public static int hue(float h) {
        h = ((h % 360) + 360) % 360; float x = 1 - Math.abs((h / 60) % 2 - 1); float r, g, b;
        if (h < 60) { r = 1; g = x; b = 0; } else if (h < 120) { r = x; g = 1; b = 0; } else if (h < 180) { r = 0; g = 1; b = x; }
        else if (h < 240) { r = 0; g = x; b = 1; } else if (h < 300) { r = x; g = 0; b = 1; } else { r = 1; g = 0; b = x; }
        return 0xFF000000 | Math.round(r * 255) << 16 | Math.round(g * 255) << 8 | Math.round(b * 255);
    }
}
