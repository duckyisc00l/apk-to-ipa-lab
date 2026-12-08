package android.app;

import android.os.LocaleList;

/** Per-app language (Android 13). Kept in memory; the system locales are the device's. */
public class LocaleManager {
    private LocaleList app = LocaleList.getEmptyLocaleList();
    public LocaleList getApplicationLocales() { return app; }
    public LocaleList getApplicationLocales(String pkg) { return app; }
    public void setApplicationLocales(LocaleList locales) { app = locales == null ? LocaleList.getEmptyLocaleList() : locales; }
    public LocaleList getSystemLocales() { return LocaleList.getDefault(); }
    public void setOverrideLocaleConfig(Object config) {}
    public Object getOverrideLocaleConfig() { return null; }
}
