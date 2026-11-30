data file: pcgame/primaryincident/data.win
{
 "engine": "gamemaker",
 "route": "step G (Butterscotch runner)",
 "details": {
  "file": "data.win",
  "form": true,
  "bytecode": 17,
  "gm_version_field": "2.0.0.0",
  "code_chunk_bytes": 247384,
  "yyc": false,
  "window": "640x480",
  "mb": 0.7
 },
 "signs": [
  "GameMaker data file: data.win {'file': 'data.win', 'form': True, 'bytecode': 17, 'gm_version_field': '2.0.0.0', 'code_chunk_bytes': 247384, 'yyc': False, 'window': '640x480', 'mb': 0.7}"
 ]
}fix_vm: negative array index throws instead of crashing (2 places); variable_clone copies deeply
fix_pc_builtins: added built-ins, font_get_info glyph data, buffer u64
engine: ad34ff4 2026-11-14
build exit 0
engine/build/butterscotch
frame 60 exit 0
frame 300 exit 0
frame 900 exit 0
unknown functions: 19
-rw-r--r-- 1 runner runner 18002 Nov 30 21:01 out/frame-300.png
-rw-r--r-- 1 runner runner 18002 Nov 30 21:01 out/frame-60.png
-rw-r--r-- 1 runner runner 18002 Nov 30 21:01 out/frame-900.png
gdb run exit 0
Warning: VM: [gml_Script_draw_text_scribble] READ var 'align' on object index 0 (obj_editor_colisTile) but no instance found (varType=STACKTOP, isArray=false, originalInstanceType=0, hasInstanceType=true, varID=1017)
Warning: VM: [gml_Script_draw_text_scribble] READ var 'starting_format' on object index 0 (obj_editor_colisTile) but no instance found (varType=STACKTOP, isArray=false, originalInstanceType=0, hasInstanceType=true, varID=1018)
Warning: VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
Error: VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
[Thread 0x7fffb9ffd6c0 (LWP 4978) exited]
[Thread 0x7fffbaffe6c0 (LWP 4977) exited]
[Thread 0x7fffbbfff6c0 (LWP 4976) exited]
[Thread 0x7fffdd9fe6c0 (LWP 4972) exited]
[Thread 0x7fffceffe6c0 (LWP 4974) exited]
[Thread 0x7fffdffff6c0 (LWP 4971) exited]
[Thread 0x7fffe7bff6c0 (LWP 4967) exited]
[Thread 0x7fffe5bfd6c0 (LWP 4970) exited]
[Thread 0x7fffe6bfe6c0 (LWP 4969) exited]
[Thread 0x7fffde9ff6c0 (LWP 4968) exited]
[Thread 0x7fffcffff6c0 (LWP 4973) exited]
[Thread 0x7fffcdffd6c0 (LWP 4975) exited]
[Thread 0x7ffff6cbc6c0 (LWP 4966) exited]

Thread 1 "butterscotch" hit Breakpoint 1, __GI_exit (status=0) at ./stdlib/exit.c:137
warning: 137	./stdlib/exit.c: No such file or directory
#0  __GI_exit (status=0) at ./stdlib/exit.c:137
#1  0x00007ffff7a2a1d1 in __libc_start_call_main (main=main@entry=0x55555555f090 <main>, argc=argc@entry=8, argv=argv@entry=0x7fffffffd338) at ../sysdeps/nptl/libc_start_call_main.h:74
#2  0x00007ffff7a2a28b in __libc_start_main_impl (main=0x55555555f090 <main>, argc=8, argv=0x7fffffffd338, init=<optimized out>, fini=<optimized out>, rtld_fini=<optimized out>, stack_end=0x7fffffffd328) at ../csu/libc-start.c:360
#3  0x000055555555f215 in _start ()
rip            0x7ffff7a47ba0      0x7ffff7a47ba0 <__GI_exit>
window 2097164 Window 2097164   Position: 320,240 (screen: 0)   Geometry: 640x480 
key test log lines: 3960; errors: 1193
ALSA lib conf.c:5208:(_snd_config_evaluate) function snd_func_card_inum returned error: No such file or directory
ALSA lib confmisc.c:422:(snd_func_concat) error evaluating strings
ALSA lib conf.c:5208:(_snd_config_evaluate) function snd_func_concat returned error: No such file or directory
ALSA lib confmisc.c:1342:(snd_func_refer) error evaluating name
ALSA lib conf.c:5208:(_snd_config_evaluate) function snd_func_refer returned error: No such file or directory
