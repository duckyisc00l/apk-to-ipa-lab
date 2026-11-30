// Ready adapters for TCCallbacks. Each returns the overlay (already added on top of the host view), so the app can
// still set overlay.gameView / gameRect / gameSize afterwards. None of these headers need SDL or an engine.
#import <WebKit/WebKit.h>
#import "TouchControls.h"

#ifdef __cplusplus
extern "C" {
#endif

// 1. WKWebView: keys and mouse become real KeyboardEvent / PointerEvent / MouseEvent objects in the page
//    (key, code, keyCode and which all set; keypress for printable keys; click and contextmenu after mouseup).
//    The overlay goes on web.superview and the web view is the game rect, so game coordinates are CSS pixels.
//    Call before the first page load (it installs a document-start user script, and also runs it in the current page).
TCOverlayView *TCWebAttach(WKWebView *web, NSString *layoutPath);

// 2. SDL2 or SDL3 (compile this file with SDL's headers on the include path; without them it is an empty stub that
//    logs one line). Pushes SDL_KEYDOWN/UP (scancode + keycode), SDL_MOUSEBUTTONDOWN/UP and SDL_MOUSEMOTION
//    (SDL3: SDL_EVENT_*), and hides the controls when SDL reports gamepad input. Pass the SDL_Window*.
//    Game coordinates are window points; if you use a logical size, SDL scales pushed events for you.
TCOverlayView *TCSDLAttach(void *sdlWindow, NSString *layoutPath);

// 3. Generic engine runner (GameMaker-style): plain integer key codes (Windows VK = GameMaker vk_*: vk_left 37,
//    vk_up 38, vk_right 39, vk_down 40, vk_space 32, vk_enter 13, vk_shift 16, letters = ASCII capitals) and
//    GameMaker mouse buttons (mb_left = 1, mb_right = 2), x/y in game coordinates.
typedef struct TCEngineCallbacks {
    void *ctx;
    void (*key)(void *ctx, int vk, bool down);
    void (*mouse)(void *ctx, int button, bool down, float x, float y);
    void (*move)(void *ctx, float x, float y);
} TCEngineCallbacks;
TCOverlayView *TCEngineAttach(UIView *host, NSString *layoutPath, TCEngineCallbacks cb);

#ifdef __cplusplus
}
#endif
