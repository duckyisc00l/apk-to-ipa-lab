import Foundation
import SwiftUI

enum Phase: String, Codable {
    case sending, starting, queued, reading, building, packing, ready, failed, cancelled

    var isActive: Bool { ![.ready, .failed, .cancelled].contains(self) }

    var label: String {
        switch self {
        case .sending: return "Sending the file"
        case .starting: return "Starting the converter"
        case .queued: return "Waiting for a GitHub computer"
        case .reading: return "Reading the app"
        case .building: return "Building for iPhone"
        case .packing: return "Packing the IPA"
        case .ready: return "Ready"
        case .failed: return "Didn't work"
        case .cancelled: return "Stopped"
        }
    }
}

struct Conversion: Codable, Identifiable, Hashable {
    var id = UUID()
    var title: String
    var source: String          // the link, or the file's name
    var isFile: Bool
    var createdAt = Date()
    var finishedAt: Date?
    var runID: Int?
    var runNumber: Int?
    var runURL: String?
    var phase: Phase = .sending
    var percent: Double = 0
    var detail: String = ""
    var engine: String?
    var route: String?
    var ipaURL: String?
    var releaseURL: String?
    var localIPA: String?       // file name in Documents/IPAs
    var error: String?
    var aiSetting: String?      // what was asked for: nil/"off" or a provider
    var missingParts: String?   // the missing-parts report's summary
    var missingCalled: Int?
    var aiStatus: String?       // what the run says the AI fill-in did
    var aiFilled: Int?
    var reportArtifact: String?
    var shareText: String?      // the report cut down for the developer (title on line 1); shown before anything is shared
}

@MainActor
final class Lab: ObservableObject {
    static let defaultRepo = "duckyisc00l/apk-to-ipa-lab"

    @Published private(set) var token: String?
    @Published var login: String? { didSet { UserDefaults.standard.set(login, forKey: "login") } }
    @Published var repo: String { didSet { UserDefaults.standard.set(repo, forKey: "repo"); aiKey = .unknown } }
    @Published var autoDownload: Bool { didSet { UserDefaults.standard.set(autoDownload, forKey: "autoDownload") } }
    /// AI fill-in for the parts the translator can't do (native apps). Off unless turned on; the key stays in the
    /// lab's AI_API_KEY secret on GitHub, never in this app.
    @Published var aiOn: Bool { didSet { UserDefaults.standard.set(aiOn, forKey: "aiOn") } }
    /// the converted app runs with no internet, as in airplane mode (the lab's "offline" setting)
    @Published var offline: Bool { didSet { UserDefaults.standard.set(offline, forKey: "offline") } }
    /// offer to share each report with the developer (a GitHub issue the person submits themselves): off unless turned on
    @Published var shareReports: Bool { didSet { UserDefaults.standard.set(shareReports, forKey: "shareReports") } }
    @Published var aiProvider: String { didSet { UserDefaults.standard.set(aiProvider, forKey: "aiProvider") } }
    var aiSetting: String {
        let p = aiProvider.trimmingCharacters(in: .whitespacesAndNewlines)
        return aiOn ? (p.isEmpty ? "claude" : p) : "off"
    }
    @Published var conversions: [Conversion] = []
    @Published var downloads: [UUID: Double] = [:]
    @Published var path: [UUID] = []
    @Published var incomingFile: URL?
    @Published var keychainNote: String?
    @Published var aiKey: AIKeyState = .unknown
    @Published var showSettings = false
    @Published var showPicker = false
    /// True once the person typed a lab by hand; then sign-in leaves it alone instead of finding their own copy.
    @Published var repoPinned: Bool { didSet { UserDefaults.standard.set(repoPinned, forKey: "repoPinned") } }
    @Published var ownLab: OwnLabState = .unknown

    enum OwnLabState: Equatable {
        case unknown, checking, ready, needsCopy, copying(String), switchOn(String), problem(String)
    }
    /// Converting is possible: the lab in use is theirs (or one they picked by hand).
    var labReady: Bool {
        switch ownLab { case .needsCopy, .copying, .checking, .switchOn, .problem: return false; default: return true }
    }

    enum AIKeyState: Equatable {
        case unknown, checking, missing, saved(Date), problem(String)
    }

    private var pollTask: Task<Void, Never>?

    init() {
        repo = UserDefaults.standard.string(forKey: "repo") ?? Lab.defaultRepo
        repoPinned = UserDefaults.standard.bool(forKey: "repoPinned")
        login = UserDefaults.standard.string(forKey: "login")
        autoDownload = UserDefaults.standard.object(forKey: "autoDownload") as? Bool ?? true
        aiOn = UserDefaults.standard.bool(forKey: "aiOn")
        offline = UserDefaults.standard.bool(forKey: "offline")
        shareReports = UserDefaults.standard.bool(forKey: "shareReports")
        aiProvider = UserDefaults.standard.string(forKey: "aiProvider") ?? "claude"
        token = Keychain.load()
        conversions = Lab.loadSaved()
        // a download that was cut off when the app closed: forget it so the button comes back
        for i in conversions.indices where conversions[i].localIPA != nil {
            if !FileManager.default.fileExists(atPath: Lab.ipaFolder.appendingPathComponent(conversions[i].localIPA!).path) {
                conversions[i].localIPA = nil
            }
        }
        // a person's token: make sure the lab in use is still their own copy
        if token != nil, !repoPinned, let who = login, who != "GitHub token" {
            Task { await self.findLab() }
        }
    }

    var github: GitHub? { token.map { GitHub(token: $0, repo: repo) } }

    // MARK: files

    static var documents: URL { FileManager.default.urls(for: .documentDirectory, in: .userDomainMask)[0] }
    static var ipaFolder: URL { folder(documents.appendingPathComponent("IPAs")) }
    static var incomingFolder: URL { folder(FileManager.default.temporaryDirectory.appendingPathComponent("Incoming")) }
    private static var saveFile: URL {
        folder(FileManager.default.urls(for: .applicationSupportDirectory, in: .userDomainMask)[0])
            .appendingPathComponent("conversions.json")
    }

    private static func folder(_ url: URL) -> URL {
        try? FileManager.default.createDirectory(at: url, withIntermediateDirectories: true)
        return url
    }

    private static func loadSaved() -> [Conversion] {
        guard let data = try? Data(contentsOf: saveFile) else { return [] }
        let dec = JSONDecoder()
        dec.dateDecodingStrategy = .iso8601
        return (try? dec.decode([Conversion].self, from: data)) ?? []
    }

    private func save() {
        let enc = JSONEncoder()
        enc.dateEncodingStrategy = .iso8601
        if let data = try? enc.encode(conversions) { try? data.write(to: Lab.saveFile, options: .atomic) }
    }

    func localIPAURL(_ c: Conversion) -> URL? {
        c.localIPA.map { Lab.ipaFolder.appendingPathComponent($0) }
    }

    static let packageExtensions = ["apk", "xapk", "apkm", "apks", "aab", "zip"]

    /// True when the app runs inside LiveContainer (its apps live in LiveContainer's Documents/Applications).
    static var inLiveContainer: Bool {
        let path = Bundle.main.bundlePath
        let env = ProcessInfo.processInfo.environment
        return path.contains("/Documents/Applications/") || env["LC_HOME_PATH"] != nil || path.contains("LiveContainer")
    }

    enum PickerFix { case notLiveContainer, on, justTurnedOn, couldNotTurnOn }

    /// LiveContainer reads each app's settings from LCAppInfo.plist in the app's own folder when the app starts.
    /// "Fix File Picker" is the doSymlinkInbox key there, so APK Lab switches it on for itself; it counts from the next start.
    static let pickerFix: PickerFix = {
        guard inLiveContainer else { return .notLiveContainer }
        let url = URL(fileURLWithPath: Bundle.main.bundlePath).appendingPathComponent("LCAppInfo.plist")
        guard let data = try? Data(contentsOf: url),
              var info = (try? PropertyListSerialization.propertyList(from: data, format: nil)) as? [String: Any] else {
            return .couldNotTurnOn
        }
        if (info["doSymlinkInbox"] as? Bool) == true { return .on }
        info["doSymlinkInbox"] = true
        do {
            let out = try PropertyListSerialization.data(fromPropertyList: info, format: .binary, options: 0)
            try out.write(to: url, options: .atomic)
            return .justTurnedOn
        } catch {
            return .couldNotTurnOn
        }
    }()

    /// Where the app's own folder shows up in the Files app.
    static var folderInFiles: String {
        guard inLiveContainer else { return "Files › On My iPhone › APK Lab" }
        let path = documents.path
        if let r = path.range(of: "/Documents/") {
            let rest = path[r.upperBound...].split(separator: "/").joined(separator: " › ")
            return "Files › On My iPhone › LiveContainer › \(rest) › Documents"
        }
        return "Files › On My iPhone › LiveContainer › Data › Application › (APK Lab's folder) › Documents"
    }

    /// Android packages saved straight into the app's own folder (Files › On My iPhone › APK Lab).
    func folderPackages() -> [URL] {
        let fm = FileManager.default
        let items = (try? fm.contentsOfDirectory(at: Lab.documents, includingPropertiesForKeys: [.isDirectoryKey, .contentModificationDateKey],
                                                 options: [.skipsHiddenFiles])) ?? []
        return items.filter { url in
            (try? url.resourceValues(forKeys: [.isDirectoryKey]).isDirectory) != true &&
            (Lab.packageExtensions.contains(url.pathExtension.lowercased()) || Lab.looksLikePackage(url))
        }.sorted {
            let a = (try? $0.resourceValues(forKeys: [.contentModificationDateKey]).contentModificationDate) ?? .distantPast
            let b = (try? $1.resourceValues(forKeys: [.contentModificationDateKey]).contentModificationDate) ?? .distantPast
            return a > b
        }
    }

    /// An Android package is a zip inside: true when the file starts with the zip mark (for files saved without .apk).
    static func looksLikePackage(_ url: URL) -> Bool {
        let scoped = url.startAccessingSecurityScopedResource()
        defer { if scoped { url.stopAccessingSecurityScopedResource() } }
        guard let h = try? FileHandle(forReadingFrom: url) else { return false }
        defer { try? h.close() }
        return (try? h.read(upToCount: 4)) == Data([0x50, 0x4B, 0x03, 0x04])
    }

    /// Copies a picked or opened file somewhere the app can keep reading it (the picker's copy can vanish).
    func takeFile(_ url: URL) throws -> URL {
        let scoped = url.startAccessingSecurityScopedResource()
        defer { if scoped { url.stopAccessingSecurityScopedResource() } }
        var fileName = url.lastPathComponent
        if !Lab.packageExtensions.contains(url.pathExtension.lowercased()) { fileName += ".apk" }
        let dest = Lab.incomingFolder.appendingPathComponent(fileName)
        try? FileManager.default.removeItem(at: dest)
        try FileManager.default.copyItem(at: url, to: dest)
        return dest
    }

    func handleOpen(_ url: URL) {
        guard url.isFileURL, Lab.packageExtensions.contains(url.pathExtension.lowercased()) else { return }
        if let copy = try? takeFile(url) {
            incomingFile = copy
            path = []
        }
    }

    // MARK: sign-in

    func signIn(token raw: String) async throws {
        let t = raw.trimmingCharacters(in: .whitespacesAndNewlines)
        guard !t.isEmpty else { throw GitHubError(message: "Paste a token first.") }
        // whose token is it, and which lab is theirs
        let person = try await GitHub(token: t, repo: repo).personLogin()
        if let person, !repoPinned {
            await findLab(token: t, login: person)
        }
        if ownLab != .needsCopy {
            let me = try await GitHub(token: t, repo: repo).whoAmI()
            guard me.canRun else {
                throw GitHubError(message: "\(me.login) can't start runs on \(repo). Pick your own copy of the lab under Which lab, or leave it empty to find it for you.")
            }
        }
        let status = Keychain.save(t)
        keychainNote = status == errSecSuccess ? nil : "The Keychain didn't take the token (code \(status)), so you'll need to sign in again next time."
        log("keychain_save=\(status == errSecSuccess ? "ok" : "\(status)")")
        token = t
        login = person ?? "GitHub token"
        resumePolling()
    }

    // MARK: the person's own lab

    /// Looks for the signed-in person's own copy of the lab and switches to it. With none, the app offers to make one.
    func findLab(token t: String? = nil, login who: String? = nil) async {
        guard let t = t ?? token, let who = who ?? login, who != "GitHub token" else { return }
        ownLab = .checking
        let gh = GitHub(token: t, repo: repo)
        if let own = await gh.findOwnLab(login: who) {
            if repo != own { repo = own }
            // a copy whose converter GitHub still has switched off can't convert yet
            let state = (try? await gh.call("GET", "/repos/\(own)/actions/workflows/\(GitHub.workflow)", what: "the converter") as? [String: Any])?["state"] as? String
            if state == nil || state == "active" {
                ownLab = .ready
            } else {
                ownLab = await gh.switchOnConverter(own) ? .ready : .switchOn(own)
            }
        } else {
            if repo != Lab.defaultRepo { repo = Lab.defaultRepo }
            ownLab = .needsCopy
        }
        log("lab=\(repo) state=\(ownLab) for=\(who)")
    }

    /// Typed a lab by hand (or cleared the box to have it found again).
    func pickLab(_ text: String) {
        let r = text.trimmingCharacters(in: .whitespacesAndNewlines)
        if r.isEmpty {
            repoPinned = false
            Task { await findLab() }
        } else {
            repoPinned = true
            if repo != r { repo = r }
            ownLab = .ready
        }
    }

    /// Makes the person's own copy of the lab on GitHub (a fork of the original) and switches it to that.
    func makeOwnCopy() async {
        guard let gh = github, let who = login else { return }
        ownLab = .copying("Making your copy on GitHub…")
        do {
            let made = try await gh.makeOwnCopy(login: who) { [weak self] note in self?.ownLab = .copying(note) }
            repoPinned = false
            repo = made.repo
            ownLab = made.on ? .ready : .switchOn(made.repo)
            log("copy=\(made.repo) on=\(made.on)")
        } catch {
            ownLab = .problem(error.localizedDescription)
        }
    }

    /// After switching the converter on by hand in GitHub's Actions tab.
    func recheckSwitchOn() async {
        guard let gh = github else { return }
        ownLab = await gh.switchOnConverter(repo) ? .ready : .switchOn(repo)
    }

    func signOut() {
        Keychain.delete()
        aiKey = .unknown
        token = nil
        login = nil
        ownLab = .unknown
    }

    // MARK: the person's own AI key (an Actions secret in their lab, never kept on the phone)

    func checkAIKey() async {
        guard let gh = github else { return }
        aiKey = .checking
        do {
            if let d = try await gh.aiKeyUpdated() { aiKey = .saved(d) } else { aiKey = .missing }
        } catch {
            aiKey = .problem(error.localizedDescription)
        }
    }

    func saveAIKey(_ key: String) async throws {
        guard let gh = github else { return }
        try await gh.saveAIKey(key)
        aiKey = .saved(Date())
        log("ai_key_saved")
    }

    func removeAIKey() async throws {
        guard let gh = github else { return }
        try await gh.deleteAIKey()
        aiKey = .missing
    }

    // MARK: converting

    @discardableResult
    func convert(file: URL?, link: String, name: String, ai: String? = nil) -> UUID {
        let aiChoice = ai ?? aiSetting
        let cleanName = String(name.unicodeScalars.filter { CharacterSet.alphanumerics.contains($0) && $0.isASCII }.prefix(24))
        let title: String
        if !cleanName.isEmpty {
            title = cleanName
        } else if let file {
            title = file.deletingPathExtension().lastPathComponent
        } else {
            title = Lab.shortTitle(link)
        }
        var c = Conversion(title: title, source: file?.lastPathComponent ?? link, isFile: file != nil)
        c.phase = file == nil ? .starting : .sending
        c.aiSetting = aiChoice
        conversions.insert(c, at: 0)
        save()
        let id = c.id
        Task { await self.begin(id, file: file, link: link, name: cleanName, ai: aiChoice) }
        return id
    }

    static func shortTitle(_ link: String) -> String {
        var s = link
        if let q = s.firstIndex(of: "?") { s = String(s[..<q]) }
        s = s.components(separatedBy: "/").last(where: { !$0.isEmpty }) ?? s
        s = s.components(separatedBy: ":").last ?? s
        for ext in packageExtensions where s.lowercased().hasSuffix("." + ext) { s = String(s.dropLast(ext.count + 1)) }
        return s.isEmpty ? "App" : s
    }

    private func update(_ id: UUID, _ change: (inout Conversion) -> Void) {
        guard let i = conversions.firstIndex(where: { $0.id == id }) else { return }
        change(&conversions[i])
        save()
    }

    private func begin(_ id: UUID, file: URL?, link: String, name: String, ai: String) async {
        guard let gh = github else { return }
        do {
            var apk = link.trimmingCharacters(in: .whitespacesAndNewlines)
            if let file {
                update(id) { $0.detail = "Uploading to the lab's inbox" }
                apk = try await gh.uploadToInbox(file) { p in
                    Task { @MainActor in self.update(id) { $0.percent = 0.02 * p; $0.detail = "Uploading \(Int(p * 100))%" } }
                }
                log("uploaded=\(apk)")
                try? FileManager.default.removeItem(at: file)
            }
            update(id) { $0.phase = .starting; $0.percent = max($0.percent, 0.02); $0.detail = "Asking GitHub to start" }
            let started = try await gh.start(apk: apk, name: name, ai: ai, offline: offline)
            update(id) {
                $0.runID = started.runID
                $0.runNumber = started.runNumber
                $0.runURL = started.url
                $0.phase = .queued
                $0.detail = "Waiting for a free GitHub computer"
            }
            log("run_id=\(started.runID)")
            resumePolling()
        } catch {
            update(id) { $0.phase = .failed; $0.error = error.localizedDescription; $0.finishedAt = Date() }
            log("failed=\(error.localizedDescription)")
        }
    }

    func retry(_ c: Conversion) {
        if c.isFile {
            // the file was sent already: it is in the inbox under its safe name
            path = []
            convert(file: nil, link: GitHub.safeName(c.source), name: "", ai: c.aiSetting ?? "off")
        } else {
            convert(file: nil, link: c.source, name: "", ai: c.aiSetting ?? "off")
        }
    }

    func stop(_ c: Conversion) async {
        guard let run = c.runID, let gh = github else {
            update(c.id) { $0.phase = .cancelled; $0.finishedAt = Date() }
            return
        }
        do {
            try await gh.cancel(run)
            update(c.id) { $0.detail = "Stopping…" }
        } catch {
            update(c.id) { $0.error = error.localizedDescription }
        }
    }

    func remove(_ c: Conversion) {
        if let url = localIPAURL(c) { try? FileManager.default.removeItem(at: url) }
        conversions.removeAll { $0.id == c.id }
        save()
    }

    // MARK: following runs

    func resumePolling() {
        guard pollTask == nil, token != nil else { return }
        pollTask = Task { [weak self] in
            while let self, !Task.isCancelled {
                let active = self.conversions.filter { $0.phase.isActive && $0.runID != nil }
                if active.isEmpty && !self.conversions.contains(where: { $0.phase == .sending || $0.phase == .starting }) { break }
                for c in active { await self.refresh(c.id) }
                try? await Task.sleep(nanoseconds: 8_000_000_000)
            }
            self?.pollTask = nil
        }
    }

    func refreshAll() async {
        for c in conversions where c.phase.isActive && c.runID != nil { await refresh(c.id) }
    }

    private var refreshing: Set<UUID> = []

    func refresh(_ id: UUID) async {
        guard let gh = github, let c = conversions.first(where: { $0.id == id }), let runID = c.runID,
              c.phase.isActive, !refreshing.contains(id) else { return }
        refreshing.insert(id)
        defer { refreshing.remove(id) }
        do {
            let run = try await gh.run(runID)
            let jobs = try await gh.jobs(runID)
            update(id) {
                $0.runNumber = $0.runNumber ?? run["run_number"] as? Int
                $0.runURL = $0.runURL ?? run["html_url"] as? String
            }
            if run["status"] as? String == "completed" {
                await finish(id, run: run, jobs: jobs, gh: gh)
            } else {
                let (phase, pct, detail) = Lab.assess(jobs)
                update(id) {
                    $0.phase = phase
                    $0.percent = max($0.percent, pct)
                    $0.detail = detail
                    $0.error = nil
                }
            }
        } catch {
            update(id) { $0.detail = "Can't reach GitHub right now. Trying again shortly." }
        }
    }

    /// Where a running conversion stands, from its jobs: detect, then the route's jobs, then deliver.
    static func assess(_ jobs: [[String: Any]]) -> (Phase, Double, String) {
        func status(_ j: [String: Any]) -> String { j["status"] as? String ?? "" }
        func started(_ j: [String: Any]) -> Bool { ["in_progress", "completed"].contains(status(j)) }
        func steps(_ j: [String: Any]) -> (Double, String?) {
            let s = j["steps"] as? [[String: Any]] ?? []
            if s.isEmpty { return (status(j) == "completed" ? 1 : 0, nil) }
            let done = s.filter { $0["status"] as? String == "completed" }.count
            let now = s.first { $0["status"] as? String == "in_progress" }?["name"] as? String
            return (Double(done) / Double(s.count), now)
        }
        let name: ([String: Any]) -> String = { $0["name"] as? String ?? "" }
        if let deliver = jobs.first(where: { name($0) == "deliver" }), started(deliver) {
            let (f, now) = steps(deliver)
            return (.packing, 0.93 + 0.06 * f, now ?? "Putting the IPA on a release")
        }
        let route = jobs.filter { name($0).contains(" / ") && ($0["conclusion"] as? String) != "skipped" }
        if route.contains(where: started) {
            let fractions = route.map { steps($0).0 }
            let avg = fractions.reduce(0, +) / Double(max(fractions.count, 1))
            let running = route.first { status($0) == "in_progress" }
            let now = running.flatMap { steps($0).1 }
            let where_ = running.map { Lab.jobLabel(name($0)) } ?? "Building"
            return (.building, 0.20 + 0.72 * avg, now.map { "\(where_): \($0)" } ?? where_)
        }
        if let detect = jobs.first(where: { name($0) == "detect" }), started(detect) {
            let (f, now) = steps(detect)
            return (.reading, 0.04 + 0.16 * f, now ?? "Opening the package")
        }
        return (.queued, 0.03, "Waiting for a free GitHub computer")
    }

    private func finish(_ id: UUID, run: [String: Any], jobs: [[String: Any]], gh: GitHub) async {
        let conclusion = run["conclusion"] as? String ?? ""
        var result: [String: Any]?
        if let deliver = jobs.first(where: { $0["name"] as? String == "deliver" }), let jid = deliver["id"] as? Int,
           deliver["conclusion"] as? String != nil, deliver["conclusion"] as? String != "skipped" {
            result = await gh.result(deliverJobID: jid)
        }
        var ipa = result?["ipa_url"] as? String
        var page = result?["release_url"] as? String
        var share = result?["report_for_developer_url"] as? String
        if (ipa ?? "").isEmpty, let n = run["run_number"] as? Int, let rel = await gh.release(forRunNumber: n) {
            ipa = rel.ipa
            page = rel.page
            share = rel.share
        }
        // the shareable report is a public file on the release; it stays on this phone unless the person shares it
        let shareText = await Lab.text(at: share)
        update(id) {
            if let n = result?["name"] as? String, !n.isEmpty { $0.title = n }
            $0.engine = result?["engine"] as? String
            $0.route = result?["route"] as? String
            if let m = result?["missing_parts"] as? String, !m.isEmpty { $0.missingParts = m }
            $0.missingCalled = result?["missing_called"] as? Int
            $0.reportArtifact = result?["missing_parts_artifact"] as? String
            if let shareText, !shareText.isEmpty { $0.shareText = shareText }
            if let ai = result?["ai"] as? [String: Any] {
                $0.aiStatus = ai["status"] as? String
                $0.aiFilled = ai["filled"] as? Int
            }
            $0.finishedAt = $0.finishedAt ?? Date()
            if let ipa, !ipa.isEmpty {
                $0.phase = .ready
                $0.percent = 1
                $0.ipaURL = ipa
                $0.releaseURL = page
                $0.detail = "Your IPA is ready"
                $0.error = nil
            } else if conclusion == "cancelled" {
                $0.phase = .cancelled
                $0.detail = "The run was stopped"
            } else {
                $0.phase = .failed
                $0.error = Lab.why(result: result, jobs: jobs)
                $0.detail = ""
            }
        }
        let now = conversions.first { $0.id == id }
        log("done=\(now?.phase.rawValue ?? "?") ipa=\(now?.ipaURL ?? "") missing=\(now?.missingParts ?? "-")")
        log("share=\(now?.shareText?.count ?? 0) link=\(now?.shareText.map { Lab.shareLink($0)?.absoluteString.count ?? 0 } ?? 0)")
        if now?.phase == .ready, autoDownload, now?.localIPA == nil { await download(id) }
    }

    static let developer = "duckyisc00l/apk-to-ipa-lab"

    /// A new issue on the developer's repo with the report filled in (line 1 the title, the rest the body). Opening it
    /// sends nothing: the person reads it on GitHub and presses Submit there, under their own account.
    static func shareLink(_ text: String) -> URL? {
        let parts = text.split(separator: "\n", maxSplits: 1, omittingEmptySubsequences: false)
        let title = parts.first.map(String.init) ?? "Missing parts"
        let body = parts.count > 1 ? String(parts[1]).trimmingCharacters(in: .newlines) : ""
        let ok = CharacterSet(charactersIn: "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-._~")
        func enc(_ s: String) -> String { s.addingPercentEncoding(withAllowedCharacters: ok) ?? "" }
        return URL(string: "https://github.com/\(developer)/issues/new?title=\(enc(title))&body=\(enc(body))")
    }

    nonisolated static func text(at link: String?) async -> String? {
        guard let link, let u = URL(string: link), u.scheme == "https",
              let (data, resp) = try? await URLSession.shared.data(from: u), (resp as? HTTPURLResponse)?.statusCode == 200
        else { return nil }
        return String(decoding: data.prefix(16_000), as: UTF8.self)
    }

    /// "web / sim (https://…, Name) / arm" -> "iPhone Simulator check"
    static func jobLabel(_ full: String) -> String {
        let parts = full.components(separatedBy: " / ")
        var job = parts.count > 1 ? parts[1] : full
        if let r = job.range(of: " (") { job = String(job[..<r.lowerBound]) }
        switch job.lowercased() {
        case "ipa", "build", "ios", "build-ios": return "Building the iPhone app"
        case "sim", "simulator": return "iPhone Simulator check"
        case "plan": return "Planning"
        case "linux", "bench": return "Test bench"
        default: return job.isEmpty ? "Building" : job.prefix(1).uppercased() + job.dropFirst()
        }
    }

    static func why(result: [String: Any]?, jobs: [[String: Any]]) -> String {
        if let r = result, r["route"] as? String == "none" {
            let engine = r["engine"] as? String ?? "an engine"
            return "This app is built with \(engine), which the converter can't turn into an IPA yet."
        }
        let failed = jobs.filter { $0["conclusion"] as? String == "failure" }
        if let j = failed.first {
            let job = Lab.jobLabel(j["name"] as? String ?? "")
            let step = (j["steps"] as? [[String: Any]] ?? []).first { $0["conclusion"] as? String == "failure" }?["name"] as? String
            return "\(job) stopped\(step.map { " at “\($0)”" } ?? ""). The run on GitHub has the full log."
        }
        return "No IPA came out of this run. The run on GitHub has the log."
    }

    // MARK: getting the IPA

    func download(_ id: UUID) async {
        guard let c = conversions.first(where: { $0.id == id }), let s = c.ipaURL, let url = URL(string: s),
              downloads[id] == nil else { return }
        downloads[id] = 0
        let fileName = GitHub.safeName(c.title.isEmpty ? "App" : c.title) + ".ipa"
        let dest = Lab.ipaFolder.appendingPathComponent(fileName)
        do {
            try await Lab.fetch(url, to: dest) { p in Task { @MainActor in self.downloads[id] = p } }
            update(id) { $0.localIPA = fileName; $0.error = nil }
            let size = ((try? FileManager.default.attributesOfItem(atPath: dest.path))?[.size] as? NSNumber)?.intValue ?? 0
            log("downloaded=\(size)")
        } catch {
            update(id) { $0.error = "The download didn't finish: \(error.localizedDescription)" }
            log("download_failed=\(error.localizedDescription)")
        }
        downloads[id] = nil
    }

    nonisolated static func fetch(_ url: URL, to dest: URL, progress: @escaping (Double) -> Void) async throws {
        try await withCheckedThrowingContinuation { (cont: CheckedContinuation<Void, Error>) in
            let box = ProgressBox()
            let task = URLSession.shared.downloadTask(with: url) { tmp, resp, err in
                box.watch?.invalidate()
                if let err { cont.resume(throwing: err); return }
                guard let tmp, let http = resp as? HTTPURLResponse, http.statusCode == 200 else {
                    cont.resume(throwing: GitHubError(message: "GitHub didn't send the file."))
                    return
                }
                do {
                    try? FileManager.default.removeItem(at: dest)
                    try FileManager.default.moveItem(at: tmp, to: dest)
                    cont.resume()
                } catch {
                    cont.resume(throwing: error)
                }
            }
            box.watch = task.progress.observe(\.fractionCompleted) { p, _ in progress(p.fractionCompleted) }
            task.resume()
        }
    }

    // MARK: test log (simulator checks only; never the token)

    func log(_ line: String) {
        #if DEBUG
        let url = FileManager.default.urls(for: .cachesDirectory, in: .userDomainMask)[0].appendingPathComponent("apklab-test.log")
        let stamped = "\(ISO8601DateFormatter().string(from: Date())) \(line)\n"
        if let h = try? FileHandle(forWritingTo: url) {
            h.seekToEndOfFile()
            h.write(Data(stamped.utf8))
            try? h.close()
        } else {
            try? Data(stamped.utf8).write(to: url)
        }
        #endif
    }
}

private final class ProgressBox {
    var watch: NSKeyValueObservation?
}
