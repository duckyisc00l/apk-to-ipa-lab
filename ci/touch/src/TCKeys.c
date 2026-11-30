#include "TCKeys.h"
#include <string.h>
#include <stdio.h>
#include <strings.h>
#include <ctype.h>

typedef struct { const char *code, *key; int vk, sc; } Row;
static const Row ROWS[] = {
    {"ArrowUp","ArrowUp",38,82},{"ArrowDown","ArrowDown",40,81},{"ArrowLeft","ArrowLeft",37,80},{"ArrowRight","ArrowRight",39,79},
    {"Space"," ",32,44},{"Enter","Enter",13,40},{"Escape","Escape",27,41},{"Tab","Tab",9,43},{"Backspace","Backspace",8,42},
    {"ShiftLeft","Shift",16,225},{"ShiftRight","Shift",16,229},{"ControlLeft","Control",17,224},{"ControlRight","Control",17,228},
    {"AltLeft","Alt",18,226},{"AltRight","Alt",18,230},
    {"Delete","Delete",46,76},{"Insert","Insert",45,73},{"Home","Home",36,74},{"End","End",35,77},{"PageUp","PageUp",33,75},{"PageDown","PageDown",34,78},
    {"Comma",",",188,54},{"Period",".",190,55},{"Slash","/",191,56},{"Semicolon",";",186,51},{"Quote","'",222,52},
    {"BracketLeft","[",219,47},{"BracketRight","]",221,48},{"Backslash","\\",220,49},{"Minus","-",189,45},{"Equal","=",187,46},{"Backquote","`",192,53},
};
// loose spellings
static const struct { const char *alias, *code; } ALIASES[] = {
    {"up","ArrowUp"},{"down","ArrowDown"},{"left","ArrowLeft"},{"right","ArrowRight"},{"space","Space"},{"spacebar","Space"},
    {"enter","Enter"},{"return","Enter"},{"esc","Escape"},{"escape","Escape"},{"tab","Tab"},{"backspace","Backspace"},
    {"shift","ShiftLeft"},{"ctrl","ControlLeft"},{"control","ControlLeft"},{"alt","AltLeft"},{"del","Delete"},
};

static TCKeyInfo make(const char *code, const char *key, int vk, int sc) {
    TCKeyInfo k; memset(&k, 0, sizeof k);
    k.ok = true; snprintf(k.code, sizeof k.code, "%s", code); snprintf(k.key, sizeof k.key, "%s", key);
    k.keyCode = vk; k.scancode = sc; return k;
}

TCKeyInfo TCKeyLookup(const char *name) {
    TCKeyInfo bad; memset(&bad, 0, sizeof bad);
    if (!name || !*name) return bad;
    char c[32]; snprintf(c, sizeof c, "%s", name);
    for (size_t i = 0; i < sizeof ROWS / sizeof ROWS[0]; i++) if (!strcasecmp(c, ROWS[i].code)) return make(ROWS[i].code, ROWS[i].key, ROWS[i].vk, ROWS[i].sc);
    for (size_t i = 0; i < sizeof ALIASES / sizeof ALIASES[0]; i++) if (!strcasecmp(c, ALIASES[i].alias)) return TCKeyLookup(ALIASES[i].code);
    char code[16], key[2] = {0, 0};
    // KeyA..KeyZ or a single letter
    int ch = 0;
    if (strlen(c) == 1 && isalpha((unsigned char)c[0])) ch = toupper((unsigned char)c[0]);
    else if (strlen(c) == 4 && !strncasecmp(c, "Key", 3) && isalpha((unsigned char)c[3])) ch = toupper((unsigned char)c[3]);
    if (ch) { snprintf(code, sizeof code, "Key%c", ch); key[0] = (char)tolower(ch); return make(code, key, ch, 4 + (ch - 'A')); }
    // Digit0..9 or a single digit
    int d = -1;
    if (strlen(c) == 1 && isdigit((unsigned char)c[0])) d = c[0] - '0';
    else if (strlen(c) == 6 && !strncasecmp(c, "Digit", 5) && isdigit((unsigned char)c[5])) d = c[5] - '0';
    if (d >= 0) { snprintf(code, sizeof code, "Digit%d", d); key[0] = (char)('0' + d); return make(code, key, 48 + d, d == 0 ? 39 : 29 + d); }
    // F1..F12
    int f = 0;
    if ((c[0] == 'F' || c[0] == 'f') && sscanf(c + 1, "%d", &f) == 1 && f >= 1 && f <= 12) {
        snprintf(code, sizeof code, "F%d", f); return make(code, code, 111 + f, 57 + f);
    }
    // Numpad0..9
    if (!strncasecmp(c, "Numpad", 6) && strlen(c) == 7 && isdigit((unsigned char)c[6])) {
        d = c[6] - '0'; snprintf(code, sizeof code, "Numpad%d", d); key[0] = (char)('0' + d);
        return make(code, key, 96 + d, d == 0 ? 98 : 88 + d);
    }
    return bad;
}
