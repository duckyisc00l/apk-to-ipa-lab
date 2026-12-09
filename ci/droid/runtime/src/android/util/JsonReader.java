package android.util;

import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;

/** Android's streaming JSON reader (android.util.JsonReader): pull tokens one by one. */
public final class JsonReader implements Closeable {
    private final Reader in;
    private int peeked = -2;          // next raw char, -2 = none read
    private JsonToken token;          // the token peek() found, not yet consumed
    private String value;             // its text (names, strings, numbers, literals)
    private final ArrayList<int[]> stack = new ArrayList<int[]>();   // {kind 0=array 1=object, count, expectingValue}
    private boolean lenient;
    public JsonReader(Reader in) { if (in == null) throw new NullPointerException("in == null"); this.in = in; }
    public void setLenient(boolean l) { lenient = l; }
    public boolean isLenient() { return lenient; }

    private int read() throws IOException { if (peeked != -2) { int c = peeked; peeked = -2; return c; } return in.read(); }
    private int next() throws IOException {   // next non-space char
        for (;;) {
            int c = read();
            if (c == ' ' || c == '\t' || c == '\n' || c == '\r') continue;
            if (lenient && c == '/') { int d = read(); if (d == '/') { while ((c = read()) != -1 && c != '\n') {} continue; } if (d == '*') { int p = 0; while ((c = read()) != -1 && !(p == '*' && c == '/')) p = c; continue; } peeked = d; }
            return c;
        }
    }
    public JsonToken peek() throws IOException {
        if (token != null) return token;
        int c = next();
        int[] top = stack.isEmpty() ? null : stack.get(stack.size() - 1);
        if (top != null) {
            if (c == (top[0] == 0 ? ']' : '}') && top[2] == 0) return token = top[0] == 0 ? JsonToken.END_ARRAY : JsonToken.END_OBJECT;
            if (top[0] == 1 && top[2] == 0) {   // a name comes next
                if (top[1] > 0) { if (c != ',' && c != ';') throw syntax("Expected ',' but was " + (char) c); c = next(); }
                if (c != '"' && c != '\'') { if (!lenient) throw syntax("Expected name"); value = literal(c); } else value = string(c);
                int col = next(); if (col != ':' && col != '=') throw syntax("Expected ':'"); if (col == '=') { int d = read(); if (d != '>') peeked = d; }
                return token = JsonToken.NAME;
            }
            if (top[0] == 0 && top[1] > 0) { if (c != ',' && c != ';') throw syntax("Expected ',' but was " + (char) c); c = next(); }
        } else if (c == -1) return token = JsonToken.END_DOCUMENT;
        switch (c) {
            case '[': return token = JsonToken.BEGIN_ARRAY;
            case '{': return token = JsonToken.BEGIN_OBJECT;
            case '"': case '\'': value = string(c); return token = JsonToken.STRING;
            case -1: throw new java.io.EOFException("End of input");
            default:
                value = literal(c);
                if (value.equals("true") || value.equals("false")) return token = JsonToken.BOOLEAN;
                if (value.equals("null")) return token = JsonToken.NULL;
                if (value.matches("-?(0|[1-9][0-9]*)(\\.[0-9]+)?([eE][-+]?[0-9]+)?")) return token = JsonToken.NUMBER;
                if (!lenient) throw syntax("Unexpected value " + value);
                return token = JsonToken.STRING;
        }
    }
    private IOException syntax(String m) { return new MalformedJsonException(m); }
    private String literal(int c) throws IOException {
        StringBuilder b = new StringBuilder(); b.append((char) c);
        for (;;) { int d = read(); if (d == -1 || ",:]}[{ \t\n\r=;/'\"".indexOf(d) >= 0) { peeked = d; break; } b.append((char) d); }
        return b.toString();
    }
    private String string(int q) throws IOException {
        StringBuilder b = new StringBuilder();
        for (;;) {
            int c = read();
            if (c == -1) throw syntax("Unterminated string");
            if (c == q) return b.toString();
            if (c == '\\') {
                c = read();
                switch (c) {
                    case 'u': { char[] h = new char[4]; for (int i = 0; i < 4; i++) h[i] = (char) read(); b.append((char) Integer.parseInt(new String(h), 16)); break; }
                    case 't': b.append('\t'); break; case 'b': b.append('\b'); break; case 'n': b.append('\n'); break;
                    case 'r': b.append('\r'); break; case 'f': b.append('\f'); break; default: b.append((char) c);
                }
            } else b.append((char) c);
        }
    }
    private void consumed() {   // a value (or a whole array/object) was used up
        token = null;
        if (!stack.isEmpty()) { int[] t = stack.get(stack.size() - 1); t[1]++; t[2] = 0; }
    }
    private void expect(JsonToken t) throws IOException { if (peek() != t) throw new IllegalStateException("Expected " + t + " but was " + peek()); }
    public void beginArray() throws IOException { expect(JsonToken.BEGIN_ARRAY); token = null; stack.add(new int[] {0, 0, 0}); }
    public void endArray() throws IOException { expect(JsonToken.END_ARRAY); stack.remove(stack.size() - 1); consumed(); }
    public void beginObject() throws IOException { expect(JsonToken.BEGIN_OBJECT); token = null; stack.add(new int[] {1, 0, 0}); }
    public void endObject() throws IOException { expect(JsonToken.END_OBJECT); stack.remove(stack.size() - 1); consumed(); }
    public boolean hasNext() throws IOException { JsonToken t = peek(); return t != JsonToken.END_ARRAY && t != JsonToken.END_OBJECT && t != JsonToken.END_DOCUMENT; }
    public String nextName() throws IOException { expect(JsonToken.NAME); token = null; stack.get(stack.size() - 1)[2] = 1; return value; }
    public String nextString() throws IOException { JsonToken t = peek(); if (t != JsonToken.STRING && t != JsonToken.NUMBER) throw new IllegalStateException("Expected a string but was " + t); consumed(); return value; }
    public boolean nextBoolean() throws IOException { expect(JsonToken.BOOLEAN); consumed(); return value.equals("true"); }
    public void nextNull() throws IOException { expect(JsonToken.NULL); consumed(); }
    public double nextDouble() throws IOException { JsonToken t = peek(); if (t != JsonToken.STRING && t != JsonToken.NUMBER) throw new IllegalStateException("Expected a double but was " + t); double d = Double.parseDouble(value); consumed(); return d; }
    public long nextLong() throws IOException { JsonToken t = peek(); if (t != JsonToken.STRING && t != JsonToken.NUMBER) throw new IllegalStateException("Expected a long but was " + t); long l; try { l = Long.parseLong(value); } catch (NumberFormatException e) { double d = Double.parseDouble(value); l = (long) d; if (l != d) throw new NumberFormatException(value); } consumed(); return l; }
    public int nextInt() throws IOException { long l = nextLong(); if ((int) l != l) throw new NumberFormatException(Long.toString(l)); return (int) l; }
    public void skipValue() throws IOException {
        JsonToken t = peek();
        if (t == JsonToken.NAME) { nextName(); t = peek(); }
        if (t == JsonToken.BEGIN_ARRAY) { beginArray(); while (hasNext()) skipValue(); endArray(); }
        else if (t == JsonToken.BEGIN_OBJECT) { beginObject(); while (hasNext()) { nextName(); skipValue(); } endObject(); }
        else consumed();
    }
    public void close() throws IOException { stack.clear(); token = null; in.close(); }
    public String toString() { return "JsonReader"; }
}
