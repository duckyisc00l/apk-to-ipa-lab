/* What Xcode's clang run-time library gives apps and a Linux clang doesn't have for Apple systems: the version check
   behind @available / __builtin_available. dyld answers it (iOS 13 and up). */
#include <stdint.h>
typedef struct { uint32_t platform, version; } lab_build_version;
extern _Bool _availability_version_check(uint32_t count, lab_build_version v[]);
int32_t __isPlatformVersionAtLeast(uint32_t platform, uint32_t major, uint32_t minor, uint32_t sub) {
  lab_build_version v = { platform, ((major & 0xffff) << 16) | ((minor & 0xff) << 8) | (sub & 0xff) };
  return _availability_version_check(1, &v);
}
int32_t __isOSVersionAtLeast(int32_t major, int32_t minor, int32_t sub) {
#if defined(__APPLE__) && defined(__ENVIRONMENT_IPHONE_SIMULATOR_VERSION_MIN_REQUIRED__)
  return __isPlatformVersionAtLeast(7, major, minor, sub);   /* PLATFORM_IOSSIMULATOR */
#else
  return __isPlatformVersionAtLeast(2, major, minor, sub);   /* PLATFORM_IOS */
#endif
}
