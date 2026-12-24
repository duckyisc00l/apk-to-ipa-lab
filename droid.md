# Android-lite: UEHorseRaw

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 35M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 14 dex files -> 7514 classes
ctorfix: 10 interface-method calls fixed in 7 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix:   com.google.android.gms.internal.drive.zzbr implements [com/google/android/gms/drive/zzj]
ctorfix:   com.google.android.gms.internal.drive.zzeb implements [com/google/android/gms/drive/zzl]
ctorfix:   com.google.android.gms.internal.drive.zzf implements [com/google/android/gms/drive/events/zzm]
ctorfix: 3 classes given the empty interface they are stored as (R8 dropped it, ART does not check)
ctorfix: 2407 shared return tails copied onto their paths in 1334 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 312 with too small a max stack, 118 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 7514 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 83
compat: 32 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 62 files from the APK added to app.jar
coverage: 98.7% (42536 of 43085 framework uses), 67 missing classes, 180 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.opengl.GLES31 (32)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.icu.text.DateFormat$HourCycle (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.service.media.MediaBrowserService (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.app.AppComponentFactory (7)
- android.content.pm.PermissionInfo (6)
- android.media.browse.MediaBrowser$MediaItem (6)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.service.media.MediaBrowserService$Result (6)
- android.graphics.RegionIterator (5)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| One Tap / Identity sign-in | not mapped: fails cleanly | use the Google Sign-In client, which becomes Sign in with Apple |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.applesignin`: Sign in with Apple

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
</dict></plist>
```
verify: stack sizes recomputed in 3 classes
stack sizes recomputed in 3 classes; verify: 0 of 50875 app methods have code the JVM cannot map
unreal: libUnreal.so: left as it is (pools of 1024 MB)
autostub: 86 classes generated (60 overrides inherited from the runtime), 177 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 134
OpenJDK 64-Bit Server VM warning: Archived non-system classes are disabled because the java.system.class.loader property is specified (value = "lab.droid.headless.BenchLoader"). To use archived non-system classes, this property must not be set
bench: 6 of the app's libraries in memory
bench: 30 Android functions they import aren't there: glBindVertexBuffer glVertexAttribFormat glVertexAttribBinding glVertexAttribIFormat glVertexBindingDivisor glDrawArraysIndirect glDrawElementsIndirect glDispatchComputeIndirect glGetProgramResourceIndex glTexStorage2DMultisample vkDestroyPipelineCache vkDestroyDevice vkDestroyInstance vkGetPipelineCacheData vkCreateDescriptorSetLayout vkCreatePipelineLayout vkCreateRenderPass vkCreateShaderModule vkCreatePipelineCache vkCreateGraphicsPipelines vkDestroyDescriptorSetLayout vkDestroyShaderModule vkDestroyRenderPass vkDestroyPipelineLayout vkDestroyPipeline vkEnumeratePhysicalDevices vkGetPhysicalDeviceQueueFamilyProperties vkGetPhysicalDeviceFeatures vkCreateDevice vkGetDeviceProcAddr
bench: 6 native libraries; 8 native methods bound by name, 10 without a Java side here
E/lx: mmap: 48.0 GB of addresses in one piece refused (0.0 GB reserved so far): an iPhone gives an app less than 5 GB in one piece and 7 in all
libc++abi: __cxa_guard_acquire detected recursive initialization: do you have a function-local static variable whose initialization depends on that function?
lx: abort message: __cxa_guard_acquire detected recursive initialization: do you have a function-local static variable whose initialization depends on that function?
lx: abort() was called
lx:   from libUnreal.so+0xbd8b1d4
lx:   from libUnreal.so+0x9497940 (_Znwm+0xbc)
lx:   from libUnreal.so+0x3292a24
lx:   from libUnreal.so+0x32780f0
lx:   from libUnreal.so+0x3046c4c
lx:   from libUnreal.so+0x3046c10
lx:   from libUnreal.so+0x2e9a0d8
lx:   from libUnreal.so+0x30c7914
lx:   from libUnreal.so+0x2e99574
lx:   from libUnreal.so+0x30e9b24
lx:   from libUnreal.so+0x2e99c54
lx:   from libUnreal.so+0x30f4d40
lx:   from libUnreal.so+0x30f5064
lx:   from libUnreal.so+0x311ed40
lx:   from libUnreal.so+0x30e999c
lx:   from libUnreal.so+0x3407970
lx:   from libUnreal.so+0x33e915c
lx:   from libUnreal.so+0x3407df4
lx:   from libUnreal.so+0xbd8a9d8
lx:   from libUnreal.so+0xbd8529c
lx:   from libUnreal.so+0xbd852f0
lx:   from libUnreal.so+0x33ee834
lx:   from libUnreal.so+0x2ea55dc
lx:   from libUnreal.so+0xbd8a9d8

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
