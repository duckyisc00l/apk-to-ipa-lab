#import "TCAdapters.h"

@interface TCEngineHolder : NSObject { @public TCEngineCallbacks cb; } @end
@implementation TCEngineHolder @end

static void engKey(void *ctx, const char *code, bool down) {
    TCEngineHolder *h = (__bridge TCEngineHolder *)ctx;
    TCKeyInfo k = TCKeyLookup(code);
    if (k.ok && h->cb.key) h->cb.key(h->cb.ctx, k.keyCode, down);
}
static void engMouse(void *ctx, int button, bool down, float x, float y) {
    TCEngineHolder *h = (__bridge TCEngineHolder *)ctx;
    if (h->cb.mouse) h->cb.mouse(h->cb.ctx, button == TC_MOUSE_RIGHT ? 2 : 1, down, x, y);
}
static void engMove(void *ctx, float x, float y) {
    TCEngineHolder *h = (__bridge TCEngineHolder *)ctx;
    if (h->cb.move) h->cb.move(h->cb.ctx, x, y);
}

TCOverlayView *TCEngineAttach(UIView *host, NSString *layoutPath, TCEngineCallbacks cb) {
    TCEngineHolder *h = [TCEngineHolder new]; h->cb = cb;
    TCCallbacks c = {(__bridge void *)h, engKey, engMouse, engMove};
    TCOverlayView *o = TCAttach(host, layoutPath, c);
    o.adapterObject = h;                     // keeps the holder alive as long as the overlay
    return o;
}
