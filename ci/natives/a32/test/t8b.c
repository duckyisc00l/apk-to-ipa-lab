// a32 test set 8, second library: found by the first through dlopen/dlsym
int b_value = 40;
int b_func(int x) { return x * 3 + b_value; }
// constructors: this library's run before the first one's (it is a dependency only by load order here)
int b_inits;
__attribute__((constructor)) static void b_init(void) { b_inits = b_inits * 10 + 1; }
// Mono's start functions, as Unity finds them with dlsym: the runtime sets mono_use_interpreter first (Unity's Mono
// takes no interpreter option through mono_jit_parse_options)
int mono_use_interpreter;
void mono_jit_parse_options(int argc, char **argv) { (void)argc; (void)argv; }
int mono_jit_init_version(const char *name, const char *ver) { return (mono_use_interpreter == 1) * 100 + (name[0] == 'U') * 10 + (ver[0] == 'v'); }
