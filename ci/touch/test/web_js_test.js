// Runs the web adapter's JavaScript against a fake DOM: events fire in order and keyup/mouseup wait until 100 ms after the down.
// tiny fake DOM: check the minimum hold and event order
global.window={};global.performance={now:()=>Date.now()};
const log=[];const el={dispatchEvent(e){log.push([Math.round(Date.now()-t0),e.type,e.code||e.button]);},focus(){},tabIndex:-1};
global.document={activeElement:null,body:el,documentElement:{},querySelector:()=>null,elementFromPoint:()=>el};
global.KeyboardEvent=class{constructor(t,i){this.type=t;Object.assign(this,i)}};
global.MouseEvent=class{constructor(t,i){this.type=t;Object.assign(this,i)}};
global.PointerEvent=class extends MouseEvent{};
const t0=Date.now();
const m=require('fs').readFileSync(__dirname+'/../src/TCAdapterWeb.m','utf8').match(/kTCWebJS =\n([\s\S]*?);\n\n@interface/);
const js=(m[1].match(/"((?:[^"\\]|\\.)*)"/g)||[]).map(x=>x.slice(1,-1)).join('').replace(/\\"/g,'"').replace(/^@/,'');
eval(js);
window.__tc.k('keydown','Space',' ',32);window.__tc.k('keyup','Space',' ',32);
window.__tc.m('down',0,5,5);window.__tc.m('up',0,5,5);
setTimeout(()=>{console.log(log.map(x=>x.join(' ')).join('\n'));},300);
