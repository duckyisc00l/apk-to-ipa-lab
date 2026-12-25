// a32 translator test set 1: integer code, loops, calls, memory, switch, struct, 64-bit math
typedef unsigned u32; typedef unsigned long long u64; typedef long long i64;
int add(int a, int b) { return a + b; }
int fib(int n) { return n < 2 ? n : fib(n - 1) + fib(n - 2); }
int sum(const int *p, int n) { int s = 0; for (int i = 0; i < n; i++) s += p[i]; return s; }
void rev(char *s, int n) { for (int i = 0, j = n - 1; i < j; i++, j--) { char t = s[i]; s[i] = s[j]; s[j] = t; } }
u64 mul64(u64 a, u64 b) { return a * b; }
i64 sh64(i64 a, int s) { return (a << s) ^ (a >> (s & 7)); }
u32 divu(u32 a, u32 b) { return b ? a / b : 0; }
int divs(int a, int b) { return b ? a / b + a % b : 0; }
int sw(int x) { switch (x) { case 0: return 11; case 1: return 22; case 2: return 33; case 3: return 44; case 4: return 55; case 5: return 66; default: return -1; } }
struct pt { short x; unsigned char y; int z; };
int pts(struct pt *p, int n) { int s = 0; for (int i = 0; i < n; i++) s += p[i].x * 3 - p[i].y + p[i].z; return s; }
static int counter;
int bump(int k) { counter += k; return counter; }
int clz_(u32 x) { return __builtin_clz(x | 1); }
u32 bits(u32 x) { return ((x >> 3) & 0x1f) | ((x & 0xff) << 20) | __builtin_bswap32(x) ; }
int callp(int (*f)(int, int), int a) { return f(a, a + 1) * 2; }
int many(int a, int b, int c, int d, int e, int f, int g) { return a - b + c * d - e + f * g; }
int cond(int a, int b) { int r = 0; if (a > b) r = a - b; else if (a == b) r = 7; else r = b * 2; return r ^ (a < 0 ? 5 : 9); }
