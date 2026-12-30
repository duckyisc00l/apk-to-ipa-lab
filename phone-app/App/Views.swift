import SwiftUI
import UniformTypeIdentifiers

// MARK: - root

struct RootView: View {
    @EnvironmentObject var lab: Lab

    var body: some View {
        if lab.token == nil {
            SignInView()
        } else {
            NavigationStack(path: $lab.path) {
                HomeView()
                    .navigationDestination(for: UUID.self) { DetailView(id: $0) }
            }
        }
    }
}

// MARK: - sign in

struct SignInView: View {
    @EnvironmentObject var lab: Lab
    @Environment(\.openURL) private var openURL
    @State private var token = ""
    @State private var busy = false
    @State private var error: String?
    @State private var showRepo = false
    @State private var repoText = ""

    // a fine-grained token with Actions and Contents (read and write) filled in; GitHub can't pre-pick the repository
    private let tokenPage = URL(string: "https://github.com/settings/personal-access-tokens/new?name=APK%20Lab%20on%20iPhone&description=Converts%20apps%20in%20your%20own%20apk-to-ipa-lab&expires_in=90&actions=write&contents=write")!
    private let forkPage = URL(string: "https://github.com/\(Lab.defaultRepo)/fork")!

    var body: some View {
        ScrollView {
            VStack(spacing: 22) {
                AppBadge(size: 96).padding(.top, 40)
                VStack(spacing: 8) {
                    Text("APK Lab").font(.largeTitle.bold())
                    Text("Send an Android app to your converter and get an iPhone app back.")
                        .font(.body).foregroundStyle(.secondary).multilineTextAlignment(.center)
                }
                VStack(alignment: .leading, spacing: 14) {
                    Label("Sign in to GitHub once", systemImage: "key.fill").font(.headline)
                    Text("The converting happens on GitHub's Macs, so the app needs a GitHub token to start runs for you. It stays in this iPhone's Keychain.")
                        .font(.subheadline).foregroundStyle(.secondary)
                    Text("**1.** Make your own copy of the lab, if you haven't yet: tap **Create fork** on the page that opens.")
                        .font(.footnote).foregroundStyle(.secondary)
                    Button {
                        openURL(forkPage)
                    } label: {
                        Label("Make my copy on GitHub", systemImage: "square.on.square")
                    }
                    .buttonStyle(PillButtonStyle(colors: Look.grey, small: true))
                    Text("**2.** Make a token that can only reach that copy. Under **Repository access**, pick **Only select repositories** and choose your **apk-to-ipa-lab**. Actions and Contents are already set to Read and write. Tap Generate, then copy the token and paste it here.")
                        .font(.footnote).foregroundStyle(.secondary)
                    Button {
                        openURL(tokenPage)
                    } label: {
                        Label("Make a token on GitHub", systemImage: "safari")
                    }
                    .buttonStyle(PillButtonStyle(colors: Look.grey, small: true))
                    HStack {
                        SecureField("Paste your token", text: $token)
                            .textContentType(.password)
                            .autocorrectionDisabled()
                            .textInputAutocapitalization(.never)
                        Button {
                            if let s = UIPasteboard.general.string { token = s }
                        } label: { Image(systemName: "doc.on.clipboard") }
                        .accessibilityLabel("Paste")
                    }
                    .padding(14)
                    .background(RoundedRectangle(cornerRadius: 18, style: .continuous).fill(Look.field))
                    if let error {
                        Text(error).font(.footnote).foregroundStyle(.red)
                    }
                    Button {
                        Task { await go() }
                    } label: {
                        HStack {
                            if busy { ProgressView().tint(.white) }
                            Text(busy ? "Checking…" : "Sign in").bold()
                        }
                    }
                    .buttonStyle(PillButtonStyle(colors: Look.blue))
                    .disabled(busy || token.trimmingCharacters(in: .whitespaces).isEmpty)
                    DisclosureGroup("Which lab", isExpanded: $showRepo) {
                        TextField("Found for you (or type owner/repo)", text: $repoText)
                            .autocorrectionDisabled()
                            .textInputAutocapitalization(.never)
                            .font(.callout.monospaced())
                            .padding(.top, 6)
                    }
                    .font(.footnote)
                }
                .padding(22)
                .background(RoundedRectangle(cornerRadius: 30, style: .continuous).fill(Look.card))
                .overlay(RoundedRectangle(cornerRadius: 30, style: .continuous).strokeBorder(Color.white.opacity(0.07), lineWidth: 1))
            }
            .padding(.horizontal, 20)
            .padding(.bottom, 30)
        }
    }

    private func go() async {
        busy = true
        error = nil
        do {
            lab.pickLab(repoText)
            try await lab.signIn(token: token)
            token = ""
        } catch {
            self.error = error.localizedDescription
        }
        busy = false
    }
}

// MARK: - home

struct HomeView: View {
    @EnvironmentObject var lab: Lab
    @State private var link = ""
    @State private var name = ""
    @State private var folderFiles: [URL] = []
    @State private var dropping = false
    @Environment(\.scenePhase) private var scenePhase
    @State private var showOptions = false
    @State private var pickError: String?

    private static let types: [UTType] = {
        var t = ["com.android.package-archive", "com.duckyisc00l.apklab.xapk", "com.duckyisc00l.apklab.apkm",
                 "com.duckyisc00l.apklab.apks", "com.duckyisc00l.apklab.aab"].compactMap { UTType($0) }
        t += Lab.packageExtensions.compactMap { UTType(filenameExtension: $0) }
        t.append(.zip)
        return t
    }()

    private var canConvert: Bool {
        lab.incomingFile != nil || !link.trimmingCharacters(in: .whitespaces).isEmpty
    }

    var body: some View {
        ScrollView {
            VStack(spacing: 20) {
                if !lab.labReady {
                    Card { OwnLabCard() }
                }
                statusCard
                convertCard
                if lab.incomingFile == nil && !folderFiles.isEmpty { folderCard }
                if !lab.conversions.isEmpty { conversionsCard }
                Text("It's built on GitHub's Macs and comes back as an unsigned IPA for SideStore or LiveContainer.")
                    .font(.footnote).foregroundStyle(.secondary)
                    .frame(maxWidth: .infinity, alignment: .leading)
                    .padding(.horizontal, 6)
            }
            .padding(.horizontal, 18)
            .padding(.bottom, 30)
        }
        .scrollDismissesKeyboard(.interactively)
        .navigationTitle("APK Lab")
        .toolbar {
            ToolbarItem(placement: .navigationBarTrailing) {
                Button { lab.showSettings = true } label: { Image(systemName: "gearshape") }
                    .accessibilityLabel("Settings")
            }
        }
        .refreshable { await lab.refreshAll() }
        .sheet(isPresented: $lab.showSettings) { SettingsView().environmentObject(lab) }
        // drag an APK from Files (or anywhere) onto the app
        .onDrop(of: [.fileURL, .item], isTargeted: $dropping) { providers in
            guard let provider = providers.first else { return false }
            takeDrop(provider)
            return true
        }
        .overlay {
            if dropping {
                RoundedRectangle(cornerRadius: 20).strokeBorder(Color.accentColor, style: StrokeStyle(lineWidth: 3, dash: [8, 6]))
                    .background(Color.accentColor.opacity(0.08), in: RoundedRectangle(cornerRadius: 20))
                    .overlay(Label("Drop the APK here", systemImage: "arrow.down.doc.fill").font(.headline).foregroundStyle(Color.accentColor))
                    .padding(8)
                    .allowsHitTesting(false)
            }
        }
        .onAppear { folderFiles = lab.folderPackages() }
        .onChange(of: scenePhase) { phase in if phase == .active { folderFiles = lab.folderPackages() } }
    }

    // MARK: cards

    private var active: Conversion? { lab.conversions.first { $0.phase.isActive } }

    private var statusCard: some View {
        Card(title: "Current status") {
            HStack(spacing: 22) {
                if let c = active {
                    StatusRing(c: c, download: lab.downloads[c.id], size: 120, line: 10, showPercent: true)
                } else if !lab.labReady {
                    GlowBadge(symbol: "square.on.square.dashed", color: .orange)
                } else if let c = lab.conversions.first, c.phase == .ready, lab.downloads[c.id] != nil || c.localIPA == nil {
                    StatusRing(c: c, download: lab.downloads[c.id], size: 120, line: 10, showPercent: true)
                } else {
                    GlowBadge(symbol: "checkmark.shield.fill", color: .green)
                }
                VStack(alignment: .leading, spacing: 4) {
                    Text(statusTitle).font(.title2.bold()).lineLimit(2).minimumScaleFactor(0.7)
                    if let line = statusLine {
                        Text(line).font(.subheadline).foregroundStyle(.secondary).lineLimit(2)
                    }
                }
                Spacer(minLength: 0)
            }
            .contentShape(Rectangle())
            .onTapGesture { if let c = active { lab.path = [c.id] } }
            CardLine()
            NoteLine(text: "Converts on \(lab.repo)")
        }
    }

    private var statusTitle: String {
        if let c = active { return c.phase == .sending ? "Sending" : "Converting" }
        if !lab.labReady { return "Not set up" }
        return "Ready"
    }

    private var statusLine: String? {
        if let c = active { return "\(c.title) · \(c.phase.label)" }
        if !lab.labReady { return "Make your own lab first" }
        if let c = lab.conversions.first, c.phase == .ready { return "Last one: \(c.title)" }
        return "Pick an APK to start"
    }

    private var convertCard: some View {
        Card(title: "Convert", subtitle: "Pick an Android app or paste a link.") {
            if let file = lab.incomingFile {
                ChosenFile(url: file) { lab.incomingFile = nil }
                    .padding(14)
                    .background(RoundedRectangle(cornerRadius: 20, style: .continuous).fill(Look.field))
            } else {
                Button {
                    lab.showPicker = true
                } label: {
                    HStack(spacing: 14) {
                        Image(systemName: "shippingbox.fill").font(.title2).foregroundStyle(.white)
                            .frame(width: 50, height: 50)
                            .background(LinearGradient(colors: Look.blue, startPoint: .top, endPoint: .bottom),
                                        in: RoundedRectangle(cornerRadius: 14, style: .continuous))
                        VStack(alignment: .leading, spacing: 2) {
                            Text("Choose an Android app").font(.headline).foregroundStyle(.primary)
                            Text("APK, XAPK, APKM, APKS or AAB").font(.caption).foregroundStyle(.secondary)
                        }
                        Spacer()
                        Image(systemName: "chevron.right").foregroundStyle(.tertiary)
                    }
                    .padding(14)
                    .background(RoundedRectangle(cornerRadius: 20, style: .continuous).fill(Look.field))
                }
                .buttonStyle(.plain)
                .sheet(isPresented: $lab.showPicker) {
                    DocumentPicker { url in use(url) }.ignoresSafeArea()
                }

                HStack {
                    Image(systemName: "link").foregroundStyle(.secondary)
                    TextField("or paste a link", text: $link)
                        .keyboardType(.URL)
                        .autocorrectionDisabled()
                        .textInputAutocapitalization(.never)
                    if link.isEmpty {
                        Button("Paste") { link = UIPasteboard.general.string ?? "" }.font(.callout.bold())
                    } else {
                        Button { link = "" } label: { Image(systemName: "xmark.circle.fill").foregroundStyle(.secondary) }
                    }
                }
                .buttonStyle(.borderless)
                .padding(.horizontal, 16).padding(.vertical, 14)
                .background(RoundedRectangle(cornerRadius: 18, style: .continuous).fill(Look.field))
            }
            if let pickError { Text(pickError).font(.footnote).foregroundStyle(.red) }
            if lab.incomingFile == nil && (Lab.pickerFix == .justTurnedOn || Lab.pickerFix == .couldNotTurnOn) {
                VStack(alignment: .leading, spacing: 6) {
                    Label("Running in LiveContainer", systemImage: "shippingbox.and.arrow.backward").font(.subheadline.bold())
                    Text(Lab.pickerFix == .justTurnedOn
                         ? "I've switched on LiveContainer's Fix File Picker for APK Lab. Close APK Lab fully and open it again, and the picker will let you tap your APK."
                         : "If the picker won't let you tap a file, open LiveContainer, press and hold APK Lab, open its settings and turn on Fix File Picker. Pasting a link always works.")
                        .font(.caption).foregroundStyle(.secondary)
                }
                .padding(14)
                .frame(maxWidth: .infinity, alignment: .leading)
                .background(RoundedRectangle(cornerRadius: 18, style: .continuous).fill(Color.orange.opacity(0.14)))
            }
            if lab.incomingFile == nil && folderFiles.isEmpty {
                NoteLine(text: "You can also drag an APK here, or save it in \(Lab.folderInFiles).", symbol: "tray.and.arrow.down")
                    .font(.caption)
                    .textSelection(.enabled)
            }

            DisclosureGroup(isExpanded: $showOptions) {
                VStack(alignment: .leading, spacing: 10) {
                    TextField("App name (blank = the app's own name)", text: $name)
                        .autocorrectionDisabled()
                        .padding(.horizontal, 14).padding(.vertical, 12)
                        .background(RoundedRectangle(cornerRadius: 14, style: .continuous).fill(Look.field))
                    Text("Links can be a download link, gh:owner/repo or fdroid:package.id.")
                        .font(.caption).foregroundStyle(.secondary)
                    AIToggle()
                    OfflineToggle()
                }
                .padding(.top, 10)
            } label: {
                HStack {
                    Text("Options").font(.subheadline.bold()).foregroundStyle(.primary)
                    if lab.aiOn {
                        Label("AI fill-in on", systemImage: "sparkles")
                            .font(.caption.bold()).foregroundStyle(.purple)
                            .padding(.horizontal, 8).padding(.vertical, 3)
                            .background(Color.purple.opacity(0.18), in: Capsule())
                    }
                    if lab.offline {
                        Label("Offline", systemImage: "airplane")
                            .font(.caption.bold()).foregroundStyle(.orange)
                            .padding(.horizontal, 8).padding(.vertical, 3)
                            .background(Color.orange.opacity(0.18), in: Capsule())
                    }
                }
            }

            Button {
                let id = lab.convert(file: lab.incomingFile, link: link, name: name)
                lab.incomingFile = nil
                link = ""
                name = ""
                lab.path = [id]
            } label: {
                Text("Convert to iPhone app")
            }
            .buttonStyle(PillButtonStyle(colors: Look.blue))
            .disabled(!canConvert || !lab.labReady)
        }
    }

    private var folderCard: some View {
        Card(title: "In APK Lab's folder", subtitle: "Files in \(Lab.folderInFiles).") {
            ForEach(Array(folderFiles.enumerated()), id: \.element) { i, url in
                if i > 0 { CardLine() }
                HStack(spacing: 14) {
                    Image(systemName: "shippingbox.fill").font(.title3).foregroundStyle(.blue).frame(width: 30)
                    Text(url.lastPathComponent).lineLimit(1).truncationMode(.middle)
                    Spacer()
                    Button("Use") { use(url) }
                        .font(.subheadline.bold())
                        .padding(.horizontal, 16).padding(.vertical, 7)
                        .background(Capsule().fill(Color.blue.opacity(0.2)))
                        .buttonStyle(.plain)
                        .foregroundStyle(.blue)
                }
            }
        }
    }

    private var conversionsCard: some View {
        Card(title: "Your conversions", subtitle: "Tap one to see it. Press and hold to remove it.") {
            ForEach(Array(lab.conversions.enumerated()), id: \.element.id) { i, c in
                if i > 0 { CardLine() }
                NavigationLink(value: c.id) {
                    HStack {
                        ConversionRow(c: c)
                        Spacer()
                        Image(systemName: "chevron.right").foregroundStyle(.tertiary)
                    }
                    .contentShape(Rectangle())
                }
                .buttonStyle(.plain)
                .contextMenu {
                    Button(role: .destructive) { lab.remove(c) } label: { Label("Remove", systemImage: "trash") }
                }
            }
        }
    }

    /// A dropped file: copy it out while the system still lets us read it, then use the copy.
    private func takeDrop(_ provider: NSItemProvider) {
        let type = provider.registeredTypeIdentifiers.first { UTType($0)?.conforms(to: .fileURL) == false } ?? UTType.item.identifier
        provider.loadFileRepresentation(forTypeIdentifier: type) { url, error in
            var copy: URL?
            if let url {
                let name = provider.suggestedName.map { n in url.pathExtension.isEmpty || n.hasSuffix(url.pathExtension) ? n : n + "." + url.pathExtension } ?? url.lastPathComponent
                let folder = FileManager.default.temporaryDirectory.appendingPathComponent("Drops")
                try? FileManager.default.createDirectory(at: folder, withIntermediateDirectories: true)
                let dest = folder.appendingPathComponent(name)
                try? FileManager.default.removeItem(at: dest)
                if (try? FileManager.default.copyItem(at: url, to: dest)) != nil { copy = dest }
            }
            DispatchQueue.main.async {
                if let copy { use(copy) }
                else { pickError = "Couldn't read the dropped file\(error.map { ": \($0.localizedDescription)" } ?? ".")" }
            }
        }
    }

    private func use(_ url: URL) {
        guard Lab.packageExtensions.contains(url.pathExtension.lowercased()) || Lab.looksLikePackage(url) else {
            pickError = "\(url.lastPathComponent) isn't an Android package (APK, XAPK, APKM, APKS or AAB)."
            lab.log("picked_not_package=\(url.lastPathComponent)")
            return
        }
        do {
            lab.incomingFile = try lab.takeFile(url)
            pickError = nil
            lab.log("picked=\(url.lastPathComponent)")
        } catch {
            pickError = "Couldn't open \(url.lastPathComponent): \(error.localizedDescription)"
            lab.log("pick_failed=\(error.localizedDescription)")
        }
    }
}

/// The system file picker, set to show every file and hand the app its own copy. (SwiftUI's fileImporter greyed
/// out APKs: iOS doesn't know the .apk type, and a sideloaded app's own file types may never be registered.)
struct DocumentPicker: UIViewControllerRepresentable {
    let onPick: (URL) -> Void

    func makeCoordinator() -> Coordinator { Coordinator(onPick) }

    func makeUIViewController(context: Context) -> UIDocumentPickerViewController {
        let picker = UIDocumentPickerViewController(forOpeningContentTypes: [.item, .data, .content, .archive], asCopy: true)
        picker.allowsMultipleSelection = false
        picker.shouldShowFileExtensions = true
        picker.delegate = context.coordinator
        return picker
    }

    func updateUIViewController(_ controller: UIDocumentPickerViewController, context: Context) {}

    final class Coordinator: NSObject, UIDocumentPickerDelegate {
        let onPick: (URL) -> Void
        init(_ onPick: @escaping (URL) -> Void) { self.onPick = onPick }
        func documentPicker(_ controller: UIDocumentPickerViewController, didPickDocumentsAt urls: [URL]) {
            if let url = urls.first { onPick(url) }
        }
    }
}

struct ChosenFile: View {
    let url: URL
    let clear: () -> Void

    var body: some View {
        HStack(spacing: 12) {
            Image(systemName: "shippingbox.fill")
                .font(.title2).foregroundStyle(.white)
                .frame(width: 48, height: 48)
                .background(LinearGradient(colors: [.green, .blue], startPoint: .top, endPoint: .bottom),
                            in: RoundedRectangle(cornerRadius: 12))
            VStack(alignment: .leading, spacing: 2) {
                Text(url.lastPathComponent).font(.headline).lineLimit(2)
                Text(size).font(.caption).foregroundStyle(.secondary)
            }
            Spacer()
            Button(action: clear) { Image(systemName: "xmark.circle.fill").font(.title3).foregroundStyle(.secondary) }
                .buttonStyle(.borderless)
                .accessibilityLabel("Remove file")
        }
    }

    private var size: String {
        let attrs = try? FileManager.default.attributesOfItem(atPath: url.path)
        let bytes = (attrs?[.size] as? NSNumber)?.int64Value ?? 0
        return ByteCountFormatter.string(fromByteCount: bytes, countStyle: .file)
    }
}

struct ConversionRow: View {
    @EnvironmentObject var lab: Lab
    let c: Conversion

    var body: some View {
        HStack(spacing: 12) {
            StatusRing(c: c, download: lab.downloads[c.id], size: 40, line: 4)
            VStack(alignment: .leading, spacing: 3) {
                Text(c.title).font(.headline).lineLimit(1)
                Text(subtitle).font(.caption).foregroundStyle(.secondary).lineLimit(1)
            }
        }
        .padding(.vertical, 2)
    }

    private var subtitle: String {
        switch c.phase {
        case .ready: return c.localIPA != nil ? "IPA on this iPhone" : "IPA ready to download"
        case .failed: return "Didn't work"
        case .cancelled: return "Stopped"
        default: return "\(c.phase.label) · \(Int(c.percent * 100))%"
        }
    }
}

// MARK: - one conversion

struct DetailView: View {
    @EnvironmentObject var lab: Lab
    @Environment(\.openURL) private var openURL
    let id: UUID
    @State private var openError: String?

    var body: some View {
        if let c = lab.conversions.first(where: { $0.id == id }) {
            ScrollView {
                VStack(spacing: 20) {
                    Card(title: "Current status") {
                        HStack(spacing: 22) {
                            StatusRing(c: c, download: lab.downloads[c.id], size: 120, line: 10, showPercent: true)
                            VStack(alignment: .leading, spacing: 4) {
                                Text(headline(c)).font(.title2.bold()).foregroundStyle(color(c))
                                    .lineLimit(2).minimumScaleFactor(0.7)
                                Text(c.title).font(.subheadline).foregroundStyle(.secondary).lineLimit(2)
                            }
                            Spacer(minLength: 0)
                        }
                        CardLine()
                        TimelineView(.periodic(from: .now, by: 1)) { _ in
                            NoteLine(text: c.phase.isActive && !c.detail.isEmpty ? "\(c.detail) · \(elapsed(c))" : elapsed(c),
                                     symbol: "clock")
                        }
                    }

                    if c.phase == .ready { readyCard(c) }

                    if let e = c.error {
                        Card(title: c.phase == .failed ? "It didn't work" : "Note") {
                            Label(e, systemImage: "exclamationmark.triangle.fill")
                                .foregroundStyle(c.phase == .failed ? Color.red : Color.orange)
                                .font(.subheadline)
                            if c.phase == .failed || c.phase == .cancelled {
                                Button { lab.retry(c) } label: { Label("Try again", systemImage: "arrow.clockwise") }
                                    .buttonStyle(PillButtonStyle(colors: Look.blue))
                            }
                        }
                    } else if c.phase == .cancelled {
                        Card(title: "Stopped") {
                            Button { lab.retry(c) } label: { Label("Try again", systemImage: "arrow.clockwise") }
                                .buttonStyle(PillButtonStyle(colors: Look.blue))
                        }
                    }

                    if c.missingParts != nil || (c.aiSetting ?? "off") != "off" { reportCard(c) }

                    Card(title: "Steps", subtitle: "Where the conversion is on GitHub.") {
                        VStack(alignment: .leading, spacing: 14) {
                            ForEach(stages(c), id: \.self) { s in StageRow(stage: s, c: c) }
                        }
                    }

                    Card(title: "Details") {
                        if let e = c.engine, !e.isEmpty {
                            InfoRow(symbol: "gearshape.2.fill", color: .blue, label: "Built with", value: e)
                        }
                        if let n = c.runNumber {
                            InfoRow(symbol: "number", color: .teal, label: "Run", value: "\(n)")
                        }
                        InfoRow(symbol: c.isFile ? "shippingbox.fill" : "link", color: .green,
                                label: c.isFile ? "From file" : "From link", value: c.source)
                        if c.runURL != nil || c.releaseURL != nil { CardLine() }
                        if let s = c.runURL, let url = URL(string: s) {
                            Button { openURL(url) } label: { Label("Open the run on GitHub", systemImage: "safari") }
                                .buttonStyle(PillButtonStyle(colors: Look.grey, small: true))
                        }
                        if let s = c.releaseURL, let url = URL(string: s) {
                            Button { openURL(url) } label: { Label("Open the release", systemImage: "shippingbox") }
                                .buttonStyle(PillButtonStyle(colors: Look.grey, small: true))
                        }
                    }

                    if c.phase.isActive && c.runID != nil {
                        Card(title: "Conversion", subtitle: "Stop the run on GitHub.") {
                            Button { Task { await lab.stop(c) } } label: { Text("Stop") }
                                .buttonStyle(PillButtonStyle(colors: Look.red))
                        }
                    }
                }
                .padding(.horizontal, 18)
                .padding(.vertical, 12)
            }
            .navigationTitle(c.title)
            .navigationBarTitleDisplayMode(.inline)
            .refreshable { await lab.refresh(id) }
            .alert("Couldn't open it", isPresented: Binding(get: { openError != nil }, set: { if !$0 { openError = nil } })) {
                Button("OK", role: .cancel) {}
            } message: { Text(openError ?? "") }
        } else {
            Text("This conversion was removed.").foregroundStyle(.secondary)
        }
    }

    @ViewBuilder
    private func readyCard(_ c: Conversion) -> some View {
        Card(title: "Your IPA", subtitle: "Unsigned. SideStore or LiveContainer signs it when you install it.") {
            if let file = lab.localIPAURL(c) {
                ShareLink(item: file) { Label("Share or save the IPA", systemImage: "square.and.arrow.up") }
                    .buttonStyle(PillButtonStyle(colors: Look.green))
                NoteLine(text: "It's also in Files › On My iPhone › APK Lab › IPAs.", symbol: "folder")
                    .font(.caption)
            } else if let p = lab.downloads[c.id] {
                HStack {
                    ProgressView(value: p).tint(.green)
                    Text("\(Int(p * 100))%").font(.caption.monospacedDigit())
                }
            } else {
                Button { Task { await lab.download(c.id) } } label: { Label("Download the IPA", systemImage: "arrow.down.circle.fill") }
                    .buttonStyle(PillButtonStyle(colors: Look.green))
            }
            if let ipa = c.ipaURL {
                HStack(spacing: 12) {
                    Button { install(ipa, scheme: "sidestore", app: "SideStore") } label: { Text("SideStore") }
                        .buttonStyle(PillButtonStyle(colors: Look.grey, small: true))
                    Button { install(ipa, scheme: "livecontainer", app: "LiveContainer") } label: { Text("LiveContainer") }
                        .buttonStyle(PillButtonStyle(colors: Look.grey, small: true))
                }
            }
        }
    }

    @ViewBuilder
    private func reportCard(_ c: Conversion) -> some View {
        Card(title: "What didn't translate", subtitle: c.missingParts != nil ? "The parts of the app the converter couldn't carry over." : nil) {
            if let m = c.missingParts {
                Text(m).font(.subheadline)
                if let n = c.missingCalled, n > 0 {
                    Text("\(n) of them \(n == 1 ? "is" : "are") actually used by the app.").font(.caption).foregroundStyle(.secondary)
                }
            } else if c.phase.isActive {
                Text("The report comes with the result.").font(.subheadline).foregroundStyle(.secondary)
            }
            Label(aiLine(c), systemImage: "sparkles")
                .font(.footnote)
                .foregroundStyle((c.aiSetting ?? "off") == "off" ? Color.secondary : Color.purple)
            if c.missingParts != nil, let s = c.runURL, let url = URL(string: s) {
                Button { openURL(url) } label: { Label("Open the full report", systemImage: "doc.text.magnifyingglass") }
                    .buttonStyle(PillButtonStyle(colors: Look.grey, small: true))
                Text("It's the \(c.reportArtifact ?? "missing-parts") download at the bottom of the run's page.")
                    .font(.caption).foregroundStyle(.secondary)
            }
            if lab.shareReports, let t = c.shareText { ShareReportButton(text: t) }
        }
    }

    private func aiLine(_ c: Conversion) -> String {
        let asked = c.aiSetting ?? "off"
        guard asked != "off" else { return "AI fill-in was off for this one." }
        switch c.aiStatus {
        case nil: return "AI fill-in is on (\(asked))."
        case "off"?: return "AI fill-in was asked for, but the run didn't use it."
        case let s?:
            if let n = c.aiFilled, n > 0 { return "AI wrote \(n) missing part\(n == 1 ? "" : "s") (\(asked)); the report marks them." }
            return "AI fill-in: \(s)."
        }
    }

    private func install(_ ipa: String, scheme: String, app: String) {
        var q = URLComponents()
        q.scheme = scheme
        q.host = "install"
        q.queryItems = [URLQueryItem(name: "url", value: ipa)]
        guard let url = q.url else { return }
        UIApplication.shared.open(url) { ok in
            if !ok { openError = "\(app) doesn't seem to be on this iPhone. Use Share or save the IPA and open it from there instead." }
        }
    }

    private func headline(_ c: Conversion) -> String {
        switch c.phase {
        case .ready: return c.localIPA != nil ? "Ready to install" : (lab.downloads[c.id] != nil ? "Downloading" : "Ready")
        default: return c.phase.label
        }
    }

    private func color(_ c: Conversion) -> Color {
        switch c.phase {
        case .ready: return .green
        case .failed: return .red
        case .cancelled: return .orange
        default: return .primary
        }
    }

    private func elapsed(_ c: Conversion) -> String {
        let end = c.finishedAt ?? Date()
        let s = max(0, Int(end.timeIntervalSince(c.createdAt)))
        let text = s >= 3600 ? String(format: "%d:%02d:%02d", s / 3600, (s / 60) % 60, s % 60)
                             : String(format: "%d:%02d", s / 60, s % 60)
        return c.phase.isActive ? "\(text) so far" : "took \(text)"
    }

    private func footer(_ c: Conversion) -> String {
        var bits: [String] = []
        if let e = c.engine, !e.isEmpty { bits.append("Built with \(e)") }
        if let n = c.runNumber { bits.append("run \(n)") }
        bits.append(c.isFile ? "from \(c.source)" : c.source)
        return bits.joined(separator: " · ")
    }

    private func stages(_ c: Conversion) -> [Phase] {
        (c.isFile ? [.sending] : []) + [.starting, .reading, .building, .packing, .ready]
    }
}

struct StageRow: View {
    let stage: Phase
    let c: Conversion

    private static let order: [Phase] = [.sending, .starting, .queued, .reading, .building, .packing, .ready]

    private var state: Int {   // 0 not yet, 1 now, 2 done, 3 failed here
        let now = c.phase
        if now == .ready { return 2 }
        let mine = Self.order.firstIndex(of: stage) ?? 0
        var cur = Self.order.firstIndex(of: now == .queued ? .starting : now) ?? 0
        if now == .failed || now == .cancelled {
            cur = Self.order.firstIndex(of: lastActive) ?? 0
            return mine < cur ? 2 : (mine == cur ? 3 : 0)
        }
        return mine < cur ? 2 : (mine == cur ? 1 : 0)
    }

    private var lastActive: Phase {
        if c.percent >= 0.93 { return .packing }
        if c.percent >= 0.20 { return .building }
        if c.percent >= 0.04 { return .reading }
        return c.runID != nil ? .starting : (c.isFile ? .sending : .starting)
    }

    var body: some View {
        HStack(spacing: 12) {
            Group {
                switch state {
                case 2: Image(systemName: "checkmark.circle.fill").foregroundStyle(.green)
                case 1: ProgressView().controlSize(.small)
                case 3: Image(systemName: c.phase == .cancelled ? "stop.circle.fill" : "xmark.circle.fill")
                        .foregroundStyle(c.phase == .cancelled ? Color.orange : Color.red)
                default: Image(systemName: "circle").foregroundStyle(.tertiary)
                }
            }
            .frame(width: 22)
            Text(stage == .starting && c.phase == .queued ? Phase.queued.label : stage.label)
                .foregroundStyle(state == 0 ? HierarchicalShapeStyle.secondary : HierarchicalShapeStyle.primary)
        }
    }
}

// MARK: - pieces

struct StatusRing: View {
    let c: Conversion
    let download: Double?
    let size: CGFloat
    let line: CGFloat
    var showPercent = false

    var body: some View {
        ZStack {
            Circle().stroke(Color.secondary.opacity(0.18), lineWidth: line)
            Circle()
                .trim(from: 0, to: max(0.02, fraction))
                .stroke(tint, style: StrokeStyle(lineWidth: line, lineCap: .round))
                .rotationEffect(.degrees(-90))
                .animation(.easeInOut(duration: 0.6), value: fraction)
            center
        }
        .frame(width: size, height: size)
    }

    private var fraction: Double {
        switch c.phase {
        case .ready: return download ?? 1
        case .failed, .cancelled: return max(c.percent, 0.02)
        default: return c.percent
        }
    }

    private var tint: Color {
        switch c.phase {
        case .ready: return .green
        case .failed: return .red
        case .cancelled: return .orange
        default: return .accentColor
        }
    }

    @ViewBuilder private var center: some View {
        switch c.phase {
        case .ready where download == nil:
            Image(systemName: c.localIPA != nil ? "checkmark" : "arrow.down")
                .font(.system(size: size * 0.32, weight: .bold)).foregroundStyle(.green)
        case .failed:
            Image(systemName: "xmark").font(.system(size: size * 0.3, weight: .bold)).foregroundStyle(.red)
        case .cancelled:
            Image(systemName: "stop.fill").font(.system(size: size * 0.26)).foregroundStyle(.orange)
        default:
            if showPercent {
                Text("\(Int(fraction * 100))%").font(.system(size: size * 0.24, weight: .semibold, design: .rounded).monospacedDigit())
            } else {
                Text("\(Int(fraction * 100))").font(.system(size: size * 0.32, weight: .semibold, design: .rounded).monospacedDigit())
            }
        }
    }
}

struct AppBadge: View {
    let size: CGFloat
    var body: some View {
        ZStack {
            RoundedRectangle(cornerRadius: size * 0.225, style: .continuous)
                .fill(LinearGradient(colors: [Color(red: 0.2, green: 0.78, blue: 0.47), Color(red: 0.16, green: 0.38, blue: 0.92)],
                                     startPoint: .top, endPoint: .bottom))
            HStack(spacing: size * 0.06) {
                Image(systemName: "shippingbox.fill")
                Image(systemName: "arrow.right").font(.system(size: size * 0.18, weight: .bold))
                Image(systemName: "iphone")
            }
            .font(.system(size: size * 0.26, weight: .semibold))
            .foregroundStyle(.white)
        }
        .frame(width: size, height: size)
        .shadow(color: .black.opacity(0.15), radius: 8, y: 4)
    }
}

struct AIToggle: View {
    @EnvironmentObject var lab: Lab

    var body: some View {
        VStack(alignment: .leading, spacing: 6) {
            Toggle(isOn: $lab.aiOn) {
                Label("AI fill-in for missing parts", systemImage: "sparkles")
            }
            .tint(.purple)
            if lab.aiOn {
                TextField("claude, or openai:<model>, gemini:<model>…", text: $lab.aiProvider)
                    .autocorrectionDisabled()
                    .textInputAutocapitalization(.never)
                    .font(.callout.monospaced())
            }
            if lab.aiOn && lab.aiKey == .missing {
                Label("Add your AI key in Settings first, or the run can't use AI.", systemImage: "key")
                    .font(.caption.bold()).foregroundStyle(.orange)
            }
            Text(lab.aiOn
                 ? "For native Android apps: a model writes the parts the translator can't, using the key in the lab's AI_API_KEY secret on GitHub. The key never comes to this iPhone, and the report marks AI-written code."
                 : "Off: the conversion uses no AI at all.")
                .font(.caption).foregroundStyle(.secondary)
        }
    }
}

struct OfflineToggle: View {
    @EnvironmentObject var lab: Lab

    var body: some View {
        VStack(alignment: .leading, spacing: 6) {
            Toggle(isOn: $lab.offline) {
                Label("Offline (no internet)", systemImage: "airplane")
            }
            .tint(.orange)
            Text(lab.offline
                 ? "The converted app runs as a phone in airplane mode, so apps and games with an offline mode use it. Ones that need their servers, a sign-in or Google's licence check still won't start, as on any phone with no connection."
                 : "Off: the converted app uses the internet as usual.")
                .font(.caption).foregroundStyle(.secondary)
        }
    }
}

struct AIKeySection: View {
    @EnvironmentObject var lab: Lab
    @State private var key = ""
    @State private var busy = false
    @State private var message: String?
    @State private var confirmRemove = false

    var body: some View {
        Section {
            HStack {
                Image(systemName: icon).foregroundStyle(tint)
                Text(status).font(.subheadline)
                Spacer()
                if lab.aiKey == .checking { ProgressView().controlSize(.small) }
            }
            HStack {
                SecureField(isSaved ? "Paste a new key to replace it" : "Paste your AI key", text: $key)
                    .textContentType(.password)
                    .autocorrectionDisabled()
                    .textInputAutocapitalization(.never)
                Button {
                    if let s = UIPasteboard.general.string { key = s }
                } label: { Image(systemName: "doc.on.clipboard") }
                .buttonStyle(.borderless)
                .accessibilityLabel("Paste")
            }
            Button {
                Task { await save() }
            } label: {
                HStack {
                    if busy { ProgressView().controlSize(.small) }
                    Text(isSaved ? "Replace the key on GitHub" : "Save the key to GitHub")
                }
            }
            .disabled(busy || key.trimmingCharacters(in: .whitespacesAndNewlines).isEmpty)
            if let message { Text(message).font(.footnote).foregroundStyle(.secondary) }
            if isSaved {
                Button("Remove the key", role: .destructive) { confirmRemove = true }
            }
        } header: {
            Text("Your AI key")
        } footer: {
            Text("Locked on this iPhone with your lab's own GitHub lock, then saved as the AI_API_KEY secret in \(lab.repo). Only that lab's runs can read it, it never shows in a run, and the iPhone doesn't keep a copy. Your AI provider bills your own account.")
        }
        .task { if lab.aiKey == .unknown { await lab.checkAIKey() } }
        .confirmationDialog("Remove your AI key from \(lab.repo)?", isPresented: $confirmRemove, titleVisibility: .visible) {
            Button("Remove", role: .destructive) { Task { await remove() } }
        } message: {
            Text("AI fill-in won't work in that lab until you save a key again.")
        }
    }

    private var isSaved: Bool { if case .saved = lab.aiKey { return true } else { return false } }

    private var status: String {
        switch lab.aiKey {
        case .unknown, .checking: return "Checking \(lab.repo)…"
        case .missing: return "No AI key saved yet"
        case .saved(let d):
            return d == .distantPast ? "Saved on GitHub" : "Saved on GitHub, \(d.formatted(date: .abbreviated, time: .shortened))"
        case .problem(let e): return e
        }
    }

    private var icon: String {
        switch lab.aiKey {
        case .saved: return "checkmark.seal.fill"
        case .problem: return "exclamationmark.triangle.fill"
        default: return "key"
        }
    }

    private var tint: Color {
        switch lab.aiKey {
        case .saved: return .green
        case .problem: return .orange
        default: return .secondary
        }
    }

    private func save() async {
        busy = true
        message = nil
        do {
            try await lab.saveAIKey(key)
            key = ""
            message = "Saved. Turn on AI fill-in when you convert to use it."
        } catch {
            message = error.localizedDescription
        }
        busy = false
    }

    private func remove() async {
        do {
            try await lab.removeAIKey()
            message = "Removed from \(lab.repo)."
        } catch {
            message = error.localizedDescription
        }
    }
}

// MARK: - settings

struct SettingsView: View {
    @EnvironmentObject var lab: Lab
    @Environment(\.dismiss) private var dismiss
    @State private var confirmSignOut = false

    var body: some View {
        NavigationStack {
            Form {
                Section("GitHub") {
                    LabeledContent("Signed in as", value: lab.login ?? "—")
                    if let note = lab.keychainNote { Text(note).font(.footnote).foregroundStyle(.orange) }
                    Button("Sign out", role: .destructive) { confirmSignOut = true }
                }
                WhichLabSection()
                Section {
                    AIToggle()
                } header: {
                    Text("AI fill-in")
                }
                Section {
                    OfflineToggle()
                } header: {
                    Text("Offline")
                }
                Section {
                    Toggle("Offer to share reports with the developer", isOn: $lab.shareReports)
                } header: {
                    Text("Sharing reports")
                } footer: {
                    Text("Off unless you turn it on. When it's on, a finished conversion shows a Share button: you see the report first, and sharing it opens a GitHub issue on \(Lab.developer) with it filled in, for you to submit or close. Only the report goes: no app, IPA, token, links or user names. Issues there are public.")
                }
                if lab.labReady { AIKeySection() }
                Section {
                    Toggle("Download the IPA when it's ready", isOn: $lab.autoDownload)
                } footer: {
                    Text("Conversions carry on on GitHub when you leave the app. Open it again to see where they are.")
                }
            }
            .navigationTitle("Settings")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar { ToolbarItem(placement: .confirmationAction) { Button("Done") { dismiss() } } }
            .confirmationDialog("Sign out of GitHub?", isPresented: $confirmSignOut, titleVisibility: .visible) {
                Button("Sign out", role: .destructive) { lab.signOut(); dismiss() }
            } message: {
                Text("The token is removed from this iPhone. Your conversions stay listed.")
            }
        }
    }
}


/// Shown on the home screen until the person has a lab of their own to convert on.
struct OwnLabCard: View {
    @EnvironmentObject var lab: Lab
    @Environment(\.openURL) private var openURL

    var body: some View {
        VStack(alignment: .leading, spacing: 10) {
            switch lab.ownLab {
            case .checking:
                HStack { ProgressView(); Text("Finding your lab on GitHub…").font(.subheadline) }
            case .copying(let note):
                HStack { ProgressView(); Text(note).font(.subheadline) }
            case .switchOn(let repo):
                Label("One tap left on GitHub", systemImage: "hand.tap.fill").font(.headline)
                Text("GitHub keeps a new copy's converter switched off until you say so. Open your copy's Actions tab, tap the green button to switch workflows on, then come back here.")
                    .font(.subheadline).foregroundStyle(.secondary)
                Button {
                    if let u = URL(string: "https://github.com/\(repo)/actions") { openURL(u) }
                } label: { Label("Open Actions on GitHub", systemImage: "safari").frame(maxWidth: .infinity) }
                .buttonStyle(.bordered)
                Button {
                    Task { await lab.recheckSwitchOn() }
                } label: { Text("I've switched it on").bold().frame(maxWidth: .infinity) }
                .buttonStyle(.borderedProminent)
            case .problem(let why):
                Label("Your copy isn't ready", systemImage: "exclamationmark.triangle.fill").font(.headline).foregroundStyle(.orange)
                Text(why).font(.subheadline).foregroundStyle(.secondary)
                forkButton
                Button {
                    Task { await lab.makeOwnCopy() }
                } label: { Text("Try again").bold().frame(maxWidth: .infinity) }
                .buttonStyle(.bordered)
            default:
                Label("Make your own lab", systemImage: "square.on.square.dashed").font(.headline)
                Text("\(lab.login ?? "Your account") doesn't have a copy of the converter yet. Your copy runs on your own GitHub, with your own free Actions minutes and your own AI key.")
                    .font(.subheadline).foregroundStyle(.secondary)
                forkButton
                Text("Tap **Create fork** on GitHub. A token that only reaches one repository can't see a copy made after it, so then make a new token for your copy, sign out (Settings) and sign in with it.")
                    .font(.caption).foregroundStyle(.secondary)
                Button {
                    Task { await lab.makeOwnCopy() }
                } label: {
                    Label("Make it for me (older classic tokens only)", systemImage: "plus.square.on.square")
                        .frame(maxWidth: .infinity)
                }
                .buttonStyle(.bordered)
                Text("Either way this makes \(lab.login ?? "you")/apk-to-ipa-lab on GitHub, a public copy of \(Lab.defaultRepo).")
                    .font(.caption).foregroundStyle(.secondary)
            }
        }
        .padding(.vertical, 6)
    }

    private var forkButton: some View {
        Button {
            if let u = URL(string: "https://github.com/\(Lab.defaultRepo)/fork") { openURL(u) }
        } label: {
            Label("Make my copy on GitHub", systemImage: "safari").bold()
                .frame(maxWidth: .infinity).padding(.vertical, 4)
        }
        .buttonStyle(.borderedProminent)
    }
}

/// Settings: which lab the app converts on.
struct WhichLabSection: View {
    @EnvironmentObject var lab: Lab
    @State private var text = ""

    var body: some View {
        Section {
            LabeledContent("Converts on") {
                Text(lab.repo).font(.callout.monospaced()).lineLimit(1).minimumScaleFactor(0.7)
            }
            if lab.repoPinned {
                Button("Find my own copy instead") { text = ""; lab.pickLab("") }
            } else if lab.ownLab == .ready {
                Label("Your own copy", systemImage: "checkmark.seal.fill").foregroundStyle(.green)
            }
            TextField("Use another lab (owner/repo)", text: $text)
                .autocorrectionDisabled()
                .textInputAutocapitalization(.never)
                .font(.body.monospaced())
                .submitLabel(.done)
                .onSubmit { if !text.trimmingCharacters(in: .whitespaces).isEmpty { lab.pickLab(text) } }
        } header: {
            Text("Which lab")
        } footer: {
            Text("Signing in finds your own copy of the lab on your GitHub. Type another owner/repo only if you want to use a different one.")
        }
    }
}

/// "Share with the developer": the report exactly as it would go, then GitHub's new-issue page with it filled in.
/// Nothing is sent from the app; the person presses Submit on GitHub, or doesn't.
struct ShareReportButton: View {
    let text: String
    @State private var showing = false
    @Environment(\.openURL) private var openURL

    var body: some View {
        Button { showing = true } label: { Label("Share with the developer", systemImage: "paperplane") }
            .buttonStyle(PillButtonStyle(colors: Look.grey, small: true))
            .sheet(isPresented: $showing) {
                NavigationStack {
                    ScrollView {
                        VStack(alignment: .leading, spacing: 14) {
                            Text("This is all that would be shared. Open on GitHub fills in a new issue on \(Lab.developer) with it; read it there and press Submit, or close the page. Issues there are public and show your GitHub name.")
                                .font(.subheadline).foregroundStyle(.secondary)
                            Text(text).font(.system(.caption, design: .monospaced)).textSelection(.enabled)
                                .frame(maxWidth: .infinity, alignment: .leading)
                                .padding(12).background(.quaternary.opacity(0.5), in: RoundedRectangle(cornerRadius: 12))
                        }
                        .padding()
                    }
                    .navigationTitle("Share the report?")
                    .navigationBarTitleDisplayMode(.inline)
                    .toolbar {
                        ToolbarItem(placement: .cancellationAction) { Button("Not now") { showing = false } }
                        ToolbarItem(placement: .confirmationAction) {
                            Button("Open on GitHub") {
                                if let u = Lab.shareLink(text) { openURL(u) }
                                showing = false
                            }
                        }
                    }
                }
            }
    }
}
