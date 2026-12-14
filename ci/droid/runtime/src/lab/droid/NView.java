package lab.droid;

/** A native widget behind one android.view.View. Frames are in pixels relative to the parent native view. */
public interface NView {
    void setFrame(int x, int y, int w, int h);
    void add(NView child);
    /** add child just under before (an existing child): Android draws a ViewGroup's children in index order, so a
     *  view added at an index (a window under a dialog, a background behind a FrameLayout's content) sits below the
     *  views after it */
    void addBefore(NView child, NView before);
    void remove(NView child);
    void setBackground(Bg bg);
    void setVisible(boolean v);
    void setAlpha(float a);
    /** scale and rotation around the view's centre (translation is in the frame) */
    void setTransform(float scaleX, float scaleY, float rotationDegrees);
    void setEnabled(boolean e);
    void setText(String t);
    String getText();
    void setTextStyle(int argb, float sizePx, int font, int gravity, int maxLines);
    void setHint(String h, int argb);
    void setInputType(int inputType);
    void setChecked(boolean c);
    boolean isChecked();
    /** an image file; tint != 0 draws it in that colour (Android's image tint, SRC_IN) */
    void setImage(String path, int scaleType, int tint);
    void setProgress(int value, int max);
    void setContentSize(int w, int h);
    void scrollTo(int x, int y);
    /** listener receives taps; null removes */
    void setOnTap(Runnable r);
    void setOnLongPress(Runnable r);
    void setOnChange(Runnable r);
    /** accent colour for check boxes, radios, switches, sliders and progress (the app theme's colorAccent) */
    void setTint(int argb);
    /** image views: draw the image as one colour (0 = as is) */
    void setImageTint(int argb);
    /** canvas views: redraw by calling owner.draw(Canvas) */
    void invalidate();
    /** an image view whose picture is more than one image (a layered drawable): the owner draws it, as a canvas view */
    void setOwnerDraws(boolean b);
    /** canvas views and any view with an OnTouchListener: touch callbacks (action, x, y in view pixels) */
    void setTouchSink(TouchSink sink);
    /** text fields: take the keyboard (the app asked for focus or showSoftInput) */
    void focusField();

    interface TouchSink { boolean touch(int action, float x, float y); }
}
