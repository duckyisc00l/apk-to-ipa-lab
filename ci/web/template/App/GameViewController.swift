import UIKit
import WebKit

/// Full-screen web view that runs the APK's own web files from the app bundle.
final class GameViewController: UIViewController, WKNavigationDelegate, WKUIDelegate {
    private var webView: WKWebView!
    private let bridge = NativeBridge()
    private var lastInsets = UIEdgeInsets(top: -1, left: 0, bottom: -1, right: 0)

    override func loadView() {
        let config = WKWebViewConfiguration()
        config.setURLSchemeHandler(LocalSchemeHandler(), forURLScheme: LocalSchemeHandler.scheme)
        config.mediaTypesRequiringUserActionForPlayback = []
        config.allowsInlineMediaPlayback = true
        config.websiteDataStore = .default()
        config.userContentController.addScriptMessageHandler(bridge, contentWorld: .page, name: "native")
        // Apps that never load cordova.js (Capacitor, plain HTML5) still get the bridge this way.
        if !LocalSchemeHandler.isCordova {
            config.userContentController.addUserScript(WKUserScript(source: BridgeScript.common,
                                                                    injectionTime: .atDocumentStart,
                                                                    forMainFrameOnly: true))
        }
        if Self.offline {   // the converter's offline setting: the page sees no network (navigator.onLine is false)
            config.userContentController.addUserScript(WKUserScript(source: Self.offlineScript, injectionTime: .atDocumentStart, forMainFrameOnly: false))
        }
        webView = WKWebView(frame: .zero, configuration: config)
        webView.isOpaque = false
        webView.backgroundColor = .black
        webView.scrollView.backgroundColor = .black
        webView.scrollView.isScrollEnabled = false
        webView.scrollView.bounces = false
        webView.scrollView.contentInsetAdjustmentBehavior = .never
        webView.allowsLinkPreview = false
        if #available(iOS 16.4, *) { webView.isInspectable = true }
        webView.navigationDelegate = self
        webView.uiDelegate = self
        bridge.presenter = self
        view = webView
    }

    override func viewDidLoad() {
        super.viewDidLoad()
        guard Self.offline else { webView.load(URLRequest(url: LocalSchemeHandler.startURL)); return }
        // Offline (Info.plist LabOffline, the converter's setting): as a phone in airplane mode, nothing from the internet
        // loads (pages, scripts, pictures, fetch and XHR, web sockets); the game's own files and the device itself still do.
        // Licence and sign-in checks fail as they would with no network; nothing is faked.
        WKContentRuleListStore.default().compileContentRuleList(forIdentifier: "lab-offline", encodedContentRuleList: Self.offlineRules) { [weak self] list, error in
            guard let self = self else { return }
            if let list = list { self.webView.configuration.userContentController.add(list) }
            else { NSLog("offline: rule list failed: \(String(describing: error))") }
            self.webView.load(URLRequest(url: LocalSchemeHandler.startURL))
        }
    }

    static let offline = (Bundle.main.object(forInfoDictionaryKey: "LabOffline") as? Bool) ?? false
    // WebKit's rule filters have no "a|b", so each scheme and host has its own line
    static let offlineRules = """
    [{"trigger": {"url-filter": "^https?://"}, "action": {"type": "block"}},
     {"trigger": {"url-filter": "^wss?://"}, "action": {"type": "block"}},
     {"trigger": {"url-filter": "^https?://localhost[:/]"}, "action": {"type": "ignore-previous-rules"}},
     {"trigger": {"url-filter": "^wss?://localhost[:/]"}, "action": {"type": "ignore-previous-rules"}},
     {"trigger": {"url-filter": "^https?://127[.]0[.]0[.]1[:/]"}, "action": {"type": "ignore-previous-rules"}},
     {"trigger": {"url-filter": "^wss?://127[.]0[.]0[.]1[:/]"}, "action": {"type": "ignore-previous-rules"}}]
    """
    static let offlineScript = """
    try { Object.defineProperty(Navigator.prototype, 'onLine', { get: function () { return false; }, configurable: true }); } catch (e) {}
    """

    override var prefersStatusBarHidden: Bool { true }
    override var prefersHomeIndicatorAutoHidden: Bool { true }

    override func viewDidLayoutSubviews() {
        super.viewDidLayoutSubviews()
        sendInsets()
    }

    override func viewSafeAreaInsetsDidChange() {
        super.viewSafeAreaInsetsDidChange()
        sendInsets()
    }

    private func sendInsets(force: Bool = false) {
        let i = view.safeAreaInsets
        guard force || i != lastInsets else { return }
        lastInsets = i
        webView.evaluateJavaScript("window.__safeInsets && window.__safeInsets(\(i.top),\(i.bottom),\(i.left),\(i.right))")
    }

    // MARK: navigation

    func webView(_ webView: WKWebView, didFinish navigation: WKNavigation!) { sendInsets(force: true) }

    func webView(_ webView: WKWebView, decidePolicyFor action: WKNavigationAction,
                 decisionHandler: @escaping (WKNavigationActionPolicy) -> Void) {
        guard let url = action.request.url, let scheme = url.scheme?.lowercased() else { return decisionHandler(.allow) }
        if ["http", "https", "mailto", "tel"].contains(scheme) && action.targetFrame?.isMainFrame != false {
            UIApplication.shared.open(url)
            return decisionHandler(.cancel)
        }
        decisionHandler(.allow)
    }

    func webViewWebContentProcessDidTerminate(_ webView: WKWebView) { webView.reload() }

    func webView(_ webView: WKWebView, createWebViewWith configuration: WKWebViewConfiguration,
                 for navigationAction: WKNavigationAction, windowFeatures: WKWindowFeatures) -> WKWebView? {
        if let url = navigationAction.request.url { UIApplication.shared.open(url) }
        return nil
    }

    func webView(_ webView: WKWebView, runJavaScriptAlertPanelWithMessage message: String,
                 initiatedByFrame frame: WKFrameInfo, completionHandler: @escaping () -> Void) {
        let a = UIAlertController(title: nil, message: message, preferredStyle: .alert)
        a.addAction(UIAlertAction(title: "OK", style: .default) { _ in completionHandler() })
        present(a, animated: true)
    }

    func webView(_ webView: WKWebView, runJavaScriptConfirmPanelWithMessage message: String,
                 initiatedByFrame frame: WKFrameInfo, completionHandler: @escaping (Bool) -> Void) {
        let a = UIAlertController(title: nil, message: message, preferredStyle: .alert)
        a.addAction(UIAlertAction(title: "Cancel", style: .cancel) { _ in completionHandler(false) })
        a.addAction(UIAlertAction(title: "OK", style: .default) { _ in completionHandler(true) })
        present(a, animated: true)
    }
}
