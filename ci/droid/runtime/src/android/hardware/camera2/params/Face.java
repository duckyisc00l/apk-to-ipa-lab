package android.hardware.camera2.params;

import android.graphics.Point;
import android.graphics.Rect;

/** A detected face. The camera here doesn't detect faces, so results carry none. */
public final class Face {
    public static final int ID_UNSUPPORTED = -1, SCORE_MIN = 1, SCORE_MAX = 100;
    private final Rect mBounds; private final int mScore;
    public Face(Rect bounds, int score) { mBounds = bounds; mScore = score; }
    public Rect getBounds() { return mBounds; }
    public int getScore() { return mScore; }
    public int getId() { return ID_UNSUPPORTED; }
    public Point getLeftEyePosition() { return null; }
    public Point getRightEyePosition() { return null; }
    public Point getMouthPosition() { return null; }
}
