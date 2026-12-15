import Foundation

// Each person converts on their own copy of the lab (their own GitHub, their own free Actions minutes and their
// own AI key). Signing in finds that copy; if there isn't one, the app offers to make it.

extension GitHub {
    static let original = Lab.defaultRepo
    static let originalOwner = "duckyisc00l"

    /// True when the repo exists and has the converter in it.
    func hasConverter(_ r: String) async -> Bool {
        (try? await call("GET", "/repos/\(r)/actions/workflows/\(GitHub.workflow)", what: "the lab \(r)")) != nil
    }

    /// The signed-in person's lab: the original if they own it, else their copy called apk-to-ipa-lab, else a fork
    /// of the original under another name. Nil when they don't have one yet.
    func findOwnLab(login: String) async -> String? {
        if login.lowercased() == GitHub.originalOwner { return GitHub.original }
        let guess = "\(login)/apk-to-ipa-lab"
        if await hasConverter(guess) { return guess }
        if let forks = try? await call("GET", "/repos/\(GitHub.original)/forks?per_page=100&sort=newest",
                                       what: "copies of the lab") as? [[String: Any]] {
            for f in forks {
                let owner = (f["owner"] as? [String: Any])?["login"] as? String ?? ""
                if owner.lowercased() == login.lowercased(), let full = f["full_name"] as? String,
                   await hasConverter(full) {
                    return full
                }
            }
        }
        return nil
    }

    /// Forks the original lab into the signed-in account and switches its converter on. Returns the copy's name
    /// and whether every converter workflow could be switched on.
    func makeOwnCopy(login: String, status: @escaping @MainActor (String) -> Void) async throws -> (repo: String, on: Bool) {
        await status("Making your copy on GitHub…")
        let f = try await call("POST", "/repos/\(GitHub.original)/forks", json: ["default_branch_only": true],
                               what: "making your copy of the lab") as? [String: Any]
        let full = f?["full_name"] as? String ?? "\(login)/apk-to-ipa-lab"
        await status("Waiting for GitHub to finish copying…")
        var ready = false
        for _ in 0..<36 {   // usually seconds, now and then a few minutes
            if await hasConverter(full) { ready = true; break }
            try await Task.sleep(nanoseconds: 5_000_000_000)
        }
        guard ready else {
            throw GitHubError(message: "GitHub is still copying the lab to \(full). Give it a minute and tap the button again.")
        }
        await status("Switching on the converter…")
        let on = await switchOnConverter(full)
        return (full, on)
    }

    /// GitHub keeps a new copy's workflows switched off until its owner says yes. This switches on the converter
    /// and the workflows it calls, and nothing else.
    func switchOnConverter(_ r: String) async -> Bool {
        var todo = [GitHub.workflow], seen = Set<String>(), allOn = true
        while let w = todo.popLast() {
            guard seen.insert(w).inserted else { continue }
            if let info = try? await call("GET", "/repos/\(r)/actions/workflows/\(w)", what: w) as? [String: Any],
               (info["state"] as? String) != "active" {
                do { _ = try await call("PUT", "/repos/\(r)/actions/workflows/\(w)/enable", what: "switching on \(w)") }
                catch { allOn = false }
            }
            if let file = try? await call("GET", "/repos/\(r)/contents/.github/workflows/\(w)", what: w) as? [String: Any],
               let b64 = (file["content"] as? String)?.replacingOccurrences(of: "\n", with: ""),
               let data = Data(base64Encoded: b64), let text = String(data: data, encoding: .utf8) {
                for line in text.split(separator: "\n") {
                    if let range = line.range(of: "uses: ./.github/workflows/") {
                        todo.append(String(line[range.upperBound...]).trimmingCharacters(in: .whitespaces))
                    }
                }
            }
        }
        return allOn
    }
}
