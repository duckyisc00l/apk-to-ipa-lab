#include <stdint.h>
struct a32ctx { uint8_t *window; uint32_t sp, pad; uint32_t tp, pad2; uint32_t fpscr_flags, fpscr_ctrl; };
uint64_t a32_call(struct a32ctx *c, uint32_t pc, uint32_t r0, uint32_t r1, uint32_t r2, uint32_t r3);
int a32_init(uint8_t *window);
uint32_t a32_sym(const char *name);
