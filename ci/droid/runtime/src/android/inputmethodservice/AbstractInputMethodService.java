package android.inputmethodservice;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.view.KeyEvent;

/** The base of a keyboard app's service. On iPhone the keyboard runs as the app's keyboard extension (lab.droid.Ime). */
public abstract class AbstractInputMethodService extends Service implements KeyEvent.Callback {
    public abstract static class AbstractInputMethodImpl {}
    public abstract static class AbstractInputMethodSessionImpl {}
    public abstract AbstractInputMethodImpl onCreateInputMethodInterface();
    public abstract AbstractInputMethodSessionImpl onCreateInputMethodSessionInterface();
    public KeyEvent.DispatcherState getKeyDispatcherState() { return new KeyEvent.DispatcherState(); }
    @Override public final IBinder onBind(Intent intent) { return null; }
    public boolean onGenericMotionEvent(android.view.MotionEvent event) { return false; }
    public boolean onTrackballEvent(android.view.MotionEvent event) { return false; }
    public void onAppPrivateCommand(String action, android.os.Bundle data) {}
    public boolean onKeyDown(int keyCode, KeyEvent event) { return false; }
    public boolean onKeyLongPress(int keyCode, KeyEvent event) { return false; }
    public boolean onKeyUp(int keyCode, KeyEvent event) { return false; }
    public boolean onKeyMultiple(int keyCode, int count, KeyEvent event) { return false; }
}
