package android.view;

/** input for native code as a queue (Android's NativeActivity); here touches reach native code through the runtime's NativeActivity */
public final class InputQueue {
    public interface Callback { void onInputQueueCreated(InputQueue queue); void onInputQueueDestroyed(InputQueue queue); }
}
