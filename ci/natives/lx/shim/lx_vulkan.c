// lx shim: Vulkan for translated code, on MoltenVK (Vulkan over Apple's Metal, Apache-2.0), linked in only when an
// app's libraries use Vulkan (robovm.sh: vk/on.c, else vk/off.c, where lx_vk_entry gives NULL and Vulkan looks absent,
// so engines fall back to OpenGL ES). Vulkan's calls have the same C layout on Android and iOS, so almost every
// function goes straight to MoltenVK; this file only changes what is Android's own:
//   VK_KHR_android_surface -> VK_EXT_metal_surface (a CAMetalLayer on the window's layer), and layers (none here).
// Unreal Engine 5 uses Vulkan on Android by default (Horse Poker, Dec 22), so do Godot 4 and Unity's Vulkan builds.
#include "lx_shim.h"
#ifndef __linux__   // ci/natives/bench: no Metal there, its window stands for the layer
#include <TargetConditionals.h>
#include <CoreGraphics/CoreGraphics.h>
#include <dispatch/dispatch.h>
#include <objc/message.h>
#include <objc/runtime.h>
#endif
#include <pthread.h>
#include <stdlib.h>
#include <string.h>

#define MSG(R, ...) ((R (*)(__VA_ARGS__))objc_msgSend)
#define SEL_(s) sel_registerName(s)
typedef void *id_;
typedef void *(*gipa_t)(void *, const char *);
void *lx_vk_entry(void);   // vk/on.c: MoltenVK's vkGetInstanceProcAddr; vk/off.c: NULL
void *lx_window_layer(void *w);

struct vk_ext { char name[256]; uint32_t spec; };
struct vk_inst_ci { uint32_t sType; const void *pNext; uint32_t flags; const void *app; uint32_t nlayers; const char *const *layers;
                    uint32_t nexts; const char *const *exts; };
struct vk_android_ci { uint32_t sType; const void *pNext; uint32_t flags; void *window; };
struct vk_metal_ci { uint32_t sType; const void *pNext; uint32_t flags; const void *layer; };
enum { VK_SUCCESS = 0, VK_INCOMPLETE = 5, VK_ERROR_INITIALIZATION_FAILED = -3, VK_ERROR_EXTENSION_NOT_PRESENT = -7,
       ST_METAL_SURFACE = 1000217000 };

#if defined(__APPLE__) && TARGET_OS_SIMULATOR
// the Simulator's Metal can't do argument buffers the way MoltenVK 1.4 uses them: the first descriptor set ends the app in
// MTLSimDriver ("abort_with_payload", Unreal 5, Dec 23). A real iPhone keeps them: they are faster there
__attribute__((constructor)) static void sim_env(void) { setenv("MVK_CONFIG_USE_METAL_ARGUMENT_BUFFERS", "0", 0); }
void lx_simtex_on(void);   // lx_simtex.c: textures over buffers
#else
#define lx_simtex_on()
#endif
static gipa_t real(void) { static gipa_t g; static int done; if (!done) { g = (gipa_t)lx_vk_entry(); done = 1;
  if (!g) lx_log(4, "lx", "Vulkan: not in this app (no library asked for it), so engines use OpenGL ES"); else lx_log(4, "lx", "Vulkan: on MoltenVK (Metal)"); } return g; }
static void *rfn(void *inst, const char *n) { gipa_t g = real(); return g ? g(inst, n) : NULL; }

LXS(void *, vkGetInstanceProcAddr, void *inst, const char *n);
LXS(int32_t, vkEnumerateInstanceExtensionProperties, const char *layer, uint32_t *count, struct vk_ext *props) {
  int32_t (*f)(const char *, uint32_t *, struct vk_ext *) = rfn(NULL, "vkEnumerateInstanceExtensionProperties");
  if (!f) { *count = 0; return VK_SUCCESS; }
  if (layer) return f(layer, count, props);
  uint32_t n = 0; int32_t r = f(NULL, &n, NULL); if (r) return r;
  struct vk_ext *all = calloc(n + 1, sizeof *all); r = f(NULL, &n, all);
  strcpy(all[n].name, "VK_KHR_android_surface"); all[n].spec = 6; n++;   // the Android surface this file makes from a Metal one
  int32_t res = VK_SUCCESS;
  if (!props) *count = n;
  else { uint32_t k = *count < n ? *count : n; memcpy(props, all, k * sizeof *all); if (k < n) res = VK_INCOMPLETE; *count = k; }
  free(all); return res;
}
LXS(int32_t, vkEnumerateInstanceLayerProperties, uint32_t *count, void *props) { (void)props; *count = 0; return VK_SUCCESS; }   // no layers without Android's loader
LXS(int32_t, vkEnumerateInstanceVersion, uint32_t *v) {
  int32_t (*f)(uint32_t *) = rfn(NULL, "vkEnumerateInstanceVersion"); if (f) return f(v); *v = (1u << 22) | (2u << 12); return VK_SUCCESS; }
LXS(int32_t, vkCreateInstance, const struct vk_inst_ci *ci, const void *alloc, void **inst) {
  int32_t (*f)(const struct vk_inst_ci *, const void *, void **) = rfn(NULL, "vkCreateInstance");
  if (!f) return VK_ERROR_INITIALIZATION_FAILED;
  struct vk_inst_ci c = *ci; const char *exts[64]; uint32_t n = 0; int metal = 0;
  for (uint32_t i = 0; i < ci->nexts && n < 63; i++) {
    const char *e = ci->exts[i];
    if (!strcmp(e, "VK_KHR_android_surface") || !strcmp(e, "VK_EXT_metal_surface")) { if (!metal) { exts[n++] = "VK_EXT_metal_surface"; metal = 1; } continue; }
    exts[n++] = e;
  }
  if (ci->nlayers) { char m[96]; snprintf(m, sizeof m, "Vulkan: %u layers asked for (validation and the like), left out", ci->nlayers); lx_log(4, "lx", m); }
  c.nexts = n; c.exts = exts; c.nlayers = 0; c.layers = NULL;
  int32_t r = f(&c, alloc, inst);
  if (!r) lx_simtex_on();
  { char m[96]; snprintf(m, sizeof m, "Vulkan: vkCreateInstance (%u extensions) -> %d", n, r); lx_log(4, "lx", m); }
  if (r) { char m[64]; snprintf(m, sizeof m, "Vulkan: vkCreateInstance failed (%d)", r); lx_log(5, "lx", m); }
  return r;
}
// a CAMetalLayer the size of the window's layer, on top of it, made on the main thread
struct mk { id_ host, metal; };
#ifdef __linux__
static void make_metal(void *p) { struct mk *m = p; m->metal = m->host; }
#define pthread_main_np() 1
#define dispatch_sync_f(q, p, f) f(p)
#else
static void make_metal(void *p) {
  struct mk *m = p; Class cls = objc_getClass("CAMetalLayer"); if (!cls) return;
  id_ l = MSG(id_, Class, SEL)(cls, SEL_("layer"));
  CGRect b = MSG(CGRect, id_, SEL)(m->host, SEL_("bounds")); double s = MSG(double, id_, SEL)(m->host, SEL_("contentsScale")); if (s <= 0) s = 1;
  // the host GL layer may draw at 1x in the Simulator (its OpenGL ES is software); Metal there runs on the Mac's GPU,
  // so Vulkan keeps the screen's full scale
  id_ scr = MSG(id_, id_, SEL)((id_)objc_getClass("UIScreen"), SEL_("mainScreen"));
  double full = scr ? MSG(double, id_, SEL)(scr, SEL_("scale")) : 0; if (full > s) s = full;
  MSG(void, id_, SEL, CGRect)(l, SEL_("setFrame:"), b);
  MSG(void, id_, SEL, double)(l, SEL_("setContentsScale:"), s);
  MSG(void, id_, SEL, CGSize)(l, SEL_("setDrawableSize:"), CGSizeMake(b.size.width * s, b.size.height * s));
  MSG(void, id_, SEL, id_)(m->host, SEL_("addSublayer:"), l);
  m->metal = MSG(id_, id_, SEL)(l, SEL_("retain"));
}
#endif
LXS(int32_t, vkCreateAndroidSurfaceKHR, void *inst, const struct vk_android_ci *ci, const void *alloc, void **surface) {
  int32_t (*f)(void *, const struct vk_metal_ci *, const void *, void **) = rfn(inst, "vkCreateMetalSurfaceEXT");
  id_ host = ci ? lx_window_layer(ci->window) : NULL;
  if (!f || !host) { lx_log(5, "lx", "Vulkan: no Metal surface for this window"); return VK_ERROR_INITIALIZATION_FAILED; }
  struct mk m = { host, NULL };
  if (pthread_main_np()) make_metal(&m); else dispatch_sync_f(dispatch_get_main_queue(), &m, make_metal);
  if (!m.metal) return VK_ERROR_INITIALIZATION_FAILED;
  struct vk_metal_ci mc = { ST_METAL_SURFACE, NULL, 0, m.metal };
  int32_t r = f(inst, &mc, alloc, surface);
  char msg[96]; snprintf(msg, sizeof msg, "Vulkan: Metal surface for the window (%d)", r); lx_log(4, "lx", msg);
  return r;
}
// Android's shared picture buffers (AHardwareBuffer) in Vulkan: there are none here, and no app is told of the extension.
// Unreal 5 still wants the function to exist and stops at "Failed to find all required Vulkan entry points!" without it
// (Dec 23), so it does, and says what a driver says of a buffer it can't use.
static int32_t no_ahb(void) { return -1000072003; }   // VK_ERROR_INVALID_EXTERNAL_HANDLE
LXS(void *, vkGetInstanceProcAddr, void *inst, const char *n) {
  if (!n || !real()) return NULL;
  if (!strcmp(n, "vkGetAndroidHardwareBufferPropertiesANDROID") || !strcmp(n, "vkGetMemoryAndroidHardwareBufferANDROID")) return (void *)no_ahb;
  if (!strcmp(n, "vkGetInstanceProcAddr")) return (void *)lxs_vkGetInstanceProcAddr;
  if (!strcmp(n, "vkCreateInstance")) return (void *)lxs_vkCreateInstance;
  if (!strcmp(n, "vkEnumerateInstanceExtensionProperties")) return (void *)lxs_vkEnumerateInstanceExtensionProperties;
  if (!strcmp(n, "vkEnumerateInstanceLayerProperties")) return (void *)lxs_vkEnumerateInstanceLayerProperties;
  if (!strcmp(n, "vkCreateAndroidSurfaceKHR")) return (void *)lxs_vkCreateAndroidSurfaceKHR;
  return rfn(inst, n);
}

// a vk* function looked up by name with dlsym (Unreal 5 checks for a Vulkan driver that way: vkEnumeratePhysicalDevices
// and the rest straight from libvulkan.so, and found none, Dec 22). MoltenVK hands out the same entry points for every
// instance, so they are asked of a small instance of its own, made the first time one is wanted.
void *lx_vk_sym(const char *n) {
  if (!n || strncmp(n, "vk", 2) || !real()) return NULL;
  void *p = lxs_vkGetInstanceProcAddr(NULL, n);
  if (p) return p;
  static void *inst; static pthread_mutex_t mu = PTHREAD_MUTEX_INITIALIZER;
  pthread_mutex_lock(&mu);
  if (!inst) {
    int32_t (*f)(const struct vk_inst_ci *, const void *, void **) = rfn(NULL, "vkCreateInstance");
    struct vk_inst_ci ci; memset(&ci, 0, sizeof ci); ci.sType = 1;   // VK_STRUCTURE_TYPE_INSTANCE_CREATE_INFO
    if (!f || f(&ci, NULL, &inst)) { inst = NULL; lx_log(5, "lx", "Vulkan: no instance for looking functions up"); }
  }
  pthread_mutex_unlock(&mu);
  return inst ? lxs_vkGetInstanceProcAddr(inst, n) : NULL;
}
