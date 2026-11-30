import UIKit
import WebKit

/// Demo: the game picture sits in the upper part of the screen (letterboxed, with bars around it); the overlay covers
/// the whole screen. TC_MODE=web (default) shows a test page in a WKWebView; TC_MODE=engine shows a mock engine view.
final class ViewController: UIViewController, WKScriptMessageHandler {
    let mode = (Bundle.main.object(forInfoDictionaryKey: "TCMode") as? String) ?? ProcessInfo.processInfo.environment["TC_MODE"] ?? "web"
    var web: WKWebView?
    var game: EngineGameView?
    var overlay: TCOverlayView!
    let padButton = UIButton(type: .system)

    func layoutPath() -> String? {
        let name = ProcessInfo.processInfo.environment["TC_LAYOUT"] ?? "demo"
        return Bundle.main.path(forResource: name, ofType: "json")
    }

    override func viewDidLoad() {
        super.viewDidLoad()
        view.backgroundColor = UIColor(white: 0.03, alpha: 1)
        if mode == "engine" {
            let g = EngineGameView(frame: .zero); game = g; view.addSubview(g)
            let cb = TCEngineCallbacks(
                ctx: Unmanaged.passUnretained(g).toOpaque(),
                key: { ctx, vk, down in Unmanaged<EngineGameView>.fromOpaque(ctx!).takeUnretainedValue().key(Int(vk), down) },
                mouse: { ctx, b, down, x, y in Unmanaged<EngineGameView>.fromOpaque(ctx!).takeUnretainedValue().mouse(Int(b), down, CGFloat(x), CGFloat(y)) },
                move: { ctx, x, y in Unmanaged<EngineGameView>.fromOpaque(ctx!).takeUnretainedValue().move(CGFloat(x), CGFloat(y)) })
            overlay = TCEngineAttach(view, layoutPath(), cb)
            overlay.gameView = g
            overlay.gameSize = CGSize(width: 320, height: 240)
        } else {
            let conf = WKWebViewConfiguration()
            conf.userContentController.add(self, name: "tclog")
            let w = WKWebView(frame: .zero, configuration: conf); web = w
            w.isOpaque = false; w.backgroundColor = .black; w.scrollView.isScrollEnabled = false
            view.addSubview(w)
            overlay = TCWebAttach(w, layoutPath())
            let html = (Bundle.main.path(forResource: "test", ofType: "html")).flatMap { try? String(contentsOfFile: $0) } ?? "<h1>test.html missing</h1>"
            w.loadHTMLString(html, baseURL: nil)
        }
        overlay.onVisibilityChange = { hidden in NSLog("TCDEMO controls hidden=%d", hidden ? 1 : 0) }
        // stands in for "a game controller was used" (the Simulator has no real controller)
        padButton.setTitle("pad", for: .normal)
        padButton.accessibilityLabel = "SimulatePad"
        padButton.addTarget(self, action: #selector(simPad), for: .touchUpInside)
        padButton.backgroundColor = UIColor(white: 0.2, alpha: 0.8); padButton.layer.cornerRadius = 8
        view.addSubview(padButton)
    }

    override func viewDidAppear(_ animated: Bool) {
        super.viewDidAppear(animated)
        // test hook: Info.plist TCOrient = landscape turns the demo sideways (for the landscape screenshot)
        if #available(iOS 16.0, *), (Bundle.main.object(forInfoDictionaryKey: "TCOrient") as? String) == "landscape", let ws = view.window?.windowScene {
            ws.requestGeometryUpdate(.iOS(interfaceOrientations: .landscapeRight)) { e in NSLog("TCDEMO rotate error %@", "\(e)") }
        }
    }

    @objc func simPad() { overlay.noteControllerUsed() }

    override func viewDidLayoutSubviews() {
        super.viewDidLayoutSubviews()
        let sa = view.safeAreaInsets
        let region = CGRect(x: 0, y: sa.top, width: view.bounds.width, height: view.bounds.height * 0.58 - sa.top)
        if let w = web { w.frame = region.insetBy(dx: 0, dy: 0) }
        if let g = game {
            let h = min(region.height, region.width * 3 / 4), wd = h * 4 / 3
            g.frame = CGRect(x: region.midX - wd / 2, y: region.midY - h / 2, width: wd, height: h)   // 4:3 with bars
        }
        padButton.frame = CGRect(x: view.bounds.width - 56 - max(sa.right, 8), y: region.maxY + 6, width: 48, height: 28)
        view.bringSubviewToFront(overlay); view.bringSubviewToFront(padButton)
    }

    func userContentController(_ c: WKUserContentController, didReceive m: WKScriptMessage) { NSLog("TCWEB %@", "\(m.body)") }
}
