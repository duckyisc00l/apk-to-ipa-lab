SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 12000` -> ok
- `shot 0-start` -> saved 0-start.png
- `wait 2000` -> ok
- `wait 2000` -> ok
- `shot 1-after-scroll` -> saved 1-after-scroll.png
- `tapxy 50% 50%` -> ok
- `wait 4000` -> ok
- `shot 2-after-tap` -> saved 2-after-tap.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.view.View.setRenderEffect()
- android.widget.TextView.getJustificationMode()
- android.widget.TextView.getShowSoftInputOnFocus()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 7 views measured
- one-view relayout: 0.05 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.lesspass.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/SoLoader: Initializing SoLoader: 0
W/SoLoader: Recording new base apk path: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
Previously recorded 0 base apk paths.
I/SoLoader: Preparing SO source: DirectorySoSource[root = /vendor/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectApkSoSource[root = [/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk!/lib/arm64-v8a]]
I/SoLoader: Preparing SO source: ApplicationSoSource[DirectorySoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle flags = 0]]
I/SoLoader: init finish: 4 SO sources prepared
W/SoLoader: SoLoader initialized: 8
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
W/unknown:BridgelessReact: ReactHost{0}.startSurface(surfaceId = 0): Schedule
W/unknown:BridgelessReact: ReactHost{0}.attachSurface(surfaceId = 0)
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Start
W/unknown:BridgelessReact: ReactHost{0}.getJSBundleLoader()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactContext(): Creating BridgelessReactContext
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Creating ReactInstance
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/unknown:BridgelessReact: ReactHost{0}.onHostResume(activity)
W/unknown:BridgelessReact: ReactContext.onHostResume()
V/RNKeychainManager: warming up started at 234123397388
D/RNKeychainManager: Probe cipher storage: FacebookConceal
D/RNKeychainManager: Probe cipher storage: KeystoreAESCBC
D/RNKeychainManager: Probe cipher storage: KeystoreRSAECB
D/RNKeychainManager: Probe cipher storage: KeystoreAESGCM_NoAuth
D/RNKeychainManager: Probe cipher storage: KeystoreAESGCM
D/RNKeychainManager: Selected storage: KeystoreAESGCM_NoAuth
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Loading JS Bundle
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Calling DevSupportManagerBase.onNewReactContextCreated(reactContext)
W/unknown:BridgelessReact: ReactHost{0}.startSurface(surfaceId = 0): Execute
W/unknown:BridgelessReact: ReactContext.onHostResume()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Executing ReactInstanceEventListeners
E/RNKeychainManager: warming up failed!
java.security.NoSuchAlgorithmException: no such algorithm: AES for provider AndroidKeyStore
	at java.base/sun.security.jca.GetInstance.getService(GetInstance.java:87)
	at java.base/javax.crypto.JceSecurity.getInstance(JceSecurity.java:133)
	at java.base/javax.crypto.SecretKeyFactory.getInstance(SecretKeyFactory.java:208)
	at com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm.getKeyInfo(Unknown Source)
	at com.oblador.keychain.cipherStorage.CipherStorageBase.getSecurityLevel(Unknown Source)
	at com.oblador.keychain.cipherStorage.CipherStorageBase.validateKeySecurityLevel(Unknown Source)
	at com.oblador.keychain.cipherStorage.CipherStorageBase.generateKeyAndStoreUnderAlias(Unknown Source)
	at com.oblador.keychain.KeychainModule.internalWarmingBestCipher(Unknown Source)
	at com.oblador.keychain.KeychainModule.access$internalWarmingBestCipher(Unknown Source)
	at com.oblador.keychain.KeychainModule$Companion.withWarming$lambda$0(Unknown Source)
	at com.oblador.keychain.KeychainModule$Companion.$r8$lambda$5jfOylZeVfoluObn_eMemGSJLKA(Unknown Source)
	at com.oblador.keychain.KeychainModule$Companion$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.LayoutShadowNode
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.SearchBarManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenFooterManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewShadowNode
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenContainerViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ModalScreenViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenStackHeaderSubviewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenStackViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenStackHeaderConfigViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenContentWrapperManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewShadowNode
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.ReactModalHostManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageShadowNode
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ProgressBarShadowNode
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextShadowNode
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.view.ReactViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager$ReactSwitchShadowNode
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactVirtualTextViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactVirtualTextShadowNode
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactRawTextManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactRawTextShadowNode
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputShadowNode
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.gesturehandler.react.RNGestureHandlerRootViewManager
V/AsyncStorageExpoMigration: No scoped database found
droid-missing: android.view.View.setRenderEffect()
droid-missing: android.widget.TextView.getJustificationMode()
droid: focus com.facebook.react.views.textinput.ReactEditText{5ee2b6f9 id 2a}
droid-missing: android.widget.TextView.getShowSoftInputOnFocus()
D/ProfileInstaller: Installing profile for com.lesspass.android
```
