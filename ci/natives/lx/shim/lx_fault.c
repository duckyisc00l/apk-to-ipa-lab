// lx shim: crash and exit reports for translated code. MobiVM owns SIGSEGV/SIGBUS (its null-pointer checks), so this
// handler sits in front of it and passes every fault on, except one whose program counter is inside a translated
// library: that one is written to the log as library + offset, with the return addresses found by following the frame
// pointers, before the default action makes the usual crash report. An exit() from the app is logged too, so a game
// that quits on purpose is told apart from one that dies.
#ifndef _GNU_SOURCE
#define _GNU_SOURCE   /* Dl_info on Linux, for the syntax check; Darwin has it anyway */
#endif
#include "lx_shim.h"
#include <signal.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdint.h>
#include <unistd.h>
#include <dlfcn.h>
#include <pthread.h>

struct lx_lib { const char *name; long ninits; void (**inits)(int, char **, char **); long nexps; void *exps; char *text; char *data; };
extern struct { long n; struct lx_lib *lib[]; } __lx_libs __asm__("___lx_libs");

static const char *base(const char *p) { const char *b = strrchr(p, '/'); return b ? b + 1 : p; }
// all translated libraries sit in one binary, so one library's text..data range can take in the next library's text:
// the library is the one whose text starts closest below the address
static struct lx_lib *lib_at(uintptr_t a) {
  struct lx_lib *best = NULL;
  for (long i = 0; i < __lx_libs.n; i++) { struct lx_lib *L = __lx_libs.lib[i];
    if (a >= (uintptr_t)L->text && a < (uintptr_t)L->data && (!best || L->text > best->text)) best = L; }
  return best;
}
static void say(const char *s) { write(2, s, strlen(s)); }
static void where(const char *what, uintptr_t a) {
  char b[256]; struct lx_lib *L = lib_at(a);
  if (L) snprintf(b, sizeof b, "lx:   %s %s+0x%lx\n", what, base(L->name), (unsigned long)(a - (uintptr_t)L->text));
  else {   // name the iOS-side function (a shim, the runtime or a system library): dladdr isn't signal-safe, but this
           // handler only runs on the way to a crash
    Dl_info d; memset(&d, 0, sizeof d);
    if (dladdr((void *)a, &d) && d.dli_fname)
      snprintf(b, sizeof b, "lx:   %s 0x%lx (not translated code: %s+0x%lx in %s)\n", what, (unsigned long)a,
               d.dli_sname ? d.dli_sname : "?", (unsigned long)(a - (uintptr_t)(d.dli_saddr ? d.dli_saddr : d.dli_fbase)), base(d.dli_fname));
    else snprintf(b, sizeof b, "lx:   %s 0x%lx (not translated code)\n", what, (unsigned long)a);
  }
  say(b);
}

// a thread's calls, read from the frame-pointer chain (translated Android code and Apple's keep one): for a wait that
// never ends, which a thread sample can't name because the translated code has no symbols (Unity, Dec 22)
void lx_backtrace(const char *why) {
  char b[160]; snprintf(b, sizeof b, "lx: %s; thread %p calls:\n", why, (void *)pthread_self()); say(b);
  uintptr_t lo = (uintptr_t)pthread_get_stackaddr_np(pthread_self()) - pthread_get_stacksize_np(pthread_self());
  uintptr_t hi = (uintptr_t)pthread_get_stackaddr_np(pthread_self());
  uintptr_t fp = (uintptr_t)__builtin_frame_address(0);
  for (int i = 0; i < 24 && fp >= lo && fp + 16 <= hi && !(fp & 7); i++) {
    uintptr_t next = ((uintptr_t *)fp)[0], lr = ((uintptr_t *)fp)[1] & 0x0000000fffffffffULL;
    if (lr) where("at", lr);
    if (next <= fp) break;
    fp = next;
  }
  // code built without frame pointers breaks that chain: also name the return addresses into translated code that sit
  // on the stack (a word whose instruction before it is a call), nearest first
  uintptr_t sp = (uintptr_t)__builtin_frame_address(0); int shown = 0;
  for (uintptr_t p = sp; p + 8 <= hi && p < sp + 16384 && shown < 24; p += 8) {
    uintptr_t v = *(uintptr_t *)p & 0x0000000fffffffffULL;
    if ((v & 3) || !lib_at(v)) continue;
    uint32_t insn = *(uint32_t *)(v - 4);
    if ((insn & 0xFC000000u) == 0x94000000u || (insn & 0xFFFFFC1Fu) == 0xD63F0000u) { where("stack", v); shown++; }
  }
}

static struct sigaction prev[32];
static const int sigs[] = { SIGSEGV, SIGBUS, SIGILL, SIGFPE, SIGTRAP, SIGABRT };

// a 32-bit app's code (ci/natives/a32) runs outside the translated libraries above, so its faults went on to MobiVM
// unnamed and the app was just gone (Flappy Bird's SIGBUS in the Simulator, Dec 25): the a32 runtime names the place
// (weak definitions that ci/natives/a32's strong ones replace in a 32-bit app; a weak reference fails a Mach-O link)
__attribute__((weak)) int a32_describe_thread(const void *pc, const unsigned long long *regs, char *out, size_t n) { (void)pc; (void)regs; (void)out; (void)n; return 0; }
__attribute__((weak)) uint8_t *a32_window_base(void) { return NULL; }
static void fault(int sig, siginfo_t *si, void *ucv) {
  if (sig == SIGABRT) say("lx: abort() was called\n");
#if defined(__arm64__) || defined(__aarch64__)
  ucontext_t *uc = (ucontext_t *)ucv;
#ifdef __darwin_arm_thread_state64_get_pc
  uintptr_t pc = (uintptr_t)__darwin_arm_thread_state64_get_pc(uc->uc_mcontext->__ss), lr = (uintptr_t)__darwin_arm_thread_state64_get_lr(uc->uc_mcontext->__ss),
            fp = (uintptr_t)__darwin_arm_thread_state64_get_fp(uc->uc_mcontext->__ss);
#else
  uintptr_t pc = (uintptr_t)uc->uc_mcontext->__ss.__pc, lr = (uintptr_t)uc->uc_mcontext->__ss.__lr, fp = (uintptr_t)uc->uc_mcontext->__ss.__fp;
#endif
  if (sig != SIGABRT) {
    static int told32;
    char d[1100]; int w = told32 < 4 ? a32_describe_thread((const void *)pc, (const unsigned long long *)uc->uc_mcontext->__ss.__x, d, sizeof d) : 0;
    if (w) {
      told32++;
      uintptr_t fa = (uintptr_t)(si ? si->si_addr : 0), wb = (uintptr_t)a32_window_base();
      char b[1300];
      if (wb && fa >= wb && fa - wb < (1ull << 32))
        snprintf(b, sizeof b, "lx: signal %d in a 32-bit app, guest address %#lx; %s\n", sig, (unsigned long)(fa - wb), d);
      else snprintf(b, sizeof b, "lx: signal %d in a 32-bit app, host address %p (guest window at %p); %s\n", sig, (void *)fa, (void *)wb, d);
      say(b); where("host pc", pc); where("host lr", lr);
    }
  }
  if (lib_at(pc)) {
    char b[160]; snprintf(b, sizeof b, "lx: signal %d in translated code, address %p\n", sig, si ? si->si_addr : NULL); say(b);
    where("at", pc); where("called from", lr);
    for (int i = 0; i < 24 && fp && !(fp & 7); i++) {
      uintptr_t next = ((uintptr_t *)fp)[0], ret = ((uintptr_t *)fp)[1];
      if (ret) where("from", ret);
      if (next <= fp) break; fp = next;
    }
    sigaction(sig, &(struct sigaction){ .sa_handler = SIG_DFL }, NULL);   // returning re-runs the faulting instruction
    return;
  }
  // not in translated code, but called from it (a shim, libc, GL, or Java reached through JNI): say so, then pass it on
  // as usual (MobiVM may turn it into a Java exception). Only the first few, so a game's caught exceptions don't flood.
  static int told;
  if (told < 4) {
    uintptr_t f = fp, hit = 0;
    for (int i = 0; i < 32 && f && !(f & 7); i++) {
      uintptr_t next = ((uintptr_t *)f)[0], ret = ((uintptr_t *)f)[1];
      if (lib_at(ret)) { hit = ret; break; }
      if (next <= f) break; f = next;
    }
    if (hit || lib_at(lr)) {
      told++;
      char b[200]; snprintf(b, sizeof b, "lx: signal %d outside translated code, address %p, with translated code below it on the stack\n", sig, si ? si->si_addr : NULL); say(b);
      where("at", pc); where("called from", lr);
      for (int i = 0; i < 24 && fp && !(fp & 7); i++) {
        uintptr_t next = ((uintptr_t *)fp)[0], ret = ((uintptr_t *)fp)[1];
        if (ret) where("from", ret);
        if (next <= fp) break; fp = next;
      }
    }
  }
#endif
  struct sigaction *p = &prev[sig];
  if (p->sa_flags & SA_SIGINFO) { if (p->sa_sigaction) { p->sa_sigaction(sig, si, ucv); return; } }
  else if (p->sa_handler == SIG_IGN) return;
  else if (p->sa_handler != SIG_DFL && p->sa_handler) { p->sa_handler(sig); return; }
  sigaction(sig, &(struct sigaction){ .sa_handler = SIG_DFL }, NULL);
}

static void at_exit(void) { say("lx: the app is exiting (exit() was called)\n"); }

void lx_fault_install(void) {
  static int done; if (done) return; done = 1;
  atexit(at_exit);
  for (size_t i = 0; i < sizeof sigs / sizeof *sigs; i++) {
    struct sigaction a; memset(&a, 0, sizeof a);
    sigaction(sigs[i], NULL, &prev[sigs[i]]);
    a.sa_sigaction = fault; a.sa_flags = SA_SIGINFO | SA_ONSTACK | (prev[sigs[i]].sa_flags & SA_NODEFER);
    a.sa_mask = prev[sigs[i]].sa_mask;
    sigaction(sigs[i], &a, NULL);
  }
}
