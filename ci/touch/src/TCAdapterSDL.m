#import "TCAdapters.h"

#if __has_include(<SDL3/SDL.h>)
#include <SDL3/SDL.h>
#define TC_SDL 3
#elif __has_include(<SDL2/SDL.h>)
#include <SDL2/SDL.h>
#include <SDL2/SDL_syswm.h>
#define TC_SDL 2
#elif __has_include("SDL.h")
#include "SDL.h"
#include "SDL_syswm.h"
#define TC_SDL 2
#endif

#ifdef TC_SDL

@interface TCSDLHolder : NSObject {
@public
    SDL_Window *window; float lastX, lastY; unsigned buttons;
}
@property (nonatomic, weak) TCOverlayView *overlay;
@end
@implementation TCSDLHolder @end

static void sdlKey(void *ctx, const char *code, bool down) {
    TCSDLHolder *h = (__bridge TCSDLHolder *)ctx; TCKeyInfo k = TCKeyLookup(code); if (!k.ok) return;
    SDL_Event e; SDL_zero(e);
#if TC_SDL == 3
    e.type = down ? SDL_EVENT_KEY_DOWN : SDL_EVENT_KEY_UP;
    e.key.windowID = SDL_GetWindowID(h->window); e.key.scancode = (SDL_Scancode)k.scancode;
    e.key.key = SDL_GetKeyFromScancode((SDL_Scancode)k.scancode, SDL_KMOD_NONE, false);
    e.key.mod = SDL_KMOD_NONE; e.key.down = down; e.key.repeat = false;
#else
    e.type = down ? SDL_KEYDOWN : SDL_KEYUP;
    e.key.windowID = SDL_GetWindowID(h->window); e.key.state = down ? SDL_PRESSED : SDL_RELEASED; e.key.repeat = 0;
    e.key.keysym.scancode = (SDL_Scancode)k.scancode; e.key.keysym.sym = SDL_GetKeyFromScancode((SDL_Scancode)k.scancode); e.key.keysym.mod = KMOD_NONE;
#endif
    SDL_PushEvent(&e);
}
static void sdlMove(void *ctx, float x, float y) {
    TCSDLHolder *h = (__bridge TCSDLHolder *)ctx; SDL_Event e; SDL_zero(e);
#if TC_SDL == 3
    e.type = SDL_EVENT_MOUSE_MOTION; e.motion.windowID = SDL_GetWindowID(h->window);
    e.motion.state = (SDL_MouseButtonFlags)h->buttons; e.motion.x = x; e.motion.y = y;
    e.motion.xrel = x - h->lastX; e.motion.yrel = y - h->lastY;
#else
    e.type = SDL_MOUSEMOTION; e.motion.windowID = SDL_GetWindowID(h->window);
    e.motion.state = h->buttons; e.motion.x = (int)x; e.motion.y = (int)y;
    e.motion.xrel = (int)(x - h->lastX); e.motion.yrel = (int)(y - h->lastY);
#endif
    h->lastX = x; h->lastY = y; SDL_PushEvent(&e);
}
static void sdlMouse(void *ctx, int button, bool down, float x, float y) {
    TCSDLHolder *h = (__bridge TCSDLHolder *)ctx; SDL_Event e; SDL_zero(e);
    int sb = button == TC_MOUSE_RIGHT ? SDL_BUTTON_RIGHT : SDL_BUTTON_LEFT;
#if TC_SDL == 3
    unsigned mask = SDL_BUTTON_MASK(sb);
#else
    unsigned mask = SDL_BUTTON(sb);
#endif
    if (down) h->buttons |= mask; else h->buttons &= ~mask;
#if TC_SDL == 3
    e.type = down ? SDL_EVENT_MOUSE_BUTTON_DOWN : SDL_EVENT_MOUSE_BUTTON_UP;
    e.button.windowID = SDL_GetWindowID(h->window); e.button.button = (Uint8)sb; e.button.down = down; e.button.clicks = 1; e.button.x = x; e.button.y = y;
#else
    e.type = down ? SDL_MOUSEBUTTONDOWN : SDL_MOUSEBUTTONUP;
    e.button.windowID = SDL_GetWindowID(h->window); e.button.button = (Uint8)sb; e.button.state = down ? SDL_PRESSED : SDL_RELEASED; e.button.clicks = 1; e.button.x = (int)x; e.button.y = (int)y;
#endif
    h->lastX = x; h->lastY = y; SDL_PushEvent(&e);
}

// real gamepad input (not just a connected pad) hides the touch controls
#if TC_SDL == 3
static bool sdlWatch(void *ud, SDL_Event *e) {
    bool used = e->type == SDL_EVENT_GAMEPAD_BUTTON_DOWN || (e->type == SDL_EVENT_GAMEPAD_AXIS_MOTION && abs(e->gaxis.value) > 16000);
#else
static int sdlWatch(void *ud, SDL_Event *e) {
    BOOL used = e->type == SDL_CONTROLLERBUTTONDOWN || (e->type == SDL_CONTROLLERAXISMOTION && abs(e->caxis.value) > 16000);
#endif
    if (used) { TCSDLHolder *h = (__bridge TCSDLHolder *)ud; dispatch_async(dispatch_get_main_queue(), ^{ [h.overlay noteControllerUsed]; }); }
    return 0;
}

TCOverlayView *TCSDLAttach(void *sdlWindowPtr, NSString *layoutPath) {
    SDL_Window *win = (SDL_Window *)sdlWindowPtr;
    UIWindow *uw = nil;
#if TC_SDL == 3
    uw = (__bridge UIWindow *)SDL_GetPointerProperty(SDL_GetWindowProperties(win), SDL_PROP_WINDOW_UIKIT_WINDOW_POINTER, NULL);
#else
    SDL_SysWMinfo info; SDL_VERSION(&info.version);
    if (SDL_GetWindowWMInfo(win, &info)) uw = info.info.uikit.window;
#endif
    if (!uw) { NSLog(@"TC: no UIWindow for this SDL window"); return nil; }
    UIView *host = uw.rootViewController.view ?: uw;
    TCSDLHolder *h = [TCSDLHolder new]; h->window = win;
    TCCallbacks c = {(__bridge void *)h, sdlKey, sdlMouse, sdlMove};
    TCOverlayView *o = TCAttach(host, layoutPath, c);
    o.adapterObject = h; h.overlay = o;
    int w = 0, hh = 0; SDL_GetWindowSize(win, &w, &hh);
    o.gameSize = CGSizeMake(w, hh);          // window points; the overlay covers the whole SDL view
    SDL_AddEventWatch(sdlWatch, (__bridge void *)h);
    return o;
}

#else   // built without SDL headers

TCOverlayView *TCSDLAttach(void *sdlWindowPtr, NSString *layoutPath) {
    NSLog(@"TC: TCAdapterSDL.m was compiled without SDL headers");
    return nil;
}

#endif
