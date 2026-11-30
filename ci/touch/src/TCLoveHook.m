// Self-attaching touch controls for LÖVE's iOS app (and any SDL2 app whose window is SDL window id 1), with NO change to
// the app's own source: link this library with -force_load, put touch.json in the app, and this attaches the overlay
// (TCSDLAttach) as soon as SDL has made its window. Without touch.json it does nothing.
#import "TCAdapters.h"
#if __has_include(<SDL3/SDL.h>)
#include <SDL3/SDL.h>
#define TCL_SDL 3
#elif __has_include(<SDL2/SDL.h>)
#include <SDL2/SDL.h>
#define TCL_SDL 2
#elif __has_include("SDL.h")
#include "SDL.h"
#define TCL_SDL 2
#endif

#ifdef TCL_SDL
static TCOverlayView *gOverlay;
static int gTries;
static void tclTry(void) {
    NSString *path = [NSBundle.mainBundle pathForResource:@"touch" ofType:@"json"];
    if (!path) { NSLog(@"TC: no touch.json in the app, no on-screen controls"); return; }
    SDL_Window *w = NULL;
#if TCL_SDL == 2
    w = SDL_GetWindowFromID(1);
#endif
    if (!w || ![UIApplication sharedApplication].keyWindow) {
        if (++gTries < 200) dispatch_after(dispatch_time(DISPATCH_TIME_NOW, (int64_t)(0.25 * NSEC_PER_SEC)), dispatch_get_main_queue(), ^{ tclTry(); });
        else NSLog(@"TC: gave up waiting for the SDL window");
        return;
    }
    if (gOverlay) [gOverlay removeFromSuperview];
    gOverlay = TCSDLAttach(w, path);
    NSLog(@"TC: SDL overlay %s (layout %@)", gOverlay ? "attached" : "FAILED", path.lastPathComponent);
}
__attribute__((constructor)) static void tclInit(void) {
    dispatch_async(dispatch_get_main_queue(), ^{ tclTry(); });
}
#endif
