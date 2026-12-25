// a32 test set 2: floating point (VFP) and vector (NEON) code, as Android's armeabi-v7a builds it (softfp, NEON on)
typedef unsigned u32;
float fmadd(float a, float b, float c) { return a * b + c; }
double dmix(double a, double b) { return a / (b + 1.5) - a * 0.25; }
float fsum(const float *p, int n) { float s = 0; for (int i = 0; i < n; i++) s += p[i]; return s; }
double dsum(const double *p, int n) { double s = 0; for (int i = 0; i < n; i++) s += p[i] * p[i]; return s; }
int f2i(float x) { return (int)x; }
u32 d2u(double x) { return x < 0 ? 0 : (u32)x; }
float i2f(int x) { return (float)x * 0.5f; }
double u2d(u32 x) { return (double)x + 0.125; }
float fabs_(float x) { return x < 0 ? -x : x; }
int fcmp(float a, float b) { return (a < b) * 1 + (a == b) * 2 + (a > b) * 4 + (a != a) * 8; }
int dcmp(double a, double b) { return (a <= b) * 1 + (a >= b) * 2; }
float fmaxv(const float *p, int n) { float m = p[0]; for (int i = 1; i < n; i++) if (p[i] > m) m = p[i]; return m; }
void vscale(float *p, int n, float k) { for (int i = 0; i < n; i++) p[i] = p[i] * k + 1.0f; }
void vadd_i(int *d, const int *a, const int *b, int n) { for (int i = 0; i < n; i++) d[i] = a[i] + b[i] * 3; }
u32 bytesum(const unsigned char *p, int n) { u32 s = 0; for (int i = 0; i < n; i++) s += p[i]; return s; }
void mat4(float *o, const float *a, const float *b) {
  for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++) { float s = 0; for (int k = 0; k < 4; k++) s += a[i*4+k] * b[k*4+j]; o[i*4+j] = s; } }
float fsqrt_(float x) { return __builtin_sqrtf(x); }
double d2d(float x) { return x; }
float dtof(double x) { return (float)x; }
