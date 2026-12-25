// a32 test set 8, second library: found by the first through dlopen/dlsym
int b_value = 40;
int b_func(int x) { return x * 3 + b_value; }
// constructors: this library's run before the first one's (it is a dependency only by load order here)
int b_inits;
__attribute__((constructor)) static void b_init(void) { b_inits = b_inits * 10 + 1; }
// Mono's start functions, as Unity finds them with dlsym: the runtime passes "--interp" first (Unity's Mono turns
// "--interpreter" down: only mono_main knows that spelling)
static int parsed;
void mono_jit_parse_options(int argc, char **argv) { const char *a = argv[0], *w = "--interp"; int k = 0; while (a[k] && a[k] == w[k]) k++; if (argc == 1 && k == 8 && !a[8]) parsed = 1; }
int mono_jit_init_version(const char *name, const char *ver) { return parsed * 100 + (name[0] == 'U') * 10 + (ver[0] == 'v'); }
