#!/usr/bin/env python3
"""a32: make a32gl.c (OpenGL ES calls from 32-bit code) from a32gl.txt. Each handler reads the guest's arguments
(softfp: floats in core registers, 64-bit values in register pairs) and calls the 64-bit path's lxs_gl* function,
which reaches iOS's OpenGL ES. Sync objects become handles; strings and mapped buffers are copied into the guest."""
import os, re, sys
here = os.path.dirname(os.path.abspath(__file__))
CT = {"W": "uint64_t", "u": "unsigned", "i": "int", "f": "float", "l": "long", "q": "int64_t", "p": "void *", "H": "void *",
      "v": "void", "S": "const unsigned char *", "M": "void *", "A": "void *"}
out = ["// made by gen_gl.py from a32gl.txt: do not edit", "#include <stdint.h>", "#include <stdio.h>", "#include <stdlib.h>",
       "#include <string.h>", '#include "a32sys.h"', '#include "a32gl.h"',
       "void lxs_glGetIntegerv(unsigned, void *) __attribute__((weak));   // which buffers are bound (pointer or offset)",
       "extern unsigned long a32gl_draws; extern uint64_t a32gl_verts;   // a32ndk.c's frame report", ""]
names = []
for ln in open(os.path.join(here, "a32gl.txt")):
    ln = ln.split("#")[0].strip()
    if not ln:
        continue
    r, name, args = re.match(r"(\w)\s+(\w+)\((\w*)\)$", ln).groups()
    proto = "%s lxs_%s(%s) __attribute__((weak));" % (CT[r], name, ", ".join(CT[a] for a in args) or "void")
    if name == "glGetIntegerv":
        proto = ""
    L = [proto, "static void g_%s(struct a32ctx *c) {" % name, "    struct a32cur k = a32cur_regs(c); (void)k;"]
    vals, frees = [], []
    for j, a in enumerate(args):
        v = "a%d" % j
        if a == "u":
            L.append("    unsigned %s = a32cur_w(&k);" % v)
        elif a == "W":   # an unsigned past the eighth argument: the shim's wrapper takes it in a 64-bit slot (lx_egl.c)
            L.append("    uint64_t %s = a32cur_w(&k);" % v)
        elif a == "i":
            L.append("    int %s = (int)a32cur_w(&k);" % v)
        elif a == "f":
            L.append("    float %s; { uint32_t b = a32cur_w(&k); memcpy(&%s, &b, 4); }" % (v, v))
        elif a == "l":
            L.append("    long %s = (long)(int32_t)a32cur_w(&k);" % v)
        elif a == "q":
            L.append("    int64_t %s = (int64_t)a32cur_q(&k);" % v)
        elif a == "p":
            L.append("    uint32_t g%d = a32cur_w(&k); void *%s = g%d ? A32_G(c, g%d) : NULL;" % (j, v, j, j))
        elif a == "H":
            L.append("    void *%s = a32gl_sync_host(a32cur_w(&k));" % v)
        elif a == "A":   # an array of guest pointers (glShaderSource's strings), as many as the argument before says
            L.append("    uint32_t g%d = a32cur_w(&k); const void *t%d[64], **h%d = NULL; int n%d = (int)a%d;" % (j, j, j, j, j - 1))
            L.append("    if (g%d && n%d > 0) { h%d = n%d <= 64 ? t%d : malloc((size_t)n%d * sizeof *h%d);" % (j, j, j, j, j, j, j))
            L.append("        for (int e = 0; h%d && e < n%d; e++) { uint32_t x = ((uint32_t *)A32_G(c, g%d))[e]; h%d[e] = x ? A32_G(c, x) : NULL; } }" % (j, j, j, j))
            L.append("    void *%s = (void *)h%d;" % (v, j))
            frees.append("    if (h%d && h%d != t%d) free(h%d);" % (j, j, j, j))
        vals.append(v)
    L.append("    if (!lxs_%s) { a32gl_missing(\"%s\"); return; }" % (name, name))
    call = "lxs_%s(%s)" % (name, ", ".join(vals))
    if name == "glVertexAttribPointer" or name == "glVertexAttribIPointer":
        # a client-side array (no buffer bound) is a guest pointer; with a buffer bound it is an offset: pass it as is
        L.insert(-1, "    { int bound = 0; if (lxs_glGetIntegerv) lxs_glGetIntegerv(0x8894, &bound); if (bound) %s = (void *)(uintptr_t)g%d; }"
                 % (vals[-1], len(args) - 1))
    if name.startswith("glDraw") and name != "glDrawBuffers":   # counted for the frame report (a32ndk.c, LAB_THREADS)
        cnt = {"glDrawArrays": "a2", "glDrawArraysInstanced": "a2", "glDrawElements": "a1", "glDrawElementsInstanced": "a1",
               "glDrawRangeElements": "a3"}.get(name)
        L.insert(-1, "    a32gl_draws++;%s" % ((" a32gl_verts += (uint64_t)(%s > 0 ? %s : 0);" % (cnt, cnt)) if cnt else ""))
    if name in ("glDrawElements", "glDrawElementsInstanced", "glDrawRangeElements"):
        idx = {"glDrawElements": 3, "glDrawElementsInstanced": 3, "glDrawRangeElements": 5}[name]
        L.insert(-1, "    { int bound = 0; if (lxs_glGetIntegerv) lxs_glGetIntegerv(0x8895, &bound); if (bound) a%d = (void *)(uintptr_t)g%d; }"
                 % (idx, idx))
    if frees:   # a result is kept while the copies are let go
        L.append("    %s%s;" % ("" if r == "v" else "uint32_t res = (uint32_t)(uintptr_t)", call))
        L += frees
        if r != "v":
            L.append("    c->r[0] = res;")
    elif r == "v":
        L.append("    %s;" % call)
    elif r in "ui":
        L.append("    c->r[0] = (uint32_t)%s;" % call)
    elif r == "H":
        L.append("    c->r[0] = a32gl_sync_guest(%s);" % call)
    elif r == "S":
        L.append("    c->r[0] = a32gl_string(c, %s);" % call)
    elif r == "M":
        L.append("    c->r[0] = a32gl_map(c, a0, a1, a2, a3, %s);" % call)
    L.append("}")
    out += L
    names.append(name)
out.append("void a32_gl_bind(void) {")
out.append("    static const struct { const char *n; a32_handler h; } t[] = {")
out += ["        {\"%s\", g_%s}," % (n, n) for n in names]
out.append("    };")
out.append("    for (size_t i = 0; i < sizeof t / sizeof *t; i++) a32_bind(t[i].n, t[i].h);")
out.append("}")
open(os.path.join(here, "a32gl.c"), "w").write("\n".join(out) + "\n")
print("a32gl.c: %d functions" % len(names))
