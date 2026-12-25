// a32 test set 8, second library: found by the first through dlopen/dlsym
int b_value = 40;
int b_func(int x) { return x * 3 + b_value; }
// constructors: this library's run before the first one's (it is a dependency only by load order here)
int b_inits;
__attribute__((constructor)) static void b_init(void) { b_inits = b_inits * 10 + 1; }
