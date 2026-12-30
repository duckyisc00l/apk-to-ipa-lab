import Foundation

/// The lab's GitHub calls, the same ones agent/apk2ipa.py makes: put a package in the "inbox" release, start the
/// apk-lab workflow, follow its jobs, and read the IPA link from the deliver job. The token is only ever put in the
/// Authorization header; it is never printed or written to a file.
struct GitHubError: LocalizedError {
    let message: String
    var errorDescription: String? { message }
}

final class GitHub {
    static let api = URL(string: "https://api.github.com")!
    static let workflow = "apk-lab.yml"

    let token: String
    let repo: String

    init(token: String, repo: String) {
        self.token = token
        self.repo = repo
    }

    // MARK: plumbing

    private func makeRequest(_ method: String, _ path: String, json body: Any? = nil) throws -> URLRequest {
        let url = path.hasPrefix("http") ? URL(string: path)! : URL(string: GitHub.api.absoluteString + path)!
        var req = URLRequest(url: url, timeoutInterval: 60)
        req.httpMethod = method
        req.setValue("Bearer \(token)", forHTTPHeaderField: "Authorization")
        req.setValue("application/vnd.github+json", forHTTPHeaderField: "Accept")
        req.setValue("2022-11-28", forHTTPHeaderField: "X-GitHub-Api-Version")
        req.setValue("APKLab-iOS", forHTTPHeaderField: "User-Agent")
        if let body {
            req.httpBody = try JSONSerialization.data(withJSONObject: body)
            req.setValue("application/json", forHTTPHeaderField: "Content-Type")
        }
        return req
    }

    private func check(_ data: Data, _ response: URLResponse, _ what: String) throws {
        guard let http = response as? HTTPURLResponse else { throw GitHubError(message: "No answer from GitHub.") }
        guard (200..<300).contains(http.statusCode) else {
            var msg = ""
            if let obj = try? JSONSerialization.jsonObject(with: data) as? [String: Any], let m = obj["message"] as? String {
                msg = m
            }
            switch http.statusCode {
            case 401: throw GitHubError(message: "GitHub didn't accept the token. Sign in again with a fresh one.")
            case 403 where msg.lowercased().contains("rate limit"):
                throw GitHubError(message: "GitHub's rate limit is up for now. Try again in a few minutes.")
            case let c where (c == 403 || c == 404) && (what.contains("AI key") || what.contains("secrets")):
                throw GitHubError(message: "GitHub said no to \(what) (\(http.statusCode)). Keeping the AI key in your lab needs one more permission on your token: Secrets, Read and write.")
            case 403 where what.contains("making your copy"):
                throw GitHubError(message: "Your token can't make copies: a fine-grained token only reaches the repositories you picked. Tap Make my copy on GitHub, then make a token for your copy and sign in with it.")
            case 403, 404:
                throw GitHubError(message: "GitHub said no to \(what) (\(http.statusCode)). The token needs access to \(repo), with Actions and Contents set to Read and write.")
            default:
                throw GitHubError(message: "GitHub said \(http.statusCode) to \(what)\(msg.isEmpty ? "" : ": \(msg)").")
            }
        }
    }

    @discardableResult
    func call(_ method: String, _ path: String, json body: Any? = nil, what: String) async throws -> Any {
        let req = try makeRequest(method, path, json: body)
        let (data, resp) = try await URLSession.shared.data(for: req)
        try check(data, resp, what)
        if data.isEmpty { return [String: Any]() }
        return (try? JSONSerialization.jsonObject(with: data)) ?? [String: Any]()
    }

    // MARK: account

    /// The token's GitHub username, or nil for a GitHub App or Actions token (they can't read /user).
    func personLogin() async throws -> String? {
        do {
            return (try await call("GET", "/user", what: "the sign-in") as? [String: Any])?["login"] as? String
        } catch let e as GitHubError where e.message.contains("didn't accept") {
            throw e
        } catch {
            return nil
        }
    }

    /// The signed-in login, and whether it can start runs on the lab. (GitHub App and Actions tokens can't read
    /// /user; they get a stand-in name, and the lab's own check decides.)
    func whoAmI() async throws -> (login: String, canRun: Bool) {
        var login = "GitHub token"
        var isPerson = false
        do {
            let me = try await call("GET", "/user", what: "the sign-in") as? [String: Any]
            if let l = me?["login"] as? String { login = l; isPerson = true }
        } catch let e as GitHubError where e.message.contains("didn't accept") {
            throw e
        } catch {}
        let r = try await call("GET", "/repos/\(repo)", what: "the lab \(repo)") as? [String: Any]
        let perms = r?["permissions"] as? [String: Any]
        // an app token's repo answer says push: false even when it may run workflows; only a person's is checked
        let canRun = isPerson ? ((perms?["push"] as? Bool) ?? true) : true
        return (login, canRun)
    }

    // MARK: sending a package

    static func safeName(_ fileName: String) -> String {
        let allowed = CharacterSet(charactersIn: "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789._-")
        return String(fileName.unicodeScalars.map { allowed.contains($0) ? Character($0) : "_" })
    }

    /// Puts a local file in the inbox release (replacing one of the same name) and returns its asset name.
    func uploadToInbox(_ file: URL, progress: @escaping (Double) -> Void) async throws -> String {
        let name = GitHub.safeName(file.lastPathComponent)
        var release: [String: Any]
        do {
            release = (try await call("GET", "/repos/\(repo)/releases/tags/inbox", what: "the inbox release") as? [String: Any]) ?? [:]
        } catch {
            release = (try await call("POST", "/repos/\(repo)/releases",
                                      json: ["tag_name": "inbox", "name": "inbox", "prerelease": true, "body": "APKs sent to the lab"],
                                      what: "making the inbox release") as? [String: Any]) ?? [:]
        }
        for asset in release["assets"] as? [[String: Any]] ?? [] where asset["name"] as? String == name {
            if let id = asset["id"] as? Int {
                try await call("DELETE", "/repos/\(repo)/releases/assets/\(id)", what: "replacing the old \(name)")
            }
        }
        guard let uploadTemplate = release["upload_url"] as? String,
              var parts = URLComponents(string: uploadTemplate.components(separatedBy: "{").first ?? "") else {
            throw GitHubError(message: "GitHub didn't give an upload address for the inbox release.")
        }
        parts.queryItems = [URLQueryItem(name: "name", value: name)]
        var req = try makeRequest("POST", parts.url!.absoluteString)
        req.timeoutInterval = 900
        req.setValue("application/octet-stream", forHTTPHeaderField: "Content-Type")
        let delegate = UploadProgress(progress)
        let (data, resp) = try await URLSession.shared.upload(for: req, fromFile: file, delegate: delegate)
        try check(data, resp, "the upload")
        progress(1)
        return name
    }

    // MARK: runs

    struct Started {
        let runID: Int
        let runNumber: Int?
        let url: String?
    }

    /// Starts the apk-lab workflow. `apk` is a link, gh:owner/repo, fdroid:package, or a file in the inbox release.
    /// `ai` is the AI fill-in setting ("off", "claude", "openai:<model>"...); it is only sent when it's on, so labs
    /// whose apk-lab has no "ai" input still work.
    /// `offline` (sent only when on, for the same reason) makes the converted app run with no internet, as a phone in
    /// airplane mode, so apps and games with an offline mode use it.
    func start(apk: String, name: String, ai: String = "off", offline: Bool = false) async throws -> Started {
        let t0 = Date()
        var inputs: [String: Any] = ["apk": apk, "name": name, "go": "true"]
        if !ai.isEmpty && ai != "off" { inputs["ai"] = ai }
        if offline { inputs["offline"] = "true" }
        let r = try await call("POST", "/repos/\(repo)/actions/workflows/\(GitHub.workflow)/dispatches",
                               json: ["ref": "main", "inputs": inputs, "return_run_details": true],
                               what: "starting the converter") as? [String: Any] ?? [:]
        if let id = r["workflow_run_id"] as? Int {
            for attempt in 0..<10 {
                if let run = try? await self.run(id) {
                    return Started(runID: id, runNumber: run["run_number"] as? Int, url: run["html_url"] as? String)
                }
                if attempt == 9 { break }
                try await Task.sleep(nanoseconds: 3_000_000_000)
            }
            return Started(runID: id, runNumber: nil, url: r["html_url"] as? String)
        }
        // Older API answer (204, no details): find the run that was just started by its title.
        let title = "APK to IPA: \(name.isEmpty ? apk : name)"
        let iso = ISO8601DateFormatter()
        for _ in 0..<20 {
            try await Task.sleep(nanoseconds: 3_000_000_000)
            let list = try await call("GET", "/repos/\(repo)/actions/workflows/\(GitHub.workflow)/runs?event=workflow_dispatch&per_page=10",
                                      what: "finding the run") as? [String: Any]
            for run in list?["workflow_runs"] as? [[String: Any]] ?? [] {
                guard run["display_title"] as? String == title,
                      let created = (run["created_at"] as? String).flatMap(iso.date(from:)),
                      created >= t0.addingTimeInterval(-30),
                      let id = run["id"] as? Int else { continue }
                return Started(runID: id, runNumber: run["run_number"] as? Int, url: run["html_url"] as? String)
            }
        }
        throw GitHubError(message: "The converter started, but its run didn't show up yet. Pull down to refresh in a minute.")
    }

    func run(_ id: Int) async throws -> [String: Any] {
        (try await call("GET", "/repos/\(repo)/actions/runs/\(id)", what: "the run") as? [String: Any]) ?? [:]
    }

    func jobs(_ id: Int) async throws -> [[String: Any]] {
        let r = try await call("GET", "/repos/\(repo)/actions/runs/\(id)/jobs?per_page=50", what: "the run's jobs") as? [String: Any]
        return r?["jobs"] as? [[String: Any]] ?? []
    }

    func cancel(_ id: Int) async throws {
        try await call("POST", "/repos/\(repo)/actions/runs/\(id)/cancel", what: "stopping the run")
    }

    /// The deliver job's one-line JSON result (a check-run annotation titled apk2ipa-result).
    func result(deliverJobID: Int) async -> [String: Any]? {
        guard let notes = try? await call("GET", "/repos/\(repo)/check-runs/\(deliverJobID)/annotations?per_page=50",
                                          what: "the result") as? [[String: Any]] else { return nil }
        for note in notes where note["title"] as? String == "apk2ipa-result" {
            if let msg = note["message"] as? String, let data = msg.data(using: .utf8),
               let obj = try? JSONSerialization.jsonObject(with: data) as? [String: Any] {
                return obj
            }
        }
        return nil
    }

    /// Fallback when the annotation can't be read: the release NAME-ipa-RUNNUMBER and its .ipa.
    func release(forRunNumber n: Int) async -> (ipa: String?, page: String?, share: String?)? {
        guard let rels = try? await call("GET", "/repos/\(repo)/releases?per_page=50", what: "the releases") as? [[String: Any]] else { return nil }
        let pattern = try! NSRegularExpression(pattern: "-ipa-\(n)(-a\\d+)?$")
        for rel in rels {
            guard let tag = rel["tag_name"] as? String,
                  pattern.firstMatch(in: tag, range: NSRange(tag.startIndex..., in: tag)) != nil else { continue }
            let assets = rel["assets"] as? [[String: Any]] ?? []
            func url(_ suffix: String) -> String? {
                assets.first { ($0["name"] as? String ?? "").hasSuffix(suffix) }?["browser_download_url"] as? String
            }
            return (url(".ipa"), rel["html_url"] as? String, url("-report-for-developer.txt"))
        }
        return nil
    }
}

private final class UploadProgress: NSObject, URLSessionTaskDelegate {
    let onProgress: (Double) -> Void
    init(_ onProgress: @escaping (Double) -> Void) { self.onProgress = onProgress }
    func urlSession(_ session: URLSession, task: URLSessionTask, didSendBodyData bytesSent: Int64,
                    totalBytesSent: Int64, totalBytesExpectedToSend: Int64) {
        guard totalBytesExpectedToSend > 0 else { return }
        onProgress(Double(totalBytesSent) / Double(totalBytesExpectedToSend))
    }
}
