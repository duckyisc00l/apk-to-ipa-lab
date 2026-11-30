// Key names used everywhere in the touch template. A name is a DOM "code": ArrowUp, KeyZ, Space, Enter, ShiftLeft ...
// (loose spellings are accepted too: "up", "z", "shift", "esc", "a"). One lookup gives what each engine needs.
#ifndef TCKEYS_H
#define TCKEYS_H
#include <stdbool.h>
#ifdef __cplusplus
extern "C" {
#endif

typedef struct TCKeyInfo {
    bool ok;            // false: unknown name
    char code[16];      // DOM KeyboardEvent.code, e.g. "ArrowUp", "KeyW", "Space"
    char key[16];       // DOM KeyboardEvent.key, e.g. "ArrowUp", "w", " "
    int  keyCode;       // DOM keyCode = Windows VK = GameMaker vk_* (left 37, up 38, right 39, down 40, space 32, enter 13)
    int  scancode;      // USB HID usage = SDL2/SDL3 scancode (SDL_SCANCODE_*)
} TCKeyInfo;

TCKeyInfo TCKeyLookup(const char *name);

#ifdef __cplusplus
}
#endif
#endif
