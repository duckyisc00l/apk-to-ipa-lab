#include "../src/TCKeys.h"
#include <stdio.h>
#include <string.h>
static int fails;
#define T(name, V, S, C) do { TCKeyInfo k = TCKeyLookup(name); if (!k.ok || k.keyCode != (V) || k.scancode != (S) || strcmp(k.code, C)) { printf("FAIL %s -> ok=%d vk=%d sc=%d code=%s\n", name, k.ok, k.keyCode, k.scancode, k.code); fails++; } } while (0)
int main(void) {
    T("ArrowUp",38,82,"ArrowUp"); T("left",37,80,"ArrowLeft"); T("Space",32,44,"Space"); T("enter",13,40,"Enter");
    T("shift",16,225,"ShiftLeft"); T("KeyW",87,26,"KeyW"); T("z",90,29,"KeyZ"); T("a",65,4,"KeyA");
    T("1",49,30,"Digit1"); T("0",48,39,"Digit0"); T("F5",116,62,"F5"); T("esc",27,41,"Escape"); T("Numpad5",101,93,"Numpad5");
    if (TCKeyLookup("nonsense").ok) { puts("FAIL nonsense"); fails++; }
    if (TCKeyLookup(NULL).ok) { puts("FAIL null"); fails++; }
    puts(fails ? "FAILED" : "all key lookups ok"); return fails != 0;
}
