# Touch controls template (ci/touch)

Simple on-screen controls for games turned into iPhone apps, so each conversion does not write them again.
Round translucent joystick on the left, the one or two buttons the game really uses on the right, a small Start only if the game needs it.
Optional mouse mode for point-and-click games: tap = click, drag = held drag, long press or two-finger tap = right click. Nothing else on screen.

Plain UIKit, Objective-C, no images. Use it from an Objective-C shell directly, or from Swift with a bridging header
(`#import "TouchControls.h"` and `#import "TCAdapters.h"`). The demo app in `demo/` does the Swift version.

## What it does

- Inset 8% from the sides and kept inside the safe area (notch, Dynamic Island, home bar). Rotates with the phone.
- Multitouch: joystick and buttons at the same time.
- Every key and mouse button is held at least 0.1 s, however short the tap (some games read "key held" or "mouse held" for one frame).
  The web adapter also enforces this inside the page, because the bridge into the web view adds delay.
- Joystick is 8-way (diagonals press two keys). It sends arrow keys, or WASD.
- Hides when a game controller is actually used (real button or stick input, not just "a controller is connected": the Simulator always reports one), and comes back on any touch.
  If your app already sets its own `valueChangedHandler` on a controller, call `overlay.noteControllerUsed()` from it.
- Light haptics on a press (`"haptics": false` to turn off).
- Controls are VoiceOver/accessibility elements (labels "Joystick", "Jump", ...), which also lets the Simulator tests find them.

## The layout JSON

The fewest fields. Everything is optional.

```json
{
  "joystick": "arrows",
  "buttons": [ { "label": "Jump", "key": "Space" }, { "label": "Run", "key": "ShiftLeft" } ],
  "start": "Enter",
  "mouse": false
}
```

| field | meaning | default |
|---|---|---|
| `joystick` | `"arrows"`, `"wasd"` or `false` | `"arrows"` (no joystick if `mouse` is true and this is left out) |
| `buttons` | up to 3 round buttons, placed bottom right automatically. `label` is the short text on the button, `key` the key it presses | one button, Jump = Space (none if `mouse` is true) |
| `start` | key for a small rounded Start button, bottom centre | none |
| `mouse` | `true` turns on mouse mode over the game picture | `false` |
| `opacity`, `haptics`, `inset`, `longPress` | rarely needed: 0.6, true, 0.08, 0.5 seconds | |

Key names are DOM key codes: `ArrowUp`, `Space`, `Enter`, `Escape`, `Tab`, `ShiftLeft`, `ControlLeft`, `AltLeft`, `KeyA`..`KeyZ`, `Digit0`..`Digit9`, `F1`..`F12`, `Numpad0`..`Numpad9`, and a few punctuation keys.
Loose spellings work too (`"z"`, `"up"`, `"shift"`, `"esc"`). An unknown key logs `TC: unknown key` and that button is skipped.
`TCKeyLookup(name)` (in `TCKeys.h`) gives each key's DOM key, keyCode (= Windows VK = GameMaker `vk_*`) and SDL scancode.

Examples: `layouts/default.json` (joystick + Jump), `layouts/platformer.json` (Jump, Run, Start), `layouts/pointclick.json` (mouse only).

## The callback interface

```c
typedef struct TCCallbacks {
    void *ctx;
    void (*key)(void *ctx, const char *code, bool down);                 // "ArrowUp", "Space", "KeyZ"
    void (*mouse)(void *ctx, int button, bool down, float x, float y);   // 0 = left, 2 = right; x, y in game coordinates
    void (*move)(void *ctx, float x, float y);
} TCCallbacks;
TCOverlayView *TCAttach(UIView *host, NSString *layoutPath, TCCallbacks cb);
```

Mouse coordinates come out in game coordinates. Tell the overlay where the game is drawn: set `overlay.gameView` (a view; its frame is followed live,
so letterbox bars and rotation are handled) and `overlay.gameSize` (the game's own size, e.g. 640x480; default is the view's size in points),
or set `gameRect` (in the overlay's coordinates) and `gameSize`. Touches in the bars outside the picture do not make mouse events.
Mouse mode only exists inside the picture; the joystick and buttons work anywhere.

## Add it to a web wrapper (WKWebView)

Add `ci/touch/src/*` and the layout JSON to the app target. In Swift add the bridging header lines above, and header search path `$(SRCROOT)/<path>/ci/touch/src`.

```swift
let overlay = TCWebAttach(webView, Bundle.main.path(forResource: "controls", ofType: "json"))
```

Call it after the web view is in its superview and before the first page load. Keys arrive in the page as real `KeyboardEvent`s
(`key`, `code`, `keyCode`, `which` set; `keypress` for printable keys) on the focused element, else the first `<canvas>`, else the body.
Mouse arrives as `pointermove/pointerdown/pointerup` + `mousemove/mousedown/mouseup` + `click` (left) or `contextmenu` (right) at the point,
in CSS pixels, with the right target from `elementFromPoint`. If the page scales its viewport (zoom, a fixed `width=` viewport), pass your own `gameSize`.
Keep the game's own touch handlers: when `mouse` is false the overlay lets every touch outside its buttons through to the page.

## Add it to an SDL2 or SDL3 app

Compile `TouchControls.m`, `TCKeys.c`, `TCAdapterSDL.m` with SDL's headers on the include path (the file picks SDL3, then SDL2).

```objc
TCSDLAttach(window, @"controls.json");      // SDL_Window*; call after SDL_CreateWindow and before the main loop
```

It pushes `SDL_KEYDOWN/UP` (scancode and keycode), `SDL_MOUSEBUTTONDOWN/UP` (left = 1, right = 3) and `SDL_MOUSEMOTION`
(SDL3: `SDL_EVENT_*`) with coordinates in window points, so a renderer with `SDL_RenderSetLogicalSize` gets them scaled as for a real mouse.
Gamepad button or stick events seen by SDL hide the controls. Set `SDL_HINT_TOUCH_MOUSE_EVENTS` off if the game should not also get SDL's own touch-as-mouse events.

## Add it to a GameMaker / OpenGMK-style runner (any engine with an iOS shell)

In the shell's view controller (the GLKView or CAMetalLayer view), after the view exists:

```objc
static void onKey(void *ctx, int vk, bool down)                     { /* runner key event, e.g. IOSRunner_key(vk, down) */ }
static void onMouse(void *ctx, int button, bool down, float x, float y) { /* button: 1 = mb_left, 2 = mb_right */ }
static void onMove(void *ctx, float x, float y)                     { }
...
TCEngineCallbacks cb = { runnerPtr, onKey, onMouse, onMove };
TCOverlayView *o = TCEngineAttach(self.view, layoutPath, cb);
o.gameView = self.view;  o.gameSize = CGSizeMake(roomW, roomH);   // or gameRect for a letterboxed picture
```

`vk` is the Windows virtual-key code, which is what GameMaker's `vk_*` constants and `keyboard_check` use (left 37, up 38, right 39, down 40, space 32, enter 13, shift 16, letters are the capital ASCII code).
Feed these as keyboard presses to the runner (it must count a press for a whole frame, see G4 in the skill), and the mouse as device 0 at game coordinates.
If the shell already passes touches to the game as touch devices, keep that for games that use touch, and use this only for games that read keys or the mouse.

## Work out which keys a game reads

1. Web games: search the JS for `keydown`, `keyCode`, `event.code`, `key ===`, `addEventListener('key`, or the engine's input map (Phaser `addKeys`, Construct/GDevelop key lists). Run the page in the lab with the demo's key logger to see what it reacts to.
2. GameMaker: dump the code (`--disassemble '*'` in the runner, or UndertaleModTool) and look for `keyboard_check`, `keyboard_check_pressed`, `ord("`, `vk_`, `mouse_check_button`. The Step and Key events of the player object list them.
3. Godot: `project.godot` `[input]` section; Unity: `InputManager.asset` (and `Input.GetKey`, `GetButton`, `GetAxis` names in the code); LÖVE: `love.keypressed` and `love.keyboard.isDown`; SDL: `SDL_SCANCODE_` / `SDLK_` in the source or the `SDL_KEYDOWN` handler.
4. Check the game's own help or controls screen, and the Android build: its on-screen buttons show which actions exist.
5. Give only those keys to the layout: the movement keys to the joystick (`arrows` or `wasd`), then one button per action the game needs. If the game has a confirm key on its menus (Enter, Z), make that the Start or the first button. Then play it in the Simulator (step S).

## Test it (what the lab does)

`.github/workflows/touch-template.yml` builds `demo/` (XcodeGen), runs the Simulator with `ci/sim/run.sh` and the steps in `ci/sim/steps/touch-*.txt`,
builds an unsigned device IPA, and publishes screenshots and `sim.md` to the branch `r-touch-template`.
The demo has two modes, set by the Info.plist key `TCMode`: `web` (a test page that shows every key and mouse event it receives, and logs `TCWEB ...` lines)
and `engine` (a small mock engine view that receives plain key codes and game-coordinate mouse events, and logs `TCENGINE ...` lines).
A small "pad" button in the demo stands in for "a game controller was used".
