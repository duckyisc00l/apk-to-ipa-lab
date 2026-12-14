"""Make a React Native host read its JS module name from Info.plist (key RNModuleName) at launch,
so one compiled host serves every app with the same RN version, JS engine and native modules.
Usage: python3 -I ci/fast/rn_runtime_name.py <AppDelegate.m|.mm|.swift>"""
import re, sys

p = sys.argv[1]
s = open(p).read()
if p.endswith(".swift"):
    expr = '(Bundle.main.object(forInfoDictionaryKey: "RNModuleName") as? String ?? "Host")'
    s2 = re.sub(r'(?m)^(.*(?:moduleName|withModuleName).*?)"Host"', lambda m: m.group(1) + expr, s)
else:
    expr = '((NSString *)[[NSBundle mainBundle] objectForInfoDictionaryKey:@"RNModuleName"] ?: @"Host")'
    s2 = s.replace('@"Host"', expr)
n = s2.count("RNModuleName")
if n == 0:
    sys.exit(f"no module name found in {p}")
open(p, "w").write(s2)
print(f"module name now read from Info.plist ({n} place(s)) in {p}")
