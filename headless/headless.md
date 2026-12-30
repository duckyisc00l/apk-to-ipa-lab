SUMMARY: PASS

## Steps
- `wait 1500` -> ok
- `shot 01-start` -> saved 01-start.png
- `histo 0-start` -> saved histo-0-start.txt, heap 11 MB in use; 409: 1 160 lab.lifecheck.MainActivity; 1249: 1 16 lab.lifecheck.MainActivity$1; 1250: 1 16 lab.lifecheck.MainActivity$2; 1251: 1 16 lab.lifecheck.MainActivity$3; 1252: 1 16 lab.lifecheck.MainActivity$4; 1253: 1 16 lab.lifecheck.MainActivity$5; 
- `tap text:Start churn` -> ok
- `wait 60000` -> ok
- `histo 1-after-1min` -> saved histo-1-after-1min.txt, heap 12 MB in use; 411: 1 160 lab.lifecheck.MainActivity; 1257: 1 16 lab.lifecheck.MainActivity$1; 1258: 1 16 lab.lifecheck.MainActivity$2; 1259: 1 16 lab.lifecheck.MainActivity$3; 1260: 1 16 lab.lifecheck.MainActivity$4; 1261: 1 16 lab.lifecheck.MainActivity$5; 1262: 1 16 lab.lifecheck.MainActivity$7; 
- `wait 240000` -> ok
- `histo 2-after-5min` -> saved histo-2-after-5min.txt, heap 12 MB in use; 411: 1 160 lab.lifecheck.MainActivity; 1257: 1 16 lab.lifecheck.MainActivity$1; 1258: 1 16 lab.lifecheck.MainActivity$2; 1259: 1 16 lab.lifecheck.MainActivity$3; 1260: 1 16 lab.lifecheck.MainActivity$4; 1261: 1 16 lab.lifecheck.MainActivity$5; 1262: 1 16 lab.lifecheck.MainActivity$7; 
- `shot 02-after` -> saved 02-after.png

## Missing Android features hit

## Smoothness
- idle layouts: 2 in 1 s (1221 views measured)
- idle main thread: longest task 1 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.02 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: churn 1100 rounds, java heap 29 MB
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: churn 1125 rounds, java heap 17 MB
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: churn 1150 rounds, java heap 24 MB
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: churn 1175 rounds, java heap 31 MB
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: churn 1200 rounds, java heap 18 MB
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
```
