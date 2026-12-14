package lab.droid;

import java.io.*;
import java.util.ArrayList;
import org.xmlpull.v1.XmlSerializer;

/** android.util.Xml.newSerializer() where the Java library has no XML writer of its own (the Linux bench):
 *  elements, attributes, text, namespaces by prefix, and the indent-output feature, written as Android's does. */
public final class XmlWriter implements XmlSerializer {
    private static final String INDENT = "http://xmlpull.org/v1/doc/features.html#indent-output";
    private Writer out;
    private final ArrayList<String[]> stack = new ArrayList<String[]>();   // {namespace, name}
    private final ArrayList<String[]> prefixes = new ArrayList<String[]>();  // {prefix, namespace, depth}
    private boolean open, indent, textInside, wrote;
    private int autoPrefix;

    public void setFeature(String name, boolean state) { if (INDENT.equals(name)) indent = state; else throw new IllegalArgumentException(name); }
    public boolean getFeature(String name) { return INDENT.equals(name) && indent; }
    public void setProperty(String name, Object value) { throw new IllegalArgumentException(name); }
    public Object getProperty(String name) { return null; }
    public void setOutput(OutputStream os, String encoding) throws IOException { setOutput(new BufferedWriter(new OutputStreamWriter(os, encoding == null ? "UTF-8" : encoding))); }
    public void setOutput(Writer w) { out = w; stack.clear(); prefixes.clear(); open = false; wrote = false; }
    public void startDocument(String encoding, Boolean standalone) throws IOException {
        out.write("<?xml version='1.0' encoding='" + (encoding == null ? "UTF-8" : encoding) + "'");
        if (standalone != null) out.write(" standalone='" + (standalone ? "yes" : "no") + "'");
        out.write(" ?>"); wrote = true;
    }
    public void endDocument() throws IOException { while (!stack.isEmpty()) { String[] t = stack.get(stack.size() - 1); endTag(t[0], t[1]); } flush(); }
    public void setPrefix(String prefix, String namespace) { prefixes.add(new String[] { prefix == null ? "" : prefix, namespace, String.valueOf(stack.size() + 1), "new" }); }
    public String getPrefix(String namespace, boolean generate) {
        for (int i = prefixes.size() - 1; i >= 0; i--) if (prefixes.get(i)[1].equals(namespace)) return prefixes.get(i)[0];
        if (!generate) return null;
        String p = "n" + (autoPrefix++); setPrefix(p, namespace); return p;
    }
    public int getDepth() { return stack.size(); }
    public String getNamespace() { return stack.isEmpty() ? null : stack.get(stack.size() - 1)[0]; }
    public String getName() { return stack.isEmpty() ? null : stack.get(stack.size() - 1)[1]; }
    private void closeStart() throws IOException { if (open) { out.write('>'); open = false; } }
    private String qname(String ns, String name, boolean attr) {
        if (ns == null || ns.isEmpty()) return name;
        String p = getPrefix(ns, true);
        if (p.isEmpty() && attr) { p = "n" + (autoPrefix++); setPrefix(p, ns); }
        return p.isEmpty() ? name : p + ":" + name;
    }
    private void newline() throws IOException { if (indent && wrote) { out.write('\n'); for (int i = 0; i < stack.size(); i++) out.write("  "); } }
    public XmlSerializer startTag(String ns, String name) throws IOException {
        closeStart();
        if (!textInside) newline();
        String q = qname(ns, name, false); wrote = true;
        out.write('<'); out.write(q);
        for (String[] p : prefixes) if ("new".equals(p.length > 3 ? p[3] : null)) {
            out.write(p[0].isEmpty() ? " xmlns=\"" : " xmlns:" + p[0] + "=\""); escape(p[1], true); out.write('"'); p[3] = "";
        }
        stack.add(new String[] { ns, name }); open = true; textInside = false;
        return this;
    }
    public XmlSerializer attribute(String ns, String name, String value) throws IOException {
        if (!open) throw new IllegalStateException("attribute outside a start tag");
        out.write(' '); out.write(qname(ns, name, true)); out.write("=\""); escape(value, true); out.write('"');
        return this;
    }
    public XmlSerializer endTag(String ns, String name) throws IOException {
        if (stack.isEmpty()) throw new IllegalStateException("endTag with no open tag");
        int depth = stack.size();
        stack.remove(depth - 1);
        if (open) { out.write(" />"); open = false; }
        else { if (indent && !textInside) newline(); out.write("</"); out.write(qname(ns, name, false)); out.write('>'); }
        for (int i = prefixes.size() - 1; i >= 0; i--) if (Integer.parseInt(prefixes.get(i)[2]) >= depth) prefixes.remove(i);
        textInside = false;
        return this;
    }
    public XmlSerializer text(String text) throws IOException { closeStart(); textInside = true; escape(text, false); return this; }
    public XmlSerializer text(char[] buf, int start, int len) throws IOException { return text(new String(buf, start, len)); }
    public void cdsect(String text) throws IOException { closeStart(); textInside = true; out.write("<![CDATA["); out.write(text.replace("]]>", "]]]]><![CDATA[>")); out.write("]]>"); }
    public void entityRef(String text) throws IOException { closeStart(); textInside = true; out.write('&'); out.write(text); out.write(';'); }
    public void processingInstruction(String text) throws IOException { closeStart(); out.write("<?"); out.write(text); out.write("?>"); }
    public void comment(String text) throws IOException { closeStart(); out.write("<!--"); out.write(text); out.write("-->"); }
    public void docdecl(String text) throws IOException { out.write("<!DOCTYPE"); out.write(text); out.write('>'); }
    public void ignorableWhitespace(String text) throws IOException { closeStart(); out.write(text); }
    public void flush() throws IOException { closeStart(); if (out != null) out.flush(); }
    private void escape(String s, boolean attr) throws IOException {
        if (s == null) return;
        for (int i = 0, n = s.length(); i < n; i++) {
            char c = s.charAt(i);
            switch (c) {
                case '&': out.write("&amp;"); break;
                case '<': out.write("&lt;"); break;
                case '>': out.write("&gt;"); break;
                case '"': if (attr) out.write("&quot;"); else out.write(c); break;
                case '\n': case '\r': case '\t': if (attr) out.write("&#" + (int) c + ";"); else out.write(c); break;
                default:
                    if (c < 0x20) out.write("&#" + (int) c + ";");   // not allowed in XML 1.0, written as a reference so the file still reads
                    else out.write(c);
            }
        }
    }
}
