// lx shim, NDK parts: AAssetManager (the app's assets are plain files in the iOS app at droid/assets/, or assets/) and AndroidBitmap.
#include "lx_shim.h"
#include <CoreFoundation/CoreFoundation.h>
#include <dirent.h>
#include <errno.h>
#include <fcntl.h>
#include <limits.h>
#include <pthread.h>
#include <stdlib.h>
#include <string.h>
#include <sys/mman.h>
#include <sys/stat.h>
#include <sys/sysctl.h>
#include <stdio.h>
#include <unistd.h>

// ---------- assets ----------
static char assets_dir[PATH_MAX];
static pthread_once_t assets_once = PTHREAD_ONCE_INIT;
static void find_assets(void) {
  CFURLRef u = CFBundleCopyBundleURL(CFBundleGetMainBundle());
  char b[PATH_MAX] = ".";
  if (u) { CFURLGetFileSystemRepresentation(u, true, (UInt8 *)b, sizeof b); CFRelease(u); }
  // the Android-lite route puts the app's files under droid/ (droid/assets); a bare lx app has them at the top
  struct stat st;
  snprintf(assets_dir, sizeof assets_dir, "%s/droid/assets", b);
  if (stat(assets_dir, &st) || !S_ISDIR(st.st_mode)) snprintf(assets_dir, sizeof assets_dir, "%s/assets", b);
}
static int asset_path(const char *name, char *out, size_t n) {
  pthread_once(&assets_once, find_assets);
  while (name && *name == '/') name++;
  return snprintf(out, n, "%s/%s", assets_dir, name ? name : "") < (int)n;
}
static char the_manager;   // AAssetManager*: one per app; the Java AssetManager object isn't needed
LXS(void *, AAssetManager_fromJava, void *env, void *obj) { (void)env; (void)obj; return &the_manager; }
struct lx_asset { int fd; off_t size, pos; void *map; };
LXS(struct lx_asset *, AAssetManager_open, void *mgr, const char *name, int mode) {
  (void)mgr; (void)mode; char p[PATH_MAX];
  if (!asset_path(name, p, sizeof p)) return NULL;
  int fd = open(p, O_RDONLY | O_CLOEXEC); if (fd < 0) return NULL;
  struct stat st; if (fstat(fd, &st) || !S_ISREG(st.st_mode)) { close(fd); return NULL; }
  struct lx_asset *a = calloc(1, sizeof *a); a->fd = fd; a->size = st.st_size; return a;
}
LXS(int, AAsset_read, struct lx_asset *a, void *buf, size_t n) {
  ssize_t r = pread(a->fd, buf, n, a->pos); if (r > 0) a->pos += r; return r < 0 ? -1 : (int)r;
}
LXS(off_t, AAsset_seek64, struct lx_asset *a, off_t off, int whence) {
  off_t p = whence == SEEK_SET ? off : whence == SEEK_CUR ? a->pos + off : whence == SEEK_END ? a->size + off : -1;
  if (p < 0 || p > a->size) return -1;
  return a->pos = p;
}
LXS(long, AAsset_seek, struct lx_asset *a, long off, int whence) { return (long)lxs_AAsset_seek64(a, off, whence); }
LXS(off_t, AAsset_getLength64, struct lx_asset *a) { return a->size; }
LXS(long, AAsset_getLength, struct lx_asset *a) { return (long)a->size; }
LXS(off_t, AAsset_getRemainingLength64, struct lx_asset *a) { return a->size - a->pos; }
LXS(long, AAsset_getRemainingLength, struct lx_asset *a) { return (long)(a->size - a->pos); }
LXS(const void *, AAsset_getBuffer, struct lx_asset *a) {
  if (!a->map) { a->map = a->size ? mmap(NULL, (size_t)a->size, PROT_READ, MAP_PRIVATE, a->fd, 0) : (void *)""; if (a->map == MAP_FAILED) a->map = NULL; }
  return a->map;
}
LXS(int, AAsset_isAllocated, struct lx_asset *a) { (void)a; return 0; }
LXS(int, AAsset_openFileDescriptor64, struct lx_asset *a, off_t *start, off_t *len) { *start = 0; *len = a->size; return dup(a->fd); }
LXS(int, AAsset_openFileDescriptor, struct lx_asset *a, long *start, long *len) { *start = 0; *len = (long)a->size; return dup(a->fd); }
LXS(void, AAsset_close, struct lx_asset *a) {
  if (!a) return;
  if (a->map && a->size) munmap(a->map, (size_t)a->size);
  close(a->fd); free(a);
}
struct lx_assetdir { DIR *d; char name[NAME_MAX + 1]; char *path; };
LXS(struct lx_assetdir *, AAssetManager_openDir, void *mgr, const char *dir) {
  (void)mgr; char p[PATH_MAX]; asset_path(dir, p, sizeof p);
  struct lx_assetdir *a = calloc(1, sizeof *a); a->d = opendir(p); a->path = strdup(p); return a;   // a missing folder lists nothing, as on Android
}
LXS(const char *, AAssetDir_getNextFileName, struct lx_assetdir *a) {
  if (!a->d) return NULL;
  for (struct dirent *e; (e = readdir(a->d));) {   // files only, dot-named ones too, as on Android
    char p[PATH_MAX]; struct stat st;
    snprintf(p, sizeof p, "%s/%s", a->path, e->d_name);
    if (!stat(p, &st) && S_ISREG(st.st_mode)) { strlcpy(a->name, e->d_name, sizeof a->name); return a->name; }
  }
  return NULL;
}
LXS(void, AAssetDir_rewind, struct lx_assetdir *a) { if (a->d) rewinddir(a->d); }
LXS(void, AAssetDir_close, struct lx_assetdir *a) { if (!a) return; if (a->d) closedir(a->d); free(a->path); free(a); }

// ---------- AndroidBitmap: sizes come from the Java Bitmap; pixels live in a buffer kept per bitmap ----------
struct wenv { void **table; void *real; };
static void **jt(void *real) { return *(void ***)real; }
static int jint_call(void *real, void *obj, const char *name) {
  void *cls = ((void *(*)(void *, void *))jt(real)[31])(real, obj);
  void *mid = ((void *(*)(void *, void *, const char *, const char *))jt(real)[33])(real, cls, name, "()I");
  if (!mid) { ((void (*)(void *))jt(real)[17])(real); return 0; }
  return ((int (*)(void *, void *, void *, const void *))jt(real)[51])(real, obj, mid, NULL);
}
struct lx_bminfo { uint32_t width, height, stride; int32_t format; uint32_t flags; };
struct bm { void *ref; uint32_t w, h; void *px; struct bm *next; };
static struct bm *bms; static pthread_mutex_t bm_mu = PTHREAD_MUTEX_INITIALIZER;
static struct bm *bm_for(void *real, void *obj, int make) {
  for (struct bm *b = bms; b; b = b->next)
    if (((uint8_t (*)(void *, void *, void *))jt(real)[24])(real, b->ref, obj)) return b;
  if (!make) return NULL;
  struct bm *b = calloc(1, sizeof *b); b->ref = ((void *(*)(void *, void *))jt(real)[21])(real, obj);
  b->w = (uint32_t)jint_call(real, obj, "getWidth"); b->h = (uint32_t)jint_call(real, obj, "getHeight");
  b->next = bms; bms = b; return b;
}
LXS(int, AndroidBitmap_getInfo, struct wenv *env, void *bitmap, struct lx_bminfo *info) {
  if (!bitmap || !info) return -1;
  void *real = env->real;
  uint32_t w = (uint32_t)jint_call(real, bitmap, "getWidth"), h = (uint32_t)jint_call(real, bitmap, "getHeight");
  info->width = w; info->height = h; info->stride = w * 4; info->format = 1; info->flags = 0;   // RGBA_8888
  return 0;
}
LXS(int, AndroidBitmap_lockPixels, struct wenv *env, void *bitmap, void **px) {
  if (!bitmap) return -1;
  pthread_mutex_lock(&bm_mu);
  struct bm *b = bm_for(env->real, bitmap, 1);
  if (!b->px) b->px = calloc((size_t)b->w * b->h + 1, 4);
  if (px) *px = b->px;
  pthread_mutex_unlock(&bm_mu);
  return 0;
}
LXS(int, AndroidBitmap_unlockPixels, struct wenv *env, void *bitmap) {
  (void)env; (void)bitmap;
  static int said; if (!said++) lx_log(5, "lx", "AndroidBitmap: pixels written by native code are kept, not yet shown on screen");
  return 0;
}

// ---------- Android system paths: the font list Skia (Flutter, Chrome-based engines) reads, and its font files ----------
// /system/etc/fonts.xml becomes a small list written once to the app's temp folder, naming the Roboto files the app
// carries; /system/fonts/NAME is that file in the app bundle (other names fall back to Roboto Regular).
static char bundle_dir[PATH_MAX], fonts_xml[PATH_MAX];
static pthread_once_t sys_once = PTHREAD_ONCE_INIT;
static void sys_init(void) {
  CFURLRef u = CFBundleCopyBundleURL(CFBundleGetMainBundle());
  strlcpy(bundle_dir, ".", sizeof bundle_dir);
  if (u) { CFURLGetFileSystemRepresentation(u, true, (UInt8 *)bundle_dir, sizeof bundle_dir); CFRelease(u); }
  const char *tmp = getenv("TMPDIR");
  snprintf(fonts_xml, sizeof fonts_xml, "%s/lx-fonts.xml", tmp && *tmp ? tmp : "/tmp");
  FILE *f = fopen(fonts_xml, "w");
  if (!f) { fonts_xml[0] = 0; return; }
  fputs("<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<familyset version=\"23\">\n"
        "  <family name=\"sans-serif\">\n"
        "    <font weight=\"400\" style=\"normal\">Roboto-Regular.ttf</font>\n"
        "    <font weight=\"500\" style=\"normal\">Roboto-Medium.ttf</font>\n"
        "    <font weight=\"700\" style=\"normal\">Roboto-Bold.ttf</font>\n"
        "  </family>\n  <alias name=\"roboto\" to=\"sans-serif\" />\n  <alias name=\"arial\" to=\"sans-serif\" />\n"
        "  <alias name=\"helvetica\" to=\"sans-serif\" />\n  <alias name=\"serif\" to=\"sans-serif\" />\n"
        "  <alias name=\"monospace\" to=\"sans-serif\" />\n</familyset>\n", f);
  fclose(f);
}
// Android sets ANDROID_ROOT=/system for every process; Skia builds its font folder from it ("$ANDROID_ROOT/fonts/"),
// so without it the fonts were looked for in /fonts/ and none were found (Flutter stopped on an empty font list)
__attribute__((constructor)) static void android_env(void) { setenv("ANDROID_ROOT", "/system", 0); }

// ---------- Linux's /proc and /sys files that engines read for the CPU count and memory (Unity logged "Cores = 0,
// Memory = 0mb" and its job system waited for workers that were never made, Dec 22): written once to the temp
// folder; a path under /proc or /sys reads the copy there when there is one ----------
static char lxfs[PATH_MAX];
static pthread_once_t lxfs_once = PTHREAD_ONCE_INIT;
// defined by ci/natives/a32/a32lx.c, linked in only for a 32-bit-only app: Unity's CPU check (and FMOD after it) wants
// the 32-bit feature names (neon) there, which the a32 runtime's own path swap gives on Linux but not through this file
// a weak definition, not a weak reference: Mach-O links refuse a weak reference that nothing defines (every 64-bit app's
// build broke on it, Dec 25); a32lx.c's strong one wins in a 32-bit app, as with a32_lx_start in lx_dl.c
__attribute__((weak)) int a32_linked = 0;   // (not const, so the compiler never folds the 0 in)
static void put(const char *rel, const char *text) {
  char f[PATH_MAX]; snprintf(f, sizeof f, "%s%s", lxfs, rel);
  for (char *q = f + strlen(lxfs) + 1; (q = strchr(q, '/')); q++) { *q = 0; mkdir(f, 0755); *q = '/'; }
  FILE *o = fopen(f, "w"); if (o) { fputs(text, o); fclose(o); }
}
static void lxfs_init(void) {
  const char *tmp = getenv("TMPDIR");
  snprintf(lxfs, sizeof lxfs, "%s/lxfs", tmp && *tmp ? tmp : "/tmp");
  mkdir(lxfs, 0755);
  int n = (int)sysconf(_SC_NPROCESSORS_ONLN); if (n < 1) n = 1;
  unsigned long long mem = 0; size_t ml = sizeof mem; sysctlbyname("hw.memsize", &mem, &ml, NULL, 0);
  if (!mem) mem = 4ULL << 30;
  char b[8192], line[512]; b[0] = 0;
  snprintf(line, sizeof line, "0-%d\n", n - 1);
  put("/sys/devices/system/cpu/possible", line); put("/sys/devices/system/cpu/present", line); put("/sys/devices/system/cpu/online", line);
  put("/sys/devices/system/cpu/kernel_max", "255\n");
  for (int i = 0; i < n; i++) {
    char d[128], v[32];
    snprintf(d, sizeof d, "/sys/devices/system/cpu/cpu%d/online", i); put(d, "1\n");
    snprintf(v, sizeof v, "%d\n", 3000000);
    snprintf(d, sizeof d, "/sys/devices/system/cpu/cpu%d/cpufreq/cpuinfo_max_freq", i); put(d, v);
    snprintf(d, sizeof d, "/sys/devices/system/cpu/cpu%d/cpufreq/scaling_max_freq", i); put(d, v);
    snprintf(d, sizeof d, "/sys/devices/system/cpu/cpu%d/cpufreq/scaling_cur_freq", i); put(d, v);
    snprintf(d, sizeof d, "/sys/devices/system/cpu/cpu%d/cpufreq/cpuinfo_min_freq", i); put(d, "600000\n");
    snprintf(d, sizeof d, "/sys/devices/system/cpu/cpu%d/topology/core_id", i); snprintf(v, sizeof v, "%d\n", i); put(d, v);
    snprintf(d, sizeof d, "/sys/devices/system/cpu/cpu%d/topology/physical_package_id", i); put(d, "0\n");
    snprintf(d, sizeof d, "/sys/devices/system/cpu/cpu%d/cpu_capacity", i); put(d, "1024\n");
    if (a32_linked) {   // a 32-bit app (ci/natives/a32 linked in): an arm64 kernel shows a 32-bit process ARMv7's names
      snprintf(line, sizeof line, "processor\t: %d\nBogoMIPS\t: 38.40\nFeatures\t: half thumb fastmult vfp edsp neon vfpv3 tls vfpv4 "
               "idiva idivt lpae evtstrm aes pmull sha1 sha2 crc32\nCPU implementer\t: 0x41\nCPU architecture: 7\nCPU variant\t: 0x0\n"
               "CPU part\t: 0xd05\nCPU revision\t: 0\n\n", i);
      strlcat(b, line, sizeof b); continue;
    }
    snprintf(line, sizeof line, "processor\t: %d\nBogoMIPS\t: 48.00\nFeatures\t: fp asimd evtstrm aes pmull sha1 sha2 crc32 atomics fphp "
             "asimdhp cpuid asimdrdm jscvt fcma lrcpc dcpop sha3 asimddp sha512 asimdfhm dit uscat ilrcpc flagm ssbs sb dcpodp flagm2 frint\n"
             "CPU implementer\t: 0x61\nCPU architecture: 8\nCPU variant\t: 0x0\nCPU part\t: 0x022\nCPU revision\t: 0\n\n", i);
    strlcat(b, line, sizeof b);
  }
  strlcat(b, "Hardware\t: Apple\n", sizeof b);
  put("/proc/cpuinfo", b);
  fprintf(stderr, "lx: /proc/cpuinfo written for a %s app\n", a32_linked ? "32-bit" : "64-bit");
  snprintf(b, sizeof b, "MemTotal:       %llu kB\nMemFree:        %llu kB\nMemAvailable:   %llu kB\nBuffers:        0 kB\n"
           "Cached:         0 kB\nSwapTotal:      0 kB\nSwapFree:       0 kB\n", mem >> 10, mem >> 12, mem >> 11);
  put("/proc/meminfo", b);
  // the process's own status: Unreal reads its memory use and thread count from it (a fixed picture is enough)
  snprintf(b, sizeof b, "Name:\tapp\nUmask:\t0077\nState:\tR (running)\nTgid:\t%d\nPid:\t%d\nPPid:\t1\nTracerPid:\t0\n"
           "VmPeak:\t4194304 kB\nVmSize:\t4194304 kB\nVmHWM:\t262144 kB\nVmRSS:\t262144 kB\nVmData:\t1048576 kB\n"
           "VmStk:\t8192 kB\nVmSwap:\t0 kB\nThreads:\t24\n", getpid(), getpid());
  put("/proc/self/status", b);
  b[0] = 0; strlcat(b, "cpu  100 0 100 1000 0 0 0 0 0 0\n", sizeof b);
  for (int i = 0; i < n; i++) { snprintf(line, sizeof line, "cpu%d 100 0 100 1000 0 0 0 0 0 0\n", i); strlcat(b, line, sizeof b); }
  put("/proc/stat", b);
}
void lx_write_maps(FILE *f, const char *libdir);
const char *lx_libdir(void) {   // the app's nativeLibraryDir, where each library's ELF head sits
  static char d[PATH_MAX]; pthread_once(&sys_once, sys_init);
  if (!d[0]) snprintf(d, sizeof d, "%s/droid", bundle_dir);
  return d;
}
const char *lx_path(const char *p, char *buf, size_t n) {
  if (p && (!strcmp(p, "/proc/self/maps") || (!strncmp(p, "/proc/", 6) && strstr(p, "/maps") && atoi(p + 6) == getpid()))) {
    pthread_once(&lxfs_once, lxfs_init); pthread_once(&sys_once, sys_init);
    const char *dir = lx_libdir();
    snprintf(buf, n, "%s/proc/self/maps.%lx", lxfs, (unsigned long)(uintptr_t)pthread_self());   // written fresh for each reader
    { char d[PATH_MAX]; snprintf(d, sizeof d, "%s/proc", lxfs); mkdir(d, 0755); snprintf(d, sizeof d, "%s/proc/self", lxfs); mkdir(d, 0755); }
    FILE *f = fopen(buf, "w"); if (f) { lx_write_maps(f, dir); fclose(f); }
    return buf;
  }
  if (p && (!strncmp(p, "/proc/", 6) || !strncmp(p, "/sys/", 5))) {
    pthread_once(&lxfs_once, lxfs_init);
    char f[PATH_MAX]; struct stat st;
    snprintf(f, sizeof f, "%s%s", lxfs, p);
    if (!stat(f, &st)) { strlcpy(buf, f, n); return buf; }
    return p;
  }
  // Unity (IL2CPP) reads its managed data (Metadata/global-metadata.dat, Resources/*.dat) from files/il2cpp/, which it
  // fills from the APK's assets/bin/Data/Managed/ on Android; a file not there yet is read from the app's own copy
  // a path inside the app's own APK (".../base.apk/assets/bin/Data/data.unity3d"): Android engines read those
  // through their own zip reader; here the same file is an ordinary one in the app's assets
  { const char *k = p ? strstr(p, "/base.apk/assets/") : NULL; struct stat st;
    if (k) { char a[PATH_MAX]; pthread_once(&assets_once, find_assets);
      snprintf(a, sizeof a, "%s/%s", assets_dir, k + 17);
      if (!stat(a, &st)) { strlcpy(buf, a, n); return buf; } } }
  { const char *k = p ? strstr(p, "/files/il2cpp/") : NULL; struct stat st;
    if (k && k[14] && strcmp(k + 14, "unity.ver") && stat(p, &st)) {
      char a[PATH_MAX]; pthread_once(&assets_once, find_assets);
      snprintf(a, sizeof a, "%s/bin/Data/Managed/%s", assets_dir, k + 14);
      if (!stat(a, &st)) { strlcpy(buf, a, n); return buf; } } }
  if (p && !strncmp(p, "/fonts/", 7)) { snprintf(buf, n, "/system%s", p); p = buf; }   // ANDROID_ROOT read as empty
  if (!p || strncmp(p, "/system/", 8)) return p;
  pthread_once(&sys_once, sys_init);
  if (!strcmp(p, "/system/etc/fonts.xml") || !strcmp(p, "/system/etc/font_fallback.xml")) return fonts_xml[0] ? fonts_xml : p;
  if (!strncmp(p, "/system/fonts/", 14)) {
    char name[256]; struct stat st;
    strlcpy(name, p + 14, sizeof name);   // p may be buf
    snprintf(buf, n, "%s/%s", bundle_dir, name);
    if (strchr(name, '/') || stat(buf, &st)) snprintf(buf, n, "%s/Roboto-Regular.ttf", bundle_dir);
    return buf;
  }
  return p;
}
