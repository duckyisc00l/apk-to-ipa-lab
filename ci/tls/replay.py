"""Send a captured TLS ClientHello (hex, record included) to HOST:443 and print the server's first answer; then the
same hello with one part changed at a time (each extension left out, the cipher list cut to modern suites, the SNI set
to HOST), to find what a server objects to.   python3 replay.py HOST HEX"""
import socket, struct, sys

ALERTS = {0: "close_notify", 10: "unexpected_message", 20: "bad_record_mac", 40: "handshake_failure", 42: "bad_certificate",
          47: "illegal_parameter", 50: "decode_error", 51: "decrypt_error", 70: "protocol_version", 71: "insufficient_security",
          80: "internal_error", 86: "inappropriate_fallback", 109: "missing_extension", 110: "unsupported_extension",
          112: "unrecognized_name", 120: "no_application_protocol"}
EXT = {0: "server_name", 5: "status_request", 10: "supported_groups", 11: "ec_point_formats", 13: "signature_algorithms",
       15: "heartbeat", 16: "alpn", 21: "padding", 22: "encrypt_then_mac", 23: "extended_master_secret", 35: "session_ticket",
       13172: "next_protocol_negotiation", 30031: "channel_id_old", 30032: "channel_id", 65281: "renegotiation_info"}

def parse(rec):
    body = rec[5:]; hs = body[4:]
    i = 2 + 32; sid = hs[i]; i += 1 + sid
    cl = struct.unpack(">H", hs[i:i + 2])[0]; ciphers = [struct.unpack(">H", hs[i + 2 + j:i + 4 + j])[0] for j in range(0, cl, 2)]; i += 2 + cl
    comp = hs[i]; comps = hs[i + 1:i + 1 + comp]; i += 1 + comp
    exts = []
    if i < len(hs):
        el = struct.unpack(">H", hs[i:i + 2])[0]; j = i + 2
        while j < i + 2 + el:
            t, l = struct.unpack(">HH", hs[j:j + 4]); exts.append((t, hs[j + 4:j + 4 + l])); j += 4 + l
    return hs[:2], hs[2:34], hs[34:35 + sid], ciphers, comps, exts

def build(rec_ver, ver, rnd, sid, ciphers, comps, exts):
    hs = ver + rnd + sid + struct.pack(">H", 2 * len(ciphers)) + b"".join(struct.pack(">H", c) for c in ciphers)
    hs += bytes([len(comps)]) + comps
    e = b"".join(struct.pack(">HH", t, len(d)) + d for t, d in exts)
    if exts: hs += struct.pack(">H", len(e)) + e
    msg = b"\x01" + struct.pack(">I", len(hs))[1:] + hs
    return b"\x16" + rec_ver + struct.pack(">H", len(msg)) + msg

def sni(host):
    n = host.encode(); e = b"\x00" + struct.pack(">H", len(n)) + n
    return struct.pack(">H", len(e)) + e

def send(host, rec):
    try:
        s = socket.create_connection((host, 443), timeout=10); s.sendall(rec); r = b""
        while len(r) < 7:
            c = s.recv(4096)
            if not c: break
            r += c
        s.close()
    except Exception as e:
        return "no answer: %s" % e
    if not r: return "connection closed with no answer"
    if r[0] == 21 and len(r) >= 7: return "ALERT %s (record version %02x%02x)" % (ALERTS.get(r[6], r[6]), r[1], r[2])
    if r[0] == 22: return "SERVER HELLO (record version %02x%02x, handshake version %s)" % (r[1], r[2], r[9:11].hex() if len(r) >= 11 else "?")
    return "other: " + r[:16].hex()

host, rec = sys.argv[1], bytes.fromhex(sys.argv[2])
ver, rnd, sid, ciphers, comps, exts = parse(rec)
print("hello: %d bytes, version %s, %d cipher suites, compression %s" % (len(rec), ver.hex(), len(ciphers), comps.hex()))
print("  suites: " + " ".join("%04x" % c for c in ciphers))
print("  extensions: " + ", ".join("%s(%d bytes)%s" % (EXT.get(t, t), len(d), (" " + d[5:].decode("latin1")) if t == 0 else "") for t, d in exts))
print("as it is: " + send(host, rec))
withsni = [(t, d) for t, d in exts if t != 0] + [(0, sni(host))]
print("SNI set to %s: %s" % (host, send(host, build(rec[1:3], ver, rnd, sid, ciphers, comps, [(0, sni(host))] + [(t, d) for t, d in exts if t != 0]))))
for k, (t, d) in enumerate(exts):
    rest = [x for x in exts if x[0] != t]
    if t != 0: rest = [(0, sni(host))] + [x for x in rest if x[0] != 0]
    print("without %s: %s" % (EXT.get(t, t), send(host, build(rec[1:3], ver, rnd, sid, ciphers, comps, rest))))
modern = [c for c in ciphers if c in (0xc02f, 0xc030, 0xc02b, 0xc02c, 0x009c, 0x009d, 0xc013, 0xc014, 0x002f, 0x0035, 0x00ff)]
base = [(0, sni(host))] + [x for x in exts if x[0] != 0]
print("modern suites only (%d): %s" % (len(modern), send(host, build(rec[1:3], ver, rnd, sid, modern, comps, base))))
print("record version 0303: " + send(host, build(b"\x03\x03", ver, rnd, sid, ciphers, comps, base)))
