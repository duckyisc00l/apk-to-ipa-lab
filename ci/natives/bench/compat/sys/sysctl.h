#pragma once
#include <stddef.h>
#include <string.h>
#include <unistd.h>
static inline int sysctlbyname(const char *n, void *o, size_t *ol, void *w, size_t wl) { (void)w; (void)wl;
  if (!strcmp(n, "hw.memsize") && ol && *ol == 8) { *(unsigned long long *)o = (unsigned long long)sysconf(_SC_PHYS_PAGES) * (unsigned long long)sysconf(_SC_PAGESIZE); return 0; } return -1; }
