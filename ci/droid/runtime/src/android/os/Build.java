package android.os;

/** The runtime reports itself as a recent Android (API 34) on an Apple phone, so apps take their modern code paths. */
public class Build {
    public static final String UNKNOWN = "unknown";
    public static final String MANUFACTURER = lab$s("Apple"), BRAND = lab$s("Apple"), MODEL = lab$s("iPhone"), DEVICE = lab$s("iphone"), PRODUCT = lab$s("iphone"),
            BOARD = lab$s("apple"), HARDWARE = lab$s("apple"), BOOTLOADER = UNKNOWN, DISPLAY = lab$s("android-lite"), FINGERPRINT = lab$s("Apple/iphone/iphone:14/AL1/1:user/release-keys"),
            HOST = lab$s("lab"), ID = lab$s("AL1"), TAGS = lab$s("release-keys"), TYPE = lab$s("user"), USER = lab$s("lab"), RADIO = UNKNOWN, SERIAL = UNKNOWN,
            CPU_ABI = lab$s("arm64-v8a"), CPU_ABI2 = "", SOC_MANUFACTURER = lab$s("Apple"), SOC_MODEL = lab$s("A-series"), ODM_SKU = UNKNOWN, SKU = UNKNOWN;
    public static final String[] SUPPORTED_ABIS = { "arm64-v8a" }, SUPPORTED_64_BIT_ABIS = { "arm64-v8a" }, SUPPORTED_32_BIT_ABIS = {};
    public static final long TIME = 1700000000000L;
    public static final boolean IS_EMULATOR = false;
    static String lab$s(String s) { return new String(s); }
    public static String getSerial() { return UNKNOWN; }
    public static String getRadioVersion() { return null; }
    public static class VERSION {
        public static final int SDK_INT = lab$i(34), PREVIEW_SDK_INT = 0, MEDIA_PERFORMANCE_CLASS = 0;
        public static final String RELEASE = lab$s("14"), RELEASE_OR_CODENAME = lab$s("14"), RELEASE_OR_PREVIEW_DISPLAY = lab$s("14"), CODENAME = lab$s("REL"),
                INCREMENTAL = lab$s("1"), SDK = lab$s("34"), SECURITY_PATCH = lab$s("2024-01-01"), BASE_OS = "";
        static int lab$i(int i) { return Integer.valueOf(i); }
    }
    public static class VERSION_CODES {
        public static final int BASE = 1, BASE_1_1 = 2, CUPCAKE = 3, DONUT = 4, ECLAIR = 5, ECLAIR_0_1 = 6, ECLAIR_MR1 = 7, FROYO = 8, GINGERBREAD = 9, GINGERBREAD_MR1 = 10,
                HONEYCOMB = 11, HONEYCOMB_MR1 = 12, HONEYCOMB_MR2 = 13, ICE_CREAM_SANDWICH = 14, ICE_CREAM_SANDWICH_MR1 = 15, JELLY_BEAN = 16, JELLY_BEAN_MR1 = 17,
                JELLY_BEAN_MR2 = 18, KITKAT = 19, KITKAT_WATCH = 20, LOLLIPOP = 21, LOLLIPOP_MR1 = 22, M = 23, N = 24, N_MR1 = 25, O = 26, O_MR1 = 27, P = 28, Q = 29,
                R = 30, S = 31, S_V2 = 32, TIRAMISU = 33, UPSIDE_DOWN_CAKE = 34, VANILLA_ICE_CREAM = 35, CUR_DEVELOPMENT = 10000;
    }
    public static class Partition { }
}
