package lab.droid.check;

import android.app.Activity;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/** OpenGL ES 2 through GLSurfaceView: a spinning coloured triangle, and a line saying whether the shaders built and frames came. */
public class GlActivity extends Activity {
    TextView status; GLSurfaceView view;

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        setTitle("3D");
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        status = new TextView(this); status.setText("3D starting"); status.setTextSize(18);
        int p = (int) (16 * getResources().getDisplayMetrics().density); status.setPadding(p, p, p, p);
        root.addView(status);
        view = new GLSurfaceView(this);
        view.setEGLContextClientVersion(2);
        view.setRenderer(new Triangle());
        root.addView(view, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1));
        setContentView(root);
    }
    @Override protected void onPause() { super.onPause(); view.onPause(); }
    @Override protected void onResume() { super.onResume(); view.onResume(); }

    void say(final String s) { runOnUiThread(new Runnable() { public void run() { status.setText(s); } }); }

    class Triangle implements GLSurfaceView.Renderer {
        int program, pos, col, angle, frames; FloatBuffer verts;
        public void onSurfaceCreated(GL10 gl, EGLConfig config) {
            String vs = "attribute vec2 p; attribute vec3 c; uniform float a; varying vec3 v;\n"
                + "void main() { float s = sin(a), k = cos(a); gl_Position = vec4(p.x * k - p.y * s, p.x * s + p.y * k, 0.0, 1.0); v = c; }";
            String fs = "precision mediump float; varying vec3 v; void main() { gl_FragColor = vec4(v, 1.0); }";
            program = GLES20.glCreateProgram();
            int ok = shader(GLES20.GL_VERTEX_SHADER, vs) & shader(GLES20.GL_FRAGMENT_SHADER, fs);
            GLES20.glLinkProgram(program);
            int[] st = new int[1]; GLES20.glGetProgramiv(program, GLES20.GL_LINK_STATUS, st, 0);
            if (ok == 0 || st[0] == 0) { say("3D failed: " + GLES20.glGetProgramInfoLog(program)); return; }
            pos = GLES20.glGetAttribLocation(program, "p"); col = GLES20.glGetAttribLocation(program, "c");
            angle = GLES20.glGetUniformLocation(program, "a");
            float[] v = { 0f, 0.8f, 1f, 0.2f, 0.2f,  -0.7f, -0.5f, 0.2f, 0.8f, 0.3f,  0.7f, -0.5f, 0.2f, 0.4f, 1f };
            verts = ByteBuffer.allocateDirect(v.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer(); verts.put(v).position(0);
            say("3D ready: " + GLES20.glGetString(GLES20.GL_VERSION));
        }
        int shader(int type, String src) {
            int s = GLES20.glCreateShader(type); GLES20.glShaderSource(s, src); GLES20.glCompileShader(s);
            int[] st = new int[1]; GLES20.glGetShaderiv(s, GLES20.GL_COMPILE_STATUS, st, 0);
            if (st[0] == 0) { say("3D shader failed: " + GLES20.glGetShaderInfoLog(s)); return 0; }
            GLES20.glAttachShader(program, s); return 1;
        }
        public void onSurfaceChanged(GL10 gl, int w, int h) { GLES20.glViewport(0, 0, w, h); }
        public void onDrawFrame(GL10 gl) {
            GLES20.glClearColor(0.07f, 0.07f, 0.1f, 1f);
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
            if (verts == null) return;
            GLES20.glUseProgram(program);
            GLES20.glUniform1f(angle, frames * 0.03f);
            verts.position(0); GLES20.glVertexAttribPointer(pos, 2, GLES20.GL_FLOAT, false, 20, verts); GLES20.glEnableVertexAttribArray(pos);
            verts.position(2); GLES20.glVertexAttribPointer(col, 3, GLES20.GL_FLOAT, false, 20, verts); GLES20.glEnableVertexAttribArray(col);
            GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 3);
            if (++frames == 30) say("3D frames: 30+");
        }
    }
}
