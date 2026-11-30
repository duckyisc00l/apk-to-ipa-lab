"""Runner additions found on a PC GameMaker game (PrimaryIncidentRPG, GM 2022.9 with the Scribble text library).
Usage: python3 -I ci/gamemaker/fix_pc_builtins.py <engine dir>
Butterscotch ad34ff4 lacked these built-in functions; Scribble stopped the game (show_error -> exit 1) without them:
 buffer_peek / buffer_poke (read or write at an offset without moving the buffer position), weak_ref_create /
 weak_ref_alive (stand-in: the reference is always alive, so Scribble's garbage collector never frees early),
 date_time_string, script_exists, show_message (logs), ptr, instanceof (undefined)."""
import pathlib, sys
bi = pathlib.Path(sys.argv[1]) / "src" / "vm_builtins.c"
t = bi.read_text()
anchor = "static RValue builtin_date_datetime_string("
reg = '    VM_registerBuiltin(ctx, "date_datetime_string", builtin_date_datetime_string);\n'
if t.count(anchor) != 1 or t.count(reg) != 1: sys.exit("fix_pc_builtins: anchor not found exactly once")
code = r'''
// ---- PC route additions (ci/gamemaker/fix_pc_builtins.py) ----
static RValue builtin_buffer_peek(VMContext* ctx, RValue* args, int32_t argCount) {
    REQUIRE_ARGC_AT_LEAST("buffer_peek", 3, RValue_makeReal(0.0));
    GmlBuffer* buf = gmlBufferGet(ctx->runner, RValue_toInt32(args[0]));
    if (buf == nullptr) return RValue_makeReal(0.0);
    int32_t savedPos = buf->position;
    buf->position = RValue_toInt32(args[1]);
    RValue a[2] = { args[0], args[2] };
    RValue r = builtin_buffer_read(ctx, a, 2);
    buf->position = savedPos;
    return r;
}
static RValue builtin_buffer_poke(VMContext* ctx, RValue* args, int32_t argCount) {
    REQUIRE_ARGC_AT_LEAST("buffer_poke", 4, RValue_makeUndefined());
    GmlBuffer* buf = gmlBufferGet(ctx->runner, RValue_toInt32(args[0]));
    if (buf == nullptr) return RValue_makeUndefined();
    int32_t savedPos = buf->position;
    int32_t savedUsed = buf->usedSize;
    buf->position = RValue_toInt32(args[1]);
    RValue a[3] = { args[0], args[2], args[3] };
    builtin_buffer_write(ctx, a, 3);
    buf->position = savedPos;
    buf->usedSize = savedUsed;
    return RValue_makeUndefined();
}
static RValue builtin_weak_ref_create(MAYBE_UNUSED VMContext* ctx, RValue* args, int32_t argCount) {
    REQUIRE_ARGC_AT_LEAST("weak_ref_create", 1, RValue_makeUndefined());
    return RValue_makeIndependent(args[0]);
}
static RValue builtin_weak_ref_alive(MAYBE_UNUSED VMContext* ctx, RValue* args, int32_t argCount) {
    REQUIRE_ARGC_AT_LEAST("weak_ref_alive", 1, RValue_makeBool(false));
    return RValue_makeBool(args[0].type != RVALUE_UNDEFINED);
}
static RValue builtin_script_exists(MAYBE_UNUSED VMContext* ctx, RValue* args, int32_t argCount) {
    REQUIRE_ARGC_AT_LEAST("script_exists", 1, RValue_makeBool(false));
    return RValue_makeBool(RValue_toInt32(args[0]) >= 100000);
}
static RValue builtin_show_message(MAYBE_UNUSED VMContext* ctx, RValue* args, int32_t argCount) {
    REQUIRE_ARGC_AT_LEAST("show_message", 1, RValue_makeUndefined());
    char* s = RValue_toString(args[0], ctx->runner->dataWin);
    logWarn("show_message: %s\n", s);
    free(s);
    return RValue_makeUndefined();
}
static RValue builtin_ptr(MAYBE_UNUSED VMContext* ctx, RValue* args, int32_t argCount) {
    REQUIRE_ARGC_AT_LEAST("ptr", 1, RValue_makeUndefined());
    return RValue_makeIndependent(args[0]);
}
static RValue builtin_instanceof(MAYBE_UNUSED VMContext* ctx, MAYBE_UNUSED RValue* args, MAYBE_UNUSED int32_t argCount) {
    return RValue_makeUndefined();
}
static RValue builtin_date_time_string(VMContext* ctx, RValue* args, int32_t argCount) {
    REQUIRE_ARGC_AT_LEAST("date_time_string", 1, RValue_makeUndefined());
    struct tm parts;
    if (!dateGetParts(ctx, args[0], &parts)) return RValue_makeString("");
    char out[64];
    snprintf(out, sizeof(out), "%02d:%02d:%02d", parts.tm_hour, parts.tm_min, parts.tm_sec);
    return RValue_makeOwnedString(safeStrdup(out));
}
// ---- end PC route additions ----

'''
regs = ''.join(f'    VM_registerBuiltin(ctx, "{n}", builtin_{f});\n' for n, f in [
    ("buffer_peek","buffer_peek"),("buffer_poke","buffer_poke"),("weak_ref_create","weak_ref_create"),("weak_ref_alive","weak_ref_alive"),
    ("script_exists","script_exists"),("show_message","show_message"),("ptr","ptr"),("instanceof","instanceof"),("date_time_string","date_time_string")])
t = t.replace(anchor, code + anchor).replace(reg, reg + regs)

# ---- round 2: Scribble reads every glyph of a normal (non-sprite) font from font_get_info(font).glyphs
old = "    RValue glyphsVal = RValue_makeStructAndIncRef(glyphs);"
new = """    if (!font->isSpriteFont) {   // PC route: GameMaker gives each glyph's x, y, w, h, shift, offset here; Scribble needs them
        repeat(font->glyphCount, glyphIndex) {
            FontGlyph* g = &font->glyphs[glyphIndex];
            char key[8];
            int32_t klen = TextUtils_utf8EncodeCodepoint(g->character, key);
            key[klen] = '\\0';
            Instance* e = Runner_createStruct(ctx->runner);
            VM_structSetAndFreeVal(ctx, e, "char", RValue_makeInt32((int32_t) g->character), -1);
            VM_structSetAndFreeVal(ctx, e, "x", RValue_makeInt32(g->sourceX), -1);
            VM_structSetAndFreeVal(ctx, e, "y", RValue_makeInt32(g->sourceY), -1);
            VM_structSetAndFreeVal(ctx, e, "w", RValue_makeInt32(g->sourceWidth), -1);
            VM_structSetAndFreeVal(ctx, e, "h", RValue_makeInt32(g->sourceHeight), -1);
            VM_structSetAndFreeVal(ctx, e, "shift", RValue_makeInt32(g->shift), -1);
            VM_structSetAndFreeVal(ctx, e, "offset", RValue_makeInt32(g->offset), -1);
            RValue ev = RValue_makeStructAndIncRef(e);
            VM_structSetAndFreeVal(ctx, glyphs, key, ev, -1);
        }
    }
    RValue glyphsVal = RValue_makeStructAndIncRef(glyphs);"""
if t.count(old) != 1: sys.exit("fix_pc_builtins: font_get_info anchor")
t = t.replace(old, new)
# 64-bit buffer values (Scribble writes buffer_u64)
for fn, what in (("write", "buffer_write"), ("read", "buffer_read")):
    pass
oldw = '        default:\n            logWarn("buffer_write: unsupported data type %d\\n", dataType);'
neww = """        case GML_BUFTYPE_U64: {   // PC route: stored as 8 bytes (low word, high word 0)
            uint32_t lo = (uint32_t) (uint64_t) RValue_toReal(args[2]);
            gmlBufferEnsureSize(buf, buf->position + 8);
            if (buf->position + 8 <= buf->size) {
                BinaryUtils_writeUint32(buf->data + buf->position, lo);
                BinaryUtils_writeUint32(buf->data + buf->position + 4, 0);
            }
            buf->position += 8;
            break;
        }
""" + oldw
if t.count(oldw) != 1: sys.exit("fix_pc_builtins: buffer_write anchor %d" % t.count(oldw))
t = t.replace(oldw, neww)
oldr = '        default:\n            logWarn("buffer_read: unsupported data type %d\\n", dataType);'
newr = """        case GML_BUFTYPE_U64: {
            if (buf->position + 8 <= buf->size) result = RValue_makeReal((GMLReal) BinaryUtils_readUint32(buf->data + buf->position));
            buf->position += 8;
            break;
        }
""" + oldr
if t.count(oldr) != 1: sys.exit("fix_pc_builtins: buffer_read anchor %d" % t.count(oldr))
t = t.replace(oldr, newr)

# ---- ds_grid region functions (Scribble's glyph grids)
grid = r'''
static void gridRegionBounds(DsGrid* g, RValue* a, int32_t* x1, int32_t* y1, int32_t* x2, int32_t* y2) {
    int32_t ax = RValue_toInt32(a[0]), ay = RValue_toInt32(a[1]), bx = RValue_toInt32(a[2]), by = RValue_toInt32(a[3]);
    *x1 = ax < bx ? ax : bx; *x2 = ax < bx ? bx : ax; *y1 = ay < by ? ay : by; *y2 = ay < by ? by : ay;
    if (*x1 < 0) *x1 = 0; if (*y1 < 0) *y1 = 0; if (*x2 >= g->width) *x2 = g->width - 1; if (*y2 >= g->height) *y2 = g->height - 1;
}
static RValue builtin_ds_grid_set_region(VMContext* ctx, RValue* args, int32_t argCount) {
    REQUIRE_ARGC_AT_LEAST("ds_grid_set_region", 6, RValue_makeUndefined());
    DsGrid* g = dsGridGet(ctx->runner, RValue_toInt32(args[0])); if (g == nullptr) return RValue_makeUndefined();
    int32_t x1, y1, x2, y2; gridRegionBounds(g, args + 1, &x1, &y1, &x2, &y2);
    for (int32_t y = y1; y <= y2; y++) for (int32_t x = x1; x <= x2; x++) { RValue* s = &g->items[x + y * g->width]; RValue nv = RValue_makeIndependent(args[5]); RValue_free(s); *s = nv; }
    return RValue_makeUndefined();
}
static RValue builtin_ds_grid_clear(VMContext* ctx, RValue* args, int32_t argCount) {
    REQUIRE_ARGC_AT_LEAST("ds_grid_clear", 2, RValue_makeUndefined());
    DsGrid* g = dsGridGet(ctx->runner, RValue_toInt32(args[0])); if (g == nullptr) return RValue_makeUndefined();
    for (int32_t i = 0; i < g->width * g->height; i++) { RValue nv = RValue_makeIndependent(args[1]); RValue_free(&g->items[i]); g->items[i] = nv; }
    return RValue_makeUndefined();
}
static RValue gridArith(VMContext* ctx, RValue* args, int32_t argCount, bool mul) {
    if (argCount < 6) return RValue_makeUndefined();
    DsGrid* g = dsGridGet(ctx->runner, RValue_toInt32(args[0])); if (g == nullptr) return RValue_makeUndefined();
    int32_t x1, y1, x2, y2; gridRegionBounds(g, args + 1, &x1, &y1, &x2, &y2); GMLReal v = RValue_toReal(args[5]);
    for (int32_t y = y1; y <= y2; y++) for (int32_t x = x1; x <= x2; x++) { RValue* s = &g->items[x + y * g->width]; GMLReal c = RValue_toReal(*s); RValue_free(s); *s = RValue_makeReal(mul ? c * v : c + v); }
    return RValue_makeUndefined();
}
static RValue builtin_ds_grid_add_region(VMContext* ctx, RValue* args, int32_t argCount) { return gridArith(ctx, args, argCount, false); }
static RValue builtin_ds_grid_multiply_region(VMContext* ctx, RValue* args, int32_t argCount) { return gridArith(ctx, args, argCount, true); }
static RValue gridMinMax(VMContext* ctx, RValue* args, int32_t argCount, bool wantMax) {
    if (argCount < 5) return RValue_makeReal(0);
    DsGrid* g = dsGridGet(ctx->runner, RValue_toInt32(args[0])); if (g == nullptr) return RValue_makeReal(0);
    int32_t x1, y1, x2, y2; gridRegionBounds(g, args + 1, &x1, &y1, &x2, &y2); bool first = true; GMLReal best = 0;
    for (int32_t y = y1; y <= y2; y++) for (int32_t x = x1; x <= x2; x++) { GMLReal c = RValue_toReal(g->items[x + y * g->width]); if (first || (wantMax ? c > best : c < best)) { best = c; first = false; } }
    return RValue_makeReal(best);
}
static RValue builtin_ds_grid_get_max(VMContext* ctx, RValue* args, int32_t argCount) { return gridMinMax(ctx, args, argCount, true); }
static RValue builtin_ds_grid_get_min(VMContext* ctx, RValue* args, int32_t argCount) { return gridMinMax(ctx, args, argCount, false); }
static RValue gridFromGrid(VMContext* ctx, RValue* args, int32_t argCount, bool add) {   // (dest, src, x1, y1, x2, y2, xpos, ypos)
    if (argCount < 8) return RValue_makeUndefined();
    DsGrid* d = dsGridGet(ctx->runner, RValue_toInt32(args[0])); DsGrid* s = dsGridGet(ctx->runner, RValue_toInt32(args[1]));
    if (d == nullptr || s == nullptr) return RValue_makeUndefined();
    int32_t x1, y1, x2, y2; gridRegionBounds(s, args + 2, &x1, &y1, &x2, &y2); int32_t px = RValue_toInt32(args[6]), py = RValue_toInt32(args[7]);
    for (int32_t y = y1; y <= y2; y++) for (int32_t x = x1; x <= x2; x++) {
        int32_t dx = px + (x - x1), dy = py + (y - y1); if (dx < 0 || dy < 0 || dx >= d->width || dy >= d->height) continue;
        RValue* slot = &d->items[dx + dy * d->width]; RValue sv = s->items[x + y * s->width];
        RValue nv = add ? RValue_makeReal(RValue_toReal(*slot) + RValue_toReal(sv)) : RValue_makeIndependent(sv); RValue_free(slot); *slot = nv; }
    return RValue_makeUndefined();
}
static RValue builtin_ds_grid_set_grid_region(VMContext* ctx, RValue* args, int32_t argCount) { return gridFromGrid(ctx, args, argCount, false); }
static RValue builtin_ds_grid_add_grid_region(VMContext* ctx, RValue* args, int32_t argCount) { return gridFromGrid(ctx, args, argCount, true); }
'''
t = t.replace("// ---- end PC route additions ----", grid + "// ---- end PC route additions ----")
regs2 = ''.join(f'    VM_registerBuiltin(ctx, "{n}", builtin_{n});\n' for n in ["ds_grid_set_region","ds_grid_clear","ds_grid_add_region","ds_grid_multiply_region","ds_grid_get_max","ds_grid_get_min","ds_grid_set_grid_region","ds_grid_add_grid_region"])
t = t.replace(reg + regs, reg + regs + regs2)
bi.write_text(t); print("fix_pc_builtins: added built-ins, font_get_info glyph data, buffer u64")
