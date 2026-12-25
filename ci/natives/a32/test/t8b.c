// a32 test set 8, second library: found by the first through dlopen/dlsym
int b_value = 40;
int b_func(int x) { return x * 3 + b_value; }
