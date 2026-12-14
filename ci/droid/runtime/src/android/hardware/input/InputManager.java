package android.hardware.input;

/** Input devices. Game controllers on iPhone come through Apple's GameController framework; here, the touch screen alone. */
public final class InputManager {
    public interface InputDeviceListener { void onInputDeviceAdded(int id); void onInputDeviceRemoved(int id); void onInputDeviceChanged(int id); }
    public int[] getInputDeviceIds() { return new int[0]; }
    public android.view.InputDevice getInputDevice(int id) { return null; }
    public void registerInputDeviceListener(InputDeviceListener l, android.os.Handler h) {}
    public void unregisterInputDeviceListener(InputDeviceListener l) {}
    public float getMaximumObscuringOpacityForTouch() { return 0.8f; }
}
