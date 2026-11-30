#import "TCAdapters.h"

static NSString *const kTCWebJS =
@"(function(){if(window.__tc)return;"
"function tgt(){var a=document.activeElement;if(a&&a!==document.body&&a!==document.documentElement)return a;return document.querySelector('canvas')||document.body||document;}"
"var btns=0,downEl=null,MIN=100,kdown={},mdown={};"
"function def(e,n,v){try{Object.defineProperty(e,n,{get:function(){return v}});}catch(_){}}"
"function key(type,code,key,kc){var t=tgt();var now=performance.now();"
" if(type==='keydown'){if(kdown[code]===undefined)kdown[code]=now;}"
" else if(type==='keyup'){var d=kdown[code];if(d!==undefined&&MIN-(now-d)>1){setTimeout(function(){key(type,code,key,kc)},MIN-(now-d));return;}delete kdown[code];}"
" var e=new KeyboardEvent(type,{key:key,code:code,keyCode:kc,which:kc,bubbles:true,cancelable:true,composed:true,view:window});"
" def(e,'keyCode',kc);def(e,'which',kc);t.dispatchEvent(e);"
" if(type==='keydown'&&(key.length===1||key==='Enter')){var cc=key==='Enter'?13:key.charCodeAt(0);"
"  var p=new KeyboardEvent('keypress',{key:key,code:code,keyCode:cc,charCode:cc,which:cc,bubbles:true,cancelable:true,composed:true,view:window});"
"  def(p,'keyCode',cc);def(p,'charCode',cc);def(p,'which',cc);t.dispatchEvent(p);}}"
"function mouse(kind,b,x,y){var now=performance.now();"
" if(kind==='down')mdown[b]=now;"
" else if(kind==='up'){var d=mdown[b];if(d!==undefined&&MIN-(now-d)>1){setTimeout(function(){mouse(kind,b,x,y)},MIN-(now-d));return;}delete mdown[b];}"
" var el=document.elementFromPoint(x,y)||document.body;var bit=b===0?1:(b===2?2:4);"
" if(kind==='down')btns|=bit;if(kind==='up')btns&=~bit;"
" var init={bubbles:true,cancelable:true,composed:true,view:window,clientX:x,clientY:y,screenX:x,screenY:y,button:kind==='move'?0:b,buttons:btns};"
" var pi=Object.assign({pointerId:1,pointerType:'mouse',isPrimary:true,width:1,height:1,pressure:btns?0.5:0},init);"
" if(kind==='move'){el.dispatchEvent(new PointerEvent('pointermove',pi));el.dispatchEvent(new MouseEvent('mousemove',init));}"
" else if(kind==='down'){downEl=el;el.dispatchEvent(new PointerEvent('pointerdown',pi));el.dispatchEvent(new MouseEvent('mousedown',init));"
"  if(el.focus&&el.tabIndex>=0){try{el.focus({preventScroll:true});}catch(_){}}}"
" else{el.dispatchEvent(new PointerEvent('pointerup',pi));el.dispatchEvent(new MouseEvent('mouseup',init));"
"  if(b===0&&(!downEl||downEl===el))el.dispatchEvent(new MouseEvent('click',init));"
"  else if(b===2)el.dispatchEvent(new MouseEvent('contextmenu',init));}}"
"window.__tc={k:key,m:mouse};})();";

@interface TCWebHolder : NSObject @property (nonatomic, weak) WKWebView *web; @end
@implementation TCWebHolder
- (void)run:(NSString *)js { [self.web evaluateJavaScript:js completionHandler:nil]; }
@end

static NSString *jsq(NSString *s) {           // a JavaScript string literal
    s = [s stringByReplacingOccurrencesOfString:@"\\" withString:@"\\\\"];
    s = [s stringByReplacingOccurrencesOfString:@"\"" withString:@"\\\""];
    return [NSString stringWithFormat:@"\"%@\"", s];
}
static void webKey(void *ctx, const char *code, bool down) {
    TCKeyInfo k = TCKeyLookup(code); if (!k.ok) return;
    [(__bridge TCWebHolder *)ctx run:[NSString stringWithFormat:@"window.__tc&&__tc.k(%@,%@,%@,%d)", jsq(down ? @"keydown" : @"keyup"), jsq(@(k.code)), jsq(@(k.key)), k.keyCode]];
}
static void webMouse(void *ctx, int button, bool down, float x, float y) {
    [(__bridge TCWebHolder *)ctx run:[NSString stringWithFormat:@"window.__tc&&__tc.m(\"%@\",%d,%.1f,%.1f)", down ? @"down" : @"up", button, x, y]];
}
static void webMove(void *ctx, float x, float y) {
    [(__bridge TCWebHolder *)ctx run:[NSString stringWithFormat:@"window.__tc&&__tc.m(\"move\",0,%.1f,%.1f)", x, y]];
}

TCOverlayView *TCWebAttach(WKWebView *web, NSString *layoutPath) {
    UIView *host = web.superview;
    if (!host) { NSLog(@"TC: add the web view to a superview before TCWebAttach"); return nil; }
    WKUserScript *us = [[WKUserScript alloc] initWithSource:kTCWebJS injectionTime:WKUserScriptInjectionTimeAtDocumentStart forMainFrameOnly:YES];
    [web.configuration.userContentController addUserScript:us];
    [web evaluateJavaScript:kTCWebJS completionHandler:nil];
    TCWebHolder *h = [TCWebHolder new]; h.web = web;
    TCCallbacks c = {(__bridge void *)h, webKey, webMouse, webMove};
    TCOverlayView *o = TCAttach(host, layoutPath, c);
    o.adapterObject = h;
    o.gameView = web;                      // game coordinates = CSS pixels of the page (viewport width = device width)
    return o;
}
