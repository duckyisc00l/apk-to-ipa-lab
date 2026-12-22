# Android-lite: ImageToolbox

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 1072 files in the APK, 0 under names that start with a dot
own APK kept for native code: 33M
dex2jar: 3 dex files -> 20870 classes
ctorfix: 623 interface-method calls fixed in 288 classes
ctorfix: 18 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: 2868 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 16398 shared return tails copied onto their paths in 2434 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 822 with too small a max stack, 2554 new arrays given a slot of their own
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 2871 constructors put back in 2796 classes
app classes: 21175 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 63; native methods with no stand-in: 776
compat: 44 missing methods rewritten, 4 without helper, 14 classes absent from the rt
java resources: 170 files from the APK added to app.jar
coverage: 98.8% (48193 of 48796 framework uses), 89 missing classes, 117 missing members
type limit: already in MobiVM's compiler
sootcheck: 21612 classes, 95079 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.pdf.models.FormWidgetInfo (46)
- android.graphics.pdf.PdfRenderer$Page (39)
- android.graphics.pdf.PdfRenderer (28)
- android.graphics.pdf.PdfRendererPreV$Page (23)
- android.media.MediaDrm (18)
- android.view.textclassifier.TextClassification (17)
- android.graphics.Movie (12)
- android.app.RemoteAction (11)
- android.view.RoundedCorner (11)
- android.graphics.pdf.component.PdfPagePathObject (10)
- android.graphics.pdf.models.selection.SelectionBoundary (10)
- android.widget.Magnifier (10)
- android.graphics.pdf.PdfRendererPreV (7)
- android.media.ImageWriter (7)
- android.widget.Magnifier$Builder (7)
- android.graphics.pdf.LoadParams$Builder (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.graphics.RuntimeShader (5)
- android.graphics.pdf.models.FormEditRecord$Builder (5)
- android.graphics.pdf.models.selection.PageSelection (5)
- android.view.textclassifier.TextClassifier (5)
verify: stack sizes recomputed in 5 classes
stack sizes recomputed in 5 classes; verify: 0 of 95079 app methods have code the JVM cannot map
lx: translated and assembled on Linux (254M for both iPhone and Simulator)
autostub: 110 classes generated (107 overrides inherited from the runtime), 114 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (java.lang.ClassValue, java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- E/ComposeInternal: Error was captured in composition.
- droid-crash: layout: java.lang.UnsatisfiedLinkError: no dotlottie_player in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- tap 'The app hit an error (layout):' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 13 views measured
- one-view relayout: 0.09 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 14.3 ms, worst 14.3 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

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
D/Providers: NEW [3]: SunJSSE - Sun JSSE provider(PKCS12, SunX509/PKIX key/trust factories, SSLv3/TLSv1/TLSv1.1/TLSv1.2/TLSv1.3/DTLSv1.0/DTLSv1.2)
D/Providers: NEW [4]: SunJCE - SunJCE Provider (implements RSA, DES, Triple DES, AES, Blowfish, ARCFOUR, RC2, PBE, Diffie-Hellman, HMAC, ChaCha20, DHKEM, and ML-KEM)
D/Providers: NEW [5]: SunJGSS - Sun (Kerberos v5, SPNEGO)
D/Providers: NEW [6]: SunSASL - Sun SASL provider(implements client mechanisms for: DIGEST-MD5, EXTERNAL, PLAIN, CRAM-MD5, NTLM; server mechanisms for: DIGEST-MD5, CRAM-MD5, NTLM)
D/Providers: NEW [7]: XMLDSig - XMLDSig (DOM XMLSignatureFactory; DOM KeyInfoFactory; C14N 1.0, C14N 1.1, Exclusive C14N, Base64, Enveloped, XPath, XPath2, XSLT TransformServices)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- layout: java.lang.UnsatisfiedLinkError: no dotlottie_player in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
