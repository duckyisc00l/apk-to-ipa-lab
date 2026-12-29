# Android-lite: wImageToolbox

android.jar: /tmp/android-34.jar
assets: 1072 files in the APK, 0 under names that start with a dot
own APK kept for native code: 33M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 20870 classes
ctorfix: 623 interface-method calls fixed in 288 classes
ctorfix: 18 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: 2868 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 16398 shared return tails copied onto their paths in 2434 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 822 with too small a max stack, 2554 new arrays given a slot of their own
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 2871 constructors put back in 2796 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 21175 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 63; native methods with no stand-in: 776
compat: 44 missing methods rewritten, 4 without helper, 14 classes absent from the rt
java resources: 170 files from the APK added to app.jar
coverage: 99.2% (48198 of 48595 framework uses), 65 missing classes, 94 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.pdf.PdfRenderer (24)
- android.graphics.pdf.PdfRenderer$Page (19)
- android.media.MediaDrm (18)
- android.view.textclassifier.TextClassification (17)
- android.graphics.Movie (12)
- android.app.RemoteAction (11)
- android.view.RoundedCorner (11)
- android.widget.Magnifier (10)
- android.media.ImageWriter (7)
- android.widget.Magnifier$Builder (7)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.graphics.RuntimeShader (5)
- android.view.textclassifier.TextClassifier (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.graphics.PathDashPathEffect (4)
- android.graphics.PathDashPathEffect$Style (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.service.quicksettings.TileService (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
- android.view.textclassifier.TextSelection (4)
verify: stack sizes recomputed in 5 classes
stack sizes recomputed in 5 classes; verify: 0 of 95079 app methods have code the JVM cannot map
autostub: 82 classes generated (98 overrides inherited from the runtime), 91 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (java.lang.ClassValue, java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.database.MergeCursor.<init>
- android.database.MergeCursor.getCount()

## Exploring (taps on the app's screens)
- tap 'Attention' -> the screen changed
- tap 'reason of checking if there' -> opened MediaPickerActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 14 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 196.7 ms, worst 196.7 ms over 2 taps
- frame rate after taps: 57.3 fps (8 of 180 frames dropped)

## Notes (system actions)
- vibrate 10
- vibrate 10
- vibrate 10

## Log (last 200 lines)
```
droid: start ru.tech.imageresizershrinker density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/Current Process: ru.tech.imageresizershrinker
D/Current packageName: ru.tech.imageresizershrinker
D/Providers: OLD [0]: SUN - SUN (DSA key/parameter generation; DSA signing; SHA-1, MD5 digests; SecureRandom; X.509 certificates; PKCS12, JKS & DKS keystores; PKIX CertPathValidator; PKIX CertPathBuilder; LDAP, Collection CertStores, JavaPolicy Policy; JavaLoginConfig Configuration)
D/Providers: OLD [1]: SunRsaSign - Sun RSA signature provider
D/Providers: OLD [2]: SunEC - Sun Elliptic Curve provider
D/Providers: OLD [3]: SunJSSE - Sun JSSE provider(PKCS12, SunX509/PKIX key/trust factories, SSLv3/TLSv1/TLSv1.1/TLSv1.2/TLSv1.3/DTLSv1.0/DTLSv1.2)
D/Providers: OLD [4]: SunJCE - SunJCE Provider (implements RSA, DES, Triple DES, AES, Blowfish, ARCFOUR, RC2, PBE, Diffie-Hellman, HMAC, ChaCha20, DHKEM, and ML-KEM)
D/Providers: OLD [5]: SunJGSS - Sun (Kerberos v5, SPNEGO)
D/Providers: OLD [6]: SunSASL - Sun SASL provider(implements client mechanisms for: DIGEST-MD5, EXTERNAL, PLAIN, CRAM-MD5, NTLM; server mechanisms for: DIGEST-MD5, CRAM-MD5, NTLM)
D/Providers: OLD [7]: XMLDSig - XMLDSig (DOM XMLSignatureFactory; DOM KeyInfoFactory; C14N 1.0, C14N 1.1, Exclusive C14N, Base64, Enveloped, XPath, XPath2, XSLT TransformServices)
D/Providers: OLD [8]: SunPCSC - Sun PC/SC provider
D/Providers: OLD [9]: JdkLDAP - JdkLDAP Provider (implements LDAP CertStore)
D/Providers: OLD [10]: JdkSASL - JDK SASL provider(implements client and server mechanisms for GSSAPI)
D/Providers: OLD [11]: SunPKCS11 - Unconfigured and unusable PKCS11 provider
D/Providers: OLD [12]: BC - BouncyCastle Security Provider v1.79
D/Providers: OLD [13]: AndroidKeyStore - Android key store (lab runtime)
D/Providers: NEW [0]: SUN - SUN (DSA key/parameter generation; DSA signing; SHA-1, MD5 digests; SecureRandom; X.509 certificates; PKCS12, JKS & DKS keystores; PKIX CertPathValidator; PKIX CertPathBuilder; LDAP, Collection CertStores, JavaPolicy Policy; JavaLoginConfig Configuration)
D/Providers: NEW [1]: SunRsaSign - Sun RSA signature provider
D/Providers: NEW [2]: SunEC - Sun Elliptic Curve provider

## Not covered yet: Android parts the app called while running (calls)
- android.database.MergeCursor.getCount() (1)
- android.database.MergeCursor.<init> (1)
