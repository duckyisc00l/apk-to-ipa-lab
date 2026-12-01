import SwiftUI
import UIKit

// Sticker packs bundled in App/Packs (contents.json + one folder per pack),
// sent to WhatsApp the same way WhatsApp's official iOS sticker sample does:
// pack JSON on the pasteboard, then open whatsapp://stickerPack.

struct PackSticker: Decodable { let image_file: String; let emojis: [String] }
struct Pack: Decodable, Identifiable {
    let identifier: String
    let name: String
    let publisher: String
    let tray_image_file: String
    let stickers: [PackSticker]
    var id: String { identifier }
}
struct Contents: Decodable { let sticker_packs: [Pack] }

enum Packs {
    static let root = Bundle.main.resourceURL!.appendingPathComponent("Packs")
    static func load() -> [Pack] {
        guard let d = try? Data(contentsOf: root.appendingPathComponent("contents.json")),
              let c = try? JSONDecoder().decode(Contents.self, from: d) else { return [] }
        return c.sticker_packs
    }
    static func url(_ pack: Pack, _ file: String) -> URL {
        root.appendingPathComponent(pack.identifier).appendingPathComponent(file)
    }
    static func image(_ pack: Pack, _ file: String) -> UIImage? {
        UIImage(contentsOfFile: url(pack, file).path)
    }

    static let whatsApp = URL(string: "whatsapp://stickerPack")!
    static var whatsAppInstalled: Bool { UIApplication.shared.canOpenURL(whatsApp) }

    /// Returns nil on success, or an error message.
    static func sendToWhatsApp(_ pack: Pack) -> String? {
        guard whatsAppInstalled else { return "WhatsApp isn't installed on this iPhone." }
        do {
            let tray = try Data(contentsOf: url(pack, pack.tray_image_file))
            var stickers: [[String: Any]] = []
            for s in pack.stickers {
                let d = try Data(contentsOf: url(pack, s.image_file))
                stickers.append(["image_data": d.base64EncodedString(), "emojis": s.emojis])
            }
            let json: [String: Any] = [
                "identifier": "claude_" + pack.identifier.replacingOccurrences(of: "-", with: "_"),
                "name": pack.name,
                "publisher": pack.publisher,
                "tray_image": tray.base64EncodedString(),
                "animated_sticker_pack": false,
                "stickers": stickers,
            ]
            let data = try JSONSerialization.data(withJSONObject: json)
            UIPasteboard.general.setItems(
                [["net.whatsapp.third-party.sticker-pack": data]],
                options: [.localOnly: true, .expirationDate: Date(timeIntervalSinceNow: 60)])
            UIApplication.shared.open(whatsApp)
            return nil
        } catch {
            return "Couldn't read this pack: \(error.localizedDescription)"
        }
    }
}

@main
struct StickersApp: App {
    var body: some Scene { WindowGroup { PackList() } }
}

struct PackList: View {
    let packs = Packs.load()
    @State private var message: String?

    var body: some View {
        NavigationView {
            List(packs) { pack in
                NavigationLink(destination: PackDetail(pack: pack, message: $message)) {
                    HStack(spacing: 12) {
                        if let t = Packs.image(pack, pack.tray_image_file) {
                            Image(uiImage: t).interpolation(.none).resizable().frame(width: 48, height: 48)
                        }
                        VStack(alignment: .leading) {
                            Text(pack.name).font(.headline)
                            Text("\(pack.stickers.count) stickers").font(.subheadline).foregroundColor(.secondary)
                        }
                        Spacer()
                        Button("Add") { message = Packs.sendToWhatsApp(pack) }
                            .buttonStyle(.borderedProminent).tint(.green)
                    }
                    .padding(.vertical, 4)
                }
            }
            .navigationTitle("Claude Stickers")
        }
        .navigationViewStyle(.stack)
        .alert(message ?? "", isPresented: Binding(get: { message != nil }, set: { if !$0 { message = nil } })) {
            Button("OK", role: .cancel) {}
        }
    }
}

struct PackDetail: View {
    let pack: Pack
    @Binding var message: String?
    private let cols = [GridItem(.adaptive(minimum: 96), spacing: 8)]

    var body: some View {
        ScrollView {
            LazyVGrid(columns: cols, spacing: 8) {
                ForEach(pack.stickers, id: \.image_file) { s in
                    if let img = Packs.image(pack, s.image_file) {
                        Image(uiImage: img).interpolation(.none).resizable().aspectRatio(1, contentMode: .fit)
                    }
                }
            }
            .padding()
        }
        .navigationTitle(pack.name)
        .safeAreaInset(edge: .bottom) {
            Button { message = Packs.sendToWhatsApp(pack) } label: {
                Text("Add to WhatsApp").font(.headline).frame(maxWidth: .infinity).padding(.vertical, 6)
            }
            .buttonStyle(.borderedProminent).tint(.green).padding()
            .background(.bar)
        }
    }
}
