/* ci/natives/bench: an app's own Android libraries (lib/arm64-v8a/*.so) running on an arm64 Linux machine, inside the
   Linux test bench's Java. The machine code is the same as in the iPhone app and the NDK side is the iPhone's own shim
   (ci/natives/lx/shim: assets, input queues, JNI wrapper, dlopen), so most faults an app has with the runtime show here
   in a couple of minutes, without a Mac. This file is the dynamic linker: it puts each library in memory, binds its
   imports (another app library, the shim, then Linux's own libc/GL) and fills the table lx_dl.c works from. */
#define _GNU_SOURCE
#include <dlfcn.h>
#include <elf.h>
#include <errno.h>
#include <fcntl.h>
#include <pthread.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/auxv.h>
#include <sys/mman.h>
#include <sys/stat.h>
#include <unistd.h>
#include "../lx/shim/lx_shim.h"

struct lx_exp { const char *name; void *addr; };
struct lx_lib { const char *name; long ninits; void (**inits)(int, char **, char **); long nexps; struct lx_exp *exps; char *text; char *data; };
#define MAXLIBS 256
__attribute__((visibility("default"))) struct { long n; struct lx_lib *lib[MAXLIBS]; } bench_libs __asm__("___lx_libs");

struct so {
  struct lx_lib L; const char *file; uint8_t *b; size_t span; Elf64_Ehdr eh; Elf64_Phdr ph[32];
  Elf64_Dyn *dyn; Elf64_Sym *sym; const char *str; size_t nsym; const char *need[64]; int nneed;
  int tls, placed;
};
static struct so sos[MAXLIBS]; static int nso;
struct tlsmod { void *img; size_t filesz, memsz, align; pthread_key_t key; long fixed; };
static struct tlsmod tm_[MAXLIBS]; static int ntm;
static char *missing_said[4096]; static int nmissing;
void *lx_shim_sym(const char *n);

static void die(const char *f, const char *w) { fprintf(stderr, "bench: %s: %s\n", f, w); }
int bench_ours(const void *a);
static struct so *so_named(const char *n) { for (int i = 0; i < nso; i++) if (!strcmp(sos[i].L.name, n)) return &sos[i]; return NULL; }

static int map_one(struct so *s, const char *path) {
  int fd = open(path, O_RDONLY | O_CLOEXEC); struct stat st;
  if (fd < 0 || fstat(fd, &st)) { die(path, "can't open"); return -1; }
  uint8_t *f = mmap(NULL, st.st_size, PROT_READ, MAP_PRIVATE, fd, 0); close(fd);
  if (f == MAP_FAILED) return -1;
  memcpy(&s->eh, f, sizeof s->eh);
  if (memcmp(s->eh.e_ident, ELFMAG, 4) || s->eh.e_machine != EM_AARCH64 || s->eh.e_phnum > 32) { die(path, "not an arm64 library"); return -1; }
  memcpy(s->ph, f + s->eh.e_phoff, s->eh.e_phnum * sizeof(Elf64_Phdr));
  size_t span = 0;
  for (int i = 0; i < s->eh.e_phnum; i++) if (s->ph[i].p_type == PT_LOAD && s->ph[i].p_vaddr + s->ph[i].p_memsz > span) span = s->ph[i].p_vaddr + s->ph[i].p_memsz;
  span = (span + 0xffff) & ~0xffffUL; s->span = span;
  s->b = mmap(NULL, span, PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANONYMOUS, -1, 0);
  if (s->b == MAP_FAILED) return -1;
  s->L.text = (char *)s->b; s->L.data = (char *)s->b + span; s->tls = -1;
  for (int i = 0; i < s->eh.e_phnum; i++) {
    Elf64_Phdr *p = &s->ph[i];
    if (p->p_type == PT_LOAD) {
      memcpy(s->b + p->p_vaddr, f + p->p_offset, p->p_filesz);
      if ((p->p_flags & PF_W) && s->L.data == (char *)s->b + span) s->L.data = (char *)s->b + (p->p_vaddr & ~4095UL);
    }
    if (p->p_type == PT_DYNAMIC) s->dyn = (Elf64_Dyn *)(s->b + p->p_vaddr);
    if (p->p_type == PT_TLS && ntm < MAXLIBS) {
      s->tls = ntm; struct tlsmod *t = &tm_[ntm++];
      t->img = s->b + p->p_vaddr; t->filesz = p->p_filesz; t->memsz = p->p_memsz; t->align = p->p_align < 16 ? 16 : p->p_align; pthread_key_create(&t->key, free);
    }
  }
  munmap(f, st.st_size);
  if (!s->dyn) { die(path, "no dynamic section"); return -1; }
  const uint32_t *hash = NULL, *gh = NULL; uint64_t soname = 0; uint64_t need[64];
  for (Elf64_Dyn *d = s->dyn; d->d_tag != DT_NULL; d++) switch (d->d_tag) {
    case DT_SYMTAB: s->sym = (void *)(s->b + d->d_un.d_ptr); break;
    case DT_STRTAB: s->str = (void *)(s->b + d->d_un.d_ptr); break;
    case DT_HASH: hash = (void *)(s->b + d->d_un.d_ptr); break;
    case DT_GNU_HASH: gh = (void *)(s->b + d->d_un.d_ptr); break;
    case DT_SONAME: soname = d->d_un.d_val; break;
    case DT_NEEDED: if (s->nneed < 64) need[s->nneed++] = d->d_un.d_val; break;
  }
  (void)soname;
  for (int i = 0; i < s->nneed; i++) s->need[i] = s->str + need[i];
  if (hash) s->nsym = hash[1];
  else if (gh) {   // the highest symbol any bucket reaches, then to the end of its chain
    uint32_t nb = gh[0], off = gh[1], bl = gh[2]; const uint32_t *bk = gh + 4 + bl * 2, *ch = bk + nb; uint32_t m = 0;
    for (uint32_t i = 0; i < nb; i++) if (bk[i] > m) m = bk[i];
    if (m >= off && m) { while (!(ch[m - off] & 1)) m++; s->nsym = m + 1; } else s->nsym = off;
  }
  const char *b = strrchr(path, '/'); s->L.name = strdup(b ? b + 1 : path); s->file = strdup(path);
  struct lx_exp *e = malloc((s->nsym + 1) * sizeof *e); long n = 0;
  for (size_t i = 1; i < s->nsym; i++) {
    Elf64_Sym *y = &s->sym[i]; int b2 = ELF64_ST_BIND(y->st_info), t = ELF64_ST_TYPE(y->st_info);
    if (y->st_shndx == SHN_UNDEF || (b2 != STB_GLOBAL && b2 != STB_WEAK && b2 != STB_GNU_UNIQUE) || t == STT_TLS) continue;
    e[n].name = s->str + y->st_name; e[n++].addr = s->b + y->st_value;
  }
  s->L.exps = e; s->L.nexps = n; return 0;
}

// ---------- symbols ----------
static Elf64_Sym *own(struct so *s, const char *n) {   // hash-less lookup is slow for big libraries: a sorted copy of the exports
  static struct { struct so *s; struct lx_exp *v; } idx[MAXLIBS]; int k = (int)(s - sos);
  extern int bench_cmp(const void *, const void *);
  if (!idx[k].v) { idx[k].s = s; idx[k].v = malloc((s->L.nexps + 1) * sizeof(struct lx_exp)); memcpy(idx[k].v, s->L.exps, s->L.nexps * sizeof(struct lx_exp)); qsort(idx[k].v, s->L.nexps, sizeof(struct lx_exp), bench_cmp); }
  struct lx_exp key = { n, 0 }, *r = bsearch(&key, idx[k].v, s->L.nexps, sizeof key, bench_cmp);
  static __thread Elf64_Sym y; if (!r) return NULL; y.st_value = (uint8_t *)r->addr - s->b; return &y;
}
int bench_cmp(const void *a, const void *b) { return strcmp(((const struct lx_exp *)a)->name, ((const struct lx_exp *)b)->name); }

extern void bench_missing_asm(void);
__attribute__((visibility("hidden"))) uint64_t bench_missing_c(const char *n) {
  static const char *said[512]; static int k; for (int i = 0; i < k; i++) if (said[i] == n) return 0;
  if (k < 512) { said[k++] = n; fprintf(stderr, "lx: call to missing Android function %s\n", n); }
  return 0;
}
static void *missing_stub(const char *n) {
  static uint8_t *pg; static size_t used = 1 << 16;
  if (used + 32 > 1 << 16) { pg = mmap(NULL, 1 << 16, PROT_READ | PROT_WRITE | PROT_EXEC, MAP_PRIVATE | MAP_ANONYMOUS, -1, 0); used = 0; }
  uint32_t *c = (uint32_t *)(pg + used); used += 32;
  c[0] = 0x58000090; c[1] = 0x580000b1; c[2] = 0xd61f0220; c[3] = 0xd503201f;   // ldr x16, name; ldr x17, fn; br x17; nop
  *(const char **)(c + 4) = strdup(n); *(void **)(c + 6) = (void *)bench_missing_asm;
  __builtin___clear_cache((char *)c, (char *)c + 32); return c;
}
// BENCH_TRACE=1 (or names joined by "+": eglMakeCurrent+eglSwapBuffers, or a library's name with a colon: "libunity.so:"):
// every call the libraries make to Android functions, with its first arguments and who made it
struct tr { const char *n; void *f; };
extern void bench_trace_asm(void); const char *bench_where(const void *a, char *o, size_t n);
__attribute__((visibility("hidden"))) void bench_trace_c(struct tr *t, uint64_t *x, void *lr) {
  static __thread int in; if (in) return; in = 1; int e = errno; char b[300];
  fprintf(stderr, "call %s(%llx, %llx, %llx, %llx) from %s\n", t->n, (unsigned long long)x[0], (unsigned long long)x[1], (unsigned long long)x[2], (unsigned long long)x[3], bench_where((char *)lr - 4, b, sizeof b)); errno = e; in = 0; }
static void *traced(struct so *s, const char *n, void *f) {
  static const char *w; static int got; if (!got) { w = getenv("BENCH_TRACE"); got = 1; } if (!w || !*w || !f || bench_ours(f)) return f;
  if (strcmp(w, "1")) { size_t l = strlen(s->L.name); const char *p = strstr(w, s->L.name); if (!(p && p[l] == ':')) { l = strlen(n); for (p = w; (p = strstr(p, n)); p += l) if ((p == w || p[-1] == ',' || p[-1] == '+') && (!p[l] || p[l] == ',' || p[l] == '+')) break; if (!p) return f; } }
  static uint8_t *pg; static size_t used = 1 << 18; if (used + 32 > 1 << 18) { pg = mmap(NULL, 1 << 18, PROT_READ | PROT_WRITE | PROT_EXEC, MAP_PRIVATE | MAP_ANONYMOUS, -1, 0); used = 0; }
  struct tr *t = malloc(sizeof *t); t->n = strdup(n); t->f = f; uint32_t *c = (uint32_t *)(pg + used); used += 32;
  c[0] = 0x58000090; c[1] = 0x580000b1; c[2] = 0xd61f0220; c[3] = 0xd503201f; *(void **)(c + 4) = t; *(void **)(c + 6) = (void *)bench_trace_asm; __builtin___clear_cache((char *)c, (char *)c + 32); return c; }
void *bench_gl(const char *n); void *bench_sys(const char *n); void *lx_sys_sym(const char *n);
static void *resolve(struct so *s, const char *n, int weak) {
  // Android's order: the library itself, then its own dependencies breadth first, then whatever else is loaded
  struct so *q[MAXLIBS]; int h = 0, t = 0; char in[MAXLIBS] = { 0 };
  q[t++] = s; in[s - sos] = 1;
  while (h < t) {
    struct so *x = q[h++]; Elf64_Sym *y = own(x, n); if (y) return x->b + y->st_value;
    for (int i = 0; i < x->nneed; i++) { struct so *d = so_named(x->need[i]); if (d && !in[d - sos]) { in[d - sos] = 1; q[t++] = d; } }
  }
  void *p = lx_shim_sym(n); if (!p) p = lx_sys_sym(n); if (p) return p;
  for (int i = 0; i < nso; i++) if (!in[i]) { Elf64_Sym *y = own(&sos[i], n); if (y) return sos[i].b + y->st_value; }
  if (weak) return NULL;
  if (nmissing < 4096) { int k = 0; while (k < nmissing && strcmp(missing_said[k], n)) k++; if (k == nmissing) missing_said[nmissing++] = strdup(n); }
  return missing_stub(n);
}
void *lx_sys_sym(const char *n) { void *p = bench_gl(n); return p ? p : bench_sys(n); }   // lx_dl.c asks this after its own table

// ---------- thread-locals ----------
__attribute__((visibility("hidden"))) char *bench_tls(int m, long off) {
  struct tlsmod *t = &tm_[m]; char *p = pthread_getspecific(t->key);
  if (!p) { p = aligned_alloc(t->align, (t->memsz + t->align - 1) & ~(t->align - 1)); memset(p, 0, t->memsz); memcpy(p, t->img, t->filesz); pthread_setspecific(t->key, p); }
  return p + off;
}
struct desc { int m; int pad; long off; };
__attribute__((visibility("hidden"))) long bench_tlsdesc_c(const struct desc *d) { return bench_tls(d->m, d->off) - (char *)__builtin_thread_pointer(); }
extern void bench_tlsdesc_asm(void);
struct tlsix { unsigned long m, off; };
__attribute__((visibility("default"))) void *lxs___tls_get_addr(struct tlsix *x) { return bench_tls((int)x->m - 1, (long)x->off); }
static long tls_fixed(int m) {   // initial-exec: a fixed place in bench_slots, the same in every thread
  static long used = 64 * 8; struct tlsmod *t = &tm_[m]; long (*off)(void) = (long (*)(void))dlsym(RTLD_DEFAULT, "bench_slots_offset");
  if (!t->fixed) { used = (used + (long)t->align - 1) & ~((long)t->align - 1); t->fixed = (off ? off() : 16) + used; used += t->memsz;
    if (t->filesz) fprintf(stderr, "bench: a library's fixed thread-locals have starting values the bench doesn't set\n");
    if (used > 512 * 8) fprintf(stderr, "bench: out of room for fixed thread-locals\n"); }
  return t->fixed;
}

// ---------- relocations ----------
static void rel1(struct so *s, uint64_t off, uint64_t info, int64_t add) {
  uint64_t *w = (uint64_t *)(s->b + off); uint32_t ty = (uint32_t)info, si = (uint32_t)(info >> 32);
  Elf64_Sym *y = si ? &s->sym[si] : NULL; const char *n = y ? s->str + y->st_name : ""; int weak = y && ELF64_ST_BIND(y->st_info) == STB_WEAK;
#define TARGET() (!y ? (uint8_t *)0 : ELF64_ST_BIND(y->st_info) == STB_LOCAL || (y->st_shndx != SHN_UNDEF && y->st_other & 3) ? s->b + y->st_value : (uint8_t *)resolve(s, n, weak))
  switch (ty) {
    case R_AARCH64_NONE: break;
    case R_AARCH64_RELATIVE: *w = (uint64_t)(s->b + add); break;
    case R_AARCH64_GLOB_DAT: case R_AARCH64_JUMP_SLOT: case R_AARCH64_ABS64: { uint8_t *t = TARGET(); if (ty == R_AARCH64_JUMP_SLOT) t = traced(s, n, t); *w = t || add ? (uint64_t)(t + add) : 0; break; }
    case R_AARCH64_IRELATIVE: *w = ((uint64_t (*)(uint64_t))(s->b + add))(getauxval(AT_HWCAP)); break;
    case R_AARCH64_TLSDESC: { struct desc *d = calloc(1, sizeof *d); d->m = s->tls < 0 ? 0 : s->tls; d->off = add + (y ? (long)y->st_value : 0);
      if (y && y->st_shndx == SHN_UNDEF) for (int i = 0; i < nso; i++) { struct so *x = &sos[i]; if (x->tls < 0) continue;   // another library's variable
        for (size_t j = 1; j < x->nsym; j++) if (x->sym[j].st_shndx != SHN_UNDEF && ELF64_ST_TYPE(x->sym[j].st_info) == STT_TLS && !strcmp(x->str + x->sym[j].st_name, n)) { d->m = x->tls; d->off = add + (long)x->sym[j].st_value; } }
      w[0] = (uint64_t)bench_tlsdesc_asm; w[1] = (uint64_t)d; break; }
    case R_AARCH64_TLS_TPREL: *w = (uint64_t)(tls_fixed(s->tls < 0 ? 0 : s->tls) + (y ? (long)y->st_value : 0) + add); break;
    case R_AARCH64_TLS_DTPMOD: *w = (uint64_t)(s->tls + 1); break;
    case R_AARCH64_TLS_DTPREL: *w = (uint64_t)((y ? (long)y->st_value : 0) + add); break;
    default: { static int k; if (k++ < 10) fprintf(stderr, "bench: %s: relocation type %u not handled\n", s->L.name, ty); }
  }
}
static int64_t sleb(const uint8_t **p) { int64_t v = 0; int sh = 0; uint8_t b; do { b = *(*p)++; v |= (int64_t)(b & 127) << sh; sh += 7; } while (b & 128); if (sh < 64 && (b & 64)) v |= -((int64_t)1 << sh); return v; }
static void relocate(struct so *s) {
  uint64_t rela = 0, relasz = 0, jmp = 0, jmpsz = 0, relr = 0, relrsz = 0, apk = 0, apksz = 0;
  for (Elf64_Dyn *d = s->dyn; d->d_tag != DT_NULL; d++) { uint64_t v = d->d_un.d_val; switch (d->d_tag) {
    case DT_RELA: rela = v; break; case DT_RELASZ: relasz = v; break; case DT_JMPREL: jmp = v; break; case DT_PLTRELSZ: jmpsz = v; break;
    case 36: case 0x6fffe000: relr = v; break; case 35: case 0x6fffe001: relrsz = v; break;
    case 0x60000011: apk = v; break; case 0x60000012: apksz = v; break; } }
  if (relr) { uint64_t *r = (uint64_t *)(s->b + relr), *e = (uint64_t *)(s->b + relr + relrsz), *w = NULL;
    for (; r < e; r++) { if (!(*r & 1)) { w = (uint64_t *)(s->b + *r); *w += (uint64_t)s->b; w++; }
      else { uint64_t m = *r >> 1; for (int i = 0; m; i++, m >>= 1) if (m & 1) w[i] += (uint64_t)s->b; w += 63; } } }
  if (apk) { const uint8_t *p = s->b + apk; (void)apksz;
    if (!memcmp(p, "APS2", 4)) { p += 4; int64_t n = sleb(&p), off = sleb(&p), add = 0, info = 0;
      while (n > 0) { int64_t gs = sleb(&p), gf = sleb(&p), gd = 0; if (gf & 2) gd = sleb(&p); if (gf & 1) info = sleb(&p);
        if ((gf & 4) && (gf & 8)) add += sleb(&p); else if (!(gf & 8)) add = 0;
        for (int64_t i = 0; i < gs; i++) { off += (gf & 2) ? gd : sleb(&p); if (!(gf & 1)) info = sleb(&p); if ((gf & 8) && !(gf & 4)) add += sleb(&p);
          rel1(s, (uint64_t)off, (uint64_t)info, (gf & 8) ? add : 0); }
        n -= gs; } } }
  Elf64_Rela *a = (Elf64_Rela *)(s->b + rela); for (uint64_t i = 0; rela && i < relasz / sizeof *a; i++) rel1(s, a[i].r_offset, a[i].r_info, a[i].r_addend);
  a = (Elf64_Rela *)(s->b + jmp); for (uint64_t i = 0; jmp && i < jmpsz / sizeof *a; i++) rel1(s, a[i].r_offset, a[i].r_info, a[i].r_addend);
}
static void protect(struct so *s) {
  uint64_t init = 0, arr = 0, arrsz = 0;
  for (Elf64_Dyn *d = s->dyn; d->d_tag != DT_NULL; d++) { if (d->d_tag == DT_INIT) init = d->d_un.d_ptr; if (d->d_tag == DT_INIT_ARRAY) arr = d->d_un.d_ptr; if (d->d_tag == DT_INIT_ARRAYSZ) arrsz = d->d_un.d_val; }
  void (**v)(int, char **, char **) = calloc(arrsz / 8 + 2, 8); long n = 0;
  if (init) v[n++] = (void (*)(int, char **, char **))(s->b + init);
  for (uint64_t i = 0; arr && i < arrsz / 8; i++) { uint64_t p = ((uint64_t *)(s->b + arr))[i]; if (p && p != ~0UL) v[n++] = (void (*)(int, char **, char **))p; }
  s->L.inits = v; s->L.ninits = n;
  for (int i = 0; i < s->eh.e_phnum; i++) { Elf64_Phdr *p = &s->ph[i]; if (p->p_type != PT_LOAD || !(p->p_flags & PF_X)) continue;
    uint64_t lo = p->p_vaddr & ~4095UL, hi = (p->p_vaddr + p->p_memsz + 4095) & ~4095UL;
    __builtin___clear_cache((char *)s->b + lo, (char *)s->b + hi);
    if (mprotect(s->b + lo, hi - lo, PROT_READ | PROT_EXEC)) die(s->L.name, "couldn't make its code runnable"); }
}
static void place(struct so *s) {   // dependencies first, as Android runs constructors
  if (s->placed) return; s->placed = 1;
  for (int i = 0; i < s->nneed; i++) { struct so *d = so_named(s->need[i]); if (d) place(d); }
  bench_libs.lib[bench_libs.n++] = &s->L;
}
// load every library named in files[0..n): 0, or how many couldn't be loaded
int bench_load(const char **files, int n) {
  int bad = 0;
  for (int i = 0; i < n && nso < MAXLIBS; i++) { memset(&sos[nso], 0, sizeof sos[nso]); if (map_one(&sos[nso], files[i])) bad++; else nso++; }
  for (int i = 0; i < nso; i++) place(&sos[i]);
  for (int i = 0; i < nso; i++) relocate(&sos[i]);
  for (int i = 0; i < nso; i++) protect(&sos[i]);
  fprintf(stderr, "bench: %d of the app's libraries in memory\n", nso);
  if (nmissing) { fprintf(stderr, "bench: %d Android functions they import aren't there:", nmissing); for (int i = 0; i < nmissing && i < 60; i++) fprintf(stderr, " %s", missing_said[i]); fprintf(stderr, "\n"); }
  return bad;
}
// "libunity.so+0x1234" for an address in an app library, else the Linux library and symbol
const char *bench_where(const void *a, char *o, size_t n) {
  for (int i = 0; i < nso; i++) if ((uint8_t *)a >= sos[i].b && (uint8_t *)a < sos[i].b + sos[i].span) {
    struct so *s = &sos[i]; long best = -1; for (long j = 0; j < s->L.nexps; j++) if (s->L.exps[j].addr <= a && (best < 0 || s->L.exps[j].addr > s->L.exps[best].addr)) best = j;
    int k = snprintf(o, n, "%s+0x%lx", s->L.name, (long)((uint8_t *)a - s->b));
    if (best >= 0 && (char *)a - (char *)s->L.exps[best].addr < 0x4000) snprintf(o + k, n - k, " (%s+0x%lx)", s->L.exps[best].name, (long)((char *)a - (char *)s->L.exps[best].addr));
    return o; }
  Dl_info d; if (dladdr(a, &d) && d.dli_fname) { const char *b = strrchr(d.dli_fname, '/'); snprintf(o, n, "%s in %s", d.dli_sname ? d.dli_sname : "?", b ? b + 1 : d.dli_fname); return o; }
  snprintf(o, n, "%p", a); return o;
}
int bench_ours(const void *a) { for (int i = 0; i < nso; i++) if ((uint8_t *)a >= sos[i].b && (uint8_t *)a < sos[i].b + sos[i].span) return 1; return 0; }
