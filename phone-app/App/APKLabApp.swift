import SwiftUI

@main
struct APKLabApp: App {
    @StateObject private var lab = Lab()
    @Environment(\.scenePhase) private var scenePhase

    var body: some Scene {
        WindowGroup {
            RootView()
                .environmentObject(lab)
                .onOpenURL { lab.handleOpen($0) }
                .task { await TestHooks.run(lab) }
        }
        .onChange(of: scenePhase) { phase in
            if phase == .active {
                lab.resumePolling()
                Task { await lab.refreshAll() }
            }
        }
    }
}

/// Simulator checks drive the app through launch environment variables (Debug builds only; the IPA you install is a
/// Release build and has none of this). APKLAB_TEST_TOKEN signs in, APKLAB_TEST_FILE (a file in Documents) or
/// APKLAB_TEST_LINK starts a conversion, APKLAB_TEST_OPEN_LATEST opens the newest conversion, APKLAB_TEST_SHARE turns on sharing reports.
enum TestHooks {
    @MainActor
    static func run(_ lab: Lab) async {
        #if DEBUG
        let env = ProcessInfo.processInfo.environment
        if let repo = env["APKLAB_TEST_REPO"], !repo.isEmpty { lab.pickLab(repo) }
        if env["APKLAB_TEST_SHARE"] == "1" { lab.shareReports = true }
        if let t = env["APKLAB_TEST_TOKEN"], !t.isEmpty, lab.token == nil {
            do {
                try await lab.signIn(token: t)
                lab.log("signed_in=\(lab.login ?? "?")")
            } catch {
                lab.log("sign_in_failed=\(error.localizedDescription)")
                return
            }
        }
        // sign-in's own-lab check for someone else's account (the test token has no username of its own)
        if let who = env["APKLAB_TEST_LOGIN"], !who.isEmpty {
            let (oldLogin, oldRepo) = (lab.login, lab.repo)
            lab.repoPinned = false
            lab.login = who
            await lab.findLab(login: who)
            try? await Task.sleep(nanoseconds: 15_000_000_000)   // time for a screenshot of the offer
            lab.login = oldLogin
            lab.pickLab(oldRepo)
            lab.log("lab_restored")
            return
        }
        // lock a test value with a test public key, so the check can unlock it the way GitHub does
        if let pk = env["APKLAB_TEST_SEAL_PK"], let msg = env["APKLAB_TEST_SEAL_MSG"] {
            lab.log("sealed=\(GitHub.seal(msg, publicKeyBase64: pk) ?? "nil")")
        }
        if env["APKLAB_TEST_PICK"] == "1" {
            try? await Task.sleep(nanoseconds: 2_000_000_000)
            lab.showPicker = true
            lab.log("picker_shown")
            return
        }
        if env["APKLAB_TEST_SETTINGS"] == "1" {
            lab.showSettings = true
            return
        }
        if let f = env["APKLAB_TEST_FILE"], !f.isEmpty {
            let src = Lab.documents.appendingPathComponent(f)
            if let copy = try? lab.takeFile(src) {
                lab.incomingFile = copy
                try? await Task.sleep(nanoseconds: 4_000_000_000)   // time for a screenshot of the chosen file
                let id = lab.convert(file: copy, link: "", name: env["APKLAB_TEST_NAME"] ?? "", ai: env["APKLAB_TEST_AI"] ?? "off")
                lab.incomingFile = nil
                lab.path = [id]
            } else {
                lab.log("test_file_missing=\(f)")
            }
        } else if let link = env["APKLAB_TEST_LINK"], !link.isEmpty {
            let id = lab.convert(file: nil, link: link, name: env["APKLAB_TEST_NAME"] ?? "", ai: env["APKLAB_TEST_AI"] ?? "off")
            lab.path = [id]
        } else if env["APKLAB_TEST_OPEN_LATEST"] == "1", let first = lab.conversions.first {
            lab.path = [first.id]
            await lab.refresh(first.id)
        }
        #endif
    }
}
