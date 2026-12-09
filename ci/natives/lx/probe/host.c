// Runs the translated probe on macOS (Apple silicon) or in the iOS simulator: starts the translated libraries
// (their constructors), then calls the probe's exported functions through the shim's symbol lookup.
#include <stdio.h>
#include <string.h>
#include <pthread.h>
void lx_start(void);
void *lx_sym(const char *lib, const char *name);
static void *tp_check(void *a) { (void)a; return NULL; }
int main(void) {
  lx_start();
  int (*run)(char *, int) = lx_sym("libprobe.so", "lx_probe_run");
  int (*cxx)(char *, int) = lx_sym("libprobe.so", "lx_probe_cxx");
  if (!run) { printf("FAIL lx_probe_run not exported\n"); return 2; }
  static char out[16384];
  int r = run(out, sizeof out); fputs(out, stdout);
  int p = r / 1000, t = r % 1000;
  if (cxx) { fflush(stdout); r = cxx(out, sizeof out); fputs(out, stdout); p += r / 1000; t += r % 1000; }
  pthread_t th; pthread_create(&th, NULL, tp_check, NULL); pthread_join(th, NULL);
  printf("TOTAL %d of %d\n", p, t);
  return p == t ? 0 : 1;
}
