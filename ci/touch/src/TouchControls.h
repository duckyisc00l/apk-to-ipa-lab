// Touch controls overlay for iPhone games: a round translucent joystick, 1-3 round buttons, an optional small Start,
// and an optional minimal mouse mode (tap = left click, drag = held drag, long press or two-finger tap = right click).
// Pure UIKit, Objective-C, no images. Works from Objective-C shells and from Swift through a bridging header.
//
// What the game receives is a tiny C callback interface (TCCallbacks): key down/up by key name, mouse down/up/move in
// game coordinates. Ready adapters turn that into SDL events, WKWebView JavaScript events, or plain engine key codes.
#import <UIKit/UIKit.h>
#include <stdbool.h>
#include "TCKeys.h"

#ifdef __cplusplus
extern "C" {
#endif

#define TC_MOUSE_LEFT  0   // DOM numbering: 0 = left, 2 = right (adapters translate to SDL 1/3 or GameMaker 1/2)
#define TC_MOUSE_RIGHT 2

typedef struct TCCallbacks {
    void *ctx;                                                                   // handed back as the first argument
    void (*key)(void *ctx, const char *code, bool down);                         // code: "ArrowUp", "Space", "KeyZ" ...
    void (*mouse)(void *ctx, int button, bool down, float x, float y);           // x, y in game coordinates
    void (*move)(void *ctx, float x, float y);                                   // pointer moved (also while dragging)
} TCCallbacks;

#ifdef __cplusplus
}
#endif

@interface TCOverlayView : UIView
@property (nonatomic) TCCallbacks callbacks;
// Where the game is drawn, so mouse coordinates come out in game units even when the picture is letterboxed or widescreen.
// Either set gameView (a subview/sibling that shows the game: its frame is followed live, and gameSize defaults to its
// bounds size), or set gameRect (in this view's coordinates) and gameSize. With neither, the whole overlay is the game.
@property (nonatomic, weak) UIView *gameView;
@property (nonatomic) CGRect gameRect;
@property (nonatomic) CGSize gameSize;
// A name the host app keeps current (e.g. the game's room). Buttons with "when": "<name>" in the layout show only while it matches.
@property (nonatomic, copy) NSString *context;
@property (nonatomic) BOOL haptics;                         // default YES (from the layout's "haptics")
@property (nonatomic, readonly) BOOL controlsHidden;        // YES while a game controller is in use
@property (nonatomic, strong) id adapterObject;             // adapters keep their own state here
@property (nonatomic, copy) void (^onVisibilityChange)(BOOL hidden);

- (BOOL)loadLayoutJSON:(NSData *)json;                      // NO (and an NSLog line) if the JSON is bad
- (BOOL)loadLayoutFile:(NSString *)path;
- (void)noteControllerUsed;                                 // call when your own code sees real game-controller input
- (void)releaseAll;                                         // lets go of every key and mouse button (e.g. on pause)
@end

#ifdef __cplusplus
extern "C" {
#endif
// Adds the overlay on top of `host` (full size, follows rotation). layoutPath may be nil: the default layout is used
// (joystick as arrow keys, one button "Jump" = Space).
TCOverlayView *TCAttach(UIView *host, NSString *layoutPath, TCCallbacks cb);
#ifdef __cplusplus
}
#endif
