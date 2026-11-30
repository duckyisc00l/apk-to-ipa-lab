#import "TouchControls.h"
#import <GameController/GameController.h>
#import <UIKit/UIGestureRecognizerSubclass.h>
#import <QuartzCore/QuartzCore.h>

static NSString *const kDefaultLayout = @"{\"joystick\":\"arrows\",\"buttons\":[{\"label\":\"Jump\",\"key\":\"Space\"}]}";

typedef NS_ENUM(int, TCKind) { TCKindJoystick, TCKindButton, TCKindStart, TCKindSmall };
enum { TCUp = 1, TCDown = 2, TCLeft = 4, TCRight = 8 };

@interface TCControl : NSObject
@property (nonatomic) TCKind kind;
@property (nonatomic, copy) NSString *label;
@property (nonatomic, copy) NSString *key;            // buttons: the key code name
@property (nonatomic, copy) NSString *when;           // optional: only shown while overlay.context equals this
@property (nonatomic, copy) NSArray<NSString *> *dirKeys;   // joystick: up, down, left, right
@property (nonatomic) CGRect frame;
@property (nonatomic) BOOL pressed;
@property (nonatomic, weak) UITouch *touch;
@property (nonatomic) CGPoint thumb;                  // joystick thumb offset from the centre
@property (nonatomic) int mask;
@end
@implementation TCControl @end

@interface TCMouseTouch : NSObject
@property (nonatomic) CGPoint start, cur;
@property (nonatomic) CFTimeInterval t0;
@property (nonatomic) BOOL dragging, longFired, twoFinger, alive;
@end
@implementation TCMouseTouch @end

// A recogniser that never recognises: it only tells the overlay "a touch happened" even when the overlay is
// letting touches through to the game underneath (so controls can come back after a game controller was used).
@interface TCSniffer : UIGestureRecognizer
@property (nonatomic, copy) void (^onTouch)(void);
@end
@implementation TCSniffer
- (instancetype)initWithTarget:(id)t action:(SEL)a {
    self = [super initWithTarget:t action:a];
    self.cancelsTouchesInView = NO; self.delaysTouchesBegan = NO; self.delaysTouchesEnded = NO;
    return self;
}
- (void)touchesBegan:(NSSet<UITouch *> *)touches withEvent:(UIEvent *)event { if (self.onTouch) self.onTouch(); self.state = UIGestureRecognizerStateFailed; }
- (BOOL)canPreventGestureRecognizer:(UIGestureRecognizer *)g { return NO; }
- (BOOL)canBePreventedByGestureRecognizer:(UIGestureRecognizer *)g { return NO; }
@end

@interface TCCanvas : UIView
@property (nonatomic, weak) TCOverlayView *owner;
@end

@interface TCOverlayView ()
- (void)drawControls;
@end

@implementation TCCanvas
- (void)drawRect:(CGRect)rect { [self.owner drawControls]; }
@end

@implementation TCOverlayView {
    NSArray<TCControl *> *_controls;
    TCCanvas *_canvas;
    BOOL _mouseOn, _hidden;
    CGFloat _inset, _opacity;
    NSTimeInterval _minHold, _longPress;
    NSMutableDictionary<NSString *, NSNumber *> *_keyCount;
    NSMutableDictionary<NSString *, NSNumber *> *_keyTime;
    NSUInteger _epoch;
    NSMapTable<UITouch *, TCControl *> *_owner;
    NSMapTable<UITouch *, TCMouseTouch *> *_mouse;
    BOOL _bDown[3]; CFTimeInterval _bTime[3]; NSUInteger _bGen[3];
    BOOL _tfActive, _tfDone, _tfCancelled; CGPoint _tfPoint;
    TCSniffer *_sniffer; __weak UIWindow *_sniffWindow;
    UIImpactFeedbackGenerator *_haptic;
    id _obsConnect;
    NSString *_context, *_lastLog;
}

- (instancetype)initWithFrame:(CGRect)f {
    self = [super initWithFrame:f];
    if (!self) return nil;
    self.backgroundColor = UIColor.clearColor;
    self.multipleTouchEnabled = YES;
    self.autoresizingMask = UIViewAutoresizingFlexibleWidth | UIViewAutoresizingFlexibleHeight;
    _canvas = [[TCCanvas alloc] initWithFrame:self.bounds];
    _canvas.owner = self; _canvas.backgroundColor = UIColor.clearColor; _canvas.userInteractionEnabled = NO; _canvas.opaque = NO;
    _canvas.autoresizingMask = UIViewAutoresizingFlexibleWidth | UIViewAutoresizingFlexibleHeight;
    [self addSubview:_canvas];
    _keyCount = [NSMutableDictionary dictionary]; _keyTime = [NSMutableDictionary dictionary];
    _owner = [NSMapTable strongToStrongObjectsMapTable]; _mouse = [NSMapTable strongToStrongObjectsMapTable];
    _inset = 0.08; _opacity = 0.6; _minHold = 0.1; _longPress = 0.5; _haptics = YES;
    [self loadLayoutJSON:[kDefaultLayout dataUsingEncoding:NSUTF8StringEncoding]];
    __weak TCOverlayView *ws = self;
    _obsConnect = [NSNotificationCenter.defaultCenter addObserverForName:GCControllerDidConnectNotification object:nil queue:NSOperationQueue.mainQueue
                                                              usingBlock:^(NSNotification *n) { [ws watchController:n.object]; }];
    for (GCController *c in GCController.controllers) [self watchController:c];
    return self;
}
- (void)dealloc { if (_obsConnect) [NSNotificationCenter.defaultCenter removeObserver:_obsConnect]; }

#pragma mark layout file

- (BOOL)loadLayoutFile:(NSString *)path {
    NSData *d = path.length ? [NSData dataWithContentsOfFile:path] : nil;
    if (!d) { NSLog(@"TC: layout file not found: %@", path); return NO; }
    return [self loadLayoutJSON:d];
}

- (BOOL)loadLayoutJSON:(NSData *)data {
    NSError *err = nil;
    id j = [NSJSONSerialization JSONObjectWithData:data options:0 error:&err];
    if (![j isKindOfClass:NSDictionary.class]) { NSLog(@"TC: bad layout JSON: %@", err); return NO; }
    NSDictionary *d = j;
    NSMutableArray<TCControl *> *cs = [NSMutableArray array];
    BOOL mouse = [d[@"mouse"] respondsToSelector:@selector(boolValue)] && [d[@"mouse"] boolValue];
    // joystick: "arrows" (default), "wasd", or false
    id js = d[@"joystick"]; NSString *mode = @"arrows";
    if ([js isKindOfClass:NSString.class]) mode = [js lowercaseString];
    else if ([js isKindOfClass:NSNumber.class] && ![js boolValue]) mode = @"none";
    else if (js == nil && mouse) mode = @"none";
    if (![mode isEqualToString:@"none"]) {
        TCControl *c = [TCControl new]; c.kind = TCKindJoystick;
        c.dirKeys = [mode isEqualToString:@"wasd"] ? @[@"KeyW", @"KeyS", @"KeyA", @"KeyD"] : @[@"ArrowUp", @"ArrowDown", @"ArrowLeft", @"ArrowRight"];
        [cs addObject:c];
    }
    NSArray *bs = [d[@"buttons"] isKindOfClass:NSArray.class] ? d[@"buttons"] : nil;
    if (!bs && !mouse) bs = @[@{@"label": @"Jump", @"key": @"Space"}];
    for (id b in bs) {
        if (![b isKindOfClass:NSDictionary.class]) continue;
        TCKeyInfo ki = TCKeyLookup([b[@"key"] isKindOfClass:NSString.class] ? [b[@"key"] UTF8String] : NULL);
        if (!ki.ok) { NSLog(@"TC: unknown key %@ (button skipped)", b[@"key"]); continue; }
        TCControl *c = [TCControl new]; c.kind = TCKindButton; c.key = @(ki.code);
        c.label = [b[@"label"] isKindOfClass:NSString.class] ? b[@"label"] : c.key;
        if ([b[@"when"] isKindOfClass:NSString.class]) c.when = b[@"when"];
        [cs addObject:c];
    }
    // "small": a row of small round buttons at the top right, usually with "when" (shown only while the host app says
    // overlay.context equals it, e.g. the game's current room name). For keys that only one screen of the game needs.
    NSArray *sm = [d[@"small"] isKindOfClass:NSArray.class] ? d[@"small"] : nil;
    for (id b in sm) {
        if (![b isKindOfClass:NSDictionary.class]) continue;
        TCKeyInfo ki = TCKeyLookup([b[@"key"] isKindOfClass:NSString.class] ? [b[@"key"] UTF8String] : NULL);
        if (!ki.ok) { NSLog(@"TC: unknown key %@ (small button skipped)", b[@"key"]); continue; }
        TCControl *c = [TCControl new]; c.kind = TCKindSmall; c.key = @(ki.code);
        c.label = [b[@"label"] isKindOfClass:NSString.class] ? b[@"label"] : c.key;
        if ([b[@"when"] isKindOfClass:NSString.class]) c.when = b[@"when"];
        [cs addObject:c];
    }
    if ([d[@"start"] isKindOfClass:NSString.class]) {
        TCKeyInfo ki = TCKeyLookup([d[@"start"] UTF8String]);
        if (ki.ok) { TCControl *c = [TCControl new]; c.kind = TCKindStart; c.key = @(ki.code); c.label = @"Start"; [cs addObject:c]; }
        else NSLog(@"TC: unknown start key %@", d[@"start"]);
    }
    [self releaseAll];
    _controls = cs; _mouseOn = mouse;
    if ([d[@"opacity"] isKindOfClass:NSNumber.class]) _opacity = MAX(0.1, MIN(1.0, [d[@"opacity"] doubleValue]));
    if ([d[@"haptics"] isKindOfClass:NSNumber.class]) _haptics = [d[@"haptics"] boolValue];
    if ([d[@"inset"] isKindOfClass:NSNumber.class]) _inset = MAX(0, MIN(0.3, [d[@"inset"] doubleValue]));
    if ([d[@"longPress"] isKindOfClass:NSNumber.class]) _longPress = MAX(0.2, [d[@"longPress"] doubleValue]);
    _canvas.alpha = _hidden ? 0 : _opacity;
    [self setNeedsLayout]; [_canvas setNeedsDisplay];
    return YES;
}

#pragma mark layout

- (void)safeAreaInsetsDidChange { [super safeAreaInsetsDidChange]; [self setNeedsLayout]; }

- (void)layoutSubviews {
    [super layoutSubviews];
    _canvas.frame = self.bounds;
    CGFloat W = self.bounds.size.width, H = self.bounds.size.height;
    UIEdgeInsets sa = self.safeAreaInsets;
    CGFloat L = MAX(sa.left, _inset * W), R = MAX(sa.right, _inset * W), T = MAX(sa.top, 0.04 * H), B = MAX(sa.bottom, 0.05 * H);
    CGRect a = CGRectMake(L, T, MAX(10, W - L - R), MAX(10, H - T - B));
    CGFloat unit = MIN(a.size.width, a.size.height);
    CGFloat js = MIN(140, MAX(100, unit * 0.38)), bd = MIN(76, MAX(56, unit * 0.2));
    static const CGFloat off[3][2] = {{0, 0}, {-1.1, -0.55}, {-0.1, -1.25}};
    int bi = 0, si = 0, nSmall = 0;
    for (TCControl *c in _controls) if (c.kind == TCKindSmall) nSmall++;
    CGFloat sd = 46, gap = 10;
    for (TCControl *c in _controls) {
        CGRect f;
        if (c.kind == TCKindJoystick) f = CGRectMake(a.origin.x, CGRectGetMaxY(a) - js, js, js);
        else if (c.kind == TCKindSmall) { f = CGRectMake(CGRectGetMaxX(a) - (nSmall - si) * sd - (nSmall - 1 - si) * gap, a.origin.y, sd, sd); si++; }
        else if (c.kind == TCKindStart) f = CGRectMake(CGRectGetMidX(a) - 34, CGRectGetMaxY(a) - 30, 68, 30);
        else {
            int k = MIN(bi, 2); bi++;
            f = CGRectMake(CGRectGetMaxX(a) - bd + off[k][0] * bd, CGRectGetMaxY(a) - bd + off[k][1] * bd, bd, bd);
        }
        f.origin.x = MAX(a.origin.x, MIN(f.origin.x, CGRectGetMaxX(a) - f.size.width));   // stay inside the safe, inset area
        f.origin.y = MAX(a.origin.y, MIN(f.origin.y, CGRectGetMaxY(a) - f.size.height));
        c.frame = f;
    }
    NSMutableArray *ax = [NSMutableArray array];
    NSMutableString *lg = [NSMutableString string];
    for (TCControl *c in _controls) {
        if (![self visible:c]) continue;
        [lg appendFormat:@"TC: control \"%@\" center %.1f %.1f size %.1f view %.1f %.1f\n", c.kind == TCKindJoystick ? @"Joystick" : c.label,
            CGRectGetMidX(c.frame), CGRectGetMidY(c.frame), c.frame.size.width, W, H];
        UIAccessibilityElement *e = [[UIAccessibilityElement alloc] initWithAccessibilityContainer:self];
        e.accessibilityLabel = c.kind == TCKindJoystick ? @"Joystick" : c.label;
        e.accessibilityTraits = UIAccessibilityTraitButton;
        e.accessibilityFrameInContainerSpace = c.frame;
        [ax addObject:e];
    }
    self.isAccessibilityElement = NO; self.accessibilityElements = ax;
    if (![lg isEqualToString:_lastLog ?: @""]) { _lastLog = [lg copy]; NSLog(@"%@", [lg stringByTrimmingCharactersInSet:NSCharacterSet.newlineCharacterSet]); }   // one line per control; the lab's tapov step reads these
    [_canvas setNeedsDisplay];
}

- (BOOL)visible:(TCControl *)c { return c.when.length == 0 || [c.when isEqualToString:_context ?: @""]; }
- (NSString *)context { return _context; }
- (void)setContext:(NSString *)ctx {
    if ((ctx ?: @"") == (_context ?: @"") || [ctx isEqualToString:_context]) return;
    _context = [ctx copy];
    [self releaseAll];            // a control that goes away must not leave its key held
    [self setNeedsLayout];
}

#pragma mark drawing (plain, modern: translucent circles with a thin outline)

- (void)drawControls {
    for (TCControl *c in _controls) {
        if (![self visible:c]) continue;
        CGRect f = CGRectInset(c.frame, 1.5, 1.5);
        if (c.kind == TCKindJoystick) {
            UIBezierPath *base = [UIBezierPath bezierPathWithOvalInRect:f];
            [[UIColor colorWithWhite:1 alpha:0.12] setFill]; [base fill];
            [[UIColor colorWithWhite:1 alpha:0.7] setStroke]; base.lineWidth = 1.5; [base stroke];
            CGFloat td = f.size.width * 0.44;
            CGPoint ctr = CGPointMake(CGRectGetMidX(f) + c.thumb.x, CGRectGetMidY(f) + c.thumb.y);
            UIBezierPath *th = [UIBezierPath bezierPathWithOvalInRect:CGRectMake(ctr.x - td / 2, ctr.y - td / 2, td, td)];
            [[UIColor colorWithWhite:1 alpha:c.pressed ? 0.55 : 0.35] setFill]; [th fill];
            [[UIColor colorWithWhite:1 alpha:0.9] setStroke]; th.lineWidth = 1.5; [th stroke];
        } else {
            UIBezierPath *p = c.kind == TCKindStart ? [UIBezierPath bezierPathWithRoundedRect:f cornerRadius:f.size.height / 2] : [UIBezierPath bezierPathWithOvalInRect:f];
            [(c.pressed ? [UIColor colorWithWhite:1 alpha:0.4] : [UIColor colorWithWhite:0 alpha:0.35]) setFill]; [p fill];
            [[UIColor colorWithWhite:1 alpha:0.85] setStroke]; p.lineWidth = 1.5; [p stroke];
            CGFloat fs = c.kind == TCKindStart ? 12 : f.size.width * (c.kind == TCKindSmall ? 0.34 : 0.27);
            NSDictionary *at = @{NSFontAttributeName: [UIFont systemFontOfSize:fs weight:UIFontWeightSemibold], NSForegroundColorAttributeName: UIColor.whiteColor};
            CGSize ts = [c.label sizeWithAttributes:at];
            if (ts.width > f.size.width * 0.8) { fs *= f.size.width * 0.8 / ts.width; at = @{NSFontAttributeName: [UIFont systemFontOfSize:fs weight:UIFontWeightSemibold], NSForegroundColorAttributeName: UIColor.whiteColor}; ts = [c.label sizeWithAttributes:at]; }
            [c.label drawAtPoint:CGPointMake(CGRectGetMidX(f) - ts.width / 2, CGRectGetMidY(f) - ts.height / 2) withAttributes:at];
        }
    }
}

#pragma mark game coordinates

- (CGRect)currentGameRect {
    if (_gameView) return [self convertRect:_gameView.bounds fromView:_gameView];
    if (!CGRectIsEmpty(_gameRect)) return _gameRect;
    return self.bounds;
}
- (CGSize)currentGameSize {
    if (_gameSize.width > 0 && _gameSize.height > 0) return _gameSize;
    return [self currentGameRect].size;
}
- (CGPoint)gameFromView:(CGPoint)p {           // always clamped into the game picture
    CGRect r = [self currentGameRect]; CGSize s = [self currentGameSize];
    if (r.size.width <= 0 || r.size.height <= 0) return p;
    CGFloat x = MAX(0, MIN(1, (p.x - r.origin.x) / r.size.width)), y = MAX(0, MIN(1, (p.y - r.origin.y) / r.size.height));
    return CGPointMake(x * s.width, y * s.height);
}

#pragma mark keys (counted, with a minimum hold)

- (void)emitKey:(NSString *)code down:(BOOL)down { NSLog(@"TC: key %@ %@", code, down ? @"down" : @"up"); if (_callbacks.key) _callbacks.key(_callbacks.ctx, code.UTF8String, down); }

- (void)pressKey:(NSString *)code {
    int n = _keyCount[code].intValue; _keyCount[code] = @(n + 1);
    if (n == 0) { _keyTime[code] = @(CACurrentMediaTime()); [self emitKey:code down:YES]; }
}
- (void)dropKey:(NSString *)code {
    int n = _keyCount[code].intValue;
    if (n <= 0) return;
    if (n == 1) { [_keyCount removeObjectForKey:code]; [_keyTime removeObjectForKey:code]; [self emitKey:code down:NO]; }
    else _keyCount[code] = @(n - 1);
}
- (void)releaseKey:(NSString *)code {          // lets go, but never before minHold seconds after the key went down
    NSTimeInterval rem = _minHold - (CACurrentMediaTime() - _keyTime[code].doubleValue);
    if (rem <= 0.001) { [self dropKey:code]; return; }
    NSUInteger ep = _epoch;
    dispatch_after(dispatch_time(DISPATCH_TIME_NOW, (int64_t)(rem * NSEC_PER_SEC)), dispatch_get_main_queue(), ^{ if (ep == self->_epoch) [self dropKey:code]; });
}

- (void)buzz { if (!_haptics) return; if (!_haptic) _haptic = [[UIImpactFeedbackGenerator alloc] initWithStyle:UIImpactFeedbackStyleLight]; [_haptic impactOccurred]; }

#pragma mark mouse buttons (same minimum hold)

- (void)emitMove:(CGPoint)gp { if (_callbacks.move) _callbacks.move(_callbacks.ctx, gp.x, gp.y); }
- (void)mouseDown:(int)b at:(CGPoint)vp {
    if (_bDown[b]) [self mouseUpNow:b at:vp];
    CGPoint gp = [self gameFromView:vp]; [self emitMove:gp];
    _bDown[b] = YES; _bTime[b] = CACurrentMediaTime();
    if (_callbacks.mouse) _callbacks.mouse(_callbacks.ctx, b, true, gp.x, gp.y);
}
- (void)mouseUpNow:(int)b at:(CGPoint)vp {
    if (!_bDown[b]) return;
    CGPoint gp = [self gameFromView:vp];
    _bDown[b] = NO; _bGen[b]++;
    if (_callbacks.mouse) _callbacks.mouse(_callbacks.ctx, b, false, gp.x, gp.y);
}
- (void)mouseUp:(int)b at:(CGPoint)vp {
    NSTimeInterval rem = _minHold - (CACurrentMediaTime() - _bTime[b]);
    if (rem <= 0.001) { [self mouseUpNow:b at:vp]; return; }
    NSUInteger g = _bGen[b], ep = _epoch;
    dispatch_after(dispatch_time(DISPATCH_TIME_NOW, (int64_t)(rem * NSEC_PER_SEC)), dispatch_get_main_queue(), ^{
        if (ep == self->_epoch && g == self->_bGen[b]) [self mouseUpNow:b at:vp]; });
}

#pragma mark hit testing and touches

- (BOOL)inGame:(CGPoint)p { return CGRectContainsPoint([self currentGameRect], p); }
- (TCControl *)controlAt:(CGPoint)p {
    if (_hidden) return nil;
    for (TCControl *c in _controls.reverseObjectEnumerator) {
        if (![self visible:c]) continue;
        CGPoint m = CGPointMake(CGRectGetMidX(c.frame), CGRectGetMidY(c.frame));
        if (c.kind == TCKindStart) { if (CGRectContainsPoint(CGRectInset(c.frame, -10, -10), p)) return c; }
        else if (hypot(p.x - m.x, p.y - m.y) <= c.frame.size.width * (c.kind == TCKindJoystick ? 0.7 : 0.6)) return c;
    }
    return nil;
}
- (UIView *)hitTest:(CGPoint)p withEvent:(UIEvent *)e {
    if (self.hidden || !self.userInteractionEnabled || self.alpha < 0.01) return nil;
    if ([self controlAt:p]) return self;
    if (_mouseOn && [self inGame:p]) return self;
    return nil;                                   // everything else goes to the game underneath
}

- (void)touchesBegan:(NSSet<UITouch *> *)touches withEvent:(UIEvent *)event {
    [self revealControls];
    for (UITouch *t in touches) {
        CGPoint p = [t locationInView:self];
        TCControl *c = [self controlAt:p];
        if (c && !c.touch) {
            c.touch = t; c.pressed = YES; [_owner setObject:c forKey:t];
            NSLog(@"TC: touch on %@", c.kind == TCKindJoystick ? @"Joystick" : c.label);
            if (c.kind == TCKindJoystick) [self updateJoystick:c at:p]; else { [self pressKey:c.key]; [self buzz]; }
            [_canvas setNeedsDisplay];
        } else if (_mouseOn && [self inGame:p]) [self mouseBegan:t at:p];
    }
}
- (void)touchesMoved:(NSSet<UITouch *> *)touches withEvent:(UIEvent *)event {
    for (UITouch *t in touches) {
        CGPoint p = [t locationInView:self];
        TCControl *c = [_owner objectForKey:t];
        if (c) { if (c.kind == TCKindJoystick) [self updateJoystick:c at:p]; }
        else { TCMouseTouch *m = [_mouse objectForKey:t]; if (m) [self mouseMoved:m at:p]; }
    }
}
- (void)endTouches:(NSSet<UITouch *> *)touches cancelled:(BOOL)cancelled {
    for (UITouch *t in touches) {
        CGPoint p = [t locationInView:self];
        TCControl *c = [_owner objectForKey:t];
        if (c) {
            [_owner removeObjectForKey:t]; c.touch = nil; c.pressed = NO;
            if (c.kind == TCKindJoystick) { [self setMask:0 forJoystick:c]; c.thumb = CGPointZero; } else [self releaseKey:c.key];
            [_canvas setNeedsDisplay];
        } else { TCMouseTouch *m = [_mouse objectForKey:t]; if (m) { [_mouse removeObjectForKey:t]; [self mouseEnded:m at:p cancelled:cancelled]; } }
    }
}
- (void)touchesEnded:(NSSet<UITouch *> *)touches withEvent:(UIEvent *)event { [self endTouches:touches cancelled:NO]; }
- (void)touchesCancelled:(NSSet<UITouch *> *)touches withEvent:(UIEvent *)event { [self endTouches:touches cancelled:YES]; }

#pragma mark joystick

- (void)updateJoystick:(TCControl *)c at:(CGPoint)p {
    CGPoint m = CGPointMake(CGRectGetMidX(c.frame), CGRectGetMidY(c.frame));
    CGFloat dx = p.x - m.x, dy = p.y - m.y, r = hypot(dx, dy), R = c.frame.size.width / 2;
    CGFloat maxT = R * 0.55;
    c.thumb = r > maxT ? CGPointMake(dx / r * maxT, dy / r * maxT) : CGPointMake(dx, dy);
    int mask = 0;
    if (r > R * 0.25) {                                         // 8 directions, 45 degrees each
        double ang = atan2(-dy, dx) * 180.0 / M_PI;             // 0 = right, 90 = up
        int sector = ((int)lround(ang / 45.0) + 8) % 8;
        static const int dirs[8] = {TCRight, TCRight | TCUp, TCUp, TCUp | TCLeft, TCLeft, TCLeft | TCDown, TCDown, TCDown | TCRight};
        mask = dirs[sector];
    }
    [self setMask:mask forJoystick:c];
    [_canvas setNeedsDisplay];
}
- (void)setMask:(int)mask forJoystick:(TCControl *)c {
    int old = c.mask;
    if (mask == old) return;
    for (int i = 0; i < 4; i++) {
        int bit = 1 << i; NSString *k = c.dirKeys[i];
        if ((mask & bit) && !(old & bit)) [self pressKey:k];
        else if (!(mask & bit) && (old & bit)) [self releaseKey:k];
    }
    if (mask && !old) [self buzz];
    c.mask = mask;
}

#pragma mark mouse mode: tap = left click, drag = held drag, long press or two-finger tap = right click

- (void)mouseBegan:(UITouch *)t at:(CGPoint)p {
    TCMouseTouch *m = [TCMouseTouch new]; m.start = m.cur = p; m.t0 = CACurrentMediaTime(); m.alive = YES;
    if (!_tfActive) for (TCMouseTouch *o in [[_mouse objectEnumerator] allObjects]) {
        if (o.alive && !o.dragging && !o.longFired && !o.twoFinger && CACurrentMediaTime() - o.t0 < 0.45) {
            o.twoFinger = m.twoFinger = YES; _tfActive = YES; _tfDone = NO; _tfCancelled = NO;
            _tfPoint = CGPointMake((o.start.x + p.x) / 2, (o.start.y + p.y) / 2); break;
        }
    }
    [_mouse setObject:m forKey:t];
    [self emitMove:[self gameFromView:p]];
    if (m.twoFinger) return;
    NSUInteger ep = _epoch;
    dispatch_after(dispatch_time(DISPATCH_TIME_NOW, (int64_t)(_longPress * NSEC_PER_SEC)), dispatch_get_main_queue(), ^{
        if (ep != self->_epoch || !m.alive || m.dragging || m.twoFinger || m.longFired) return;
        m.longFired = YES; [self buzz]; [self mouseDown:TC_MOUSE_RIGHT at:m.start];
    });
}
- (void)mouseMoved:(TCMouseTouch *)m at:(CGPoint)p {
    m.cur = p;
    CGFloat dist = hypot(p.x - m.start.x, p.y - m.start.y);
    if (m.twoFinger) { if (dist > 24) _tfCancelled = YES; return; }
    if (!m.dragging && !m.longFired && dist > 10) { m.dragging = YES; [self mouseDown:TC_MOUSE_LEFT at:m.start]; }
    if (m.dragging || m.longFired) [self emitMove:[self gameFromView:p]];
}
- (void)mouseEnded:(TCMouseTouch *)m at:(CGPoint)p cancelled:(BOOL)cancelled {
    m.alive = NO; m.cur = p;
    if (m.twoFinger) {
        if (!_tfDone) { _tfDone = YES; if (!_tfCancelled && !cancelled) { [self mouseDown:TC_MOUSE_RIGHT at:_tfPoint]; [self mouseUp:TC_MOUSE_RIGHT at:_tfPoint]; } }
    } else if (m.dragging) [self mouseUp:TC_MOUSE_LEFT at:p];
    else if (m.longFired) [self mouseUp:TC_MOUSE_RIGHT at:m.start];
    else if (!cancelled) { [self mouseDown:TC_MOUSE_LEFT at:p]; [self mouseUp:TC_MOUSE_LEFT at:p]; }
    if (_mouse.count == 0) { _tfActive = NO; _tfDone = NO; _tfCancelled = NO; }
}

#pragma mark hide when a game controller is used, back on any touch

- (BOOL)controlsHidden { return _hidden; }
- (void)setControlsHidden:(BOOL)h {
    if (h == _hidden) return;
    _hidden = h;
    [UIView animateWithDuration:0.2 animations:^{ self->_canvas.alpha = h ? 0 : self->_opacity; }];
    if (_onVisibilityChange) _onVisibilityChange(h);
}
- (void)noteControllerUsed { [self setControlsHidden:YES]; }
- (void)revealControls { [self setControlsHidden:NO]; }

static BOOL TCPadActive(GCExtendedGamepad *g) {
    return g.buttonA.pressed || g.buttonB.pressed || g.buttonX.pressed || g.buttonY.pressed || g.leftShoulder.pressed || g.rightShoulder.pressed ||
           g.leftTrigger.pressed || g.rightTrigger.pressed || g.buttonMenu.pressed || g.dpad.up.pressed || g.dpad.down.pressed ||
           g.dpad.left.pressed || g.dpad.right.pressed || fabsf(g.leftThumbstick.xAxis.value) > 0.5f || fabsf(g.leftThumbstick.yAxis.value) > 0.5f ||
           fabsf(g.rightThumbstick.xAxis.value) > 0.5f || fabsf(g.rightThumbstick.yAxis.value) > 0.5f;
}
- (void)watchController:(GCController *)c {
    // Real input only (not just "a controller is connected": the Simulator always reports a virtual one).
    // If the host app already set its own handler we leave it alone: it should call noteControllerUsed.
    GCExtendedGamepad *g = c.extendedGamepad;
    if (!g || g.valueChangedHandler) return;
    __weak TCOverlayView *ws = self;
    g.valueChangedHandler = ^(GCExtendedGamepad *gp, GCControllerElement *el) { if (TCPadActive(gp)) [ws noteControllerUsed]; };
}

- (void)willMoveToWindow:(UIWindow *)w {
    [super willMoveToWindow:w];
    if (_sniffer && _sniffWindow) { [_sniffWindow removeGestureRecognizer:_sniffer]; _sniffer = nil; }
}
- (void)didMoveToWindow {
    [super didMoveToWindow];
    if (!self.window) return;
    _sniffWindow = self.window;
    _sniffer = [[TCSniffer alloc] initWithTarget:nil action:nil];
    __weak TCOverlayView *ws = self;
    _sniffer.onTouch = ^{ [ws revealControls]; };
    [self.window addGestureRecognizer:_sniffer];
}

- (void)releaseAll {
    _epoch++;
    for (NSString *k in _keyCount.allKeys) [self emitKey:k down:NO];
    [_keyCount removeAllObjects]; [_keyTime removeAllObjects];
    for (int b = 0; b < 3; b++) if (_bDown[b]) { _bDown[b] = NO; _bGen[b]++; if (_callbacks.mouse) _callbacks.mouse(_callbacks.ctx, b, false, 0, 0); }
    for (TCControl *c in _controls) { c.touch = nil; c.pressed = NO; c.thumb = CGPointZero; c.mask = 0; }
    [_owner removeAllObjects]; [_mouse removeAllObjects];
    _tfActive = _tfDone = _tfCancelled = NO;
    [_canvas setNeedsDisplay];
}

@end

TCOverlayView *TCAttach(UIView *host, NSString *layoutPath, TCCallbacks cb) {
    TCOverlayView *o = [[TCOverlayView alloc] initWithFrame:host.bounds];
    o.callbacks = cb;
    if (layoutPath.length) [o loadLayoutFile:layoutPath];
    [host addSubview:o];
    return o;
}
