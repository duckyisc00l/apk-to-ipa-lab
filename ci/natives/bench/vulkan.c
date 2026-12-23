/* Vulkan on the bench: Mesa's software driver (lavapipe) dressed as MoltenVK on an iPhone, so the iPhone's own bridge
   (../lx/shim/lx_vulkan.c) runs here as it does there: a Metal surface is the bench's window, the extensions and
   features are the ones MoltenVK has on Apple's chips, and each presented picture is copied into the window for the
   screenshots. Apple's chips read ASTC and ETC2 textures and lavapipe doesn't, so those are unpacked on upload (by
   Mesa's OpenGL ES, which does). Without Vulkan headers or a driver here, Vulkan looks absent, as with vk/off.c. */
#if __has_include(<vulkan/vulkan.h>)
#define VK_NO_PROTOTYPES
#include <vulkan/vulkan.h>
#include <dlfcn.h>
#include <glob.h>
#include <pthread.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
typedef struct { VkStructureType sType; const void *pNext; VkFlags flags; const void *layer; } MetalCI;   // VkMetalSurfaceCreateInfoEXT
struct lx_window; void bench_show(struct lx_window *w, const uint8_t *rgba, int W, int H, int flip); void bench_window_size(struct lx_window *w, int *W, int *H);
void *bench_real(const char *n);   // Mesa's EGL and GL functions (egl.c)

static PFN_vkGetInstanceProcAddr gipa; static VkInstance I; static VkPhysicalDevice PD; static VkDevice D;
static pthread_mutex_t mu = PTHREAD_MUTEX_INITIALIZER;
#define RL(n) static PFN_##n r_; if (!r_) r_ = (PFN_##n)gipa(I, #n)

// ---------- a small table: handle -> what the bench knows of it ----------
struct rec { void *k; int kind; void *a, *b; uint64_t x, y, z; };
enum { IMG = 1, BUF, SURF, CHAIN, QUEUE };
struct node { struct rec r; struct node *next; }; static struct node *H_[4096];
static unsigned hk(void *k) { uintptr_t v = (uintptr_t)k; return (unsigned)((v >> 4) ^ (v >> 16)) & 4095; }
static struct rec *get(int kind, void *k) { for (struct node *n = H_[hk(k)]; n; n = n->next) if (n->r.k == k && n->r.kind == kind) return &n->r; return NULL; }
static struct rec *put(int kind, void *k) { struct rec *r = get(kind, k); if (r) { memset(r, 0, sizeof *r); r->k = k; r->kind = kind; return r; } struct node *n = calloc(1, sizeof *n); n->r.k = k; n->r.kind = kind; n->next = H_[hk(k)]; H_[hk(k)] = n; return &n->r; }
static void del(int kind, void *k) { for (struct node **p = &H_[hk(k)]; *p; p = &(*p)->next) if ((*p)->r.k == k && (*p)->r.kind == kind) { struct node *n = *p; *p = n->next; free(n); return; } }

// ---------- textures Apple's chips read and lavapipe doesn't ----------
static const uint8_t astc[14][2] = { {4,4},{5,4},{5,5},{6,5},{6,6},{8,5},{8,6},{8,8},{10,5},{10,6},{10,8},{10,10},{12,10},{12,12} };
struct packed { int bw, bh, bytes; unsigned gl; VkFormat as; };
static int packed(VkFormat f, struct packed *p) {
  if (f >= VK_FORMAT_ASTC_4x4_UNORM_BLOCK && f <= VK_FORMAT_ASTC_12x12_SRGB_BLOCK) { int i = (f - VK_FORMAT_ASTC_4x4_UNORM_BLOCK) / 2; *p = (struct packed){ astc[i][0], astc[i][1], 16, 0x93B0u + i, (f - VK_FORMAT_ASTC_4x4_UNORM_BLOCK) & 1 ? VK_FORMAT_R8G8B8A8_SRGB : VK_FORMAT_R8G8B8A8_UNORM }; return 1; }
  static const struct { VkFormat f; int bytes; unsigned gl; VkFormat as; } e[] = { { 147, 8, 0x9274, 37 }, { 148, 8, 0x9274, 43 }, { 149, 8, 0x9276, 37 }, { 150, 8, 0x9276, 43 }, { 151, 16, 0x9278, 37 }, { 152, 16, 0x9278, 43 }, { 153, 8, 0x9270, 37 }, { 154, 8, 0x9271, 37 }, { 155, 16, 0x9272, 37 }, { 156, 16, 0x9273, 37 } };
  for (int i = 0; i < 10; i++) if (e[i].f == f) { *p = (struct packed){ 4, 4, e[i].bytes, e[i].gl, e[i].as }; return 1; }
  return 0; }
// one thread with an OpenGL ES context of its own unpacks blocks: draws the compressed texture, texel for texel, into an RGBA8 one
static struct { unsigned gl; int w, h; size_t n; const void *in; void *out; int state, ok; } job; static pthread_mutex_t jm = PTHREAD_MUTEX_INITIALIZER, jone = PTHREAD_MUTEX_INITIALIZER; static pthread_cond_t jc = PTHREAD_COND_INITIALIZER;
#define GLF(ret, name, ...) ret (*name)(__VA_ARGS__) = (ret (*)(__VA_ARGS__))bench_real(#name)
static void *unpacker(void *x) {
  (void)x; pthread_setname_np(pthread_self(), "bench textures");
  GLF(void *, eglGetPlatformDisplay, unsigned, void *, const intptr_t *); GLF(unsigned, eglInitialize, void *, int *, int *); GLF(unsigned, eglChooseConfig, void *, const int *, void **, int, int *); GLF(void *, eglCreateContext, void *, void *, void *, const int *); GLF(unsigned, eglMakeCurrent, void *, void *, void *, void *);
  GLF(unsigned, glCreateShader, unsigned); GLF(void, glShaderSource, unsigned, int, const char *const *, const int *); GLF(void, glCompileShader, unsigned); GLF(unsigned, glCreateProgram, void); GLF(void, glAttachShader, unsigned, unsigned); GLF(void, glLinkProgram, unsigned); GLF(void, glUseProgram, unsigned);
  GLF(void, glGenTextures, int, unsigned *); GLF(void, glBindTexture, unsigned, unsigned); GLF(void, glDeleteTextures, int, const unsigned *); GLF(void, glTexParameteri, unsigned, unsigned, int); GLF(void, glCompressedTexImage2D, unsigned, int, unsigned, int, int, int, int, const void *); GLF(void, glTexStorage2D, unsigned, int, unsigned, int, int); GLF(void, glActiveTexture, unsigned);
  GLF(void, glGenFramebuffers, int, unsigned *); GLF(void, glBindFramebuffer, unsigned, unsigned); GLF(void, glFramebufferTexture2D, unsigned, unsigned, unsigned, unsigned, int); GLF(void, glViewport, int, int, int, int); GLF(void, glDrawArrays, unsigned, int, int); GLF(void, glReadPixels, int, int, int, int, unsigned, unsigned, void *); GLF(unsigned, glGetError, void); GLF(void, glGenVertexArrays, int, unsigned *); GLF(void, glBindVertexArray, unsigned); GLF(void, glPixelStorei, unsigned, int);
  int up = 0; void *d = eglGetPlatformDisplay ? eglGetPlatformDisplay(0x31DD, NULL, NULL) : NULL, *c = NULL, *cx; int k = 0, ca[] = { 0x3040, 0x40, 0x3033, 1, 0x3038 }, xa[] = { 0x3098, 3, 0x3038 };
  if (d && eglInitialize(d, NULL, NULL) && eglChooseConfig(d, ca, &c, 1, &k) && k && (cx = eglCreateContext(d, c, NULL, xa)) && eglMakeCurrent(d, NULL, NULL, cx)) {
    const char *vs = "#version 300 es\nvoid main(){gl_Position=vec4(gl_VertexID==1?3.:-1.,gl_VertexID==2?3.:-1.,0.,1.);}", *fs = "#version 300 es\nprecision highp float;precision highp int;uniform highp sampler2D t;out vec4 o;void main(){o=texelFetch(t,ivec2(gl_FragCoord.xy),0);}";
    unsigned p = glCreateProgram(), v = glCreateShader(0x8B31), f = glCreateShader(0x8B30), fb, va; glShaderSource(v, 1, &vs, NULL); glCompileShader(v); glShaderSource(f, 1, &fs, NULL); glCompileShader(f); glAttachShader(p, v); glAttachShader(p, f); glLinkProgram(p); glUseProgram(p);
    glGenFramebuffers(1, &fb); glBindFramebuffer(0x8D40, fb); glGenVertexArrays(1, &va); glBindVertexArray(va); glPixelStorei(0x0D05, 1); glPixelStorei(0x0CF5, 1); up = 1; }
  if (!up) fprintf(stderr, "bench: no OpenGL ES to unpack textures with: they stay grey\n");
  pthread_mutex_lock(&jm);
  for (;;) {
    while (job.state != 1) pthread_cond_wait(&jc, &jm);
    job.ok = 0;
    if (up) { unsigned t[2]; while (glGetError()) {} glGenTextures(2, t); glActiveTexture(0x84C0);
      glBindTexture(0x0DE1, t[1]); glTexStorage2D(0x0DE1, 1, 0x8058, job.w, job.h); glFramebufferTexture2D(0x8D40, 0x8CE0, 0x0DE1, t[1], 0);
      glBindTexture(0x0DE1, t[0]); glTexParameteri(0x0DE1, 0x2801, 0x2600); glTexParameteri(0x0DE1, 0x2800, 0x2600); glCompressedTexImage2D(0x0DE1, 0, job.gl, job.w, job.h, 0, (int)job.n, job.in);
      glViewport(0, 0, job.w, job.h); glDrawArrays(4, 0, 3); glReadPixels(0, 0, job.w, job.h, 0x1908, 0x1401, job.out); unsigned e = glGetError(); job.ok = !e; static int said; if (e && said++ < 4) fprintf(stderr, "bench: a texture (GL format 0x%x, %dx%d) didn't unpack: 0x%x\n", job.gl, job.w, job.h, e); glDeleteTextures(2, t); }
    job.state = 2; pthread_cond_broadcast(&jc);
  }
  return NULL; }
static void unpack(const struct packed *p, int w, int h, const uint8_t *in, int rowblocks, uint8_t *out) {   // rowblocks: blocks in a row of the source (more than needed when rows are padded)
  static pthread_t th; int cols = (w + p->bw - 1) / p->bw, rows = (h + p->bh - 1) / p->bh; size_t n = (size_t)cols * rows * p->bytes; uint8_t *tight = NULL;
  if (rowblocks > cols) { tight = malloc(n); for (int y = 0; y < rows; y++) memcpy(tight + (size_t)y * cols * p->bytes, in + (size_t)y * rowblocks * p->bytes, (size_t)cols * p->bytes); in = tight; }
  pthread_mutex_lock(&jone); if (!th) pthread_create(&th, NULL, unpacker, NULL);
  pthread_mutex_lock(&jm); job.gl = p->gl; job.w = w; job.h = h; job.n = n; job.in = in; job.out = out; job.state = 1; pthread_cond_broadcast(&jc); while (job.state != 2) pthread_cond_wait(&jc, &jm); int ok = job.ok; job.state = 0; pthread_mutex_unlock(&jm); pthread_mutex_unlock(&jone);
  if (!ok) memset(out, 0x80, (size_t)w * h * 4); free(tight); }

// ---------- instance ----------
static const char *const inst_ext[] = { "VK_KHR_device_group_creation", "VK_KHR_external_fence_capabilities", "VK_KHR_external_memory_capabilities", "VK_KHR_external_semaphore_capabilities", "VK_KHR_get_physical_device_properties2", "VK_KHR_get_surface_capabilities2", "VK_KHR_surface", "VK_EXT_debug_report", "VK_EXT_debug_utils", "VK_EXT_swapchain_colorspace", "VK_EXT_surface_maintenance1", NULL };
// what MoltenVK lists on Apple's chips (its MVKExtensions.def), as far as lavapipe can do it too
static const char *const dev_ext[] = { "VK_KHR_16bit_storage", "VK_KHR_8bit_storage", "VK_KHR_bind_memory2", "VK_KHR_buffer_device_address", "VK_KHR_calibrated_timestamps", "VK_KHR_copy_commands2", "VK_KHR_create_renderpass2", "VK_KHR_dedicated_allocation", "VK_KHR_deferred_host_operations", "VK_KHR_depth_stencil_resolve", "VK_KHR_descriptor_update_template", "VK_KHR_device_group", "VK_KHR_driver_properties", "VK_KHR_dynamic_rendering", "VK_KHR_external_fence", "VK_KHR_external_memory", "VK_KHR_external_semaphore", "VK_KHR_format_feature_flags2", "VK_KHR_fragment_shader_barycentric", "VK_KHR_get_memory_requirements2", "VK_KHR_image_format_list", "VK_KHR_imageless_framebuffer", "VK_KHR_incremental_present", "VK_KHR_index_type_uint8", "VK_KHR_line_rasterization", "VK_KHR_load_store_op_none", "VK_KHR_maintenance1", "VK_KHR_maintenance2", "VK_KHR_maintenance3", "VK_KHR_maintenance4", "VK_KHR_map_memory2", "VK_KHR_multiview", "VK_KHR_push_descriptor", "VK_KHR_relaxed_block_layout", "VK_KHR_sampler_mirror_clamp_to_edge", "VK_KHR_sampler_ycbcr_conversion", "VK_KHR_separate_depth_stencil_layouts", "VK_KHR_shader_draw_parameters", "VK_KHR_shader_float_controls", "VK_KHR_shader_float16_int8", "VK_KHR_shader_integer_dot_product", "VK_KHR_shader_non_semantic_info", "VK_KHR_shader_subgroup_extended_types", "VK_KHR_spirv_1_4", "VK_KHR_storage_buffer_storage_class", "VK_KHR_swapchain", "VK_KHR_swapchain_mutable_format", "VK_KHR_synchronization2", "VK_KHR_timeline_semaphore", "VK_KHR_uniform_buffer_standard_layout", "VK_KHR_variable_pointers", "VK_KHR_vertex_attribute_divisor", "VK_KHR_vulkan_memory_model",
  "VK_EXT_4444_formats", "VK_EXT_buffer_device_address", "VK_EXT_calibrated_timestamps", "VK_EXT_debug_marker", "VK_EXT_depth_clip_control", "VK_EXT_descriptor_indexing", "VK_EXT_extended_dynamic_state", "VK_EXT_extended_dynamic_state2", "VK_EXT_extended_dynamic_state3", "VK_EXT_external_memory_host", "VK_EXT_fragment_shader_interlock", "VK_EXT_hdr_metadata", "VK_EXT_host_query_reset", "VK_EXT_image_2d_view_of_3d", "VK_EXT_image_robustness", "VK_EXT_inline_uniform_block", "VK_EXT_memory_budget", "VK_EXT_pipeline_creation_cache_control", "VK_EXT_pipeline_creation_feedback", "VK_EXT_pipeline_robustness", "VK_EXT_post_depth_coverage", "VK_EXT_private_data", "VK_EXT_robustness2", "VK_EXT_sample_locations", "VK_EXT_scalar_block_layout", "VK_EXT_separate_stencil_usage", "VK_EXT_shader_atomic_float", "VK_EXT_shader_demote_to_helper_invocation", "VK_EXT_shader_stencil_export", "VK_EXT_shader_subgroup_ballot", "VK_EXT_shader_subgroup_vote", "VK_EXT_shader_viewport_index_layer", "VK_EXT_subgroup_size_control", "VK_EXT_swapchain_maintenance1", "VK_EXT_texel_buffer_alignment", "VK_EXT_tooling_info", "VK_EXT_vertex_attribute_divisor", NULL };
static int listed(const char *const *l, const char *n) { for (; *l; l++) if (!strcmp(*l, n)) return 1; return 0; }
static VkResult hand(VkExtensionProperties *all, uint32_t n, uint32_t *count, VkExtensionProperties *out) { VkResult r = VK_SUCCESS; if (!out) *count = n; else { uint32_t k = *count < n ? *count : n; memcpy(out, all, k * sizeof *all); if (k < n) r = VK_INCOMPLETE; *count = k; } free(all); return r; }
static VkResult w_vkEnumerateInstanceExtensionProperties(const char *layer, uint32_t *count, VkExtensionProperties *out) {
  PFN_vkEnumerateInstanceExtensionProperties f = (void *)gipa(NULL, "vkEnumerateInstanceExtensionProperties"); if (layer) return f(layer, count, out);
  uint32_t n = 0, k = 0; f(NULL, &n, NULL); VkExtensionProperties *a = calloc(n + 1, sizeof *a); f(NULL, &n, a); for (uint32_t i = 0; i < n; i++) if (listed(inst_ext, a[i].extensionName)) a[k++] = a[i];
  memset(&a[k], 0, sizeof *a); strcpy(a[k].extensionName, "VK_EXT_metal_surface"); a[k++].specVersion = 1; return hand(a, k, count, out); }
static VkResult w_vkCreateInstance(const VkInstanceCreateInfo *ci, const VkAllocationCallbacks *al, VkInstance *out) {
  PFN_vkCreateInstance f = (void *)gipa(NULL, "vkCreateInstance"); VkInstanceCreateInfo c = *ci; const char *e[64]; uint32_t n = 0; int surf = 0; c.flags = 0;
  for (uint32_t i = 0; i < ci->enabledExtensionCount && n < 63; i++) { const char *x = ci->ppEnabledExtensionNames[i]; if (!strcmp(x, "VK_EXT_metal_surface")) { x = "VK_EXT_headless_surface"; surf = 1; } else if (!listed(inst_ext, x)) { fprintf(stderr, "bench: Vulkan: instance extension %s isn't MoltenVK's\n", x); if (strcmp(x, "VK_KHR_portability_enumeration")) return VK_ERROR_EXTENSION_NOT_PRESENT; continue; } e[n++] = x; }
  c.enabledExtensionCount = n; c.ppEnabledExtensionNames = e; VkResult r = f(&c, al, out); static int full; if (!r && (surf || !full)) { I = *out; full |= surf; } return r; }   // I: the last one that can show pictures (the bridge makes a bare one for looking names up)
static void w_vkDestroyInstance(VkInstance i, const VkAllocationCallbacks *al) { (void)i; (void)al; }   // kept: other instances' functions were looked up through it
static VkResult w_vkCreateMetalSurfaceEXT(VkInstance i, const MetalCI *ci, const VkAllocationCallbacks *al, VkSurfaceKHR *s) {
  PFN_vkCreateHeadlessSurfaceEXT f = (void *)gipa(i, "vkCreateHeadlessSurfaceEXT"); if (!f) return VK_ERROR_EXTENSION_NOT_PRESENT; VkHeadlessSurfaceCreateInfoEXT h = { VK_STRUCTURE_TYPE_HEADLESS_SURFACE_CREATE_INFO_EXT };
  VkResult r = f(i, &h, al, s); if (!r) { pthread_mutex_lock(&mu); put(SURF, *s)->a = (void *)ci->layer; pthread_mutex_unlock(&mu); } return r; }
static struct lx_window *win(VkSurfaceKHR s) { pthread_mutex_lock(&mu); struct rec *r = get(SURF, s); struct lx_window *w = r ? r->a : NULL; pthread_mutex_unlock(&mu); return w; }

// ---------- the GPU, as an iPhone's ----------
static VkResult w_vkEnumerateDeviceExtensionProperties(VkPhysicalDevice p, const char *layer, uint32_t *count, VkExtensionProperties *out) { RL(vkEnumerateDeviceExtensionProperties); if (layer) return r_(p, layer, count, out);
  uint32_t n = 0, k = 0; r_(p, NULL, &n, NULL); VkExtensionProperties *a = calloc(n + 1, sizeof *a); r_(p, NULL, &n, a); for (uint32_t i = 0; i < n; i++) if (listed(dev_ext, a[i].extensionName)) a[k++] = a[i]; return hand(a, k, count, out); }
static void apple(VkPhysicalDeviceProperties *p) { p->vendorID = 0x106B; p->deviceID = 0x0F0A; p->deviceType = VK_PHYSICAL_DEVICE_TYPE_INTEGRATED_GPU; strcpy(p->deviceName, "Apple A17 GPU"); VkPhysicalDeviceLimits *l = &p->limits;
  l->maxVertexInputAttributes = l->maxVertexInputBindings = 31; l->maxPerStageDescriptorSamplers = 16; l->maxPushConstantsSize = 4096; l->maxGeometryShaderInvocations = l->maxGeometryInputComponents = l->maxGeometryOutputComponents = l->maxGeometryOutputVertices = l->maxGeometryTotalOutputComponents = 0; l->maxCullDistances = 0; l->lineWidthRange[1] = 1; l->maxSamplerAnisotropy = 16;
  VkSampleCountFlags s = 1 | 4; l->framebufferColorSampleCounts = l->framebufferDepthSampleCounts = l->framebufferStencilSampleCounts = l->framebufferNoAttachmentsSampleCounts = l->sampledImageColorSampleCounts = l->sampledImageDepthSampleCounts = l->sampledImageStencilSampleCounts = l->sampledImageIntegerSampleCounts = s; }
static void w_vkGetPhysicalDeviceProperties(VkPhysicalDevice p, VkPhysicalDeviceProperties *o) { RL(vkGetPhysicalDeviceProperties); r_(p, o); apple(o); }
static void w_vkGetPhysicalDeviceProperties2(VkPhysicalDevice p, VkPhysicalDeviceProperties2 *o) { RL(vkGetPhysicalDeviceProperties2); r_(p, o); apple(&o->properties); for (VkBaseOutStructure *b = o->pNext; b; b = b->pNext) if (b->sType == VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_DRIVER_PROPERTIES) { VkPhysicalDeviceDriverProperties *d = (void *)b; d->driverID = VK_DRIVER_ID_MOLTENVK; strcpy(d->driverName, "MoltenVK"); strcpy(d->driverInfo, "test bench"); } }
static void feats(VkPhysicalDeviceFeatures *f) { f->geometryShader = f->depthBounds = f->wideLines = f->logicOp = f->pipelineStatisticsQuery = f->shaderCullDistance = f->shaderFloat64 = f->variableMultisampleRate = f->shaderStorageImageMultisample = f->textureCompressionBC = 0;
  f->sparseBinding = f->sparseResidencyBuffer = f->sparseResidencyImage2D = f->sparseResidencyImage3D = f->sparseResidency2Samples = f->sparseResidency4Samples = f->sparseResidency8Samples = f->sparseResidency16Samples = f->sparseResidencyAliased = f->shaderResourceResidency = 0; f->textureCompressionASTC_LDR = f->textureCompressionETC2 = 1; }
static void w_vkGetPhysicalDeviceFeatures(VkPhysicalDevice p, VkPhysicalDeviceFeatures *o) { RL(vkGetPhysicalDeviceFeatures); r_(p, o); feats(o); }
static void w_vkGetPhysicalDeviceFeatures2(VkPhysicalDevice p, VkPhysicalDeviceFeatures2 *o) { RL(vkGetPhysicalDeviceFeatures2); r_(p, o); feats(&o->features); }
#define PACKED_USE (VK_FORMAT_FEATURE_SAMPLED_IMAGE_BIT | VK_FORMAT_FEATURE_BLIT_SRC_BIT | VK_FORMAT_FEATURE_SAMPLED_IMAGE_FILTER_LINEAR_BIT | VK_FORMAT_FEATURE_TRANSFER_SRC_BIT | VK_FORMAT_FEATURE_TRANSFER_DST_BIT)
static int bc(VkFormat f) { return f >= VK_FORMAT_BC1_RGB_UNORM_BLOCK && f <= VK_FORMAT_BC7_SRGB_BLOCK; }
static void w_vkGetPhysicalDeviceFormatProperties(VkPhysicalDevice p, VkFormat f, VkFormatProperties *o) { RL(vkGetPhysicalDeviceFormatProperties); struct packed q; int k = packed(f, &q); r_(p, k ? q.as : f, o); if (k) { o->linearTilingFeatures = o->bufferFeatures = 0; o->optimalTilingFeatures &= PACKED_USE; } if (bc(f)) memset(o, 0, sizeof *o); }
static void w_vkGetPhysicalDeviceFormatProperties2(VkPhysicalDevice p, VkFormat f, VkFormatProperties2 *o) { RL(vkGetPhysicalDeviceFormatProperties2); struct packed q; int k = packed(f, &q); r_(p, k ? q.as : f, o); if (k) { o->formatProperties.linearTilingFeatures = o->formatProperties.bufferFeatures = 0; o->formatProperties.optimalTilingFeatures &= PACKED_USE; } if (bc(f)) memset(&o->formatProperties, 0, sizeof o->formatProperties);
  for (VkBaseOutStructure *b = o->pNext; b; b = b->pNext) if (b->sType == VK_STRUCTURE_TYPE_FORMAT_PROPERTIES_3) { VkFormatProperties3 *g = (void *)b; if (k) { g->linearTilingFeatures = g->bufferFeatures = 0; g->optimalTilingFeatures &= PACKED_USE; } if (bc(f)) g->linearTilingFeatures = g->bufferFeatures = g->optimalTilingFeatures = 0; } }
static VkResult w_vkGetPhysicalDeviceImageFormatProperties(VkPhysicalDevice p, VkFormat f, VkImageType t, VkImageTiling g, VkImageUsageFlags u, VkImageCreateFlags c, VkImageFormatProperties *o) { RL(vkGetPhysicalDeviceImageFormatProperties); struct packed q; int k = packed(f, &q); if (bc(f) || (k && (u & ~0x7u))) return VK_ERROR_FORMAT_NOT_SUPPORTED; return r_(p, k ? q.as : f, t, g, u, k ? c & ~0x80u : c, o); }
static VkResult w_vkGetPhysicalDeviceImageFormatProperties2(VkPhysicalDevice p, const VkPhysicalDeviceImageFormatInfo2 *i, VkImageFormatProperties2 *o) { RL(vkGetPhysicalDeviceImageFormatProperties2); struct packed q; int k = packed(i->format, &q); if (bc(i->format) || (k && (i->usage & ~0x7u))) return VK_ERROR_FORMAT_NOT_SUPPORTED; VkPhysicalDeviceImageFormatInfo2 c = *i; if (k) { c.format = q.as; c.flags &= ~0x80u; c.pNext = NULL; } return r_(p, &c, o); }
static VkResult w_vkCreateDevice(VkPhysicalDevice p, const VkDeviceCreateInfo *ci, const VkAllocationCallbacks *al, VkDevice *out) { RL(vkCreateDevice);
  VkDeviceCreateInfo c = *ci; VkPhysicalDeviceFeatures f; for (uint32_t i = 0; i < ci->enabledExtensionCount; i++) if (!listed(dev_ext, ci->ppEnabledExtensionNames[i])) { fprintf(stderr, "bench: Vulkan: device extension %s isn't MoltenVK's\n", ci->ppEnabledExtensionNames[i]); return VK_ERROR_EXTENSION_NOT_PRESENT; }
  VkPhysicalDeviceFeatures2 *f2 = NULL; for (VkBaseOutStructure *b = (void *)ci->pNext; b; b = b->pNext) if (b->sType == VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_FEATURES_2) f2 = (void *)b;
  VkBool32 a = 0, e = 0; if (f2) { a = f2->features.textureCompressionASTC_LDR; e = f2->features.textureCompressionETC2; f2->features.textureCompressionASTC_LDR = f2->features.textureCompressionETC2 = 0; } if (ci->pEnabledFeatures) { f = *ci->pEnabledFeatures; f.textureCompressionASTC_LDR = f.textureCompressionETC2 = 0; c.pEnabledFeatures = &f; }
  VkResult r = r_(p, &c, al, out); if (f2) { f2->features.textureCompressionASTC_LDR = a; f2->features.textureCompressionETC2 = e; } if (!r) { D = *out; PD = p; } fprintf(stderr, "bench: Vulkan device: %d, %u extensions\n", r, ci->enabledExtensionCount); return r; }
static void w_vkGetDeviceQueue(VkDevice d, uint32_t fam, uint32_t i, VkQueue *q) { RL(vkGetDeviceQueue); r_(d, fam, i, q); if (*q) { pthread_mutex_lock(&mu); put(QUEUE, *q)->x = fam; pthread_mutex_unlock(&mu); } }
static void w_vkGetDeviceQueue2(VkDevice d, const VkDeviceQueueInfo2 *i, VkQueue *q) { RL(vkGetDeviceQueue2); r_(d, i, q); if (*q) { pthread_mutex_lock(&mu); put(QUEUE, *q)->x = i->queueFamilyIndex; pthread_mutex_unlock(&mu); } }

// ---------- images and uploads ----------
static VkResult w_vkCreateImage(VkDevice d, const VkImageCreateInfo *ci, const VkAllocationCallbacks *al, VkImage *o) { RL(vkCreateImage); struct packed q; if (!packed(ci->format, &q)) return r_(d, ci, al, o);
  VkImageCreateInfo c = *ci; c.format = q.as; c.flags &= ~(VkImageCreateFlags)VK_IMAGE_CREATE_BLOCK_TEXEL_VIEW_COMPATIBLE_BIT; c.pNext = NULL; VkResult r = r_(d, &c, al, o); if (!r) { pthread_mutex_lock(&mu); put(IMG, *o)->x = ci->format; pthread_mutex_unlock(&mu); } return r; }
static void w_vkDestroyImage(VkDevice d, VkImage i, const VkAllocationCallbacks *al) { RL(vkDestroyImage); pthread_mutex_lock(&mu); del(IMG, i); pthread_mutex_unlock(&mu); r_(d, i, al); }
static VkResult w_vkCreateImageView(VkDevice d, const VkImageViewCreateInfo *ci, const VkAllocationCallbacks *al, VkImageView *o) { RL(vkCreateImageView); struct packed q; if (!packed(ci->format, &q)) return r_(d, ci, al, o); VkImageViewCreateInfo c = *ci; c.format = q.as; return r_(d, &c, al, o); }
static void bound(VkBuffer b, VkDeviceMemory m, VkDeviceSize o) { pthread_mutex_lock(&mu); struct rec *r = put(BUF, b); r->a = m; r->x = o; pthread_mutex_unlock(&mu); }
static VkResult w_vkBindBufferMemory(VkDevice d, VkBuffer b, VkDeviceMemory m, VkDeviceSize o) { RL(vkBindBufferMemory); bound(b, m, o); return r_(d, b, m, o); }
static VkResult w_vkBindBufferMemory2(VkDevice d, uint32_t n, const VkBindBufferMemoryInfo *i) { RL(vkBindBufferMemory2); for (uint32_t k = 0; k < n; k++) bound(i[k].buffer, i[k].memory, i[k].memoryOffset); return r_(d, n, i); }
static void w_vkDestroyBuffer(VkDevice d, VkBuffer b, const VkAllocationCallbacks *al) { RL(vkDestroyBuffer); pthread_mutex_lock(&mu); del(BUF, b); pthread_mutex_unlock(&mu); r_(d, b, al); }
static uint32_t hostmem(uint32_t bits) { static VkPhysicalDeviceMemoryProperties p; if (!p.memoryTypeCount) { RL(vkGetPhysicalDeviceMemoryProperties); r_(PD, &p); } for (uint32_t i = 0; i < p.memoryTypeCount; i++) if ((bits & (1u << i)) && (p.memoryTypes[i].propertyFlags & 6) == 6) return i; return 0; }
static int buffer(VkDeviceSize n, VkBuffer *b, VkDeviceMemory *m, void **at) {
  PFN_vkCreateBuffer cb = (void *)gipa(I, "vkCreateBuffer"); PFN_vkGetBufferMemoryRequirements mr = (void *)gipa(I, "vkGetBufferMemoryRequirements"); PFN_vkAllocateMemory am = (void *)gipa(I, "vkAllocateMemory"); PFN_vkBindBufferMemory bm = (void *)gipa(I, "vkBindBufferMemory"); PFN_vkMapMemory mm = (void *)gipa(I, "vkMapMemory");
  VkBufferCreateInfo c = { VK_STRUCTURE_TYPE_BUFFER_CREATE_INFO, .size = n, .usage = VK_BUFFER_USAGE_TRANSFER_SRC_BIT | VK_BUFFER_USAGE_TRANSFER_DST_BIT }; if (cb(D, &c, NULL, b)) return 0; VkMemoryRequirements q; mr(D, *b, &q);
  VkMemoryAllocateInfo a = { VK_STRUCTURE_TYPE_MEMORY_ALLOCATE_INFO, .allocationSize = q.size, .memoryTypeIndex = hostmem(q.memoryTypeBits) }; if (am(D, &a, NULL, m)) return 0; return !bm(D, *b, *m, 0) && !mm(D, *m, 0, VK_WHOLE_SIZE, 0, at); }
static struct spare { VkBuffer b; VkDeviceMemory m; long frame; struct spare *next; } *spares; static long presents;
static void w_vkCmdCopyBufferToImage(VkCommandBuffer cb, VkBuffer b, VkImage i, VkImageLayout l, uint32_t n, const VkBufferImageCopy *g) { RL(vkCmdCopyBufferToImage);
  pthread_mutex_lock(&mu); struct rec *ir = get(IMG, i), *br = get(BUF, b); VkFormat f = ir ? (VkFormat)ir->x : 0; VkDeviceMemory m = br ? br->a : NULL; VkDeviceSize off = br ? br->x : 0; pthread_mutex_unlock(&mu); struct packed q;
  if (!f || !packed(f, &q)) { r_(cb, b, i, l, n, g); return; }
  PFN_vkMapMemory mm = (void *)gipa(I, "vkMapMemory"); uint8_t *src = NULL; if (!m || mm(D, m, 0, VK_WHOLE_SIZE, 0, (void **)&src)) { fprintf(stderr, "bench: a texture's upload buffer can't be read\n"); return; }
  for (uint32_t k = 0; k < n; k++) { VkBufferImageCopy c = g[k]; int w = c.imageExtent.width, h = c.imageExtent.height, z = c.imageExtent.depth * c.imageSubresource.layerCount; if (w <= 0 || h <= 0 || z <= 0) continue;
    int rl = c.bufferRowLength ? c.bufferRowLength : w, ih = c.bufferImageHeight ? c.bufferImageHeight : h, rb = (rl + q.bw - 1) / q.bw; size_t slice = (size_t)rb * ((ih + q.bh - 1) / q.bh) * q.bytes; struct spare *s = calloc(1, sizeof *s); uint8_t *at;
    if (!buffer((VkDeviceSize)w * h * 4 * z, &s->b, &s->m, (void **)&at)) { free(s); return; }
    for (int y = 0; y < z; y++) unpack(&q, w, h, src + off + c.bufferOffset + slice * y, rb, at + (size_t)w * h * 4 * y);
    c.bufferOffset = 0; c.bufferRowLength = c.bufferImageHeight = 0; r_(cb, s->b, i, l, 1, &c); pthread_mutex_lock(&mu); s->frame = presents; s->next = spares; spares = s; pthread_mutex_unlock(&mu); } }
static void w_vkCmdCopyBufferToImage2(VkCommandBuffer cb, const VkCopyBufferToImageInfo2 *i) { RL(vkCmdCopyBufferToImage2); pthread_mutex_lock(&mu); int k = get(IMG, i->dstImage) != NULL; pthread_mutex_unlock(&mu); if (!k) { r_(cb, i); return; }
  for (uint32_t n = 0; n < i->regionCount; n++) { const VkBufferImageCopy2 *g = &i->pRegions[n]; VkBufferImageCopy c = { g->bufferOffset, g->bufferRowLength, g->bufferImageHeight, g->imageSubresource, g->imageOffset, g->imageExtent }; w_vkCmdCopyBufferToImage(cb, i->srcBuffer, i->dstImage, i->dstImageLayout, 1, &c); } }
static void sweep(void) {   // unpacked copies whose frames are long done
  PFN_vkDestroyBuffer db = (void *)gipa(I, "vkDestroyBuffer"); PFN_vkFreeMemory fm = (void *)gipa(I, "vkFreeMemory"); pthread_mutex_lock(&mu); presents++; for (struct spare **p = &spares; *p; ) { struct spare *s = *p; if (presents - s->frame > 30) { *p = s->next; db(D, s->b, NULL); fm(D, s->m, NULL); free(s); } else p = &s->next; } pthread_mutex_unlock(&mu); }

// ---------- the screen ----------
static void fit(VkSurfaceKHR s, VkSurfaceCapabilitiesKHR *c) { struct lx_window *w = win(s); int W = 0, H = 0; if (w) bench_window_size(w, &W, &H); if (W > 0 && H > 0) { c->currentExtent = (VkExtent2D){ W, H }; } c->minImageCount = 2; c->maxImageCount = 3; c->supportedCompositeAlpha = VK_COMPOSITE_ALPHA_OPAQUE_BIT_KHR | VK_COMPOSITE_ALPHA_POST_MULTIPLIED_BIT_KHR | VK_COMPOSITE_ALPHA_INHERIT_BIT_KHR; }
static VkResult w_vkGetPhysicalDeviceSurfaceCapabilitiesKHR(VkPhysicalDevice p, VkSurfaceKHR s, VkSurfaceCapabilitiesKHR *c) { RL(vkGetPhysicalDeviceSurfaceCapabilitiesKHR); VkResult r = r_(p, s, c); if (!r) fit(s, c); return r; }
static VkResult w_vkGetPhysicalDeviceSurfaceCapabilities2KHR(VkPhysicalDevice p, const VkPhysicalDeviceSurfaceInfo2KHR *i, VkSurfaceCapabilities2KHR *c) { RL(vkGetPhysicalDeviceSurfaceCapabilities2KHR); VkResult r = r_(p, i, c); if (!r) fit(i->surface, &c->surfaceCapabilities); return r; }
struct chain { VkImage *im; uint32_t n; int W, H; VkFormat f; struct lx_window *w; VkBuffer b; VkDeviceMemory m; uint8_t *at; VkCommandPool pool; VkCommandBuffer cb; VkFence fence; double last; long frames; };
static VkResult w_vkCreateSwapchainKHR(VkDevice d, const VkSwapchainCreateInfoKHR *ci, const VkAllocationCallbacks *al, VkSwapchainKHR *o) { RL(vkCreateSwapchainKHR); VkSwapchainCreateInfoKHR c = *ci; c.imageUsage |= VK_IMAGE_USAGE_TRANSFER_SRC_BIT; c.compositeAlpha = VK_COMPOSITE_ALPHA_OPAQUE_BIT_KHR; c.preTransform = VK_SURFACE_TRANSFORM_IDENTITY_BIT_KHR; if (c.minImageCount < 4) c.minImageCount = 4;
  VkResult r = r_(d, &c, al, o); fprintf(stderr, "bench: Vulkan swapchain %ux%u, format %d: %d\n", c.imageExtent.width, c.imageExtent.height, c.imageFormat, r); if (r) return r; struct chain *h = calloc(1, sizeof *h); h->W = c.imageExtent.width; h->H = c.imageExtent.height; h->f = c.imageFormat; h->w = win(c.surface);
  PFN_vkGetSwapchainImagesKHR gi = (void *)gipa(I, "vkGetSwapchainImagesKHR"); gi(d, *o, &h->n, NULL); h->im = calloc(h->n, sizeof *h->im); gi(d, *o, &h->n, h->im); pthread_mutex_lock(&mu); put(CHAIN, *o)->a = h; pthread_mutex_unlock(&mu); return r; }
static void w_vkDestroySwapchainKHR(VkDevice d, VkSwapchainKHR s, const VkAllocationCallbacks *al) { RL(vkDestroySwapchainKHR); if (s) { pthread_mutex_lock(&mu); del(CHAIN, s); pthread_mutex_unlock(&mu); } r_(d, s, al); }
static uint8_t half(uint32_t v) { int e = (v >> 10) & 31; float f = e ? (1 + (v & 1023) / 1024.f) * (e >= 15 ? (float)(1 << (e - 15)) : 1.f / (1 << (15 - e))) : 0; if (v & 0x8000) f = 0; return f >= 1 ? 255 : (uint8_t)(f * 255 + .5f); }
static void picture(struct chain *h, VkQueue q, uint32_t fam, uint32_t i, uint32_t nw, const VkSemaphore *wait) {
  PFN_vkCreateCommandPool cp = (void *)gipa(I, "vkCreateCommandPool"); PFN_vkAllocateCommandBuffers ac = (void *)gipa(I, "vkAllocateCommandBuffers"); PFN_vkCreateFence cf = (void *)gipa(I, "vkCreateFence"); PFN_vkBeginCommandBuffer bc_ = (void *)gipa(I, "vkBeginCommandBuffer"); PFN_vkEndCommandBuffer ec = (void *)gipa(I, "vkEndCommandBuffer"); PFN_vkCmdPipelineBarrier pb = (void *)gipa(I, "vkCmdPipelineBarrier"); PFN_vkCmdCopyImageToBuffer ci = (void *)gipa(I, "vkCmdCopyImageToBuffer"); PFN_vkQueueSubmit qs = (void *)gipa(I, "vkQueueSubmit"); PFN_vkWaitForFences wf = (void *)gipa(I, "vkWaitForFences"); PFN_vkResetFences rf = (void *)gipa(I, "vkResetFences");
  int wide = h->f == VK_FORMAT_R16G16B16A16_SFLOAT;
  if (!h->pool) { VkCommandPoolCreateInfo a = { VK_STRUCTURE_TYPE_COMMAND_POOL_CREATE_INFO, .flags = VK_COMMAND_POOL_CREATE_RESET_COMMAND_BUFFER_BIT, .queueFamilyIndex = fam }; cp(D, &a, NULL, &h->pool); VkCommandBufferAllocateInfo b = { VK_STRUCTURE_TYPE_COMMAND_BUFFER_ALLOCATE_INFO, .commandPool = h->pool, .commandBufferCount = 1 }; ac(D, &b, &h->cb); VkFenceCreateInfo c = { VK_STRUCTURE_TYPE_FENCE_CREATE_INFO }; cf(D, &c, NULL, &h->fence); if (!buffer((VkDeviceSize)h->W * h->H * (wide ? 8 : 4), &h->b, &h->m, (void **)&h->at)) h->at = NULL; }
  VkCommandBufferBeginInfo bi = { VK_STRUCTURE_TYPE_COMMAND_BUFFER_BEGIN_INFO, .flags = VK_COMMAND_BUFFER_USAGE_ONE_TIME_SUBMIT_BIT }; bc_(h->cb, &bi);
  VkImageMemoryBarrier b = { VK_STRUCTURE_TYPE_IMAGE_MEMORY_BARRIER, .srcAccessMask = VK_ACCESS_MEMORY_WRITE_BIT, .dstAccessMask = VK_ACCESS_TRANSFER_READ_BIT, .oldLayout = VK_IMAGE_LAYOUT_PRESENT_SRC_KHR, .newLayout = VK_IMAGE_LAYOUT_TRANSFER_SRC_OPTIMAL, .srcQueueFamilyIndex = VK_QUEUE_FAMILY_IGNORED, .dstQueueFamilyIndex = VK_QUEUE_FAMILY_IGNORED, .image = h->im[i], .subresourceRange = { VK_IMAGE_ASPECT_COLOR_BIT, 0, 1, 0, 1 } };
  pb(h->cb, VK_PIPELINE_STAGE_ALL_COMMANDS_BIT, VK_PIPELINE_STAGE_TRANSFER_BIT, 0, 0, NULL, 0, NULL, 1, &b); VkBufferImageCopy g = { .imageSubresource = { VK_IMAGE_ASPECT_COLOR_BIT, 0, 0, 1 }, .imageExtent = { h->W, h->H, 1 } }; if (h->at) ci(h->cb, h->im[i], VK_IMAGE_LAYOUT_TRANSFER_SRC_OPTIMAL, h->b, 1, &g);
  b.srcAccessMask = VK_ACCESS_TRANSFER_READ_BIT; b.dstAccessMask = VK_ACCESS_MEMORY_READ_BIT; b.oldLayout = VK_IMAGE_LAYOUT_TRANSFER_SRC_OPTIMAL; b.newLayout = VK_IMAGE_LAYOUT_PRESENT_SRC_KHR; pb(h->cb, VK_PIPELINE_STAGE_TRANSFER_BIT, VK_PIPELINE_STAGE_ALL_COMMANDS_BIT, 0, 0, NULL, 0, NULL, 1, &b); ec(h->cb);
  VkPipelineStageFlags st[16]; for (int k = 0; k < 16; k++) st[k] = VK_PIPELINE_STAGE_ALL_COMMANDS_BIT; VkSubmitInfo s = { VK_STRUCTURE_TYPE_SUBMIT_INFO, .waitSemaphoreCount = nw > 16 ? 16 : nw, .pWaitSemaphores = wait, .pWaitDstStageMask = st, .commandBufferCount = 1, .pCommandBuffers = &h->cb }; qs(q, 1, &s, h->fence); wf(D, 1, &h->fence, 1, ~0ull); rf(D, 1, &h->fence);
  if (!h->at || !h->w) return; size_t n = (size_t)h->W * h->H; uint8_t *o = malloc(n * 4);
  if (wide) { const uint16_t *v = (void *)h->at; for (size_t k = 0; k < n; k++) for (int c = 0; c < 4; c++) o[k * 4 + c] = half(v[k * 4 + c]); }
  else if (h->f == VK_FORMAT_B8G8R8A8_UNORM || h->f == VK_FORMAT_B8G8R8A8_SRGB) for (size_t k = 0; k < n; k++) { o[k * 4] = h->at[k * 4 + 2]; o[k * 4 + 1] = h->at[k * 4 + 1]; o[k * 4 + 2] = h->at[k * 4]; o[k * 4 + 3] = 255; }
  else if (h->f == VK_FORMAT_A2B10G10R10_UNORM_PACK32 || h->f == VK_FORMAT_A2R10G10B10_UNORM_PACK32) { const uint32_t *v = (void *)h->at; int r = h->f == VK_FORMAT_A2B10G10R10_UNORM_PACK32; for (size_t k = 0; k < n; k++) { o[k * 4 + (r ? 0 : 2)] = (v[k] >> 2) & 255; o[k * 4 + 1] = (v[k] >> 12) & 255; o[k * 4 + (r ? 2 : 0)] = (v[k] >> 22) & 255; o[k * 4 + 3] = 255; } }
  else memcpy(o, h->at, n * 4);
  bench_show(h->w, o, h->W, h->H, 0); free(o); }
static VkResult w_vkQueuePresentKHR(VkQueue q, const VkPresentInfoKHR *p) { RL(vkQueuePresentKHR); VkPresentInfoKHR c = *p; pthread_mutex_lock(&mu); struct rec *qr = get(QUEUE, q); uint32_t fam = qr ? (uint32_t)qr->x : 0; pthread_mutex_unlock(&mu); struct timespec t; clock_gettime(CLOCK_MONOTONIC, &t); double now = t.tv_sec + t.tv_nsec / 1e9;
  for (uint32_t i = 0; i < p->swapchainCount; i++) { pthread_mutex_lock(&mu); struct rec *r = get(CHAIN, p->pSwapchains[i]); struct chain *h = r ? r->a : NULL; pthread_mutex_unlock(&mu); if (!h) continue; h->frames++; if (now - h->last > 0.03) { picture(h, q, fam, p->pImageIndices[i], c.waitSemaphoreCount, c.pWaitSemaphores); c.waitSemaphoreCount = 0; c.pWaitSemaphores = NULL; h->last = now; } }
  VkResult r = r_(q, &c); sweep(); return r; }

// ---------- the way in ----------
static PFN_vkVoidFunction w_vkGetInstanceProcAddr(VkInstance i, const char *n); static PFN_vkVoidFunction w_vkGetDeviceProcAddr(VkDevice d, const char *n);
static const struct { const char *n; void *f; int global; } W[] = {
#define G(n) { #n, w_##n, 1 }
#define X(n) { #n, w_##n, 0 }
  G(vkGetInstanceProcAddr), G(vkEnumerateInstanceExtensionProperties), G(vkCreateInstance), X(vkDestroyInstance), X(vkCreateMetalSurfaceEXT), X(vkEnumerateDeviceExtensionProperties), X(vkGetPhysicalDeviceProperties), X(vkGetPhysicalDeviceProperties2), X(vkGetPhysicalDeviceFeatures), X(vkGetPhysicalDeviceFeatures2),
  X(vkGetPhysicalDeviceFormatProperties), X(vkGetPhysicalDeviceFormatProperties2), X(vkGetPhysicalDeviceImageFormatProperties), X(vkGetPhysicalDeviceImageFormatProperties2), X(vkCreateDevice), X(vkGetDeviceQueue), X(vkGetDeviceQueue2), X(vkCreateImage), X(vkDestroyImage), X(vkCreateImageView), X(vkBindBufferMemory), X(vkBindBufferMemory2), X(vkDestroyBuffer), X(vkCmdCopyBufferToImage), X(vkCmdCopyBufferToImage2),
  X(vkGetPhysicalDeviceSurfaceCapabilitiesKHR), X(vkGetPhysicalDeviceSurfaceCapabilities2KHR), X(vkCreateSwapchainKHR), X(vkDestroySwapchainKHR), X(vkQueuePresentKHR), X(vkGetDeviceProcAddr) };
static void *ours(const char *n, int global) {   // also by the names these had as extensions
  char b[96]; size_t l = strlen(n); for (size_t i = 0; i < sizeof W / sizeof *W; i++) if ((W[i].global || !global) && !strcmp(W[i].n, n)) return W[i].f;
  if (l > 3 && l < sizeof b && !strcmp(n + l - 3, "KHR")) { memcpy(b, n, l - 3); b[l - 3] = 0; for (size_t i = 0; i < sizeof W / sizeof *W; i++) if (!global && !strcmp(W[i].n, b)) return W[i].f; }
  return NULL; }
static PFN_vkVoidFunction w_vkGetInstanceProcAddr(VkInstance i, const char *n) { void *w = ours(n, i == NULL); return w ? (PFN_vkVoidFunction)w : gipa(i, n); }
static PFN_vkVoidFunction w_vkGetDeviceProcAddr(VkDevice d, const char *n) { static PFN_vkGetDeviceProcAddr g; if (!g) g = (PFN_vkGetDeviceProcAddr)gipa(I, "vkGetDeviceProcAddr"); PFN_vkVoidFunction r = g(d, n); if (!r) return NULL; void *w = ours(n, 0); return w ? (PFN_vkVoidFunction)w : r; }
static void open_(void) {
  if (getenv("BENCH_VULKAN") && !strcmp(getenv("BENCH_VULKAN"), "0")) return;
  if (!getenv("VK_DRIVER_FILES")) { glob_t g; if (!glob("/usr/share/vulkan/icd.d/lvp_icd*.json", 0, NULL, &g) && g.gl_pathc) { setenv("VK_DRIVER_FILES", g.gl_pathv[0], 1); setenv("VK_ICD_FILENAMES", g.gl_pathv[0], 1); } }
  void *l = dlopen("libvulkan.so.1", RTLD_NOW | RTLD_LOCAL); gipa = l ? (PFN_vkGetInstanceProcAddr)dlsym(l, "vkGetInstanceProcAddr") : NULL; if (!gipa) fprintf(stderr, "bench: no Vulkan driver here\n"); }
void *lx_vk_entry(void) { static pthread_once_t o = PTHREAD_ONCE_INIT; pthread_once(&o, open_); return gipa ? (void *)w_vkGetInstanceProcAddr : NULL; }
#else
void *lx_vk_entry(void) { return 0; }
#endif
