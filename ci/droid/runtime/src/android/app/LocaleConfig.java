package android.app;

import android.os.LocaleList;

/** The languages an app supports (its locales_config); iPhone builds report the system's. */
public class LocaleConfig {
    public static final int STATUS_SUCCESS = 0, STATUS_NOT_SPECIFIED = 1, STATUS_PARSING_FAILED = 2;
    private final LocaleList mLocales;
    public LocaleConfig(android.content.Context c) { mLocales = null; }
    public LocaleConfig(LocaleList l) { mLocales = l; }
    public static LocaleConfig fromContextIgnoringOverride(android.content.Context c) { return new LocaleConfig(c); }
    public LocaleList getSupportedLocales() { return mLocales; }
    public int getStatus() { return mLocales == null ? STATUS_NOT_SPECIFIED : STATUS_SUCCESS; }
}
