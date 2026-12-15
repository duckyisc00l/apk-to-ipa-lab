package lab;

import java.util.Locale;

/** Stand-ins for Java 7/8 methods that MobiVM's runtime class library lacks. ci/libgdx/compat/Rewrite.java points the game's calls here.
 *  Name rule: <java.util.Locale -> java_util_Locale>__<method>; an instance method takes its receiver as the first argument.
 *  Only use methods MobiVM's runtime has in here (Rewrite scans this class too and says so if not). */
public final class Compat {
    private Compat() {}

    // ---- java.util.Locale (Java 7) ----
    public static Locale java_util_Locale__forLanguageTag(String tag) {
        if (tag == null) throw new NullPointerException();
        String[] p = tag.replace('_', '-').split("-");
        String lang = "", script = "", country = "", variant = "";
        int i = 0;
        if (i < p.length && p[i].length() >= 2 && p[i].length() <= 8 && p[i].matches("[A-Za-z]+") && !p[i].equalsIgnoreCase("und")) lang = p[i++].toLowerCase(Locale.ROOT);
        else if (i < p.length && p[i].equalsIgnoreCase("und")) i++;
        if (i < p.length && p[i].length() == 4 && p[i].matches("[A-Za-z]+")) script = p[i++];
        if (i < p.length && (p[i].length() == 2 && p[i].matches("[A-Za-z]+") || p[i].length() == 3 && p[i].matches("[0-9]+"))) country = p[i++].toUpperCase(Locale.ROOT);
        if (i < p.length && p[i].length() >= 4 && !p[i].equalsIgnoreCase("x") && p[i].length() > 1 && Character.isLetterOrDigit(p[i].charAt(0))) {
            StringBuilder v = new StringBuilder();
            while (i < p.length && p[i].length() > 1) { if (v.length() > 0) v.append('_'); v.append(p[i++]); }
            variant = v.toString();
        }
        return new Locale(lang, country, variant);
    }

    public static String java_util_Locale__toLanguageTag(Locale l) {
        String lang = l.getLanguage().isEmpty() ? "und" : l.getLanguage();
        StringBuilder b = new StringBuilder(lang);
        if (!l.getCountry().isEmpty()) b.append('-').append(l.getCountry());
        if (!l.getVariant().isEmpty()) b.append('-').append(l.getVariant().replace('_', '-'));
        return b.toString();
    }

    // ---- java.util.Locale.Category (Java 7): MobiVM's runtime has no such class. Rewrite points the type here. ----
    public enum LocaleCategory { DISPLAY, FORMAT }
    private static final Locale[] byCategory = new Locale[2];
    public static Locale java_util_Locale__getDefault(LocaleCategory c) { Locale l = byCategory[c.ordinal()]; return l != null ? l : Locale.getDefault(); }
    public static void java_util_Locale__setDefault(LocaleCategory c, Locale l) { if (l == null) throw new NullPointerException(); byCategory[c.ordinal()] = l; }


    // ---- Java 8 to 11 methods of classes MobiVM has (counts are how many of ~170 surveyed apps call them) ----
    // java.nio.file lives in lab.nio.file on the iPhone (Rewrite's class map); these are the JDK methods that lead into it
    public static lab.nio.file.Path java_io_File__toPath(java.io.File f) { return lab.nio.file.Paths.get(f.getPath()); }
    public static java.nio.channels.FileChannel java_nio_channels_FileChannel__open(lab.nio.file.Path p, lab.nio.file.OpenOption... o) throws java.io.IOException { return lab.nio.file.Files.openChannel(p, o); }
    public static java.nio.channels.FileChannel java_nio_channels_FileChannel__open(lab.nio.file.Path p, java.util.Set<? extends lab.nio.file.OpenOption> o, lab.nio.file.attribute.FileAttribute<?>... a) throws java.io.IOException {
        if (o.isEmpty()) return lab.nio.file.Files.openChannel(p);
        return lab.nio.file.Files.openChannel(p, o);
    }
    public static String java_util_Locale__getScript(Locale l) { return ""; }
    public static String java_util_Locale__getUnicodeLocaleType(Locale l, String key) { if (key == null) throw new NullPointerException(); return null; }
    public static int java_lang_Byte__hashCode(byte b) { return b; }
    public static int java_lang_Byte__toUnsignedInt(byte b) { return b & 0xff; }
    public static long java_lang_Byte__toUnsignedLong(byte b) { return b & 0xffL; }
    public static int java_lang_Short__toUnsignedInt(short s) { return s & 0xffff; }
    public static long java_lang_Short__toUnsignedLong(short s) { return s & 0xffffL; }
    public static int java_lang_Short__hashCode(short s) { return s; }
    public static int java_lang_Character__hashCode(char c) { return c; }
    public static boolean java_lang_Float__isFinite(float f) { return Math.abs(f) <= Float.MAX_VALUE; }
    public static boolean java_lang_Double__isFinite(double d) { return Math.abs(d) <= Double.MAX_VALUE; }
    public static long java_lang_Long__divideUnsigned(long a, long b) {
        if (b < 0) return compareUnsigned(a, b) < 0 ? 0 : 1;
        if (a >= 0) return a / b;
        long q = ((a >>> 1) / b) << 1, r = a - q * b;
        return q + (compareUnsigned(r, b) >= 0 ? 1 : 0);
    }
    public static long java_lang_Long__remainderUnsigned(long a, long b) { return a - java_lang_Long__divideUnsigned(a, b) * b; }
    static int compareUnsigned(long a, long b) { a += Long.MIN_VALUE; b += Long.MIN_VALUE; return a < b ? -1 : a == b ? 0 : 1; }
    public static boolean java_lang_reflect_Method__isDefault(java.lang.reflect.Method m) {
        return (m.getModifiers() & (java.lang.reflect.Modifier.ABSTRACT | java.lang.reflect.Modifier.PUBLIC | java.lang.reflect.Modifier.STATIC)) == java.lang.reflect.Modifier.PUBLIC
            && m.getDeclaringClass().isInterface();
    }
    public static String java_lang_reflect_Type__getTypeName(java.lang.reflect.Type t) {
        if (t instanceof Class) {
            Class<?> c = (Class<?>) t; int dims = 0;
            while (c.isArray()) { dims++; c = c.getComponentType(); }
            StringBuilder b = new StringBuilder(c.getName()); for (int i = 0; i < dims; i++) b.append("[]");
            return b.toString();
        }
        return t.toString();
    }
    public static java.security.SecureRandom java_security_SecureRandom__getInstanceStrong() { return new java.security.SecureRandom(); }
    public static boolean java_util_TimeZone__observesDaylightTime(java.util.TimeZone z) { return z.useDaylightTime() || z.inDaylightTime(new java.util.Date()); }
    public static long java_net_URLConnection__getContentLengthLong(java.net.URLConnection c) { return java_net_URLConnection__getHeaderFieldLong(c, "content-length", -1); }
    public static long java_net_URLConnection__getHeaderFieldLong(java.net.URLConnection c, String name, long def) {
        String v = c.getHeaderField(name);
        try { return v == null ? def : Long.parseLong(v.trim()); } catch (NumberFormatException e) { return def; }
    }
    public static boolean java_lang_Process__isAlive(Process p) { try { p.exitValue(); return false; } catch (IllegalThreadStateException e) { return true; } }
    // ALPN (Java 9): MobiVM's TLS has none. OkHttp then talks HTTP/1.1, which every server takes.
    public static String javax_net_ssl_SSLSocket__getApplicationProtocol(javax.net.ssl.SSLSocket s) { return null; }
    public static String javax_net_ssl_SSLEngine__getApplicationProtocol(javax.net.ssl.SSLEngine s) { return null; }
    public static void javax_net_ssl_SSLParameters__setApplicationProtocols(javax.net.ssl.SSLParameters p, String[] protocols) { if (protocols == null) throw new IllegalArgumentException(); }
    public static String[] javax_net_ssl_SSLParameters__getApplicationProtocols(javax.net.ssl.SSLParameters p) { return new String[0]; }
    // InputStream (Java 9 and 11)
    public static byte[] java_io_InputStream__readAllBytes(java.io.InputStream in) throws java.io.IOException {
        java.io.ByteArrayOutputStream o = new java.io.ByteArrayOutputStream(); byte[] b = new byte[8192]; int n;
        while ((n = in.read(b)) > 0) o.write(b, 0, n);
        return o.toByteArray();
    }
    public static byte[] java_io_InputStream__readNBytes(java.io.InputStream in, int len) throws java.io.IOException {
        if (len < 0) throw new IllegalArgumentException("len < 0");
        java.io.ByteArrayOutputStream o = new java.io.ByteArrayOutputStream(Math.min(len, 8192)); byte[] b = new byte[8192]; int n;
        while (len > 0 && (n = in.read(b, 0, Math.min(b.length, len))) > 0) { o.write(b, 0, n); len -= n; }
        return o.toByteArray();
    }
    public static int java_io_InputStream__readNBytes(java.io.InputStream in, byte[] b, int off, int len) throws java.io.IOException {
        if (off < 0 || len < 0 || len > b.length - off) throw new IndexOutOfBoundsException();
        int n = 0;
        while (n < len) { int c = in.read(b, off + n, len - n); if (c < 0) break; n += c; }
        return n;
    }
    public static long java_io_InputStream__transferTo(java.io.InputStream in, java.io.OutputStream out) throws java.io.IOException {
        if (out == null) throw new NullPointerException();
        long t = 0; byte[] b = new byte[8192]; int n;
        while ((n = in.read(b)) >= 0) { out.write(b, 0, n); t += n; }
        return t;
    }
    public static void java_io_InputStream__skipNBytes(java.io.InputStream in, long n) throws java.io.IOException {
        while (n > 0) { long s = in.skip(n); if (s > 0) n -= s; else if (s == 0) { if (in.read() < 0) throw new java.io.EOFException(); n--; } else throw new java.io.IOException("Unable to skip exactly"); }
    }
    // named groups (Java 7) in a Matcher: MobiVM's Matcher only numbers them; count the groups of its pattern to find the number
    static int groupIndex(java.util.regex.Matcher m, String name) {
        if (name == null) throw new NullPointerException("Group name");
        String p = m.pattern().pattern(); int group = 0; boolean inClass = false;
        for (int i = 0; i < p.length(); i++) {
            char c = p.charAt(i);
            if (c == '\\') { if (i + 1 < p.length() && p.charAt(i + 1) == 'Q') { int e = p.indexOf("\\E", i + 2); i = e < 0 ? p.length() : e + 1; } else i++; continue; }
            if (inClass) { if (c == ']') inClass = false; continue; }
            if (c == '[') { inClass = true; if (i + 1 < p.length() && p.charAt(i + 1) == '^') i++; if (i + 1 < p.length() && p.charAt(i + 1) == ']') i++; continue; }
            if (c != '(') continue;
            if (i + 1 < p.length() && p.charAt(i + 1) == '?') {
                if (i + 2 < p.length() && p.charAt(i + 2) == '<' && i + 3 < p.length() && p.charAt(i + 3) != '=' && p.charAt(i + 3) != '!') {
                    group++;
                    int e = p.indexOf('>', i + 3);
                    if (e > 0 && p.substring(i + 3, e).equals(name)) return group;
                }
                continue;
            }
            group++;
        }
        throw new IllegalArgumentException("No group with name <" + name + ">");
    }
    public static String java_util_regex_Matcher__group(java.util.regex.Matcher m, String name) { return m.group(groupIndex(m, name)); }
    public static int java_util_regex_Matcher__start(java.util.regex.Matcher m, String name) { return m.start(groupIndex(m, name)); }
    public static int java_util_regex_Matcher__end(java.util.regex.Matcher m, String name) { return m.end(groupIndex(m, name)); }

    // java.lang.reflect.Parameter and Executable (Java 8). Rewrite turns Executable into AccessibleObject, the superclass
    // MobiVM's Method and Constructor share, so Executable's own methods arrive here with a Method or a Constructor.
    public static lab.j8.Parameter[] java_lang_reflect_Method__getParameters(java.lang.reflect.Method m) { return lab.j8.Parameter.of(m); }
    public static lab.j8.Parameter[] java_lang_reflect_Constructor__getParameters(java.lang.reflect.Constructor<?> c) { return lab.j8.Parameter.of(c); }
    public static int java_lang_reflect_Method__getParameterCount(java.lang.reflect.Method m) { return m.getParameterTypes().length; }
    public static int java_lang_reflect_Constructor__getParameterCount(java.lang.reflect.Constructor<?> c) { return c.getParameterTypes().length; }
    private static java.lang.reflect.Method asMethod(java.lang.reflect.AccessibleObject e) { return e instanceof java.lang.reflect.Method ? (java.lang.reflect.Method) e : null; }
    private static java.lang.reflect.Constructor<?> asCtor(java.lang.reflect.AccessibleObject e) {
        if (e instanceof java.lang.reflect.Constructor) return (java.lang.reflect.Constructor<?>) e;
        throw new ClassCastException(e == null ? "null" : e.getClass().getName() + " is not a Method or Constructor");
    }
    public static lab.j8.Parameter[] java_lang_reflect_AccessibleObject__getParameters(java.lang.reflect.AccessibleObject e) { return lab.j8.Parameter.of(e); }
    public static int java_lang_reflect_AccessibleObject__getParameterCount(java.lang.reflect.AccessibleObject e) { return java_lang_reflect_AccessibleObject__getParameterTypes(e).length; }
    public static Class<?>[] java_lang_reflect_AccessibleObject__getParameterTypes(java.lang.reflect.AccessibleObject e) { java.lang.reflect.Method m = asMethod(e); return m != null ? m.getParameterTypes() : asCtor(e).getParameterTypes(); }
    public static java.lang.reflect.Type[] java_lang_reflect_AccessibleObject__getGenericParameterTypes(java.lang.reflect.AccessibleObject e) { java.lang.reflect.Method m = asMethod(e); return m != null ? m.getGenericParameterTypes() : asCtor(e).getGenericParameterTypes(); }
    public static Class<?>[] java_lang_reflect_AccessibleObject__getExceptionTypes(java.lang.reflect.AccessibleObject e) { java.lang.reflect.Method m = asMethod(e); return m != null ? m.getExceptionTypes() : asCtor(e).getExceptionTypes(); }
    public static java.lang.reflect.Type[] java_lang_reflect_AccessibleObject__getGenericExceptionTypes(java.lang.reflect.AccessibleObject e) { java.lang.reflect.Method m = asMethod(e); return m != null ? m.getGenericExceptionTypes() : asCtor(e).getGenericExceptionTypes(); }
    public static java.lang.annotation.Annotation[][] java_lang_reflect_AccessibleObject__getParameterAnnotations(java.lang.reflect.AccessibleObject e) { java.lang.reflect.Method m = asMethod(e); return m != null ? m.getParameterAnnotations() : asCtor(e).getParameterAnnotations(); }
    public static java.lang.reflect.TypeVariable<?>[] java_lang_reflect_AccessibleObject__getTypeParameters(java.lang.reflect.AccessibleObject e) { java.lang.reflect.Method m = asMethod(e); return m != null ? m.getTypeParameters() : asCtor(e).getTypeParameters(); }
    public static String java_lang_reflect_AccessibleObject__getName(java.lang.reflect.AccessibleObject e) { java.lang.reflect.Method m = asMethod(e); return m != null ? m.getName() : asCtor(e).getName(); }
    public static int java_lang_reflect_AccessibleObject__getModifiers(java.lang.reflect.AccessibleObject e) { java.lang.reflect.Method m = asMethod(e); return m != null ? m.getModifiers() : asCtor(e).getModifiers(); }
    public static Class<?> java_lang_reflect_AccessibleObject__getDeclaringClass(java.lang.reflect.AccessibleObject e) { java.lang.reflect.Method m = asMethod(e); return m != null ? m.getDeclaringClass() : asCtor(e).getDeclaringClass(); }
    public static boolean java_lang_reflect_AccessibleObject__isVarArgs(java.lang.reflect.AccessibleObject e) { java.lang.reflect.Method m = asMethod(e); return m != null ? m.isVarArgs() : asCtor(e).isVarArgs(); }
    public static boolean java_lang_reflect_AccessibleObject__isSynthetic(java.lang.reflect.AccessibleObject e) { java.lang.reflect.Method m = asMethod(e); return m != null ? m.isSynthetic() : asCtor(e).isSynthetic(); }
    public static String java_lang_reflect_AccessibleObject__toGenericString(java.lang.reflect.AccessibleObject e) { java.lang.reflect.Method m = asMethod(e); return m != null ? m.toGenericString() : asCtor(e).toGenericString(); }

    // TLS server names (Java 8): MobiVM's TLS sends the host name it connects to by itself; a list an app sets is kept
    // with nothing else done, and a handshake still in progress is not visible (null, as when none is under way)
    private static final java.util.Map<javax.net.ssl.SSLParameters, java.util.List<lab.j8.ssl.SNIServerName>> SNI =
        java.util.Collections.synchronizedMap(new java.util.WeakHashMap<javax.net.ssl.SSLParameters, java.util.List<lab.j8.ssl.SNIServerName>>());
    public static void javax_net_ssl_SSLParameters__setServerNames(javax.net.ssl.SSLParameters p, java.util.List<lab.j8.ssl.SNIServerName> l) {
        if (l == null) SNI.remove(p); else SNI.put(p, java.util.Collections.unmodifiableList(new java.util.ArrayList<lab.j8.ssl.SNIServerName>(l)));
    }
    public static java.util.List<lab.j8.ssl.SNIServerName> javax_net_ssl_SSLParameters__getServerNames(javax.net.ssl.SSLParameters p) { return SNI.get(p); }
    public static javax.net.ssl.SSLSession javax_net_ssl_SSLSocket__getHandshakeSession(javax.net.ssl.SSLSocket s) { return null; }
    public static javax.net.ssl.SSLSession javax_net_ssl_SSLEngine__getHandshakeSession(javax.net.ssl.SSLEngine e) { return null; }
    public static javax.net.ssl.SSLParameters javax_net_ssl_SSLServerSocket__getSSLParameters(javax.net.ssl.SSLServerSocket s) {
        javax.net.ssl.SSLParameters p = new javax.net.ssl.SSLParameters(s.getEnabledCipherSuites(), s.getEnabledProtocols());
        if (s.getNeedClientAuth()) p.setNeedClientAuth(true); else if (s.getWantClientAuth()) p.setWantClientAuth(true);
        return p;
    }
    public static void javax_net_ssl_SSLServerSocket__setSSLParameters(javax.net.ssl.SSLServerSocket s, javax.net.ssl.SSLParameters p) {
        if (p.getCipherSuites() != null) s.setEnabledCipherSuites(p.getCipherSuites());
        if (p.getProtocols() != null) s.setEnabledProtocols(p.getProtocols());
        if (p.getNeedClientAuth()) s.setNeedClientAuth(true); else if (p.getWantClientAuth()) s.setWantClientAuth(true); else s.setNeedClientAuth(false);
    }
    public static java.security.spec.AlgorithmParameterSpec javax_crypto_spec_PBEParameterSpec__getParameterSpec(javax.crypto.spec.PBEParameterSpec p) { return null; }

    // SocketChannel (Java 7): what its socket already knows
    public static java.net.SocketAddress java_nio_channels_SocketChannel__getRemoteAddress(java.nio.channels.SocketChannel c) throws java.io.IOException {
        if (!c.isOpen()) throw new java.nio.channels.ClosedChannelException();
        return c.socket().getRemoteSocketAddress();
    }
    public static java.net.SocketAddress java_nio_channels_SocketChannel__getLocalAddress(java.nio.channels.SocketChannel c) throws java.io.IOException {
        if (!c.isOpen()) throw new java.nio.channels.ClosedChannelException();
        return c.socket().getLocalSocketAddress();
    }
    public static java.nio.channels.SocketChannel java_nio_channels_SocketChannel__shutdownInput(java.nio.channels.SocketChannel c) throws java.io.IOException {
        if (!c.isOpen()) throw new java.nio.channels.ClosedChannelException();
        if (!c.isConnected()) throw new java.nio.channels.NotYetConnectedException();
        c.socket().shutdownInput(); return c;
    }
    public static java.nio.channels.SocketChannel java_nio_channels_SocketChannel__shutdownOutput(java.nio.channels.SocketChannel c) throws java.io.IOException {
        if (!c.isOpen()) throw new java.nio.channels.ClosedChannelException();
        if (!c.isConnected()) throw new java.nio.channels.NotYetConnectedException();
        c.socket().shutdownOutput(); return c;
    }

    // An iPhone app can't start another program: iOS refuses fork and posix_spawn, so on the phone these calls fail with an
    // IOException. They fail the same way on the Linux bench, so it shows what the phone does (libsu and other root shells,
    // getprop, logcat) instead of running a real shell. Apps that start a program expect the IOException and carry on.
    static java.io.IOException noProcess(String what) {
        String m = "Cannot run program \"" + what + "\": an iPhone app can't start other programs";
        System.err.println("droid-missing: " + m);
        return new java.io.IOException(m);
    }
    static String first(String[] c) { return c == null || c.length == 0 ? "" : String.valueOf(c[0]); }
    public static Process java_lang_Runtime__exec(Runtime r, String c) throws java.io.IOException { if (c == null) throw new NullPointerException(); throw noProcess(c.trim().split("\\s+")[0]); }
    public static Process java_lang_Runtime__exec(Runtime r, String[] c) throws java.io.IOException { if (c == null) throw new NullPointerException(); throw noProcess(first(c)); }
    public static Process java_lang_Runtime__exec(Runtime r, String c, String[] env) throws java.io.IOException { return java_lang_Runtime__exec(r, c); }
    public static Process java_lang_Runtime__exec(Runtime r, String[] c, String[] env) throws java.io.IOException { return java_lang_Runtime__exec(r, c); }
    public static Process java_lang_Runtime__exec(Runtime r, String c, String[] env, java.io.File dir) throws java.io.IOException { return java_lang_Runtime__exec(r, c); }
    public static Process java_lang_Runtime__exec(Runtime r, String[] c, String[] env, java.io.File dir) throws java.io.IOException { return java_lang_Runtime__exec(r, c); }
    public static Process java_lang_ProcessBuilder__start(ProcessBuilder b) throws java.io.IOException { java.util.List<String> c = b.command(); throw noProcess(c.isEmpty() ? "" : c.get(0)); }

    // An Android app that quits itself (System.exit, often ACRA after an error it caught) goes to the Android runtime when
    // there is one: an iPhone app can't quit itself, so it logs the call and keeps running. Other routes quit as before.
    static boolean appExit(int code) {
        try { Class.forName("lab.droid.Droid").getMethod("appExit", int.class).invoke(null, code); return true; }
        catch (ClassNotFoundException e) { return false; } catch (NoSuchMethodException e) { return false; }
        catch (IllegalAccessException e) { return false; }
        catch (java.lang.reflect.InvocationTargetException e) {
            // the Android runtime ends the call that asked to quit (nothing after exit runs, as on Android)
            if (e.getCause() instanceof Error && e.getCause().getClass().getName().equals("lab.droid.AppQuit")) throw (Error) e.getCause();
            return false;
        }
    }
    public static void java_lang_System__exit(int code) { if (!appExit(code)) System.exit(code); }
    public static void java_lang_Runtime__exit(Runtime r, int code) { if (!appExit(code)) r.exit(code); }
    public static void java_lang_Runtime__halt(Runtime r, int code) { if (!appExit(code)) r.halt(code); }

    // ---- sun.misc.Unsafe ----
    // Android hands Unsafe to any caller that reaches getUnsafe through reflection (the reflection code is its caller
    // there), and libraries rely on that (Aurora Store); Java and MobiVM check the real caller and refuse. A reflective
    // getUnsafe from app code gets the one instance, as on Android (a direct call is refused on Android too).
    private static Object sUnsafe;
    private static synchronized Object unsafe() {
        if (sUnsafe == null) {
            try { java.lang.reflect.Field f = Class.forName("sun.misc.Unsafe").getDeclaredField("theUnsafe"); f.setAccessible(true); sUnsafe = f.get(null); }
            catch (Throwable t) { throw new SecurityException("Unsafe: " + t); }
        }
        return sUnsafe;
    }
    public static Object java_lang_reflect_Method__invoke(java.lang.reflect.Method m, Object receiver, Object[] args)
            throws IllegalAccessException, java.lang.reflect.InvocationTargetException {
        if ("getUnsafe".equals(m.getName()) && "sun.misc.Unsafe".equals(m.getDeclaringClass().getName())) return unsafe();
        return m.invoke(receiver, args);
    }
}
