// jniprobe: a library written the way Android apps write JNI code (jni.h, (*env)->...), built with the NDK and
// translated by ci/natives/lx, then called from Java (robovm/lab/Probe.java) inside a real MobiVM app.
#include <jni.h>
#include <pthread.h>
#include <stdio.h>
#include <string.h>

static JavaVM *g_vm;
static int add(JNIEnv *env, jclass c, jint a, jint b) { (void)env; (void)c; return a + b; }

JNIEXPORT jint JNI_OnLoad(JavaVM *vm, void *reserved) {
  (void)reserved; JNIEnv *env; g_vm = vm;
  if ((*vm)->GetEnv(vm, (void **)&env, JNI_VERSION_1_6) != JNI_OK) return -1;
  jclass c = (*env)->FindClass(env, "lab/Probe");
  if (!c) return -1;
  JNINativeMethod m[] = { { "add", "(II)I", (void *)add } };
  if ((*env)->RegisterNatives(env, c, m, 1) != 0) return -1;
  return JNI_VERSION_1_6;
}
JNIEXPORT jstring JNICALL Java_lab_Probe_hello(JNIEnv *env, jclass c, jstring who) {
  (void)c; const char *w = (*env)->GetStringUTFChars(env, who, NULL);
  char buf[128]; snprintf(buf, sizeof buf, "hello %s %d", w, (int)(*env)->GetStringUTFLength(env, who));
  (*env)->ReleaseStringUTFChars(env, who, w);
  return (*env)->NewStringUTF(env, buf);
}
JNIEXPORT jint JNICALL Java_lab_Probe_sum(JNIEnv *env, jclass c, jintArray a) {
  (void)c; jsize n = (*env)->GetArrayLength(env, a); jint *p = (*env)->GetIntArrayElements(env, a, NULL), s = 0;
  for (jsize i = 0; i < n; i++) s += p[i];
  (*env)->ReleaseIntArrayElements(env, a, p, JNI_ABORT);
  return s;
}
JNIEXPORT jint JNICALL Java_lab_Probe_mixed(JNIEnv *env, jobject thiz) {
  jclass c = (*env)->GetObjectClass(env, thiz);
  jmethodID m = (*env)->GetMethodID(env, c, "mix", "(IFJDLjava/lang/String;ZB)I");
  jstring s = (*env)->NewStringUTF(env, "s");
  return (*env)->CallIntMethod(env, thiz, m, 7, 1.5f, (jlong)1 << 40, 2.25, s, JNI_TRUE, (jbyte)-3);
}
JNIEXPORT void JNICALL Java_lab_Probe_callback(JNIEnv *env, jclass c, jobject r) {
  (void)c; jclass rc = (*env)->GetObjectClass(env, r);
  (*env)->CallVoidMethod(env, r, (*env)->GetMethodID(env, rc, "run", "()V"));
}
JNIEXPORT void JNICALL Java_lab_Probe_fields(JNIEnv *env, jobject thiz) {
  jclass c = (*env)->GetObjectClass(env, thiz);
  (*env)->SetLongField(env, thiz, (*env)->GetFieldID(env, c, "tag", "J"), 42);
  jfieldID f = (*env)->GetStaticFieldID(env, c, "count", "I");
  (*env)->SetStaticIntField(env, c, f, (*env)->GetStaticIntField(env, c, f) + 5);
  (*env)->SetBooleanField(env, thiz, (*env)->GetFieldID(env, c, "flag", "Z"), JNI_TRUE);
}
JNIEXPORT jobject JNICALL Java_lab_Probe_make(JNIEnv *env, jclass c) {
  return (*env)->NewObject(env, c, (*env)->GetMethodID(env, c, "<init>", "(J)V"), (jlong)99);
}
JNIEXPORT void JNICALL Java_lab_Probe_fail(JNIEnv *env, jclass c) {
  (void)c; (*env)->ThrowNew(env, (*env)->FindClass(env, "java/lang/IllegalStateException"), "from native");
}
static jclass g_cls; static int t_ok;
static void *worker(void *arg) {
  (void)arg; JNIEnv *env;
  if ((*g_vm)->AttachCurrentThread(g_vm, &env, NULL) != JNI_OK) return NULL;
  jmethodID m = (*env)->GetStaticMethodID(env, g_cls, "note", "(Ljava/lang/String;I)V");
  (*env)->CallStaticVoidMethod(env, g_cls, m, (*env)->NewStringUTF(env, "thread"), 9);
  t_ok = !(*env)->ExceptionCheck(env);
  (*g_vm)->DetachCurrentThread(g_vm);
  return NULL;
}
JNIEXPORT jint JNICALL Java_lab_Probe_thread(JNIEnv *env, jclass c) {
  g_cls = (*env)->NewGlobalRef(env, c); pthread_t t;
  if (pthread_create(&t, NULL, worker, NULL)) return -1;
  pthread_join(t, NULL);
  (*env)->DeleteGlobalRef(env, g_cls);
  return t_ok;
}
JNIEXPORT jbyteArray JNICALL Java_lab_Probe_bytes(JNIEnv *env, jclass c, jint n) {
  (void)c; jbyteArray a = (*env)->NewByteArray(env, n); jbyte b[64];
  for (int i = 0; i < n && i < 64; i++) b[i] = (jbyte)(i * 3);
  (*env)->SetByteArrayRegion(env, a, 0, n < 64 ? n : 64, b);
  return a;
}
JNIEXPORT jlong JNICALL Java_lab_Probe_direct(JNIEnv *env, jclass c, jobject buf) {
  (void)c; unsigned char *p = (*env)->GetDirectBufferAddress(env, buf); jlong n = (*env)->GetDirectBufferCapacity(env, buf);
  for (jlong i = 0; i < n; i++) p[i] = (unsigned char)(i + 1);
  return n;
}
JNIEXPORT jint JNICALL Java_lab_Probe_spin(JNIEnv *env, jclass c, jint n) {   // pure native loop, for speed
  (void)env; (void)c; unsigned x = 1; for (jint i = 0; i < n; i++) x = x * 1664525u + 1013904223u; return (jint)x;
}
// libGDX's Gdx2DPixmap.load shape: a long[] and a byte[] both held with GetPrimitiveArrayCritical (nested), a slice of
// the bytes read, results written into the long[], a direct ByteBuffer returned.
static unsigned char crit_out[16];
JNIEXPORT jobject JNICALL Java_lab_Probe_critical(JNIEnv *env, jclass c, jlongArray nd, jbyteArray buf, jint off, jint len) {
  (void)c;
  const unsigned char *b = (*env)->GetPrimitiveArrayCritical(env, buf, 0);
  jlong *n = (*env)->GetPrimitiveArrayCritical(env, nd, 0);
  unsigned h = 2166136261u;
  for (jint i = 0; i < len; i++) h = (h ^ b[off + i]) * 16777619u;
  n[0] = len; n[1] = (jlong)h; n[2] = (*env)->GetArrayLength(env, buf);
  (*env)->ReleasePrimitiveArrayCritical(env, nd, n, 0);
  (*env)->ReleasePrimitiveArrayCritical(env, buf, (void *)b, 0);
  for (int i = 0; i < 16; i++) crit_out[i] = (unsigned char)(i * 5);
  return (*env)->NewDirectByteBuffer(env, crit_out, 16);
}
