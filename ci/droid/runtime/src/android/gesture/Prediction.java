package android.gesture;

public class Prediction {
    public final String name; public double score;
    Prediction(String name, double score) { this.name = name; this.score = score; }
    public String toString() { return name; }
}
