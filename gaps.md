# Missing parts: KeePassDX

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

com.kunzisoft.keepass.libre 4.6.3 · converted 2026-12-29 20:26 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52606174684)

**0 Android parts called but not translated; 2 native libraries; 99.2% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- Keyboard: an iPhone keyboard (Settings > General > Keyboard > Keyboards > Add New Keyboard). With Full Access off it can't read the app's own settings or make sounds; iPhone uses its own keyboard for passwords and phone numbers; it can't put pictures or stickers into a text box, open links, or draw key previews above its own area. It carries its own copy of the app's program (about 45 MB more in the IPA), and iPhone stops a keyboard that uses much over about 70 MB of memory, so a keyboard with a big dictionary may close itself.
- Share target: an entry in the iPhone share sheet, which runs the app's sharing screen. Work it starts after the sheet closes (a long upload) may be stopped by iPhone. It carries its own copy of the app's program (about 45 MB more in the IPA).

## Phone-wide jobs iPhone keeps to Apple

The app keeps its other features; these jobs can't be done by any iPhone app.

- Autofill service: iPhone's password autofill needs a credential provider extension, which isn't made yet.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.app.slice.Slice.getItems()` from androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0.m, androidx.credentials.provider.PasswordCredentialEntry$Api28Impl.fromSlice
- `android.app.slice.Slice$Builder.<init>` from androidx.autofill.inline.v1.InlineSuggestionUi$Content$Builder.build, androidx.credentials.provider.AuthenticationAction$Companion.toSlice
- `android.app.slice.Slice$Builder.<init>` from androidx.autofill.inline.common.SlicedContent$Builder.<init>, androidx.credentials.provider.AuthenticationAction$Companion.toSlice
- `android.app.slice.Slice$Builder.addAction()` from androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0.m, androidx.credentials.provider.PasswordCredentialEntry$Api28Impl.toSlice
- `android.app.slice.Slice$Builder.addHints()` from androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0.m, androidx.credentials.provider.PasswordCredentialEntry$Api28Impl.toSlice
- `android.app.slice.Slice$Builder.addIcon()` from androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0.m, androidx.credentials.provider.PasswordCredentialEntry$Api28Impl.toSlice
- `android.app.slice.Slice$Builder.addLong()` from androidx.credentials.provider.PasswordCredentialEntry$Api28Impl.toSlice, androidx.credentials.provider.CreateEntry$Api28Impl.toSlice
- `android.app.slice.Slice$Builder.addText()` from androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0.m, androidx.credentials.provider.PasswordCredentialEntry$Api28Impl.toSlice
- `android.app.slice.Slice$Builder.build()` from androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0.m, androidx.credentials.provider.PasswordCredentialEntry$Api28Impl.toSlice
- `android.app.slice.SliceItem.getAction()` from androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0.m, androidx.credentials.provider.PasswordCredentialEntry$Api28Impl.fromSlice
- `android.app.slice.SliceItem.getIcon()` from androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0.m, androidx.credentials.provider.PasswordCredentialEntry$Api28Impl.fromSlice
- `android.app.slice.SliceItem.getLong()` from androidx.credentials.provider.PasswordCredentialEntry$Api28Impl.fromSlice, androidx.credentials.provider.CreateEntry$Api28Impl.fromSlice
- `android.app.slice.SliceItem.getText()` from androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0.m, androidx.credentials.provider.PasswordCredentialEntry$Api28Impl.fromSlice
- `android.app.slice.SliceItem.hasHint()` from androidx.documentfile.provider.DocumentFile$$ExternalSyntheticApiModelOutline0.m, androidx.credentials.provider.PasswordCredentialEntry$Api28Impl.fromSlice
- `android.app.slice.SliceSpec.<init>` from androidx.autofill.inline.common.SlicedContent$Builder.<init>, androidx.credentials.provider.AuthenticationAction$Companion.toSlice
- `android.graphics.Region.<init>` from androidx.core.graphics.RegionKt.and, androidx.core.graphics.RegionKt.minus
- `android.app.Activity.requestDragAndDropPermissions()` from androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForTextView, androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForView
- `android.app.slice.Slice$Builder.addInt()` from androidx.credentials.provider.PasswordCredentialEntry$Api28Impl.toSlice, androidx.credentials.provider.PublicKeyCredentialEntry$Api28Impl.toSlice
- `android.content.ClipData.newIntent()` from androidx.core.app.RemoteInput.addDataResultToIntent, androidx.core.app.RemoteInput.addResultsToIntent
- `android.graphics.RegionIterator.next()` from androidx.core.graphics.RegionKt$iterator$1.<init>, androidx.core.graphics.RegionKt$iterator$1.next
- `android.graphics.drawable.Drawable.createFromXmlInner()` from androidx.appcompat.graphics.drawable.StateListDrawableCompat.inflateChildElements, androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.parseItem
- `android.location.GpsStatus.getSatellites()` from androidx.core.location.GpsStatusWrapper.<init>, androidx.core.location.GpsStatusWrapper.getSatellite
- `android.media.RemoteControlClient.setPlaybackState()` from android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.setPlaybackState, android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.setRccState
- `android.service.autofill.InlinePresentation.<init>` from com.kunzisoft.keepass.credentialprovider.autofill.KeeAutofillService.showUIForEntrySelection, com.kunzisoft.keepass.credentialprovider.autofill.AutofillHelper.buildInlinePresentationForEntry
- `android.view.ViewParent.requestSendAccessibilityEvent()` from androidx.customview.widget.ExploreByTouchHelper.invalidateVirtualView, androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView
- `android.app.Fragment.getTargetFragment()` from androidx.preference.PreferenceDialogFragment.getPreference, androidx.preference.PreferenceDialogFragment.onCreate
- `android.app.slice.Slice.getSpec()` from androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0.m, androidx.credentials.provider.CustomCredentialEntry$Api28Impl.fromSlice
- `android.app.slice.SliceSpec.getType()` from androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0.m, androidx.credentials.provider.CustomCredentialEntry$Api28Impl.fromSlice
- `android.content.ClipData$Item.getHtmlText()` from androidx.core.content.IntentSanitizer$Api16Impl$Api31Impl.checkOtherMembers, androidx.core.content.IntentSanitizer$Api16Impl.checkOtherMembers
- `android.content.Context.checkCallingOrSelfUriPermission()` from androidx.documentfile.provider.DocumentsContractApi19.canRead, androidx.documentfile.provider.DocumentsContractApi19.canWrite
- `android.content.Intent.getParcelableArrayExtra()` from com.kunzisoft.keepass.biometric.DeviceUnlockManager$$ExternalSyntheticApiModelOutline0.m, androidx.core.content.IntentCompat$Api33Impl.getParcelableArrayExtra
- `android.content.res.Resources.parseBundleExtra()` from androidx.appcompat.widget.ResourcesWrapper.parseBundleExtra, androidx.preference.PreferenceInflater.rInflate
- `android.credentials.CreateCredentialException.<init>` from androidx.credentials.provider.CredentialProviderService$onBeginCreateCredential$outcome$1.onError, androidx.credentials.provider.PendingIntentHandler$Companion.setCreateCredentialException
- `android.credentials.GetCredentialException.<init>` from androidx.credentials.provider.CredentialProviderService$onBeginGetCredential$outcome$1.onError, androidx.credentials.provider.PendingIntentHandler$Companion.setGetCredentialException
- `android.graphics.Color.convert()` from androidx.core.os.BundleKt$$ExternalSyntheticApiModelOutline0.m, androidx.core.graphics.ColorUtils$Api26Impl.compositeColors
- `android.graphics.RegionIterator.<init>` from androidx.core.graphics.RegionKt$iterator$1.<init>, androidx.core.graphics.RegionKt.forEach
- `android.location.GpsSatellite.getPrn()` from androidx.core.location.GpsStatusWrapper.getConstellationType, androidx.core.location.GpsStatusWrapper.getSvid
- `android.media.RemoteControlClient$MetadataEditor.putLong()` from android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.buildRccMetadata, android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi19.buildRccMetadata
- `android.os.Parcel.readSerializable()` from androidx.core.os.ParcelCompat$Api33Impl.readSerializable, kotlin.io.path.PathTreeWalk$$ExternalSyntheticApiModelOutline0.m
- `android.os.ParcelFileDescriptor.fromDatagramSocket()` from androidx.core.net.TrafficStatsCompat.tagDatagramSocket, androidx.core.net.TrafficStatsCompat.untagDatagramSocket
- ... and 260 more (all in gaps.json)

## Android classes the runtime lacks

- android.app.slice.SliceItem (76)
- android.app.slice.Slice$Builder (70)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.location.GnssStatus (15)
- android.media.browse.MediaBrowser (13)
- android.app.assist.AssistStructure$ViewNode (12)
- android.media.RemoteControlClient (12)
- android.app.slice.SliceSpec (10)
- android.service.autofill.Dataset$Builder (10)
- android.view.WindowInsetsAnimationController (10)
- android.location.GpsSatellite (9)
- android.service.autofill.FillResponse$Builder (9)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.app.slice.Slice (7)
- android.service.autofill.Presentations$Builder (7)
- android.service.autofill.AutofillService (6)
- android.service.credentials.BeginGetCredentialResponse$Builder (6)
- android.service.credentials.CredentialProviderService (6)
- android.credentials.CreateCredentialRequest$Builder (5)
- android.credentials.CredentialManager (5)
- android.credentials.CredentialOption (5)
- android.graphics.RegionIterator (5)
- android.service.credentials.BeginGetCredentialOption (5)
- android.service.credentials.CallingAppInfo (5)
- android.app.SharedElementCallback (4)
- android.app.assist.AssistStructure (4)
- android.credentials.CreateCredentialException (4)
- android.credentials.CredentialOption$Builder (4)
- android.credentials.GetCredentialException (4)
- android.credentials.GetCredentialRequest$Builder (4)
- android.credentials.PrepareGetCredentialResponse (4)
- android.location.GpsStatus (4)
- android.service.credentials.BeginCreateCredentialRequest (4)
- android.service.credentials.BeginCreateCredentialResponse$Builder (4)
- android.service.credentials.BeginGetCredentialRequest$Builder (4)
- android.service.credentials.BeginGetCredentialResponse (4)
- android.text.DynamicLayout (4)
- android.text.method.SingleLineTransformationMethod (4)
- ... and 56 more (all in gaps.json)

## Java parts missing on iPhone

- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- NO HELPER  java/math/BigInteger.longValueExact()J  x1
- NO HELPER  java/security/cert/CertPathValidatorException.<init>(Ljava/lang/String;Ljava/lang/Throwable;Ljava/security/cert/CertPath;ILjava/security/cert/CertPathValidatorException$Reason;)V  x2
- NO HELPER  java/security/cert/PKIXCertPathChecker.check(Ljava/security/cert/Certificate;)V  x1
- class not in rt  java/lang/instrument/Instrumentation  x1
- class not in rt  java/security/cert/Extension  x3
- class not in rt  java/security/cert/PKIXRevocationChecker  x1
- class not in rt  javax/naming/NameClassPair  x1
- class not in rt  javax/naming/NamingEnumeration  x12
- class not in rt  javax/naming/NamingException  x1
- class not in rt  javax/naming/directory/Attribute  x6
- class not in rt  javax/naming/directory/Attributes  x6
- class not in rt  javax/naming/directory/DirContext  x14
- class not in rt  javax/naming/directory/InitialDirContext  x5
- class not in rt  javax/naming/directory/SearchControls  x8
- class not in rt  javax/naming/directory/SearchResult  x2

## Google Play services

| Feature | On iPhone | Developer setup |
|---|---|---|
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |

## Native libraries

- `libaes.so`
- `libargon2.so`

```
libaes.so: code 74 KB, data 19 KB, 59 pointers, 72 exports, ADRP re-aimed 144, canary loads 0, thread pointer stubs 17, unwind table fixes 0
  note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 1
libargon2.so: code 29 KB, data 18 KB, 54 pointers, 58 exports, ADRP re-aimed 66, canary loads 0, thread pointer stubs 22, unwind table fixes 0
  note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 1
imports: 20 bound (11 shim), 0 missing
```

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: KeePassDX | package com.kunzisoft.keepass.libre | version 4.6.3 | sdk 19-36
converter: ea1452c1e1 | 2026-12-29 20:26 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52606174684
summary: 0 Android parts called but not translated; 2 native libraries; 99.2% of Android uses covered
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.app.slice.Slice.getItems()
  android.app.slice.Slice$Builder.<init>
  android.app.slice.Slice$Builder.<init>
  android.app.slice.Slice$Builder.addAction()
  android.app.slice.Slice$Builder.addHints()
  android.app.slice.Slice$Builder.addIcon()
  android.app.slice.Slice$Builder.addLong()
  android.app.slice.Slice$Builder.addText()
  android.app.slice.Slice$Builder.build()
  android.app.slice.SliceItem.getAction()
  android.app.slice.SliceItem.getIcon()
  android.app.slice.SliceItem.getLong()
  android.app.slice.SliceItem.getText()
  android.app.slice.SliceItem.hasHint()
  android.app.slice.SliceSpec.<init>
  android.graphics.Region.<init>
  android.app.Activity.requestDragAndDropPermissions()
  android.app.slice.Slice$Builder.addInt()
  android.content.ClipData.newIntent()
  android.graphics.RegionIterator.next()
  android.graphics.drawable.Drawable.createFromXmlInner()
  android.location.GpsStatus.getSatellites()
  android.media.RemoteControlClient.setPlaybackState()
  android.service.autofill.InlinePresentation.<init>
  android.view.ViewParent.requestSendAccessibilityEvent()
  android.app.Fragment.getTargetFragment()
  android.app.slice.Slice.getSpec()
  android.app.slice.SliceSpec.getType()
  android.content.ClipData$Item.getHtmlText()
  android.content.Context.checkCallingOrSelfUriPermission()
  android.content.Intent.getParcelableArrayExtra()
  android.content.res.Resources.parseBundleExtra()
  android.credentials.CreateCredentialException.<init>
  android.credentials.GetCredentialException.<init>
  android.graphics.Color.convert()
  android.graphics.RegionIterator.<init>
  android.location.GpsSatellite.getPrn()
  android.media.RemoteControlClient$MetadataEditor.putLong()
  android.os.Parcel.readSerializable()
  android.os.ParcelFileDescriptor.fromDatagramSocket()
  ... and 260 more
missing-classes:
  android.app.slice.SliceItem (76)
  android.app.slice.Slice$Builder (70)
  android.media.RemoteControlClient$MetadataEditor (18)
  android.location.GnssStatus (15)
  android.media.browse.MediaBrowser (13)
  android.app.assist.AssistStructure$ViewNode (12)
  android.media.RemoteControlClient (12)
  android.app.slice.SliceSpec (10)
  android.service.autofill.Dataset$Builder (10)
  android.view.WindowInsetsAnimationController (10)
  android.location.GpsSatellite (9)
  android.service.autofill.FillResponse$Builder (9)
  android.service.media.MediaBrowserService (9)
  android.view.FrameMetrics (9)
  android.app.AppComponentFactory (7)
  android.app.slice.Slice (7)
  android.service.autofill.Presentations$Builder (7)
  android.service.autofill.AutofillService (6)
  android.service.credentials.BeginGetCredentialResponse$Builder (6)
  android.service.credentials.CredentialProviderService (6)
  android.credentials.CreateCredentialRequest$Builder (5)
  android.credentials.CredentialManager (5)
  android.credentials.CredentialOption (5)
  android.graphics.RegionIterator (5)
  android.service.credentials.BeginGetCredentialOption (5)
  android.service.credentials.CallingAppInfo (5)
  android.app.SharedElementCallback (4)
  android.app.assist.AssistStructure (4)
  android.credentials.CreateCredentialException (4)
  android.credentials.CredentialOption$Builder (4)
  ... and 66 more
java:
  backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
  NO HELPER  java/math/BigInteger.longValueExact()J  x1
  NO HELPER  java/security/cert/CertPathValidatorException.<init>(Ljava/lang/String;Ljava/lang/Throwable;Ljava/security/cert/CertPath;ILjava/security/cert/CertPathValidatorException$Reason;)V  x2
  NO HELPER  java/security/cert/PKIXCertPathChecker.check(Ljava/security/cert/Certificate;)V  x1
  class not in rt  java/lang/instrument/Instrumentation  x1
  class not in rt  java/security/cert/Extension  x3
  class not in rt  java/security/cert/PKIXRevocationChecker  x1
  class not in rt  javax/naming/NameClassPair  x1
  class not in rt  javax/naming/NamingEnumeration  x12
  class not in rt  javax/naming/NamingException  x1
  class not in rt  javax/naming/directory/Attribute  x6
  class not in rt  javax/naming/directory/Attributes  x6
  class not in rt  javax/naming/directory/DirContext  x14
  class not in rt  javax/naming/directory/InitialDirContext  x5
  class not in rt  javax/naming/directory/SearchControls  x8
  class not in rt  javax/naming/directory/SearchResult  x2
native:
  libaes.so
  libargon2.so
iphone-parts:
  Keyboard
  Share target
kept-to-apple:
  Autofill service
end
```
