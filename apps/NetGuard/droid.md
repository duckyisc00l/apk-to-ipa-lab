# Android-lite: NetGuard

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 1940 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 173 constructors put back in 169 classes
app classes: 1936 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 11
compat: 5 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 54 files from the APK added to app.jar
coverage: 97.1% (25741 of 26498 framework uses), 35 missing classes, 218 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.preference.PreferenceGroup (99)
- android.preference.Preference (77)
- android.view.inspector.PropertyMapper (57)
- android.widget.PopupMenu (37)
- android.app.SearchableInfo (31)
- android.net.VpnService$Builder (13)
- android.view.inspector.PropertyReader (12)
- android.net.VpnService (7)
- android.preference.EditTextPreference (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.preference.TwoStatePreference (6)
- android.system.Os (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.app.AppOpsManager (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.preference.PreferenceFragment (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.provider.ContactsContract$Contacts (3)
autostub: 60 classes generated (47 overrides inherited from the runtime), 198 members added

## Linux test run (headless Android-lite)
exit 1
droid: start eu.faircode.netguard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
