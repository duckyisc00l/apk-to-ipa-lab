package lab.nio.file;

/** java.nio.file.InvalidPathException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class InvalidPathException extends IllegalArgumentException {
    private static final long serialVersionUID = 4355821422286746137L;
    private final String input; private final int index;
    public InvalidPathException(String input, String reason, int index) { super(reason); if (input == null || reason == null) throw new NullPointerException(); this.input = input; this.index = index; }
    public InvalidPathException(String input, String reason) { this(input, reason, -1); }
    public String getInput() { return input; }
    public String getReason() { return super.getMessage(); }
    public int getIndex() { return index; }
    @Override public String getMessage() { return getReason() + (index > -1 ? " at index " + index : "") + ": " + input; }
}
