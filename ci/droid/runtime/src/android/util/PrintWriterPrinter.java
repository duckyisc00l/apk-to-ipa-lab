package android.util;

/** Printer that writes each line to a PrintWriter (apps' dump() output) */
public class PrintWriterPrinter implements Printer {
    private final java.io.PrintWriter mPW;
    public PrintWriterPrinter(java.io.PrintWriter pw) { mPW = pw; }
    public void println(String x) { mPW.println(x); }
}
