import UIKit

/// A stand-in for an engine runner: a 320x240 world drawn letterboxed. Receives plain Windows/GameMaker key codes and
/// GameMaker mouse buttons through TCEngineAttach, and draws what arrived (a square that moves, click markers at the
/// game coordinates that were reported).
final class EngineGameView: UIView {
    var px: CGFloat = 160, py: CGFloat = 120
    var held = Set<Int>()
    var marks: [(CGPoint, UIColor, String)] = []
    var lastMouse = CGPoint.zero
    var enterCount = 0
    var link: CADisplayLink?

    override init(frame: CGRect) {
        super.init(frame: frame)
        backgroundColor = UIColor(red: 0.08, green: 0.12, blue: 0.2, alpha: 1)
        link = CADisplayLink(target: self, selector: #selector(tick))
        link?.add(to: .main, forMode: .common)
    }
    required init?(coder: NSCoder) { fatalError() }

    @objc func tick() {
        let sp: CGFloat = held.contains(16) ? 3 : 1.5
        if held.contains(37) { px -= sp }
        if held.contains(39) { px += sp }
        if held.contains(38) { py -= sp }
        if held.contains(40) { py += sp }
        px = max(8, min(312, px)); py = max(8, min(232, py))
        setNeedsDisplay()
    }

    func key(_ vk: Int, _ down: Bool) {
        NSLog("TCENGINE key vk=%d down=%d", vk, down ? 1 : 0)
        if down { held.insert(vk); if vk == 13 { enterCount += 1 } } else { held.remove(vk) }
    }
    func mouse(_ b: Int, _ down: Bool, _ x: CGFloat, _ y: CGFloat) {
        NSLog("TCENGINE mouse button=%d down=%d x=%.1f y=%.1f", b, down ? 1 : 0, x, y)
        lastMouse = CGPoint(x: x, y: y)
        if down { marks.append((CGPoint(x: x, y: y), b == 2 ? .systemRed : .systemGreen, b == 2 ? "R" : "L")); if marks.count > 12 { marks.removeFirst() } }
    }
    func move(_ x: CGFloat, _ y: CGFloat) {
        lastMouse = CGPoint(x: x, y: y)
        if held.count == 0 && marks.last?.2 != "m" { /* hover only: not logged */ }
    }

    override func draw(_ rect: CGRect) {
        guard let c = UIGraphicsGetCurrentContext() else { return }
        let k = bounds.width / 320
        c.saveGState(); c.scaleBy(x: k, y: k)
        UIColor(white: 1, alpha: 0.08).setStroke()
        for i in stride(from: 0, through: 320, by: 40) { c.move(to: CGPoint(x: i, y: 0)); c.addLine(to: CGPoint(x: i, y: 240)) }
        for j in stride(from: 0, through: 240, by: 40) { c.move(to: CGPoint(x: 0, y: j)); c.addLine(to: CGPoint(x: 320, y: j)) }
        c.strokePath()
        (held.contains(32) ? UIColor.systemYellow : UIColor.systemTeal).setFill()
        c.fill(CGRect(x: px - 8, y: py - (held.contains(32) ? 14 : 8), width: 16, height: 16))
        for (p, col, s) in marks {
            col.setStroke(); c.setLineWidth(2); c.strokeEllipse(in: CGRect(x: p.x - 8, y: p.y - 8, width: 16, height: 16))
            (s as NSString).draw(at: CGPoint(x: p.x + 9, y: p.y - 6), withAttributes: [.font: UIFont.boldSystemFont(ofSize: 9), .foregroundColor: col])
        }
        let hud = "ENGINE MOCK 320x240  keys(vk): \(held.sorted())  enter x\(enterCount)  mouse: \(Int(lastMouse.x)),\(Int(lastMouse.y))"
        (hud as NSString).draw(at: CGPoint(x: 4, y: 3), withAttributes: [.font: UIFont.monospacedSystemFont(ofSize: 8, weight: .regular), .foregroundColor: UIColor.white])
        c.restoreGState()
    }
}
