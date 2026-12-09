package android.view.animation;

/** (lab helper) shared maths for the interpolators below */
final class Interpolators {
    static float bounce(float t) { return t * t * 8.0f; }
}
