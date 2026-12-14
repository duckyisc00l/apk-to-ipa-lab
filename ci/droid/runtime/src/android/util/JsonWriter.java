package android.util;

import java.io.Closeable;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;

/** Android's streaming JSON writer (RFC 7159), as android.util.JsonWriter writes it. */
public final class JsonWriter implements Closeable {
    private final Writer out;
    private final ArrayList<int[]> stack = new ArrayList<int[]>();   // {kind 0=array 1=object, count, nameWritten}
    private String indent = ""; private boolean lenient;
    public JsonWriter(Writer out) { if (out == null) throw new NullPointerException("out == null"); this.out = out; }
    public void setIndent(String i) { indent = i == null ? "" : i; }
    public void setLenient(boolean l) { lenient = l; }
    public boolean isLenient() { return lenient; }
    private void newline() throws IOException { if (indent.isEmpty()) return; out.write('\n'); for (int i = 0; i < stack.size(); i++) out.write(indent); }
    private void beforeValue() throws IOException {
        if (stack.isEmpty()) return;
        int[] t = stack.get(stack.size() - 1);
        if (t[0] == 1) { if (t[2] == 0) throw new IllegalStateException("Nesting problem: a value needs a name inside an object"); t[2] = 0; return; }
        if (t[1]++ > 0) out.write(',');
        newline();
    }
    private JsonWriter open(int kind, char c) throws IOException { beforeValue(); stack.add(new int[] {kind, 0, 0}); out.write(c); return this; }
    private JsonWriter close(int kind, char c) throws IOException {
        if (stack.isEmpty() || stack.get(stack.size() - 1)[0] != kind) throw new IllegalStateException("Nesting problem");
        int[] t = stack.remove(stack.size() - 1);
        if (t[1] > 0) newline();
        out.write(c); return this;
    }
    public JsonWriter beginArray() throws IOException { return open(0, '['); }
    public JsonWriter endArray() throws IOException { return close(0, ']'); }
    public JsonWriter beginObject() throws IOException { return open(1, '{'); }
    public JsonWriter endObject() throws IOException { return close(1, '}'); }
    public JsonWriter name(String name) throws IOException {
        if (name == null) throw new NullPointerException("name == null");
        if (stack.isEmpty() || stack.get(stack.size() - 1)[0] != 1) throw new IllegalStateException("Nesting problem");
        int[] t = stack.get(stack.size() - 1);
        if (t[1]++ > 0) out.write(',');
        newline(); string(name); out.write(indent.isEmpty() ? ":" : ": "); t[2] = 1; return this;
    }
    public JsonWriter value(String v) throws IOException { if (v == null) return nullValue(); beforeValue(); string(v); return this; }
    public JsonWriter nullValue() throws IOException { beforeValue(); out.write("null"); return this; }
    public JsonWriter value(boolean v) throws IOException { beforeValue(); out.write(v ? "true" : "false"); return this; }
    public JsonWriter value(double v) throws IOException {
        if (!lenient && (Double.isNaN(v) || Double.isInfinite(v))) throw new IllegalArgumentException("Numeric values must be finite, but was " + v);
        beforeValue(); out.write(v == (long) v ? Long.toString((long) v) : Double.toString(v)); return this;
    }
    public JsonWriter value(long v) throws IOException { beforeValue(); out.write(Long.toString(v)); return this; }
    public JsonWriter value(Number v) throws IOException { if (v == null) return nullValue(); beforeValue(); out.write(v.toString()); return this; }
    public void flush() throws IOException { out.flush(); }
    public void close() throws IOException { out.close(); if (!stack.isEmpty()) throw new IOException("Incomplete document"); }
    private void string(String s) throws IOException {
        out.write('"');
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"': case '\\': out.write('\\'); out.write(c); break;
                case '\t': out.write("\\t"); break; case '\b': out.write("\\b"); break; case '\n': out.write("\\n"); break;
                case '\r': out.write("\\r"); break; case '\f': out.write("\\f"); break;
                case ' ': case ' ': out.write(String.format("\\u%04x", (int) c)); break;
                default: if (c < 0x20) out.write(String.format("\\u%04x", (int) c)); else out.write(c);
            }
        }
        out.write('"');
    }
}
