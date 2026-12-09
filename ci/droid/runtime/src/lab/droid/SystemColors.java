package lab.droid;

import java.util.HashMap;

/**
 * Android 12+'s Material You colours (@android:color/system_accent1_500, system_neutral1_10, and Android 14's
 * system_surface_container_light...). On a phone they come from the wallpaper; here they are Material 3's baseline
 * scheme, the same colours an app shows on a phone without dynamic colour. "#AARRGGBB", or null if not one of them.
 */
public final class SystemColors {
    private SystemColors() {}
    // Material 3 baseline tonal palettes: tones 0, 10, 20, ... 100, plus 95 and 99
    private static final int[] TONES = {0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 95, 99, 100};
    private static final HashMap<String, int[]> PAL = new HashMap<String, int[]>();
    static {
        PAL.put("accent1", new int[] {0x000000, 0x21005D, 0x381E72, 0x4F378B, 0x6750A4, 0x7F67BE, 0x9A82DB, 0xB69DF8, 0xD0BCFF, 0xEADDFF, 0xF6EDFF, 0xFFFBFE, 0xFFFFFF});
        PAL.put("accent2", new int[] {0x000000, 0x1D192B, 0x332D41, 0x4A4458, 0x625B71, 0x7A7289, 0x958DA5, 0xB0A7C0, 0xCCC2DC, 0xE8DEF8, 0xF6EDFF, 0xFFFBFE, 0xFFFFFF});
        PAL.put("accent3", new int[] {0x000000, 0x31111D, 0x492532, 0x633B48, 0x7D5260, 0x986977, 0xB58392, 0xD29DAC, 0xEFB8C8, 0xFFD8E4, 0xFFECF1, 0xFFFBFA, 0xFFFFFF});
        PAL.put("neutral1", new int[] {0x000000, 0x1C1B1F, 0x313033, 0x484649, 0x605D62, 0x787579, 0x939094, 0xAEAAAE, 0xC9C5CA, 0xE6E1E5, 0xF4EFF4, 0xFFFBFE, 0xFFFFFF});
        PAL.put("neutral2", new int[] {0x000000, 0x1D1A22, 0x322F37, 0x49454F, 0x605D66, 0x79747E, 0x938F99, 0xAEA9B4, 0xCAC4D0, 0xE7E0EC, 0xF5EEFA, 0xFFFBFE, 0xFFFFFF});
        PAL.put("error", new int[] {0x000000, 0x410E0B, 0x601410, 0x8C1D18, 0xB3261E, 0xDC362E, 0xE46962, 0xEC928E, 0xF2B8B5, 0xF9DEDC, 0xFCEEEE, 0xFFFBF9, 0xFFFFFF});
    }
    // Android 14's named roles: light, dark
    private static final HashMap<String, int[]> ROLE = new HashMap<String, int[]>();
    private static void r(String n, int light, int dark) { ROLE.put(n, new int[] {light, dark}); }
    static {
        r("primary", 0x6750A4, 0xD0BCFF); r("on_primary", 0xFFFFFF, 0x381E72); r("primary_container", 0xEADDFF, 0x4F378B); r("on_primary_container", 0x21005D, 0xEADDFF);
        r("secondary", 0x625B71, 0xCCC2DC); r("on_secondary", 0xFFFFFF, 0x332D41); r("secondary_container", 0xE8DEF8, 0x4A4458); r("on_secondary_container", 0x1D192B, 0xE8DEF8);
        r("tertiary", 0x7D5260, 0xEFB8C8); r("on_tertiary", 0xFFFFFF, 0x492532); r("tertiary_container", 0xFFD8E4, 0x633B48); r("on_tertiary_container", 0x31111D, 0xFFD8E4);
        r("background", 0xFFFBFE, 0x1C1B1F); r("on_background", 0x1C1B1F, 0xE6E1E5); r("surface", 0xFFFBFE, 0x1C1B1F); r("on_surface", 0x1C1B1F, 0xE6E1E5);
        r("surface_variant", 0xE7E0EC, 0x49454F); r("on_surface_variant", 0x49454F, 0xCAC4D0); r("outline", 0x79747E, 0x938F99); r("outline_variant", 0xCAC4D0, 0x49454F);
        r("error", 0xB3261E, 0xF2B8B5); r("on_error", 0xFFFFFF, 0x601410); r("error_container", 0xF9DEDC, 0x8C1D18); r("on_error_container", 0x410E0B, 0xF9DEDC);
        r("surface_bright", 0xFEF7FF, 0x3B383E); r("surface_dim", 0xDED8E1, 0x141218); r("surface_container", 0xF3EDF7, 0x211F26);
        r("surface_container_high", 0xECE6F0, 0x2B2930); r("surface_container_highest", 0xE6E0E9, 0x36343B); r("surface_container_low", 0xF7F2FA, 0x1D1B20);
        r("surface_container_lowest", 0xFFFFFF, 0x0F0D13); r("inverse_surface", 0x313033, 0xE6E1E5); r("inverse_on_surface", 0xF4EFF4, 0x313033); r("inverse_primary", 0xD0BCFF, 0x6750A4);
        r("primary_fixed", 0xEADDFF, 0xEADDFF); r("primary_fixed_dim", 0xD0BCFF, 0xD0BCFF); r("on_primary_fixed", 0x21005D, 0x21005D); r("on_primary_fixed_variant", 0x4F378B, 0x4F378B);
        r("secondary_fixed", 0xE8DEF8, 0xE8DEF8); r("secondary_fixed_dim", 0xCCC2DC, 0xCCC2DC); r("on_secondary_fixed", 0x1D192B, 0x1D192B); r("on_secondary_fixed_variant", 0x4A4458, 0x4A4458);
        r("tertiary_fixed", 0xFFD8E4, 0xFFD8E4); r("tertiary_fixed_dim", 0xEFB8C8, 0xEFB8C8); r("on_tertiary_fixed", 0x31111D, 0x31111D); r("on_tertiary_fixed_variant", 0x633B48, 0x633B48);
        r("surface_tint", 0x6750A4, 0xD0BCFF); r("shadow", 0x000000, 0x000000); r("scrim", 0x000000, 0x000000);
    }

    /** "color/system_accent1_500" etc. (without "@android:") */
    public static String color(String tn) {
        if (!tn.startsWith("color/system_")) return null;
        String n = tn.substring(13);
        int u = n.lastIndexOf('_');
        if (u < 0) return null;
        String head = n.substring(0, u), tail = n.substring(u + 1);
        int[] pal = PAL.get(head);
        if (pal != null) {
            try { return hex(tone(pal, 100 - Integer.parseInt(tail) / 10)); } catch (NumberFormatException e) { return null; }
        }
        int[] role = ROLE.get(head);
        if (role != null && (tail.equals("light") || tail.equals("dark"))) return hex(role[tail.equals("light") ? 0 : 1]);
        return null;
    }

    /** a palette's colour at a tone 0..100, mixing the two nearest tones it holds */
    private static int tone(int[] pal, int t) {
        if (t <= 0) return pal[0];
        for (int i = 1; i < TONES.length; i++) {
            if (t <= TONES[i]) {
                float f = (t - TONES[i - 1]) / (float) (TONES[i] - TONES[i - 1]);
                int a = pal[i - 1], b = pal[i], c = 0;
                for (int s = 0; s <= 16; s += 8) c |= Math.round(((a >> s) & 255) * (1 - f) + ((b >> s) & 255) * f) << s;
                return c;
            }
        }
        return pal[pal.length - 1];
    }

    private static String hex(int rgb) { String h = Integer.toHexString(0x1000000 | rgb).substring(1).toUpperCase(); return "#FF" + h; }
}
