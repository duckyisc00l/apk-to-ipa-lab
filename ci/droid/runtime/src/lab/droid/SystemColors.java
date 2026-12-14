package lab.droid;

import java.util.HashMap;
import java.util.Map;

/**
 * Android 12+'s system colours (@android:color/system_accent1_500, system_on_surface_light, ...), which "Material You"
 * apps use for every text, icon and surface. A phone derives them from the wallpaper; here they are Material 3's
 * baseline palette (the colours an Android phone shows with no wallpaper theming), so such apps draw as designed
 * instead of in transparent ink.
 */
public final class SystemColors {
    private SystemColors() {}
    // Material 3 baseline tonal palettes: tone -> colour
    private static final int[] TONES = { 0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 95, 99, 100 };
    private static final int[] P = { 0x000000, 0x21005D, 0x381E72, 0x4F378B, 0x6750A4, 0x7F67BE, 0x9A82DB, 0xB69DF8, 0xD0BCFF, 0xEADDFF, 0xF6EDFF, 0xFFFBFE, 0xFFFFFF };
    private static final int[] S = { 0x000000, 0x1D192B, 0x332D41, 0x4A4458, 0x625B71, 0x7A7289, 0x958DA5, 0xB0A7C0, 0xCCC2DC, 0xE8DEF8, 0xF6EDFF, 0xFFFBFE, 0xFFFFFF };
    private static final int[] T = { 0x000000, 0x31111D, 0x492532, 0x633B48, 0x7D5260, 0x986977, 0xB58392, 0xD29DAC, 0xEFB8C8, 0xFFD8E4, 0xFFECF1, 0xFFFBFA, 0xFFFFFF };
    private static final int[] N = { 0x000000, 0x1C1B1F, 0x313033, 0x484649, 0x605D62, 0x787579, 0x939094, 0xAEAAAE, 0xC9C5CA, 0xE6E1E5, 0xF4EFF4, 0xFFFBFE, 0xFFFFFF };
    private static final int[] NV = { 0x000000, 0x1D1A22, 0x322F37, 0x49454F, 0x605D66, 0x79747E, 0x938F99, 0xAEA9B4, 0xCAC4D0, 0xE7E0EC, 0xF5EEFA, 0xFFFBFE, 0xFFFFFF };

    /** a palette's colour at any tone (0 black .. 100 white), between the known tones in a straight line */
    static int tone(int[] pal, double t) {
        for (int i = 1; i < TONES.length; i++) {
            if (t <= TONES[i]) {
                double f = (t - TONES[i - 1]) / (TONES[i] - TONES[i - 1]);
                int a = pal[i - 1], b = pal[i], r = 0;
                for (int sh = 0; sh <= 16; sh += 8) {
                    int ca = (a >> sh) & 255, cb = (b >> sh) & 255;
                    r |= ((int) Math.round(ca + (cb - ca) * f) & 255) << sh;
                }
                return 0xFF000000 | r;
            }
        }
        return 0xFFFFFFFF;
    }
    private static Map<String, Integer> map;
    private static void put(String n, int c) { map.put(n, c); }
    private static synchronized Map<String, Integer> map() {
        if (map != null) return map;
        map = new HashMap<String, Integer>();
        // system_<palette>_<shade>: Android's shade 0..1000 is tone 100..0
        String[] names = { "accent1", "accent2", "accent3", "neutral1", "neutral2" };
        int[][] pals = { P, S, T, N, NV };
        int[] shades = { 0, 10, 50, 100, 200, 300, 400, 500, 600, 700, 800, 900, 1000 };
        for (int p = 0; p < names.length; p++) for (int sh : shades) {
            double t = sh == 0 ? 100 : sh == 10 ? 99 : sh == 50 ? 95 : 100 - sh / 10.0;
            put("system_" + names[p] + "_" + sh, tone(pals[p], t));
        }
        // Android 14's Material roles, light and dark
        String[] fam = { "primary", "secondary", "tertiary" }; int[][] fp = { P, S, T };
        for (int i = 0; i < 3; i++) {
            int[] x = fp[i]; String f = fam[i];
            put("system_" + f + "_light", tone(x, 40)); put("system_on_" + f + "_light", tone(x, 100));
            put("system_" + f + "_container_light", tone(x, 90)); put("system_on_" + f + "_container_light", tone(x, 10));
            put("system_" + f + "_dark", tone(x, 80)); put("system_on_" + f + "_dark", tone(x, 20));
            put("system_" + f + "_container_dark", tone(x, 30)); put("system_on_" + f + "_container_dark", tone(x, 90));
            put("system_" + f + "_fixed", tone(x, 90)); put("system_" + f + "_fixed_dim", tone(x, 80));
            put("system_on_" + f + "_fixed", tone(x, 10)); put("system_on_" + f + "_fixed_variant", tone(x, 30));
            put("system_palette_key_color_" + f + "_light", tone(x, 40)); put("system_palette_key_color_" + f + "_dark", tone(x, 40));
        }
        put("system_error_light", 0xFFB3261E); put("system_on_error_light", 0xFFFFFFFF); put("system_error_container_light", 0xFFF9DEDC); put("system_on_error_container_light", 0xFF410E0B);
        put("system_error_dark", 0xFFF2B8B5); put("system_on_error_dark", 0xFF601410); put("system_error_container_dark", 0xFF8C1D18); put("system_on_error_container_dark", 0xFFF9DEDC);
        put("system_background_light", tone(N, 99)); put("system_on_background_light", tone(N, 10));
        put("system_background_dark", tone(N, 6)); put("system_on_background_dark", tone(N, 90));
        put("system_surface_light", tone(N, 98)); put("system_on_surface_light", tone(N, 10));
        put("system_surface_dark", tone(N, 6)); put("system_on_surface_dark", tone(N, 90));
        put("system_surface_variant_light", tone(NV, 90)); put("system_on_surface_variant_light", tone(NV, 30));
        put("system_surface_variant_dark", tone(NV, 30)); put("system_on_surface_variant_dark", tone(NV, 80));
        put("system_outline_light", tone(NV, 50)); put("system_outline_variant_light", tone(NV, 80));
        put("system_outline_dark", tone(NV, 60)); put("system_outline_variant_dark", tone(NV, 30));
        put("system_surface_dim_light", tone(N, 87)); put("system_surface_bright_light", tone(N, 98));
        put("system_surface_container_lowest_light", tone(N, 100)); put("system_surface_container_low_light", tone(N, 96));
        put("system_surface_container_light", tone(N, 94)); put("system_surface_container_high_light", tone(N, 92)); put("system_surface_container_highest_light", tone(N, 90));
        put("system_surface_dim_dark", tone(N, 6)); put("system_surface_bright_dark", tone(N, 24));
        put("system_surface_container_lowest_dark", tone(N, 4)); put("system_surface_container_low_dark", tone(N, 10));
        put("system_surface_container_dark", tone(N, 12)); put("system_surface_container_high_dark", tone(N, 17)); put("system_surface_container_highest_dark", tone(N, 22));
        put("system_control_activated_light", tone(P, 90)); put("system_control_normal_light", tone(NV, 30)); put("system_control_highlight_light", 0x1F000000);
        put("system_control_activated_dark", tone(P, 30)); put("system_control_normal_dark", tone(NV, 80)); put("system_control_highlight_dark", 0x33FFFFFF);
        // "inverse" text sits on the opposite surface: light text in the light theme, dark text in the dark one
        put("system_text_primary_inverse_light", tone(N, 90)); put("system_text_primary_inverse_dark", tone(N, 10));
        put("system_text_secondary_and_tertiary_inverse_light", tone(NV, 80)); put("system_text_secondary_and_tertiary_inverse_dark", tone(NV, 30));
        put("system_text_primary_inverse_disable_only_light", tone(N, 90)); put("system_text_primary_inverse_disable_only_dark", tone(N, 10));
        put("system_text_secondary_and_tertiary_inverse_disabled_light", 0x61E6E1E5); put("system_text_secondary_and_tertiary_inverse_disabled_dark", 0x611C1B1F);
        put("system_text_hint_inverse_light", 0x99E6E1E5); put("system_text_hint_inverse_dark", 0x991C1B1F);
        return map;
    }
    /** "#AARRGGBB" for a system colour's name (system_accent1_500), or null */
    public static String get(String name) {
        Integer c = map().get(name);
        return c == null ? null : String.format("#%08X", c);
    }
    /** "color/system_accent1_500" etc. (without "@android:") */
    public static String color(String tn) { return tn.startsWith("color/system_") ? get(tn.substring(6)) : null; }
}
