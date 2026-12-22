package lab.droid.ios;

import java.util.*;
import lab.droid.Droid;
import lab.droid.Sensors;
import org.robovm.apple.coremotion.*;
import org.robovm.apple.foundation.NSError;
import org.robovm.apple.foundation.NSOperationQueue;
import org.robovm.objc.block.VoidBlock2;

/**
 * {@link Sensors} on Core Motion, turned into Android's units and signs. One CMMotionManager for the app (Apple's advice):
 * the accelerometer runs on its own, and device motion (bias-corrected rotation rate, gravity, the user's acceleration
 * and the calibrated magnetic field) serves the other four. Each runs only while an app listens, at the fastest rate any
 * listener asked for (100 a second at most), and hands readings over on the main queue.
 *
 * Signs: Core Motion gives acceleration in g with a phone at rest reading -1 on the axis that points up; Android gives
 * m/s² reading +9.81 there. The two are the same measurement with the opposite sign, so every acceleration (raw, gravity,
 * the user's) is multiplied by -9.80665. Axes are the same on both (x right, y to the top edge, z out of the screen);
 * rotation rate (rad/s) and the magnetic field (µT) need no change.
 */
public final class IosSensors implements Sensors {
    public static void install() {
        if (!(Droid.be instanceof IosBackend) || Sensors.Holder.sensors != null) return;
        Sensors.Holder.sensors = new IosSensors();
    }
    static final float G = -9.80665f;
    private CMMotionManager mm;
    private CMMotionManager mm() { if (mm == null) mm = new CMMotionManager(); return mm; }

    private static final class Sub { final int type; final int periodUs; final Sink sink; Sub(int t, int p, Sink s) { type = t; periodUs = p; sink = s; } }
    private final List<Sub> subs = new ArrayList<Sub>();
    private CMAttitudeReferenceFrame running;

    public int[] types() {
        CMMotionManager m = mm();
        List<Integer> t = new ArrayList<Integer>();
        if (m.isAccelerometerAvailable()) t.add(1);
        if (m.isDeviceMotionAvailable()) {
            t.add(4); t.add(9); t.add(10);
            if (m.isMagnetometerAvailable() && CMMotionManager.getAvailableAttitudeReferenceFrames().contains(CMAttitudeReferenceFrame.XMagneticNorthZVertical)) t.add(2);
        }
        if (CMAltimeter.isRelativeAltitudeAvailable()) t.add(6);   // barometer
        if (CMPedometer.isStepCountingAvailable()) t.add(19);       // step counter
        int[] a = new int[t.size()]; for (int i = 0; i < a.length; i++) a[i] = t.get(i); return a;
    }
    // ---- barometer (CMAltimeter, kPa -> hPa) and step counter (CMPedometer, steps since midnight,
    //      starting again at midnight as Android's since-boot count does after a restart). Both need the Motion & Fitness
    //      permission, which iOS asks for. ----
    private CMAltimeter alt; private CMPedometer ped;
    private void others() {
        boolean wantP = false, wantS = false;
        for (Sub s : snapshot()) { if (s.type == 6) wantP = true; if (s.type == 19) wantS = true; }
        if (wantP && alt == null) {
            alt = new CMAltimeter();
            alt.startRelativeAltitudeUpdates(NSOperationQueue.getMainQueue(), new VoidBlock2<CMAltitudeData, NSError>() {
                public void invoke(CMAltitudeData d, NSError e) {
                    if (d == null || d.getPressure() == null) return;
                    float[] v = { (float) (d.getPressure().doubleValue() * 10.0) };
                    for (Sub s : snapshot()) if (s.type == 6) s.sink.reading(v.clone(), 3);
                }
            });
        } else if (!wantP && alt != null) { alt.stopRelativeAltitudeUpdates(); alt = null; }
        if (wantS && ped == null) {
            ped = new CMPedometer();
            Calendar c = Calendar.getInstance(); c.set(Calendar.HOUR_OF_DAY, 0); c.set(Calendar.MINUTE, 0); c.set(Calendar.SECOND, 0); c.set(Calendar.MILLISECOND, 0);
            ped.startPedometerUpdates(new org.robovm.apple.foundation.NSDate(c.getTime()), new VoidBlock2<CMPedometerData, NSError>() {
                public void invoke(final CMPedometerData d, NSError e) {
                    if (d == null || d.getNumberOfSteps() == null) return;
                    final float[] v = { d.getNumberOfSteps().floatValue() };
                    Droid.be.post(new Runnable() { public void run() { for (Sub s : snapshot()) if (s.type == 19) s.sink.reading(v.clone(), 3); } }, 0);
                }
            });
        } else if (!wantS && ped != null) { ped.stopPedometerUpdates(); ped = null; }
    }
    public Object start(int type, int periodUs, Sink sink) {
        Sub s = new Sub(type, Math.max(10000, periodUs), sink);
        synchronized (subs) { subs.add(s); }
        reconfigure();
        return s;
    }
    public void stop(Object handle) {
        synchronized (subs) { subs.remove(handle); }
        reconfigure();
    }
    private List<Sub> snapshot() { synchronized (subs) { return new ArrayList<Sub>(subs); } }

    private void reconfigure() {
        if (!Droid.be.isMainThread()) { Droid.be.post(new Runnable() { public void run() { reconfigure(); } }, 0); return; }
        CMMotionManager m = mm();
        int accelUs = 0, motionUs = 0; boolean field = false;
        for (Sub s : snapshot()) {
            if (s.type == 1) accelUs = accelUs == 0 ? s.periodUs : Math.min(accelUs, s.periodUs);
            else if (s.type != 6 && s.type != 19) { motionUs = motionUs == 0 ? s.periodUs : Math.min(motionUs, s.periodUs); if (s.type == 2) field = true; }
        }
        others();
        // ---- accelerometer ----
        if (accelUs == 0) { if (m.isAccelerometerActive()) m.stopAccelerometerUpdates(); }
        else {
            m.setAccelerometerUpdateInterval(accelUs / 1e6);
            if (!m.isAccelerometerActive()) m.startAccelerometerUpdates(NSOperationQueue.getMainQueue(), new VoidBlock2<CMAccelerometerData, NSError>() {
                public void invoke(CMAccelerometerData d, NSError e) {
                    if (d == null) return;
                    CMAcceleration a = d.getAcceleration();
                    float[] v = { (float) a.getX() * G, (float) a.getY() * G, (float) a.getZ() * G };
                    for (Sub s : snapshot()) if (s.type == 1) s.sink.reading(v.clone(), 3);
                }
            });
        }
        // ---- device motion (gyroscope, gravity, linear acceleration, magnetic field) ----
        // the compass frame is used only while someone wants the field: it can ask the person to calibrate the compass
        CMAttitudeReferenceFrame frame = field ? CMAttitudeReferenceFrame.XMagneticNorthZVertical
            : CMMotionManager.getAvailableAttitudeReferenceFrames().contains(CMAttitudeReferenceFrame.XArbitraryCorrectedZVertical) ? CMAttitudeReferenceFrame.XArbitraryCorrectedZVertical : CMAttitudeReferenceFrame.XArbitraryZVertical;
        if (motionUs == 0) { if (m.isDeviceMotionActive()) m.stopDeviceMotionUpdates(); running = null; return; }
        m.setDeviceMotionUpdateInterval(motionUs / 1e6);
        if (m.isDeviceMotionActive() && frame.equals(running)) return;
        if (m.isDeviceMotionActive()) m.stopDeviceMotionUpdates();
        running = frame;
        m.startDeviceMotionUpdates(frame, NSOperationQueue.getMainQueue(), new VoidBlock2<CMDeviceMotion, NSError>() {
            public void invoke(CMDeviceMotion d, NSError e) {
                if (d == null) return;
                float[] gyro = null, grav = null, lin = null, mag = null; int magAcc = 0;
                for (Sub s : snapshot()) {
                    float[] v; int acc = 3;
                    switch (s.type) {
                        case 4: if (gyro == null) { CMRotationRate r = d.getRotationRate(); gyro = new float[] { (float) r.getX(), (float) r.getY(), (float) r.getZ() }; } v = gyro; break;
                        case 9: if (grav == null) { CMAcceleration a = d.getGravity(); grav = new float[] { (float) a.getX() * G, (float) a.getY() * G, (float) a.getZ() * G }; } v = grav; break;
                        case 10: if (lin == null) { CMAcceleration a = d.getUserAcceleration(); lin = new float[] { (float) a.getX() * G, (float) a.getY() * G, (float) a.getZ() * G }; } v = lin; break;
                        case 2:
                            if (mag == null) {
                                CMCalibratedMagneticField f = d.getMagneticField(); CMMagneticField x = f.getField();
                                mag = new float[] { (float) x.getX(), (float) x.getY(), (float) x.getZ() };
                                CMMagneticFieldCalibrationAccuracy a = f.getAccuracy();
                                magAcc = a == CMMagneticFieldCalibrationAccuracy.High ? 3 : a == CMMagneticFieldCalibrationAccuracy.Medium ? 2 : a == CMMagneticFieldCalibrationAccuracy.Low ? 1 : 0;
                            }
                            v = mag; acc = magAcc; break;
                        default: continue;
                    }
                    s.sink.reading(v.clone(), acc);
                }
            }
        });
    }
}
