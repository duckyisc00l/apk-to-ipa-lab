package lab.droid.check;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

public class DrawActivity extends Activity {
    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        setContentView(new DotView(this));
    }

    /** a custom view: draws a grid, a title and a dot wherever you touch */
    static class DotView extends View {
        final ArrayList<float[]> dots = new ArrayList<float[]>();
        final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        DotView(Context c) { super(c); dots.add(new float[] { 200, 300 }); }
        @Override protected void onDraw(Canvas c) {
            c.drawColor(0xFFFFF8E1);
            paint.setColor(0x22000000); paint.setStrokeWidth(2);
            for (int x = 0; x < getWidth(); x += 100) c.drawLine(x, 0, x, getHeight(), paint);
            paint.setColor(0xFF00796B); paint.setTextSize(48);
            c.drawText("Dots: " + dots.size(), 40, 80, paint);
            paint.setColor(0xFFFF6F00);
            for (float[] d : dots) c.drawCircle(d[0], d[1], 30, paint);
        }
        @Override public boolean onTouchEvent(MotionEvent e) {
            if (e.getAction() == MotionEvent.ACTION_DOWN) { dots.add(new float[] { e.getX(), e.getY() }); invalidate(); }
            return true;
        }
    }
}
