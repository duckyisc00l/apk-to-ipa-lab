#!/usr/bin/env python3
"""Generate the Android-lite runtime's OpenGL ES layer from Android's own API and Khronos's C headers.
   python3 ci/droid/gl/gen.py <android.jar> <khronos header dir> <runtime dir>
android.jar gives the Java side exactly (android.opengl.GLES10/11/20/30 and javax.microedition.khronos.opengles.GL10/11:
names, overloads, constants); the GLES headers (OpenGL-Registry, api/GLES, GLES2, GLES3) give each C function's types.
Writes (all generated, don't edit by hand):
  src/lab/droid/gl/Gl.java              one interface with every GL call (the platform implements it)
  src/lab/droid/gl/NoGl.java            does nothing, returns harmless values (Linux test bench; base for HeadlessGl)
  src/lab/droid/gl/GL10Impl.java        the GL10/GL11 object GLSurfaceView hands to renderers, calling Gl
  src/android/opengl/GLES10/11/20/30.java   Android's classes: constants + static calls into Gl
  src/javax/microedition/khronos/opengles/*.java   Android's GL10/GL11 interfaces
  ios/lab/droid/ios/IosGlBase.java      Gl on iPhone: each call bridged straight to the C function (MobiVM Bro)
The few calls C can't take as-is (strings out, string arrays, mapped buffers) are written by hand in IosGl / HeadlessGl.
"""
import os, re, subprocess, sys

JAR, KHR, RT = sys.argv[1:4]
HAND = {  # Java calls written by hand (IosGl.java, HeadlessGl.java): (name, java param types)
    ("glShaderSource", ("int", "java.lang.String")),
    ("glGetShaderInfoLog", ("int",)), ("glGetProgramInfoLog", ("int",)), ("glGetShaderSource", ("int",)),
    ("glGetActiveAttrib", ("int", "int", "int[]", "int", "int[]", "int")), ("glGetActiveUniform", ("int", "int", "int[]", "int", "int[]", "int")),
    ("glGetActiveAttrib", ("int", "int", "java.nio.IntBuffer", "java.nio.IntBuffer")), ("glGetActiveUniform", ("int", "int", "java.nio.IntBuffer", "java.nio.IntBuffer")),
    ("glGetTransformFeedbackVarying", ("int", "int", "int[]", "int", "int[]", "int")), ("glGetTransformFeedbackVarying", ("int", "int", "java.nio.IntBuffer", "java.nio.IntBuffer")),
    ("glTransformFeedbackVaryings", ("int", "java.lang.String[]", "int")),
    ("glGetUniformIndices", ("int", "java.lang.String[]", "int[]", "int")), ("glGetUniformIndices", ("int", "java.lang.String[]", "java.nio.IntBuffer")),
    ("glMapBufferRange", ("int", "int", "int", "int")), ("glGetBufferPointerv", ("int", "int")),
    ("glGetActiveUniformBlockName", ("int", "int")),
}

def javap(cls, consts=False):
    a = ["javap", "-cp", JAR] + (["-constants"] if consts else []) + [cls]
    return subprocess.run(a, capture_output=True, text=True).stdout

def methods(cls, static=True):
    out = []
    for l in javap(cls).splitlines():
        m = re.match(r"\s*public (?:static native |static |abstract )([\w.\[\]]+) (gl\w+)\((.*)\);", l)   # static: the client-array wrappers (glVertexAttribPointer(..., Buffer) and friends)
        if m:
            ps = tuple(p.strip() for p in m.group(3).split(",") if p.strip())
            out.append((m.group(2), m.group(1), ps))
    return out

def constants(cls):
    out = []
    for l in javap(cls, True).splitlines():
        m = re.match(r"\s*public static final (int|long|float|java\.lang\.String) (\w+) = (.*);", l)
        if m: out.append((m.group(1), m.group(2), m.group(3)))
    return out

def cprotos():
    p = {}
    for f in ("GLES/gl.h", "GLES/glext.h", "GLES2/gl2.h", "GLES3/gl3.h"):
        path = os.path.join(KHR, f)
        if not os.path.exists(path): path = os.path.join(KHR, f.replace("/", "_"))
        if not os.path.exists(path): continue
        for m in re.finditer(r"GL_API(?:CALL)?\s+(.+?)\s*GL_APIENTRY\s+(gl\w+)\s*\((.*?)\);", open(path).read(), re.S):
            ret, name, ps = m.group(1).strip(), m.group(2), m.group(3).strip()
            params = [] if ps in ("void", "") else [x.strip() for x in ps.split(",")]
            types = []
            for x in params:
                x = re.sub(r"\s+", " ", x)
                t = re.sub(r"\b\w+$", "", x).strip() if not x.endswith("*") else x   # drop the parameter name
                types.append(t)
            p.setdefault(name, (ret, types))
    return p

C = cprotos()
SHIFT = {"java.nio.ByteBuffer": 0, "java.nio.ShortBuffer": 1, "java.nio.CharBuffer": 1, "java.nio.IntBuffer": 2, "java.nio.FloatBuffer": 2,
         "java.nio.LongBuffer": 3, "java.nio.DoubleBuffer": 3, "java.nio.Buffer": -1}
ASHIFT = {"byte[]": 0, "short[]": 1, "char[]": 1, "int[]": 2, "float[]": 2, "long[]": 3, "double[]": 3, "boolean[]": 0}
WIDE = {"GLsizeiptr", "GLintptr"}

def bridge(name, jret, jps):
    """-> (native decl params, native return, call args expr list, return wrap) or None when C can't take it as-is"""
    if (name, jps) in HAND or name not in C: return None
    cret, cps = C[name]
    nat, args = [], []; j = 0
    for i, ct in enumerate(cps):
        if j >= len(jps): return None
        jt = jps[j]; v = f"a{j}"
        ptr = "*" in ct
        if ct.strip() == "GLsync":
            if jt != "long": return None
            nat.append(f"@Pointer long p{i}"); args.append(v); j += 1
        elif ptr:
            if jt in ASHIFT and j + 1 < len(jps) and jps[j + 1] == "int":
                nat.append(f"@Pointer long p{i}"); args.append(f"A({v}, a{j+1}, {ASHIFT[jt]})"); j += 2
            elif jt in SHIFT:
                nat.append(f"@Pointer long p{i}"); args.append(f"B({v})"); j += 1
            elif jt == "java.lang.String" and "char" in ct.lower() and "**" not in ct.replace(" ", ""):
                nat.append(f"@Pointer long p{i}"); args.append(f"S({v})"); j += 1
            elif jt == "int" and "void" in ct:   # offset into the bound buffer object
                nat.append(f"@Pointer long p{i}"); args.append(f"(long) {v}"); j += 1
            else: return None
        else:
            base = ct.replace("const", "").strip()
            if base in WIDE:
                if jt not in ("int", "long"): return None
                nat.append(f"@MachineSizedSInt long p{i}"); args.append(f"(long) {v}")
            elif base in ("GLint64", "GLuint64"):
                if jt != "long": return None
                nat.append(f"long p{i}"); args.append(v)
            elif base in ("GLfloat", "GLclampf"):
                if jt != "float": return None
                nat.append(f"float p{i}"); args.append(v)
            elif base == "GLboolean":
                if jt != "boolean": return None
                nat.append(f"boolean p{i}"); args.append(v)
            elif base in ("GLubyte", "GLbyte"):
                if jt not in ("byte", "int"): return None
                nat.append(f"byte p{i}"); args.append(f"(byte) {v}")
            elif base in ("GLshort", "GLushort"):
                if jt not in ("short", "int"): return None
                nat.append(f"short p{i}"); args.append(f"(short) {v}")
            else:
                if jt != "int": return None
                nat.append(f"int p{i}"); args.append(v)
            j += 1
    if j != len(jps): return None
    cr = cret.replace("const", "").replace("GL_APIENTRY", "").strip()
    if jret == "void": nret, wrap = "void", "{}"
    elif jret == "java.lang.String" and "*" in cr: nret, wrap = "@Pointer long", "str({})"
    elif jret == "long" and cr == "GLsync": nret, wrap = "@Pointer long", "{}"
    elif jret == "boolean" and cr == "GLboolean": nret, wrap = "boolean", "{}"
    elif jret == "int" and "*" not in cr and cr not in ("GLfloat", "void"): nret, wrap = "int", "{}"
    elif jret == "float" and cr == "GLfloat": nret, wrap = "float", "{}"
    else: return None
    return nat, nret, args, wrap

def jdecl(jps): return ", ".join(f"{t} a{i}" for i, t in enumerate(jps))
def jcall(jps): return ", ".join(f"a{i}" for i in range(len(jps)))
def default(jret):
    return {"void": "", "int": "0", "long": "0L", "float": "0f", "boolean": "false"}.get(jret, "null")

def write(rel, text):
    p = os.path.join(RT, rel); os.makedirs(os.path.dirname(p), exist_ok=True)
    open(p, "w").write(text)

HDR = "// Generated by ci/droid/gl/gen.py from android.jar and the Khronos GLES headers. Don't edit by hand.\n"
classes = ["GLES10", "GLES11", "GLES20", "GLES30"]
per = {c: methods("android.opengl." + c) for c in classes}
allm, seen = [], set()
for c in classes:
    for m in per[c]:
        k = (m[0], m[2])
        if k not in seen: seen.add(k); allm.append(m)

# ---- Gl interface + NoGl
write("src/lab/droid/gl/Gl.java", HDR + "package lab.droid.gl;\n\n/** Every OpenGL ES 1.x/2.0/3.0 call Android apps make, as one interface the platform implements. */\npublic interface Gl {\n"
      + "".join(f"    {r} {n}({jdecl(p)});\n" for n, r, p in allm) + "}\n")
write("src/lab/droid/gl/NoGl.java", HDR + "package lab.droid.gl;\n\n/** GL that draws nothing (the Linux test bench): every call returns a harmless value. HeadlessGl adds ids and status. */\npublic class NoGl implements Gl {\n"
      + "".join(f"    public {r} {n}({jdecl(p)}) {{ {'return ' + default(r) + '; ' if r != 'void' else ''}}}\n" for n, r, p in allm) + "}\n")

# ---- android.opengl.GLESxx
parent = {"GLES11": "GLES10", "GLES30": "GLES20"}
for c in classes:
    cs = constants("android.opengl." + c)
    pc = {x[1] for x in constants("android.opengl." + parent[c])} if c in parent else set()
    body = [f"    public static final {t} {n} = {v};\n" for t, n, v in cs if n not in pc]
    body += [f"    public static {r} {n}({jdecl(p)}) {{ {'return ' if r != 'void' else ''}lab.droid.gl.GlHolder.gl.{n}({jcall(p)}); }}\n" for n, r, p in per[c]]
    ext = f" extends {parent[c]}" if c in parent else ""
    write(f"src/android/opengl/{c}.java", HDR + f"package android.opengl;\n\npublic class {c}{ext} {{\n    public {c}() {{}}\n" + "".join(body) + "}\n")

# ---- javax.microedition.khronos.opengles interfaces + GL10Impl
ifs = {"GL": None, "GL10": "GL", "GL10Ext": "GL", "GL11": "GL10", "GL11Ext": "GL", "GL11ExtensionPack": "GL"}
glm = set((n, p) for n, r, p in allm)
impl = []
for i, par in ifs.items():
    full = "javax.microedition.khronos.opengles." + i
    ms = methods(full); cs = constants(full)
    pc = set()
    q = par
    while q: pc |= {x[1] for x in constants("javax.microedition.khronos.opengles." + q)}; q = ifs.get(q)
    body = [f"    {t} {n} = {v};\n" for t, n, v in cs if n not in pc]
    own = set()
    if par:
        own = set((n, p) for n, r, p in methods("javax.microedition.khronos.opengles." + par))
    body += [f"    {r} {n}({jdecl(p)});\n" for n, r, p in ms if (n, p) not in own]
    write(f"src/javax/microedition/khronos/opengles/{i}.java", HDR + f"package javax.microedition.khronos.opengles;\n\npublic interface {i}{' extends ' + par if par else ''} {{\n" + "".join(body) + "}\n")
    if i in ("GL10", "GL11", "GL10Ext", "GL11Ext", "GL11ExtensionPack"):
        for n, r, p in ms:
            impl.append((n, r, p))
done, lines = set(), []
for n, r, p in impl:
    if (n, p) in done: continue
    done.add((n, p))
    if (n, p) in glm: lines.append(f"    public {r} {n}({jdecl(p)}) {{ {'return ' if r != 'void' else ''}GlHolder.gl.{n}({jcall(p)}); }}\n")
    elif n.endswith("OES") and (n[:-3], p) in glm:   # framebuffer objects and friends: the core call (the platform picks the OES form for ES 1 contexts)
        lines.append(f"    public {r} {n}({jdecl(p)}) {{ {'return ' if r != 'void' else ''}GlHolder.gl.{n[:-3]}({jcall(p)}); }}\n")
    else: lines.append(f"    public {r} {n}({jdecl(p)}) {{ lab.droid.Droid.missing(\"GL10 {n}\"); {'return ' + default(r) + ';' if r != 'void' else ''} }}\n")
write("src/lab/droid/gl/GL10Impl.java", HDR + "package lab.droid.gl;\n\nimport javax.microedition.khronos.opengles.*;\n\n/** The gl object GLSurfaceView passes to Renderer callbacks (OpenGL ES 1.x apps draw through it). */\n"
      "public class GL10Impl implements GL10, GL10Ext, GL11, GL11Ext, GL11ExtensionPack {\n" + "".join(lines) + "}\n")

# ---- iPhone: bridged C calls
nat, impls, unmapped = [], [], []
for idx, (n, r, p) in enumerate(allm):
    b = bridge(n, r, p)
    if b is None:
        if (n, p) not in HAND: unmapped.append((n, r, p))
        continue
    np_, nret, args, wrap = b
    nat.append(f"    @Bridge(symbol = \"{n}\", optional = true) static native {nret} n{idx}({', '.join(np_)});\n")
    call = f"N.n{idx}({', '.join(args)})"
    impls.append(f"    public {r} {n}({jdecl(p)}) {{ {'return ' + wrap.format(call) + ';' if r != 'void' else call + ';'} }}\n")
for n, r, p in unmapped:
    impls.append(f"    public {r} {n}({jdecl(p)}) {{ lab.droid.Droid.missing(\"GL {n}\"); {'return ' + default(r) + ';' if r != 'void' else ''} }}\n")
write("ios/lab/droid/ios/IosGlBase.java", HDR + """package lab.droid.ios;

import java.nio.Buffer;
import org.robovm.rt.VM;
import org.robovm.rt.bro.Bro;
import org.robovm.rt.bro.BufferMarshalers;
import org.robovm.rt.bro.annotation.*;
import org.robovm.rt.bro.ptr.BytePtr;

/** Gl on iPhone: every call goes straight to the OpenGL ES C function of the same name (MobiVM Bro bridges). */
abstract class IosGlBase implements lab.droid.gl.Gl {
    @Library("OpenGLES")
    static final class N {
        static { Bro.bind(N.class); }
""" + "".join(nat) + """    }
    /** address of a Java array's element off (shift = log2 of the element size) */
    static long A(Object a, int off, int shift) { return a == null ? 0 : VM.getArrayValuesAddress(a) + ((long) off << shift); }
    /** address of a buffer at its position, as Android's GL does */
    static long B(Buffer b) {
        if (b == null) return 0;
        int shift = b instanceof java.nio.ByteBuffer ? 0 : b instanceof java.nio.ShortBuffer || b instanceof java.nio.CharBuffer ? 1 : b instanceof java.nio.LongBuffer || b instanceof java.nio.DoubleBuffer ? 3 : 2;
        return BufferMarshalers.BufferMarshaler.getBufferAddress(b) + ((long) b.position() << shift);
    }
    /** a Java string as a C string (kept alive by the returned pointer object until the call returns: GL copies it) */
    static long S(String s) { if (s == null) return 0; BytePtr p = BytePtr.toBytePtrAsciiZ(s); KEEP.set(p); return p.getHandle(); }
    static final ThreadLocal<Object> KEEP = new ThreadLocal<Object>();
    static String str(long p) { return p == 0 ? null : VM.newStringUTF(p); }
""" + "".join(impls) + "}\n")
print(f"{len(allm)} GL calls: {len(nat)} bridged, {len(HAND)} by hand, {len(unmapped)} not bridged:", unmapped)
