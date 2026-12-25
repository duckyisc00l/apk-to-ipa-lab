#!/usr/bin/env python3
"""a32: make a32sys.c (handlers that call the host's C library) from a32sys.txt"""
import os, re, sys
here = os.path.dirname(os.path.abspath(__file__))
PATH_FNS = {"open": 0, "access": 0, "openat": 1, "faccessat": 1, "readlink": 0, "mkdir": 0}
CT = {"i": "int32_t", "u": "uint32_t", "l": "long", "z": "size_t", "o": "int64_t", "q": "int64_t", "d": "double",
      "f": "float", "p": "void *", "m": "unsigned", "v": "void", "P": "void *", "A": "void *"}
out = ["// made by gen_sys.py from a32sys.txt: do not edit", "#define _GNU_SOURCE", "#include <errno.h>",
       "#include <arpa/inet.h>", "#include <fnmatch.h>", "#include <net/if.h>",
       "#ifdef __linux__", "#include <sys/epoll.h>", "#endif", "#include <math.h>",
       "#include <stdint.h>", "#include <stdio.h>", "#include <stdlib.h>", "#include <string.h>", "#include <ctype.h>", "#include <wctype.h>",
       "#include <wchar.h>", "#include <fcntl.h>", "#include <unistd.h>", "#include <poll.h>", "#include <sched.h>",
       "#include <signal.h>", "#include <sys/file.h>", "#include <sys/ioctl.h>", "#include <sys/resource.h>",
       "#include <sys/socket.h>", "#include <sys/stat.h>", "#include <sys/types.h>",
       '#include "a32rt.h"', '#include "a32sys.h"', ""]
# the 64-bit path's shim (ci/natives/lx/shim) has Android-semantics versions (lxs_<name>) that turn Android flags,
# paths and error numbers into the iPhone's; an iPhone build (A32_WITH_LX) calls those where they exist
lxs, lxv = {}, set()
shim = os.path.join(here, "..", "lx", "shim")
for f in sorted(os.listdir(shim)) if os.path.isdir(shim) else []:
    if f.endswith(".c"):
        for ret, nm, params in re.findall(r"^LXS\(([^,]*),\s*(\w+)\s*,\s*([^)]*)\)", open(os.path.join(shim, f)).read(), re.M):
            # the shim's own prototype, with its struct and handle types as void * (only plain ones are used here)
            fix = lambda t: re.sub(r"\b(const\s+)?(struct\s+\w+|FILE|DIR)\s*\*", "void *", t)
            lxs[nm] = "%s lxs_%s(%s);" % (fix(ret.strip()), nm, fix(params.strip()) or "void")
        src = open(os.path.join(shim, f)).read()
        fix = lambda t: re.sub(r"\b(const\s+)?(struct\s+\w+|FILE|DIR)\s*\*", "void *", t)
        for ret, nm, params in re.findall(r"^W\(([^,]*),\s*(\w+)\s*,\s*\(([^)]*)\)", src, re.M):
            lxs.setdefault(nm, "%s lxs_%s(%s);" % (fix(ret.strip()), nm, fix(params.strip()) or "void"))
        for nm in re.findall(r"^int lxv_(\w+)\(uint64_t \*r, struct lx_va \*ap\)", src, re.M):
            lxv.add(nm)
binds, seen = [], set()
for ln in open(os.path.join(here, "a32sys.txt")):
    ln = ln.split("#")[0].strip()
    if not ln:
        continue
    m = re.match(r"(\w)\s+(\w+)\((\w*)\)(?:\s*=\s*(\w+))?$", ln)
    if not m:
        sys.exit("a32sys.txt: can't read: " + ln)
    r, name, args, host = m.groups()
    host = host or name
    if name in seen:
        continue
    seen.add(name)
    L = ["static void s_%s(struct a32ctx *c) {" % name, "    struct a32cur k = a32cur_regs(c); (void)k;"]
    vals = []
    for j, a in enumerate(args):
        v = "a%d" % j
        if a in "ium":
            L.append("    %s %s = (%s)a32cur_w(&k);" % (CT[a], v, CT[a]) if a != "i" else
                     "    int32_t %s = (int32_t)a32cur_w(&k);" % v)
        elif a == "l":
            L.append("    long %s = (long)(int32_t)a32cur_w(&k);" % v)
        elif a in "zp":
            if a == "z":
                L.append("    size_t %s = (size_t)a32cur_w(&k);" % v)
            else:
                L.append("    uint32_t g%d = a32cur_w(&k); void *%s = g%d ? A32_G(c, g%d) : NULL;" % (j, v, j, j))
        elif a == "o":
            L.append("    int64_t %s = (int64_t)(int32_t)a32cur_w(&k);" % v)
        elif a == "q":
            L.append("    int64_t %s = (int64_t)a32cur_q(&k);" % v)
        elif a == "d":
            L.append("    double %s; { uint64_t b = a32cur_q(&k); memcpy(&%s, &b, 8); }" % (v, v))
        elif a == "f":
            L.append("    float %s; { uint32_t b = a32cur_w(&k); memcpy(&%s, &b, 4); }" % (v, v))
        else:
            sys.exit("a32sys.txt: unknown letter %s in %s" % (a, name))
        vals.append(v)
    call = "H_%s(%s)" % (name, ", ".join(vals))
    if host in lxv and host not in lxs:   # the shim's variadic form takes the arguments as an array of registers
        regs = ", ".join("(uint64_t)(uintptr_t)%s" % v if a in "p" else "(uint64_t)(int64_t)%s" % v for a, v in zip(args, vals))
        out += ["#ifdef A32_WITH_LX", "struct lx_va; int lxv_%s(uint64_t *r, struct lx_va *ap);" % host,
                "#define H_%s(...) ({ uint64_t r_[8] = {%s}; lxv_%s(r_, NULL); })" % (name, regs.replace("a", "a") , host),
                "#else", "#define H_%s %s" % (name, host), "#endif"]
    elif host in lxs:
        out += ["#ifdef A32_WITH_LX", lxs[host], "#define H_%s lxs_%s" % (name, host), "#else", "#define H_%s %s" % (name, host), "#endif"]
    else:
        out.append("#define H_%s %s" % (name, host))
    if r == "v":
        L.append("    %s;" % call)
    elif r in "iu" and name in PATH_FNS:   # a failed open/access of a path is reported on the Linux bench
        L.append("    c->r[0] = (uint32_t)%s;" % call)
        L.append("    A32_TRACE_PATH(\"%s\", (const char *)a%d, (int32_t)c->r[0] < 0);" % (name, PATH_FNS[name]))
    elif r in "iu":
        L.append("    c->r[0] = (uint32_t)%s;" % call)
    elif r in "lzo":
        L.append("    c->r[0] = (uint32_t)(int64_t)%s;" % call)
    elif r == "q":
        L.append("    uint64_t x = (uint64_t)%s; c->r[0] = (uint32_t)x; c->r[1] = (uint32_t)(x >> 32);" % call)
    elif r == "d":
        L.append("    double x = %s; uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);" % call)
    elif r == "f":
        L.append("    float x = %s; memcpy(&c->r[0], &x, 4);" % call)
    elif r == "P":
        L.append("    c->r[0] = a32_guest_ptr(c, %s);" % call)
    elif r == "A":
        L.append("    c->r[0] = %s ? g0 : 0;" % call)
    L.append("    a32_errno_out(c);")
    L.append("}")
    out += L
    binds.append(name)
out.append("void a32_sys_gen_bind(void) {")
out.append("    static const struct { const char *n; a32_handler h; } t[] = {")
out += ["        {\"%s\", s_%s}," % (n, n) for n in binds]
out.append("    };")
out.append("    for (size_t i = 0; i < sizeof t / sizeof *t; i++) a32_bind(t[i].n, t[i].h);")
out.append("}")
open(os.path.join(here, "a32sys.c"), "w").write("\n".join(out) + "\n")
print("a32sys.c: %d functions" % len(binds))
