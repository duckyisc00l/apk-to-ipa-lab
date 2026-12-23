#!/bin/sh
# wants-vulkan.sh LIB.so...: does this app get Vulkan (MoltenVK on iPhone, the software driver on the bench)? When a library
# names libvulkan or Vulkan's loader entry, and for now only for the engines that need it (Unreal 5 has no OpenGL ES 3.0
# path; Godot 4); Unity keeps its OpenGL ES renderer, which runs, until Vulkan on MoltenVK is proven.
# LX_VULKAN=1 turns it on for any app, LX_VULKAN=0 off.
[ "${LX_VULKAN:-}" = 0 ] && exit 1
eng=""; for so in "$@"; do case "$(basename "$so")" in libUnreal.so|libUE4.so|libgodot_android.so) eng=1;; esac; done
[ "${LX_VULKAN:-}" = 1 ] || [ -n "$eng" ] || exit 1
grep -lqa -e 'libvulkan.so' -e 'vkGetInstanceProcAddr' "$@" 2>/dev/null
