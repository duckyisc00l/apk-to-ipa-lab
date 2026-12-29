## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 3 calls, 2 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x1
- fixed  java/lang/System.exit(I)V (in the rt jar, but missing at run time)  x2
- class not in rt  javax/microedition/khronos/egl/EGL10  x30
- class not in rt  javax/microedition/khronos/egl/EGLContext  x3
- class not in rt  javax/microedition/khronos/opengles/GL10  x9
