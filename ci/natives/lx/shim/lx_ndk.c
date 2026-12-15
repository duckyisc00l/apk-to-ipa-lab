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

const char *lx_path(const char *p, char *buf, size_t n) {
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
