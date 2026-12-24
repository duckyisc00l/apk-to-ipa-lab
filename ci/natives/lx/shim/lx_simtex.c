// lx shim, Simulator only: textures that lie over a buffer's memory (MoltenVK makes them for Vulkan's buffer views).
// A real iPhone makes them over any buffer. The Simulator's Metal makes them only over a private one and ends the app
// otherwise ("Linear texture can only be created on buffers with MTLStorageModePrivate in the simulator": Unreal 5's
// 3D game, Dec 24). So here such a texture gets a private copy of its piece of the buffer, and the graphics chip brings
// the copies up to date just before each batch of drawing runs.
#ifdef __APPLE__
#include <TargetConditionals.h>
#endif
#if defined(__APPLE__) && TARGET_OS_SIMULATOR
#include <dlfcn.h>
#include <objc/message.h>
#include <objc/runtime.h>
#include <pthread.h>
#include <stdio.h>
#include <stdlib.h>
#ifdef LX_SIMTEX_ALONE   // built on its own and loaded into a finished app (ci/mac/session.sh), to try a change quickly
#define SAY(m) fprintf(stderr, "lx: %s\n", m)
#else
#include "lx_shim.h"
#define SAY(m) lx_log(4, "lx", m)
#endif

typedef unsigned long NSU;
#define MSG(R, ...) ((R (*)(__VA_ARGS__))objc_msgSend)
#define SEL_(s) sel_registerName(s)
enum { PRIVATE = 2, PRIVATE_OPTIONS = 2 << 4, SHADER_WRITE = 2 };
extern void *objc_autoreleasePoolPush(void); extern void objc_autoreleasePoolPop(void *);

struct copy { id src, priv; NSU off, len; int back; struct copy *next, *prev; };
static struct copy *copies; static int made, backs;
static pthread_mutex_t mu = PTHREAD_MUTEX_INITIALIZER;
static id (*real_tex)(id, SEL, id, NSU, NSU); static void (*real_commit)(id, SEL);
static Class token; static Ivar tokenIvar; static char tokenKey; static __thread int inside;

// the token hangs on the texture and goes when it does: the copy goes with it
static void token_dealloc(id t, SEL s) {
  struct copy *c = (struct copy *)object_getIvar(t, tokenIvar);
  if (c) {
    pthread_mutex_lock(&mu);
    if (c->prev) c->prev->next = c->next; else copies = c->next;
    if (c->next) c->next->prev = c->prev;
    if (c->back) backs--;
    pthread_mutex_unlock(&mu);
    MSG(void, id, SEL)(c->src, SEL_("release")); MSG(void, id, SEL)(c->priv, SEL_("release")); free(c);
  }
  struct objc_super sup = { t, class_getSuperclass(token) };
  ((void (*)(struct objc_super *, SEL))objc_msgSendSuper)(&sup, s);
}
static id my_tex(id buf, SEL s, id desc, NSU off, NSU row) {
  if (MSG(NSU, id, SEL)(buf, SEL_("storageMode")) == PRIVATE) return real_tex(buf, s, desc, off, row);
  NSU h = MSG(NSU, id, SEL)(desc, SEL_("height")), len = row * (h ? h : 1), all = MSG(NSU, id, SEL)(buf, SEL_("length"));
  id dev = MSG(id, id, SEL)(buf, SEL_("device"));
  id priv = MSG(id, id, SEL, NSU, NSU)(dev, SEL_("newBufferWithLength:options:"), (len + 255) & ~255ul, PRIVATE_OPTIONS);
  if (!priv) return real_tex(buf, s, desc, off, row);
  id d = MSG(id, id, SEL)(desc, SEL_("copy")); MSG(void, id, SEL, NSU)(d, SEL_("setResourceOptions:"), PRIVATE_OPTIONS);
  id t = real_tex(priv, s, d, 0, row);
  if (!t) { MSG(void, id, SEL)(d, SEL_("release")); MSG(void, id, SEL)(priv, SEL_("release")); return NULL; }
  struct copy *c = calloc(1, sizeof *c);
  c->src = MSG(id, id, SEL)(buf, SEL_("retain")); c->priv = priv; c->off = off;
  c->len = off >= all ? 0 : (len < all - off ? (len + 3) & ~3ul : (all - off) & ~3ul);
  if (c->len > all - off) c->len = (all - off) & ~3ul;
  c->back = (MSG(NSU, id, SEL)(desc, SEL_("usage")) & SHADER_WRITE) != 0;
  MSG(void, id, SEL)(d, SEL_("release"));
  id tk = class_createInstance(token, 0); object_setIvar(tk, tokenIvar, (id)c);
  pthread_mutex_lock(&mu);
  c->next = copies; if (copies) copies->prev = c; copies = c; if (c->back) backs++;
  int n = ++made;
  pthread_mutex_unlock(&mu);
  objc_setAssociatedObject(t, &tokenKey, tk, OBJC_ASSOCIATION_RETAIN); MSG(void, id, SEL)(tk, SEL_("release"));
  if (n == 1 || n == 100 || n == 10000) { char m[160]; snprintf(m, sizeof m, "Simulator: a texture over a buffer, by way of a private copy (%d so far, this one %lu bytes%s)", n, len, c->back ? ", written by the graphics chip" : ""); SAY(m); }
  return t;
}
static void sync_copies(id queue, int back) {
  id cb = MSG(id, id, SEL)(queue, SEL_("commandBuffer")); if (!cb) return;
  id e = NULL;
  pthread_mutex_lock(&mu);   // the command buffer holds on to what it uses, so the lock only covers the list
  for (struct copy *c = copies; c; c = c->next) {
    if (!c->len || (back && !c->back)) continue;
    if (!e && !(e = MSG(id, id, SEL)(cb, SEL_("blitCommandEncoder")))) break;
    MSG(void, id, SEL, id, NSU, id, NSU, NSU)(e, SEL_("copyFromBuffer:sourceOffset:toBuffer:destinationOffset:size:"),
      back ? c->priv : c->src, back ? 0 : c->off, back ? c->src : c->priv, back ? c->off : 0, c->len);
  }
  pthread_mutex_unlock(&mu);
  if (e) { MSG(void, id, SEL)(e, SEL_("endEncoding")); real_commit(cb, SEL_("commit")); }
}
static void my_commit(id cb, SEL s) {
  if (inside || !copies) { real_commit(cb, s); return; }
  inside = 1; void *pool = objc_autoreleasePoolPush();
  id q = MSG(id, id, SEL)(cb, SEL_("commandQueue"));
  sync_copies(q, 0); real_commit(cb, s); if (backs) sync_copies(q, 1);
  objc_autoreleasePoolPop(pool); inside = 0;
}
void lx_simtex_on(void) {
  static int done; if (done) return; done = 1;
  id (*mk)(void) = dlsym(RTLD_DEFAULT, "MTLCreateSystemDefaultDevice");
  if (!mk) { void *h = dlopen("/System/Library/Frameworks/Metal.framework/Metal", RTLD_LAZY); mk = h ? dlsym(h, "MTLCreateSystemDefaultDevice") : NULL; }
  void *pool = objc_autoreleasePoolPush();
  id dev = mk ? mk() : NULL, buf = dev ? MSG(id, id, SEL, NSU, NSU)(dev, SEL_("newBufferWithLength:options:"), 256ul, 0ul) : NULL;
  id q = dev ? MSG(id, id, SEL)(dev, SEL_("newCommandQueue")) : NULL, cb = q ? MSG(id, id, SEL)(q, SEL_("commandBuffer")) : NULL;
  Method mt = buf ? class_getInstanceMethod(object_getClass(buf), SEL_("newTextureWithDescriptor:offset:bytesPerRow:")) : NULL;
  Method mc = cb ? class_getInstanceMethod(object_getClass(cb), SEL_("commit")) : NULL;
  if (mt && mc) {
    token = objc_allocateClassPair(objc_getClass("NSObject"), "LxSimTexToken", 0);
    class_addIvar(token, "c", sizeof(void *), 3, "^v"); class_addMethod(token, SEL_("dealloc"), (IMP)token_dealloc, "v@:");
    objc_registerClassPair(token); tokenIvar = class_getInstanceVariable(token, "c");
    real_tex = (void *)method_getImplementation(mt); real_commit = (void *)method_getImplementation(mc);
    method_setImplementation(mt, (IMP)my_tex); method_setImplementation(mc, (IMP)my_commit);
    char m[160]; snprintf(m, sizeof m, "Simulator: textures over buffers go by way of private copies (%s, %s)", class_getName(object_getClass(buf)), class_getName(object_getClass(cb))); SAY(m);
  } else SAY("Simulator: textures over buffers are left as they are (no Metal here)");
  if (buf) MSG(void, id, SEL)(buf, SEL_("release")); if (q) MSG(void, id, SEL)(q, SEL_("release"));
  objc_autoreleasePoolPop(pool);
}
#ifdef LX_SIMTEX_ALONE
__attribute__((constructor)) static void alone(void) { lx_simtex_on(); }
#endif
#endif
