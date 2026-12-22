// linked with MoltenVK when the app's libraries use Vulkan (robovm.sh)
extern void *vkGetInstanceProcAddr(void *, const char *);
void *lx_vk_entry(void) { return (void *)vkGetInstanceProcAddr; }
