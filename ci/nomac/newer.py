"""Names newer than the Linux tools' iOS 16.5 SDK, added to its library stubs so apps that use them link.
A library built with a newer Xcode (MoltenVK, an SDK) checks the iOS version before it uses such a class and refers to it
weakly, so on an older iPhone the name is simply absent; the linker only wants to know which framework it belongs to.

  python3 -I newer.py SDK                  the names in KNOWN
  python3 -I newer.py SDK link.log         also every Apple class that link log calls undefined; exit 0 if it added any
"""
import os, re, sys

KNOWN = {"Metal": ["MTLResidencySetDescriptor", "MTLLogStateDescriptor", "MTL4CommandQueueDescriptor", "MTL4CommandAllocatorDescriptor", "MTL4CompilerDescriptor", "MTLTensorDescriptor"]}
PREFIX = [("MTK", "MetalKit"), ("MTL", "Metal"), ("CA", "QuartzCore"), ("UI", "UIKit"), ("AVAudio", "AVFAudio"), ("AV", "AVFoundation"), ("CM", "CoreMotion"), ("NS", "Foundation"), ("SK", "StoreKit"),
          ("WK", "WebKit"), ("GC", "GameController"), ("MK", "MapKit"), ("PH", "Photos"), ("UN", "UserNotifications"), ("CL", "CoreLocation"), ("AS", "AuthenticationServices")]


def add(sdk, fw, names):
    p = os.path.join(sdk, "System/Library/Frameworks", fw + ".framework", fw + ".tbd")
    if not os.path.isfile(p): return 0
    s = open(p, encoding="utf-8", errors="surrogateescape").read(); new = [n for n in names if not re.search(rf"\b{re.escape(n)}\b", s)]
    m = re.search(r"^targets:\s*\[([^\]]*)\]", s, re.M)
    if not new or not m or "\nexports:" not in s: return 0
    t = [x.strip() for x in m.group(1).split(",") if "arm64" in x]
    s = s.replace("\nexports:", f"\nexports:\n  - targets:         [ {', '.join(t)} ]\n    objc-classes:    [ {', '.join(new)} ]", 1)
    if os.path.islink(p): os.unlink(p)
    open(p, "w", encoding="utf-8", errors="surrogateescape").write(s); return len(new)


sdk = sys.argv[1]; n = 0
if len(sys.argv) > 2:
    und = set(re.findall(r"undefined symbol: _?OBJC_CLASS_\$_(\w+)", open(sys.argv[2], errors="replace").read()))
    for c in sorted(und):
        fw = next((f for p, f in PREFIX if c.startswith(p)), None)
        k = add(sdk, fw, [c]) if fw else 0
        n += k
        if k: print(f"newer than the SDK here: {c} ({fw})")
    sys.exit(0 if n else 1)
for fw, names in KNOWN.items(): n += add(sdk, fw, names)
