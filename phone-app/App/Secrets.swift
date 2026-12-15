import Foundation
import Sodium

/// The person's own AI key goes into THEIR copy of the lab as the AI_API_KEY Actions secret, which is what the
/// apk-lab workflow's AI fill-in reads. GitHub's rule for secrets: lock the value on this device with the repo's
/// public key (a libsodium sealed box) and send only the locked bytes. The key is not kept on the iPhone.
extension GitHub {
    static let aiSecret = "AI_API_KEY"

    /// Sealed box of `value` for a base64 public key; base64 of the result, or nil if the key is malformed.
    static func seal(_ value: String, publicKeyBase64: String) -> String? {
        guard let pk = Data(base64Encoded: publicKeyBase64), pk.count == 32,
              let sealed = Sodium().box.seal(message: Array(value.utf8), recipientPublicKey: Array(pk)) else { return nil }
        return Data(sealed).base64EncodedString()
    }

    func saveAIKey(_ key: String) async throws {
        let value = key.trimmingCharacters(in: .whitespacesAndNewlines)
        guard !value.isEmpty else { throw GitHubError(message: "Paste the key first.") }
        let pk = try await call("GET", "/repos/\(repo)/actions/secrets/public-key", what: "the lab's lock for secrets") as? [String: Any]
        guard let keyID = pk?["key_id"] as? String, let b64 = pk?["key"] as? String,
              let locked = GitHub.seal(value, publicKeyBase64: b64) else {
            throw GitHubError(message: "GitHub's lock for \(repo) didn't look right, so nothing was sent.")
        }
        try await call("PUT", "/repos/\(repo)/actions/secrets/\(GitHub.aiSecret)",
                       json: ["encrypted_value": locked, "key_id": keyID], what: "saving the AI key")
    }

    /// When the AI key secret was last set, nil if there is none.
    func aiKeyUpdated() async throws -> Date? {
        let req = URLRequest(url: URL(string: GitHub.api.absoluteString + "/repos/\(repo)/actions/secrets/\(GitHub.aiSecret)")!)
        var r = req
        r.setValue("Bearer \(token)", forHTTPHeaderField: "Authorization")
        r.setValue("application/vnd.github+json", forHTTPHeaderField: "Accept")
        r.setValue("APKLab-iOS", forHTTPHeaderField: "User-Agent")
        let (data, resp) = try await URLSession.shared.data(for: r)
        let code = (resp as? HTTPURLResponse)?.statusCode ?? 0
        if code == 404 { return nil }
        if code == 403 { throw GitHubError(message: "This token can't see \(repo)'s secrets. It needs the repo scope.") }
        guard code == 200, let obj = try? JSONSerialization.jsonObject(with: data) as? [String: Any] else {
            throw GitHubError(message: "Couldn't check the AI key on \(repo) (\(code)).")
        }
        let s = (obj["updated_at"] as? String) ?? (obj["created_at"] as? String) ?? ""
        return ISO8601DateFormatter().date(from: s) ?? Date.distantPast
    }

    func deleteAIKey() async throws {
        try await call("DELETE", "/repos/\(repo)/actions/secrets/\(GitHub.aiSecret)", what: "removing the AI key")
    }
}
