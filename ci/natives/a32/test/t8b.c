// a32 test set 8, second library: found by the first through dlopen/dlsym
int b_value = 40;
int b_func(int x) { return x * 3 + b_value; }
// constructors: this library's run before the first one's (it is a dependency only by load order here)
int b_inits;
__attribute__((constructor)) static void b_init(void) { b_inits = b_inits * 10 + 1; }
// Mono's start functions, as Unity finds them with dlsym: the runtime passes "--interpreter" first
static int parsed;
void mono_jit_parse_options(int argc, char **argv) { if (argc == 1 && argv[0][0] == '-' && argv[0][2] == 'i' && argv[0][7] == 'p') parsed = 1; }
int mono_jit_init_version(const char *name, const char *ver) { return parsed * 100 + (name[0] == 'U') * 10 + (ver[0] == 'v'); }
