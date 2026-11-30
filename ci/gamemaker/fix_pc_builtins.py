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
bi.write_text(t); print("fix_pc_builtins: added 9 built-in functions")
