package android.transition;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public final class Scene {
    final ViewGroup mRoot; View mLayout; int mLayoutId; Context mContext;
    Runnable mEnter, mExit;
    public Scene(ViewGroup root) { mRoot = root; }
    public Scene(ViewGroup root, View layout) { mRoot = root; mLayout = layout; }
    @Deprecated public Scene(ViewGroup root, ViewGroup layout) { this(root, (View) layout); }
    private Scene(ViewGroup root, int id, Context c) { mRoot = root; mLayoutId = id; mContext = c; }
    public static Scene getSceneForLayout(ViewGroup root, int id, Context c) { return new Scene(root, id, c); }
    public ViewGroup getSceneRoot() { return mRoot; }
    public void setEnterAction(Runnable r) { mEnter = r; }
    public void setExitAction(Runnable r) { mExit = r; }
    public void exit() { if (mExit != null) mExit.run(); }
    public void enter() {
        if (mRoot != null && (mLayoutId != 0 || mLayout != null)) {
            mRoot.removeAllViews();
            if (mLayoutId != 0) LayoutInflater.from(mContext).inflate(mLayoutId, mRoot); else mRoot.addView(mLayout);
        }
        if (mEnter != null) mEnter.run();
    }
}
