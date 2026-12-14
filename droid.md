# Android-lite: IconCheck

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 8427 classes
ctorfix: 13 interface-method calls fixed in 6 classes
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 1240 constructors put back in 1190 classes
app classes: 8420 (dropped 7 that the runtime provides)
compat: 24 missing methods rewritten, 7 without helper, 14 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 96.6% (66456 of 68809 framework uses), 189 missing classes, 451 missing members
## Missing Android classes (uses)
- android.view.accessibility.AccessibilityNodeInfo (190)
- android.widget.AutoCompleteTextView (94)
- android.opengl.GLES20 (52)
- android.view.accessibility.AccessibilityRecord (45)
- android.media.session.MediaSession (38)
- android.opengl.EGL14 (33)
- android.app.SearchableInfo (31)
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction (31)
- android.os.RemoteCallbackList (27)
- android.media.session.MediaController (25)
- android.media.Rating (22)
- android.transition.Transition (22)
- android.media.MediaDescription (20)
- android.media.MediaDescription$Builder (20)
- android.media.session.PlaybackState (20)
- android.text.Selection (20)
- android.text.StaticLayout$Builder (20)
- android.text.TextDirectionHeuristics (20)
- android.media.session.MediaController$TransportControls (19)
- android.opengl.Matrix (19)
- android.media.MediaDrm (18)
- android.media.session.PlaybackState$Builder (18)
autostub: 258 classes generated (237 overrides inherited from the runtime), 407 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.app.NotificationChannelGroup.setDescription()
- android.app.NotificationManager.createNotificationChannelGroups()
- android.os.ext.SdkExtensions.getExtensionVersion()
- android.app.ActivityManager.getHistoricalProcessExitReasons()
- android.view.View.setDefaultFocusHighlightEnabled()
- android.view.View.setKeyboardNavigationCluster()
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.<init>
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.getId()
- android.provider.Settings$Global.getFloat()
- android.graphics.Paint.setFontVariationSettings()
- android.app.Notification$Builder.setTicker()
- android.app.Notification$Builder.setContentInfo()
- android.app.Notification$Action$Builder.<init>
- android.app.Notification$Action$Builder.setAllowGeneratedReplies()
- android.app.Notification$Action$Builder.setSemanticAction()
- android.app.Notification$Action$Builder.setContextual()
- android.app.Notification$Action$Builder.setAuthenticationRequired()
- android.app.Notification$Action$Builder.addExtras()
- android.app.Notification$Builder.setSortKey()
- android.app.Notification$Builder.setPublicVersion()
- android.app.Notification$Builder.setSound()
- android.app.Notification$Builder.setRemoteInputHistory()
- android.app.Notification$Builder.setBadgeIconType()
- android.app.Notification$Builder.setSettingsText()
- android.app.Notification$Builder.setShortcutId()
- android.app.Notification$Builder.setGroupAlertBehavior()
- android.app.Notification$Builder.setAllowSystemGeneratedContextualActions()
- android.app.Notification$Builder.setBubbleMetadata()

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.danoeh.antennapod density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/UserPreferences: Creating new instance of UserPreferences
D/UserPreferences: .nomedia file created
droid: Conscrypt replaced by the platform TLS
D/SleepTimerPreferences: Creating new instance of SleepTimerPreferences
droid-missing: android.app.NotificationChannelGroup.setDescription()
droid-missing: android.app.NotificationManager.createNotificationChannelGroups()
D/UserPreferences: User data folder not writable or not set. Trying default.
droid-missing: android.os.ext.SdkExtensions.getExtensionVersion()
droid-missing: android.app.ActivityManager.getHistoricalProcessExitReasons()
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
      2 droid-missing: android.view.View.setKeyboardNavigationCluster()
      2 droid-missing: android.view.View.setDefaultFocusHighlightEnabled()
      2 droid-missing: android.os.ext.SdkExtensions.getExtensionVersion()
      2 droid-missing: android.app.NotificationManager.createNotificationChannelGroups()
      2 droid-missing: android.app.NotificationChannelGroup.setDescription()
      2 droid-missing: android.app.ActivityManager.getHistoricalProcessExitReasons()
      1 droid-missing: android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.getId()
      1 droid-missing: android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.<init>
      1 droid-missing: android.provider.Settings$Global.getFloat()
      1 droid-missing: android.graphics.Paint.setFontVariationSettings()
      1 droid-missing: android.app.Notification$Builder.setTicker()
      1 droid-missing: android.app.Notification$Builder.setSound()
      1 droid-missing: android.app.Notification$Builder.setSortKey()
      1 droid-missing: android.app.Notification$Builder.setShortcutId()
      1 droid-missing: android.app.Notification$Builder.setSettingsText()
      1 droid-missing: android.app.Notification$Builder.setRemoteInputHistory()
      1 droid-missing: android.app.Notification$Builder.setPublicVersion()
      1 droid-missing: android.app.Notification$Builder.setGroupAlertBehavior()
      1 droid-missing: android.app.Notification$Builder.setContentInfo()
      1 droid-missing: android.app.Notification$Builder.setBubbleMetadata()
      1 droid-missing: android.app.Notification$Builder.setBadgeIconType()
      1 droid-missing: android.app.Notification$Builder.setAllowSystemGeneratedContextualActions()
      1 droid-missing: android.app.Notification$Action$Builder.setSemanticAction()
      1 droid-missing: android.app.Notification$Action$Builder.setContextual()
      1 droid-missing: android.app.Notification$Action$Builder.setAuthenticationRequired()
      1 droid-missing: android.app.Notification$Action$Builder.setAllowGeneratedReplies()
      1 droid-missing: android.app.Notification$Action$Builder.addExtras()
      1 droid-missing: android.app.Notification$Action$Builder.<init>
autostub: 258 classes generated (238 overrides inherited from the runtime), 407 members added
app: AntennaPod 3.13.0 (3130095), orientation any
icon: lab-appicon.png, with an asset catalog
Simulator build: exit 0 in 771 s
iPhone build: exit 0 in 665 s
total 69344
drwxr-xr-x   5 runner  staff       160 Dec 14 16:45 .
drwxr-xr-x  10 runner  staff       320 Dec 14 16:34 ..
drwxrwxrwx  17 runner  staff       544 Dec 14 16:45 IconCheck.app
drwxrwxrwx   3 runner  staff        96 Dec 14 16:45 IconCheck.app.dSYM
-rw-rw-rw-   1 runner  staff  34683727 Dec 14 16:45 IconCheck.ipa
