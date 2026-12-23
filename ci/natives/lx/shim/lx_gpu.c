// lx shim: the GPU's name, as an app reads it with glGetString(GL_RENDERER). NULL: the real one.
// Unreal picks its settings by that name from a list of Android GPUs. A name it doesn't know ("Apple A17 GPU") gets the
// lowest profile, which switches Vulkan off (r.Android.DisableVulkanSupport=1), and a game built for OpenGL ES 3.2 then ends
// with "This device only supports OpenGL ES 2/3/3.1" (Horse Poker, UE 5.7, Dec 22: found on the bench and in the
// Simulator alike). So an Unreal app that has Vulkan (MoltenVK) linked in is given a GPU on that list.
// LX_GPU=NAME (a steps file's "# env:" line) tries another.
#include "lx_shim.h"
#include <stdlib.h>
#include <string.h>
void *lx_vk_entry(void); int lx_has_lib(const char *name);
#ifndef LX_UNREAL_GPU
#define LX_UNREAL_GPU "Adreno (TM) 740"
#endif
const char *lx_gpu_name(void) {
  static const char *name; static int done; if (done) return name;
  const char *e = getenv("LX_GPU"); if (e && *e) name = e;
  else if (lx_has_lib("libUnreal.so") || lx_has_lib("libUE4.so")) name = lx_vk_entry() ? LX_UNREAL_GPU : NULL;
  done = 1; if (name) { char m[160]; snprintf(m, sizeof m, "the app is told the GPU is \"%s\"", name); lx_log(4, "lx", m); }
  return name; }
