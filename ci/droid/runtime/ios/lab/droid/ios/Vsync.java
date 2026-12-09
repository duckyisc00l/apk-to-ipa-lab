package lab.droid.ios;

import org.robovm.apple.coreanimation.CADisplayLink;
import org.robovm.apple.foundation.NSObject;
import org.robovm.apple.foundation.NSRunLoop;
import org.robovm.apple.foundation.NSRunLoopMode;
import org.robovm.objc.Selector;

/**
 * A display link whose callback is our own Objective-C method. RoboVM's listener form calls a private method that its
 * tree shaker can drop, and then the link runs but never calls back; this target lives in lab.droid (always linked).
 */
final class Vsync extends NSObject {
    interface Tick { void tick(CADisplayLink l); }
    private static final Selector SEL = Selector.register("labVsync:");
    private final Tick tick;
    final CADisplayLink link;
    volatile int ticks;

    Vsync(Tick tick) {
        this.tick = tick;
        link = new CADisplayLink(this, SEL);   // the link retains this target; callers keep this object in a field
        link.setPreferredFramesPerSecond(0);   // the screen's own maximum (120 Hz on ProMotion)
        link.addToRunLoop(NSRunLoop.getMain(), NSRunLoopMode.Common);   // Common: frames keep coming while a native scroll view tracks a finger
    }

    @org.robovm.objc.annotation.Method(selector = "labVsync:")
    public void labVsync(CADisplayLink l) { ticks++; tick.tick(l); }
}
