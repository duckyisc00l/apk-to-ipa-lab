package android.app;

import android.os.LocaleList;

/** Per-app language (Android 13). The app's choice is kept for this run; iPhone apps follow the system language otherwise. */
public class LocaleManager {
    private static LocaleList sApp = LocaleList.getEmptyLocaleList();
    public LocaleManager() {}
    public LocaleList getApplicationLocales() { return sApp; }
    public LocaleList getApplicationLocales(String pkg) { return sApp; }
    public void setApplicationLocales(LocaleList l) {
        sApp = l == null ? LocaleList.getEmptyLocaleList() : l;
        if (!sApp.isEmpty()) java.util.Locale.setDefault(sApp.get(0));
    }
    public void setApplicationLocales(String pkg, LocaleList l) { setApplicationLocales(l); }
    public LocaleList getSystemLocales() { return LocaleList.getDefault(); }
    public void setOverrideLocaleConfig(LocaleConfig c) {}
    public LocaleConfig getOverrideLocaleConfig() { return null; }
}
