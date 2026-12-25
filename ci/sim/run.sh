#!/bin/bash
# Run an iPhone app in Apple's iPhone Simulator on a GitHub Mac (there are no real iPhones on GitHub).
# Usage: ci/sim/run.sh <path to .app built for the simulator> <out dir> [seconds to wait, default 25] [input steps]
# The optional steps file has one step per line (AXe does the input; X and Y in points, or as a % of the screen):
#   area app (X and Y inside the app's own area from then on) | tap X Y | hold X Y [SECONDS] | swipe X1 Y1 X2 Y2 | tapon LABEL (accessibility label) | trytap LABEL (same, but no failure if absent) | type TEXT | softtype TEXT (on-screen keys) | key NAME (return, escape,
#   backspace, tab, space, up/down/left/right, a letter, or a HID number) | wait SECONDS | shot NAME |
#   ui NAME (save the accessibility tree, list its texts) | sample NAME [SECONDS] (where the app's threads spend their time) | uiat X Y (the element at one point) | relaunch (quit and restart the app) | serve DIR [PORT] (a folder of ci/sim over HTTP on 127.0.0.1) | expect TEXT (the text must be on screen: PASS/FAIL) | moving [SECONDS] [LEAST %] (the picture must change: PASS/FAIL) |
#   keyboard add (the app's keyboard extension, added in Settings) | kbtap X% Y% (a key of that keyboard) | open URL | typed TEXT (a fixtures/keyboard page's text box holds it: PASS/FAIL) |
#   health (the phone check of a HEALTH=1 build) | memory NAME (the app's and its extensions' memory) | extlog (the extensions' log lines) | groupfiles NAME (the app's widget pictures) | # comment
# Writes <out>/sim.md (a summary line first; then launched? still running? crash? each step), <out>/sim-<n>s.png
# screenshots, sim-console.log, sim-applog.log, crash reports, and for steps a recording (sim-steps.mp4/.gif,
# sim-sheet.png). Exit 0 only if the app is still running at the end and every step and expect passed.
# Env: SIM_DEVICE="iPhone 16" picks that simulator (name contains it) instead of the last iPhone on the newest iOS.
set -u
# macOS may not have GNU timeout: fall back to perl's alarm (same "timeout SECONDS command..." usage)
command -v timeout > /dev/null || timeout() { local s="$1"; shift; perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"; }
HERE="$(cd "$(dirname "$0")" && pwd)"
APP="$1"; OUT="$2"; WAIT="${3:-25}"; STEPS="${4:-}"
mkdir -p "$OUT"; OUT=$(cd "$OUT" && pwd)   # absolute: the simulator opens --stdout paths from its own folder
T0=$(date +%s); : > "$OUT/sim-timing.txt"
PH() { echo "+$(( $(date +%s) - T0 ))s $*" >> "$OUT/sim-timing.txt"; }   # where the time goes (summary at the end)
PREP=/tmp/simprep   # ci/sim/prep.sh, started in the background at the top of the job, has these ready
WAITFOR() { [ -d "$PREP" ] || return 1; local i; for i in $(seq 1 "$2"); do [ -f "$PREP/$1" ] && return 0; sleep 1; done; return 1; }
PH "start"
BID=$(/usr/libexec/PlistBuddy -c "Print :CFBundleIdentifier" "$APP/Info.plist")
EXE=$(/usr/libexec/PlistBuddy -c "Print :CFBundleExecutable" "$APP/Info.plist")
# newest iOS runtime, first iPhone on it (or the one ci/sim/prep.sh is booting)
if [ -f "$PREP/boot.wanted" ] && [ "$(cat "$PREP/boot.wanted" 2>/dev/null)" = "${SIM_DEVICE:-}" ] && WAITFOR boot.done 900; then UDID=$(cat "$PREP/udid"); PH "simulator booted by prep.sh"; PREPBOOT=1; else PREPBOOT=0
UDID=$(xcrun simctl list devices available -j | SIM_DEVICE="${SIM_DEVICE:-}" python3 -c "
import json,os,sys,re
d=json.load(sys.stdin)['devices']; want=os.environ['SIM_DEVICE']
rts=sorted([k for k in d if 'iOS' in k], key=lambda k:[int(x) for x in re.findall(r'\d+',k)])
# Intel Macs boot an older iOS faster (lab: iOS 18.5 in 221 s, iOS 26.2 in 363 s); Apple-chip Macs the newest
# (56 s vs 67 s). SIM_RUNTIME=newest|oldest overrides.
order=os.environ.get('SIM_RUNTIME') or ('oldest' if os.uname().machine=='x86_64' else 'newest')
for rt in (rts if order=='oldest' else list(reversed(rts))):
    ph=[x for x in d[rt] if x['name'].startswith('iPhone') and want in x['name']]
    # not the folding iPhone: with two screens, screenshots and recordings fail (Dec 24). Xcode 27's Macs have iOS versions with no other
    ph=[x for x in ph if want or not re.search('Duo|Fold',x['name'])]
    if ph: print(ph[-1]['udid']); break")
fi
NAME=$(xcrun simctl list devices | grep "$UDID" | head -1 | sed 's/ (.*//' | xargs)
{ echo "app: $BID ($EXE)"; echo "simulator: $NAME $UDID"; file "$APP/$EXE" | sed 's/.*: //'; } | tee "$OUT/sim.md"
# The simulator refuses to open a completely unsigned app ("denied by service delegate (SBMainWorkspace)"):
# give it a free local ad-hoc signature (frameworks first, then the app). This changes nothing on a phone build.
# (an app with extensions was signed with its app group by ci/droid/appex.py: that stays)
find "$APP" -depth \( -name '*.framework' -o -name '*.dylib' -o -name '*.appex' \) -exec codesign --force --sign - --timestamp=none --preserve-metadata=entitlements {} \; 2>/dev/null
codesign --force --sign - --timestamp=none --preserve-metadata=entitlements "$APP" 2>&1 | tail -1
PH "signed"
if [ "$PREPBOOT" = 0 ]; then
xcrun simctl boot "$UDID" 2>/dev/null; xcrun simctl bootstatus "$UDID" -b > /dev/null
# skip iOS's one-time "slide to type" keyboard tip: it covers the keyboard and AXe can't tap it (another process)
for dom in com.apple.keyboard.ContinuousPath com.apple.Preferences; do
  xcrun simctl spawn "$UDID" defaults write "$dom" DidShowContinuousPathIntroduction -bool true 2>/dev/null
  xcrun simctl spawn "$UDID" defaults write "$dom" KeyboardContinuousPathEnabled -bool false 2>/dev/null; done
fi
export SIMCTL_CHILD_NSUnbufferedIO=YES   # passed to the app: Foundation output not held back
export SIMCTL_CHILD_DROID_PERF=1   # Android-lite apps log frame rate, missed frames, launch and tap times (perf: lines)
export SIMCTL_CHILD_LAB_THREADS=1   # Android-lite apps log every Java thread's stack 20 and 50 s in (droid-thread: lines)
# "# env: LX_NAME=value" lines in the steps file reach the app (debug switches of the translated-code layer)
if [ -n "$STEPS" ] && [ -f "$STEPS" ]; then
  while IFS= read -r kv; do k="${kv%%=*}"; export "SIMCTL_CHILD_$k=${kv#*=}"; echo "env for the app: $kv" >> "$OUT/sim.md"
  done < <(grep -oE '^# env: (LX|DROID)_[A-Z_]+=[^ ]*' "$STEPS" | cut -c8-)
fi
# let the home screen finish starting, or the first launch is refused too (not needed if it booted long ago)
since=15; [ "$PREPBOOT" = 1 ] && since=$(( $(date +%s) - $(cat "$PREP/boot.done") ))
[ "$since" -lt 15 ] && sleep $(( 15 - since ))
PH "booted, home screen up"
xcrun simctl install "$UDID" "$APP" || { echo "INSTALL FAILED" | tee -a "$OUT/sim.md"; exit 1; }
PH "installed"
before=$(date +%s)
# memory watch: the app's size every 5 s into mem.txt, and the app stopped if it passes SIM_MEM_MB (default: a third
# of the Mac's memory). A translated Unity game took a 7 GB Apple-chip runner down with it three times (Dec 21),
# leaving no results at all; stopping the app keeps the rest of the run.
MEMCAP=${SIM_MEM_MB:-$(( $(sysctl -n hw.memsize) / 3 / 1048576 ))}
( while sleep 5; do
    p=$(pgrep -nx "$EXE") || continue
    kb=$(ps -o rss= -p "$p" 2>/dev/null | tr -d ' '); [ -n "$kb" ] || continue
    echo "$(date -u +%H:%M:%S) $(( kb / 1024 )) MB" >> "$OUT/mem.txt"
    if [ $(( kb / 1024 )) -gt "$MEMCAP" ]; then
      echo "STOPPED: the app used $(( kb / 1024 )) MB, over the ${MEMCAP} MB cap (see mem.txt)" >> "$OUT/sim.md"
      kill -9 "$p"; sleep 30
    fi
  done ) & MEMW=$!
trap 'kill $MEMW 2>/dev/null' EXIT
for try in 1 2 3; do
  export SIMCTL_CHILD_DROID_LAUNCH_MS=$(python3 -c 'import time; print(int(time.time()*1000))')   # launch time, for launch-to-first-frame
  if [ "$try" = 1 ]; then args=(--terminate-running-process --stdout="$OUT/sim-console.log" --stderr="$OUT/sim-console.log")
  else args=(--terminate-running-process); fi   # later tries: plain launch, in case the redirect is what's refused
  if timeout 150 xcrun simctl launch "${args[@]}" "$UDID" "$BID" >> "$OUT/sim.md" 2>&1; then
    echo "launched (try $try)" | tee -a "$OUT/sim.md"; break
  fi
  # a heavy app (Unity) can keep the launch command waiting past the time limit while it is in fact up
  if xcrun simctl spawn "$UDID" launchctl list 2>/dev/null | grep -q "UIKitApplication:$BID"; then
    echo "launched (try $try; the launch command was slow, but the app is running)" | tee -a "$OUT/sim.md"; break
  fi
  echo "launch refused (try $try)" | tee -a "$OUT/sim.md"; sleep 10
  if [ "$try" = 3 ]; then   # why: SpringBoard's own log lines about this app
    echo "## simulator log about the launch" >> "$OUT/sim.md"
    timeout 120 xcrun simctl spawn "$UDID" log show --last 3m --style compact \
      --predicate "eventMessage CONTAINS[c] '$BID' OR eventMessage CONTAINS[c] '$EXE'" 2>/dev/null | grep -viE "^Timestamp" | tail -40 >> "$OUT/sim.md"
  fi
done
PH "launched"
# is the app still there? (a Simulator app is a Mac process of its own; asked twice, a second apart, before it counts as gone.
# Asking the Simulator instead took over a minute beside Unreal, and a game that ran for ten was called gone, Dec 24)
ALIVE() { pgrep -nx "$EXE" > /dev/null && return 0; sleep 1; pgrep -nx "$EXE" > /dev/null && return 0
  timeout 60 xcrun simctl spawn "$UDID" launchctl list 2>/dev/null | grep -q "UIKitApplication:$BID"; }
# an app that is gone is not watched any longer and its input steps are skipped: three of six games quit in their first
# second (Dec 22) and still took 3 to 5 minutes of the Mac each
GONE=""; ENDED=""; prev=0   # screenshots at 5 s, halfway and at the end
for t in 5 $(( WAIT / 2 )) $WAIT; do
  [ "$t" -gt "$prev" ] || continue
  while [ "$prev" -lt "$t" ]; do n=$(( t - prev < 5 ? t - prev : 5 )); sleep "$n"; prev=$(( prev + n )); ALIVE || { GONE=$prev; break; }; done
  timeout 60 xcrun simctl io "$UDID" screenshot "$OUT/sim-${t}s.png" > /dev/null 2>&1   # a busy app can slow the Mac; never wait forever
  [ -n "$GONE" ] && { echo "the app was gone within ${GONE}s of its launch: not watched further" | tee -a "$OUT/sim.md"; break; }
done
PH "watched ${GONE:-$WAIT}s"
SN=0; SF=0; EP=0; EF=0   # steps done / failed, expects passed / failed
if [ -n "$GONE" ] && [ -n "$STEPS" ] && ! grep -qE '^relaunch' "$STEPS"; then echo "input steps skipped: the app isn't running" >> "$OUT/sim.md"; STEPS=""; fi
if [ -n "$STEPS" ] && [ -f "$STEPS" ]; then
  # input: AXe (cameroncooke/AXe, one ready-built program). Meta's idb is not used: no build for older Macs.
  # SIM_AXE_VERSION=v1.6.0: a landscape-only game is drawn turned on the portrait screen, and AXe 1.7+ then fails
  # ("screenshot probing failed for a landscape accessibility frame") or moves the point. 1.6.0 taps the raw
  # portrait screen points, and % steps are then of the portrait screen.
  if WAITFOR axe.done 300 && [ -s "$PREP/axe.path" ] && [ "$(cat "$PREP/axe.version" 2>/dev/null)" = "${SIM_AXE_VERSION:-latest}" ]; then
    export PATH="$(dirname "$(cat "$PREP/axe.path")"):$PATH"   # downloaded by prep.sh while the app was building
  elif [ -n "${SIM_AXE_VERSION:-}" ]; then
    mkdir -p /tmp/axe1 && ( cd /tmp/axe1 && gh release download "$SIM_AXE_VERSION" -R cameroncooke/AXe -p '*.tar.gz' --clobber \
      && for t in *.tar.gz; do tar xzf "$t"; done ) > "$OUT/input-install.log" 2>&1
    ab=$(find /tmp/axe1 -type f -name axe -perm -u+x | head -1)
    if [ -n "$ab" ]; then export PATH="$(dirname "$ab"):$PATH"; else echo "AXe $SIM_AXE_VERSION not found; using the newest" >> "$OUT/sim.md"; fi
  fi
  if ! command -v axe > /dev/null; then   # the newest release: a ready-built program, seconds instead of Homebrew's minutes
    mkdir -p /tmp/axe2 && ( cd /tmp/axe2 && gh release download -R cameroncooke/AXe -p '*.tar.gz' --clobber && for t in *.tar.gz; do tar xzf "$t"; done ) >> "$OUT/input-install.log" 2>&1
    ab=$(find /tmp/axe2 -type f -name axe -perm -u+x | head -1); [ -n "$ab" ] && "$ab" --version > /dev/null 2>&1 && export PATH="$(dirname "$ab"):$PATH"
  fi
  if ! command -v axe > /dev/null; then
    # no brew self-update (it can take minutes); one retry: a busy runner sometimes stalls the first install
    for t in 1 2; do command -v axe > /dev/null && break
      HOMEBREW_NO_AUTO_UPDATE=1 HOMEBREW_NO_INSTALL_CLEANUP=1 timeout 480 bash -c 'brew tap cameroncooke/axe && { brew trust cameroncooke/axe 2>/dev/null || true; } && brew install cameroncooke/axe/axe' >> "$OUT/input-install.log" 2>&1
    done
  fi
  PH "input tool ready"
  echo "## input steps" >> "$OUT/sim.md"
  if ! command -v axe > /dev/null; then
    echo "AXe didn't install (see input-install.log): steps skipped" >> "$OUT/sim.md"; SF=1
  else
    echo "input tool: axe $(axe --version 2>/dev/null | head -1)" >> "$OUT/sim.md"
    UI() { timeout 30 axe describe-ui --udid "$UDID" > "$1" 2>> "$OUT/input.log" < /dev/null; }
    # web pages (WKWebView) don't show in the whole tree, but a lookup at one point finds their text:
    # SCAN asks a grid of points (4 across, every 5% down) and keeps what it finds
    # (4 lookups at a time, one row of the grid; a whole scan takes about a minute instead of several)
    SCAN() { rm -rf /tmp/simscan; mkdir -p /tmp/simscan; local n=0 x y pids
      for y in $(seq 4 5 99); do pids=(); for x in 15 38 62 85; do n=$((n+1))
        timeout 15 axe describe-ui --point "$((x*SW/100)),$((y*SH/100))" --udid "$UDID" > /tmp/simscan/$n.json 2> /dev/null < /dev/null & pids+=($!)
      done; wait "${pids[@]}"; done; python3 "$HERE/ui.py" merge /tmp/simscan/*.json > "$1"; }
    WEB=0   # set once a scan found text the whole tree didn't have: later lookups go straight to the scan
    UI "$OUT/ui-start.json"
    read -r SW SH < <(python3 "$HERE/ui.py" size "$OUT/ui-start.json" || echo "0 0")
    # raw portrait points for AXe 1.6.0, or when the tree timed out (LÖVE): from a screenshot (2x below 1000 pixels wide, else 3x)
    # also when the tree's size isn't the screen's: an app without a UIScene (GameMaker) gave 390x844 on an iPhone SE (375x667)
    xcrun simctl io "$UDID" screenshot /tmp/simsize.png > /dev/null 2>&1
    read -r PW PH < <(python3 -c "import struct,sys;d=open('/tmp/simsize.png','rb').read(24);w,h=struct.unpack('>II',d[16:24]);k=2 if w<1000 else 3;print(w//k,h//k)" 2>/dev/null || echo "0 0")
    if [ -n "${SIM_AXE_VERSION:-}" ] || [ "$SW" = 0 ] || { [ "$PW" != 0 ] && [ "$SW $SH" != "$PW $PH" ] && [ "$SW $SH" != "$PH $PW" ]; }; then
      SW=$PW; SH=$PH
    fi
    echo "screen: ${SW}x${SH} points (steps may give X and Y in points or as 50%)" >> "$OUT/sim.md"
    P() { case "$1" in *%) awk -v v="${1%\%}" -v t="$2" 'BEGIN{printf "%d", v*t/100}';; *) echo "$1";; esac; }
    # screen X and Y for a step's X,Y. After "landscape" the step gives them on the sideways game, but simctl and AXe
    # still work in the phone's upright points, with the game's top along the phone's right edge (Pixel Wheels and
    # SuperTuxKart, Dec 15): upright x = width - game y, upright y = game x
    ROT=0; AREA=0; LANDSCAPE=
    # after "area app", X and Y are inside the app's own part of the screen, which the runtime logs as
    # "droid: content frame X,Y WxH" (an iPhone 17 keeps a sideways game 62 points clear of its camera cut-out and
    # 21 above the home bar, so whole-screen percentages tuned on an iPhone SE land beside the buttons; Dec 16)
    CF() { CX=0; CY=0; CW=$SW; CH=$SH
      [ $AREA = 1 ] || return 0
      local l; l=$(grep -a "droid: content frame" "$OUT/sim-console.log" 2>/dev/null | tail -1 | sed -E 's/.*frame ([0-9]+),([0-9]+) ([0-9]+)x([0-9]+).*/\1 \2 \3 \4/')
      [ -n "$l" ] && read -r CX CY CW CH <<< "$l"; return 0; }
    GX() { CF; echo $(( CX + $(P "$1" "$CW") )); }
    GY() { CF; echo $(( CY + $(P "$1" "$CH") )); }
    X() { if [ $ROT = 1 ]; then echo $(( SH - $(GY "$2") )); else GX "$1"; fi; }
    Y() { if [ $ROT = 1 ]; then GX "$1"; else GY "$2"; fi; }
    # one line per step in sim.md; a failed step gets FAILED and its error
    # AXe sometimes answers "The input was refused" for a tap that goes through a moment later (seen on iOS 26 while a
    # game draws every frame): try such an input up to 3 times, a second apart
    # A game that keeps the (GPU-less) simulator busy gets many refusals, and after an "Input stopped" AXe quarantines
    # the device so every later input fails, the next app's too (SuperTuxKart then Tux Rider, Dec 15): a quarantine is
    # lifted (its file deleted, as AXe's message says) and the input tried again, and a refusal gets up to 6 tries.
    # AXe names the file in its message (under the user's own /var/folders temp folder, which TMPDIR may not point at:
    # Jump Ball's first tap failed 10 times on a quarantine that stayed, Dec 23): delete that one too
    UNQ() { local q; q=$(tail -1 "$OUT/input.log" 2>/dev/null | grep -o '/[^ ]*quarantine\.json'); [ -n "$q" ] && rm -f "$q"
      find "${TMPDIR:-/tmp}" /tmp "$(getconf DARWIN_USER_TEMP_DIR 2>/dev/null || echo /tmp)" -maxdepth 2 -path '*axe-hid*' -name '*quarantine*' -delete 2>/dev/null; true; }
    UNQ
    # the broken link outlived the app it broke in (Beltz's taps after Capybara's all failed, Dec 24): end AXe and its
    # input helper, and take away their socket files, so the next input starts a fresh link
    AXRESET() { pkill -x axe 2>/dev/null; pkill -f 'axe-hid' 2>/dev/null; sleep 1
      find "${TMPDIR:-/tmp}" /tmp "$(getconf DARWIN_USER_TEMP_DIR 2>/dev/null || echo /tmp)" -maxdepth 2 -path '*axe-hid*' \( -name '*.sock' -o -name '*quarantine*' \) -delete 2>/dev/null
      echo "input: AXe restarted" >> "$OUT/input.log"; sleep 4; }
    # an earlier app's broken link would fail this one's first taps: start each app's steps on a fresh one
    pgrep -f 'axe-hid' > /dev/null 2>&1 && AXRESET
    RUN() { local what="$1" t; shift
      for t in 1 2 3 4 5 6 7 8 9 10; do
        if timeout 60 "$@" >> "$OUT/input.log" 2>&1 < /dev/null; then echo "$what$([ $t -gt 1 ] && echo " (try $t)")" >> "$OUT/sim.md"; SN=$((SN+1)); return; fi
        if tail -1 "$OUT/input.log" | grep -q "quarantined"; then UNQ; sleep 1; continue; fi
        # a tap that ran past its 60 s went through but left AXe's link to the simulator broken, and every later input
        # said "could not establish simulator input" (Capybara, Dec 24): end any AXe left over, wait, and go on
        if tail -1 "$OUT/input.log" | grep -q "Alarm clock"; then AXRESET
          echo "$what (took over 60 s: may have gone through)" >> "$OUT/sim.md"; SN=$((SN+1)); return; fi
        # "Display discovery timed out" (Turbo Race, Dec 25): AXe never found the screen, so nothing was sent
        if tail -1 "$OUT/input.log" | grep -qE "could not establish simulator input|Display discovery timed out"; then AXRESET; continue; fi
        if tail -1 "$OUT/input.log" | grep -q "Input stopped"; then UNQ; echo "$what (input stopped part way: may have gone through)" >> "$OUT/sim.md"; SN=$((SN+1)); return; fi
        # outside the screen: the caller turns the point the other way (AXe swapped upright and sideways points)
        tail -1 "$OUT/input.log" | grep -q "outside the" && break
        tail -1 "$OUT/input.log" | grep -qE "refused|No input was sent" || break
        # many refusals in a row (a game drawing every frame): a fresh link to the simulator before AXe gives up with
        # "Input stopped" (Turbo Race, Dec 25: 9 refusals, then stopped). Turning the point instead was wrong there: the
        # later "outside the 874x402 screen" showed AXe was using sideways points all along.
        [ "$t" = 4 ] && AXRESET
        sleep 2   # nothing went through: safe to repeat
      done
      echo "$what FAILED: $(tail -1 "$OUT/input.log")" >> "$OUT/sim.md"; SF=$((SF+1)); }
    KEY() { case "$(echo "$1" | tr A-Z a-z)" in
      return|enter) echo 40;; escape|esc) echo 41;; backspace|delete) echo 42;; tab) echo 43;; space) echo 44;;
      right) echo 79;; left) echo 80;; down) echo 81;; up) echo 82;;
      [a-z]) printf '%d' $(( $(printf '%d' "'$(echo "$1" | tr A-Z a-z)") - 93 ));;
      *) echo "$1";; esac; }   # HID usage codes; a number is sent as it is
    # a short screen recording of the steps (turned into a GIF and a contact sheet at the end)
    xcrun simctl io "$UDID" recordVideo --codec=h264 --force "$OUT/sim-steps.mov" > "$OUT/record.log" 2>&1 & REC=$!
    sleep 2
    while IFS= read -r line <&3 || [ -n "$line" ]; do
      line="${line%$'\r'}"; cmd="${line%% *}"; arg="${line#"$cmd"}"; arg="${arg# }"
      read -r a b c d <<< "$arg"
      # gone part way, and no later step starts it again: the rest is left out
      case "$cmd" in tap|swipe|hold|tapon|trytap|type|softtype|key|wait|moving|expect|uiat|ui|sample)
        if [ -z "$GONE" ] && ! ALIVE; then GONE=steps; echo "the app is gone (before: $line)" >> "$OUT/sim.md"
          xcrun simctl io "$UDID" screenshot "$OUT/sim-gone.png" > /dev/null 2>&1; fi
        if [ "$GONE" = steps ] && ! grep -qE '^relaunch' "$STEPS"; then echo "the steps from \"$line\" on are skipped" >> "$OUT/sim.md"; SF=$((SF+1)); break; fi;; esac
      case "$cmd" in
        tap) RUN "tap $a $b" axe tap -x "$(X "$a" "$b")" -y "$(Y "$a" "$b")" --udid "$UDID"
          # AXe can switch between upright and sideways points for a sideways game during a run (Capybara, Dec 22:
          # measured 402x874, then "outside the 874x402 screen"): take the size it names and try once more
          o=$(tail -1 "$OUT/input.log" | sed -nE 's/.*outside the ([0-9]+)x([0-9]+) screen.*/\1 \2/p')
          if [ -n "$o" ]; then read -r OW OH <<< "$o"; NR=$ROT
            if [ "$OW" -gt "$OH" ] && [ $ROT = 1 ]; then NR=0; elif [ "$OW" -lt "$OH" ] && [ $ROT = 0 ] && [ "$SW" -gt "$SH" ]; then NR=1; fi
            if [ $NR != $ROT ]; then ROT=$NR; SF=$((SF-1)); echo "  (the screen is now ${OW}x${OH} points: taps from here on go that way)" >> "$OUT/sim.md"
              RUN "tap $a $b" axe tap -x "$(X "$a" "$b")" -y "$(Y "$a" "$b")" --udid "$UDID"; fi
          fi;;
        swipe) RUN "swipe $a,$b -> $c,$d" axe swipe --start-x "$(X "$a" "$b")" --start-y "$(Y "$a" "$b")" \
                 --end-x "$(X "$c" "$d")" --end-y "$(Y "$c" "$d")" --duration 0.2 --udid "$UDID";;
        hold) RUN "hold $a $b ${c:-0.3}s" axe touch -x "$(X "$a" "$b")" -y "$(Y "$a" "$b")" --down --up --delay "${c:-0.3}" --udid "$UDID";;   # touch down, wait, up (for buttons that miss quick taps)
        tapon)   # by accessibility label; if AXe refuses (none, or several), tap the first match's centre
          if timeout 40 axe tap --label "$arg" --udid "$UDID" >> "$OUT/input.log" 2>&1 < /dev/null; then
            echo "tapon \"$arg\"" >> "$OUT/sim.md"; SN=$((SN+1))
          else
            UI "$OUT/ui-now.json"
            python3 "$HERE/ui.py" find "$OUT/ui-now.json" "$arg" > /dev/null || { SCAN "$OUT/ui-now.json"; WEB=1; }
            xy=$(python3 "$HERE/ui.py" find "$OUT/ui-now.json" "$arg") || xy=""
            # below the bottom of a small screen (an iPhone SE's 667 points): scroll it up into view, at most 3 times
            for sc in 1 2 3; do
              [ -n "$xy" ] && [ "${SH:-0}" -gt 0 ] && [ "${xy#* }" -ge $((SH - 4)) ] || break
              timeout 30 axe swipe --start-x $((SW/2)) --start-y $((SH*75/100)) --end-x $((SW/2)) --end-y $((SH*35/100)) --udid "$UDID" >> "$OUT/input.log" 2>&1 < /dev/null; sleep 1
              UI "$OUT/ui-now.json"; xy=$(python3 "$HERE/ui.py" find "$OUT/ui-now.json" "$arg") || xy=""
            done
            if [ -n "$xy" ]; then
              RUN "tapon \"$arg\" (at $xy)" axe tap -x "${xy% *}" -y "${xy#* }" --udid "$UDID"
            else echo "tapon \"$arg\" FAILED: not on screen. On screen: $(python3 "$HERE/ui.py" labels "$OUT/ui-now.json")" >> "$OUT/sim.md"; SF=$((SF+1)); fi
          fi;;
        softtype)   # tap the letters on iOS's on-screen keyboard (for games that ignore AXe's hardware-key typing)
          # the keys' places come from the whole tree, else (a game whose tree times out, like LÖVE) from point
          # lookups over the keyboard's half of the screen, done once and kept in ui-keys.json
          kb="$OUT/ui-keys.json"; bad=""
          if [ ! -s "$kb" ] || ! python3 "$HERE/ui.py" find "$kb" q exact > /dev/null; then
            UI "$kb"
            if ! python3 "$HERE/ui.py" find "$kb" q exact > /dev/null; then
              rm -rf /tmp/simkeys; mkdir -p /tmp/simkeys; n=0
              for y in $(seq 58 3 97); do pids=(); for x in $(seq 3 5 98); do n=$((n+1))
                timeout 15 axe describe-ui --point "$((x*SW/100)),$((y*SH/100))" --udid "$UDID" > /tmp/simkeys/$n.json 2> /dev/null < /dev/null & pids+=($!)
                [ $((n % 5)) = 0 ] && { wait "${pids[@]}"; pids=(); }; done; [ ${#pids[@]} -gt 0 ] && wait "${pids[@]}"; done
              python3 "$HERE/ui.py" merge /tmp/simkeys/*.json > "$kb"
            fi
          fi
          for ((i=0; i<${#arg}; i++)); do ch="${arg:i:1}"; [ "$ch" = " " ] && ch=space
            if xy=$(python3 "$HERE/ui.py" find "$kb" "$ch" exact); then
              timeout 60 axe tap -x "${xy% *}" -y "${xy#* }" --udid "$UDID" >> "$OUT/input.log" 2>&1 < /dev/null || bad="$bad$ch"   # a LÖVE app makes each tap take 20-40 s
            else bad="$bad$ch"; fi; sleep 0.3; done
          if [ -z "$bad" ]; then echo "softtype \"$arg\"" >> "$OUT/sim.md"; SN=$((SN+1))
          else echo "softtype \"$arg\" FAILED for: $bad (keyboard not up?)" >> "$OUT/sim.md"; SF=$((SF+1)); fi;;
        sheet)   # tap the button with this label until iPhone's share sheet (or another popup) is up: Safari can let a tap
          # on Share go by while a page settles, and the sheet itself is drawn by another process, so only its frame shows
          up=0; for i in 1 2 3 4; do
            timeout 40 axe tap --label "$arg" --udid "$UDID" >> "$OUT/input.log" 2>&1 < /dev/null
            for j in 1 2 3 4 5; do sleep 2; UI "$OUT/ui-now.json"; python3 "$HERE/ui.py" has "$OUT/ui-now.json" "dismiss popup" && { up=1; break; }; done
            [ $up = 1 ] && break; done
          if [ $up = 1 ]; then echo "sheet \"$arg\": up (try $i)" >> "$OUT/sim.md"; SN=$((SN+1)); sleep 3
          else echo "sheet \"$arg\" FAILED: no sheet came up" >> "$OUT/sim.md"; SF=$((SF+1)); fi;;
        trytap)   # tap the element with this label if it is there; no failure if not (e.g. iOS's one-time keyboard tip "Continue")
          # when AXe refuses a label that is on screen (its press point lands on a parent that takes the tap), tap its centre
          if timeout 40 axe tap --label "$arg" --udid "$UDID" >> "$OUT/input.log" 2>&1 < /dev/null; then echo "trytap \"$arg\": tapped" >> "$OUT/sim.md"
          else UI "$OUT/ui-now.json"
            if xy=$(python3 "$HERE/ui.py" find "$OUT/ui-now.json" "$arg"); then RUN "trytap \"$arg\" (at $xy)" axe tap -x "${xy% *}" -y "${xy#* }" --udid "$UDID"
            else echo "trytap \"$arg\": not there" >> "$OUT/sim.md"; fi
          fi;;
        type) RUN "type \"$arg\"" axe type "$arg" --udid "$UDID";;
        key) RUN "key $arg" axe key "$(KEY "$a")" --udid "$UDID";;
        wait) sleep "$a";;
        landscape)   LANDSCAPE=1   # the game turns sideways after the screen was measured (SuperTuxKart, Dec 15): X and Y are then
          # landscape percentages of the wide screen
          # when the screen was already measured wide (AXe 2 reads a landscape app's tree in landscape points, Capybara
          # Dec 22: "874x402"), taps go in those points as they are; turning them again put them off the screen
          if [ "$SW" -lt "$SH" ]; then LSW=$SW; SW=$SH; SH=$LSW; ROT=1; echo "landscape: ${SW}x${SH} points on the sideways game (turned to upright points for taps)" >> "$OUT/sim.md"
          else ROT=0; echo "landscape: the screen was measured sideways already (${SW}x${SH} points), taps go as they are" >> "$OUT/sim.md"; fi
          # which points AXe itself takes differs between Macs (Turbo Race, Dec 25: sideways on an iPhone 17, upright on an
          # iPhone SE, and a refusal either way): a point far off every screen sends nothing and names AXe's own size
          pr=$(timeout 40 axe tap -x 3000 -y 3000 --udid "$UDID" 2>&1 < /dev/null | sed -nE 's/.*outside the ([0-9]+)x([0-9]+) screen.*/\1 \2/p' | head -1)
          if [ -n "$pr" ]; then read -r PW PH <<< "$pr"
            if [ "$PW" -lt "$PH" ]; then ROT=1; else ROT=0; fi
            echo "landscape: AXe takes ${PW}x${PH} points here, so taps go $([ $ROT = 1 ] && echo turned upright || echo as they are)" >> "$OUT/sim.md"
          fi;;
        area)   # "area app": X and Y from here on are inside the app's own area (see CF above)
          AREA=1; CF; echo "area app: ${CW}x${CH} points at ${CX},${CY}" >> "$OUT/sim.md";;
        serve)   # serve a folder of ci/sim (test fixtures, e.g. a podcast feed) on 127.0.0.1:PORT; the Simulator shares the Mac's network
          python3 -m http.server "${b:-8765}" --bind 127.0.0.1 --directory "$HERE/$a" > "$OUT/serve.log" 2>&1 & SRV=$!
          sleep 1; echo "serve $a on port ${b:-8765}" >> "$OUT/sim.md";;
        relaunch) timeout 60 xcrun simctl terminate "$UDID" "$BID" > /dev/null 2>&1; sleep 2   # quit and start again: do saves survive?
          RUN "relaunch" xcrun simctl launch "$UDID" "$BID";;
        grant)   # answer an iOS permission ahead (location, photos, contacts, microphone...): its alert then never shows. Quits the app if running
          RUN "grant $a" xcrun simctl privacy "$UDID" grant "$a" "$BID";;
        simlocation) RUN "simlocation $a,$b" xcrun simctl location "$UDID" set "$a,$b";;   # where the Simulator says it is (it has no fix otherwise)
        shot) xcrun simctl io "$UDID" screenshot "$OUT/sim-$a.png" > /dev/null 2>&1 && echo "shot $a" >> "$OUT/sim.md";;
        sample)   # where the app's threads spend their time for SECONDS (macOS sample; simulator apps are Mac processes):
          # sample-NAME.txt in full, and the busiest stack tops in sim.md
          spid=$(pgrep -nx "$EXE"); if [ -n "$spid" ]; then
            # sample needs to attach to the app, which macOS allows a plain user only with developer tools turned on;
            # the CI Macs have password-free sudo, so try that first (before, no sample-*.txt was ever written, Dec 15)
            { timeout $(( ${b:-5} + 240 )) sudo -n sample "$spid" "${b:-5}" -mayDie -file "$OUT/sample-$a.txt" \
                || timeout $(( ${b:-5} + 240 )) sample "$spid" "${b:-5}" -mayDie -file "$OUT/sample-$a.txt"; } > "$OUT/sample-$a.log" 2>&1
            [ -f "$OUT/sample-$a.txt" ] && sudo -n chown "$(id -u)" "$OUT/sample-$a.txt" 2>/dev/null
            [ -s "$OUT/sample-$a.txt" ] || { echo "sample $a: no output ($(tail -1 "$OUT/sample-$a.log"))" >> "$OUT/sim.md"; continue; }
            { echo "sample $a (${b:-5}s), busiest stack tops:"; awk '/Sort by top of stack/{f=1; next} f && NF {print "  " $0; if (++n >= 25) exit}' "$OUT/sample-$a.txt"; } >> "$OUT/sim.md"
          else echo "sample $a: app not running" >> "$OUT/sim.md"; fi;;
        uiat) timeout 60 axe describe-ui --point "$(X "$a" "$b"),$(Y "$a" "$b")" --udid "$UDID" > "$OUT/ui-at.json" 2>> "$OUT/input.log" < /dev/null
          echo "uiat $a $b: $(python3 "$HERE/ui.py" labels "$OUT/ui-at.json")" >> "$OUT/sim.md";;
        ui) UI "$OUT/ui-$a.json"; echo "ui $a: $(python3 "$HERE/ui.py" labels "$OUT/ui-$a.json")" >> "$OUT/sim.md";;
        health)   # the phone check of a HEALTH=1 build (droid/runtime/ios Health.java): asked for by file, as nobody can press the screenshot buttons here
          HD="$(xcrun simctl get_app_container "$UDID" "$BID" data 2>/dev/null)/Documents"; mkdir -p "$HD"; touch "$HD/lab-health.show"
          for i in $(seq 1 14); do sleep 1; [ -f "$HD/lab-health.show" ] || break; done; sleep 2; xcrun simctl io "$UDID" screenshot "$OUT/sim-health.png" > /dev/null 2>&1
          if [ -f "$HD/lab-health.txt" ] && [ ! -f "$HD/lab-health.show" ]; then cp "$HD/lab-health.txt" "$OUT/"; EP=$((EP+1)); echo "health: PASS the phone check answers: $(sed -n '2,20p' "$HD/lab-health.txt" | grep -v '^$' | head -8 | tr '\n' ';')" >> "$OUT/sim.md"
          else EF=$((EF+1)); echo "health: FAIL no phone check in this app, or it didn't answer" >> "$OUT/sim.md"; fi;;
        moving)   # "moving [SECONDS] [LEAST %]": the picture must change by itself or after the last tap: a game stuck on its logo runs and never crashes
          if WAITFOR pil.done 60 && [ -x "$PREP/pil/bin/python" ]; then MP="$PREP/pil/bin/python"; else MP=python3; fi
          xcrun simctl io "$UDID" screenshot /tmp/mv1.png > /dev/null 2>&1; sleep "${a:-4}"; xcrun simctl io "$UDID" screenshot /tmp/mv2.png > /dev/null 2>&1
          mv_=$("$MP" - /tmp/mv1.png /tmp/mv2.png <<'PM' 2>/dev/null
import sys
from PIL import Image, ImageChops
a, b = (Image.open(p).convert("L") for p in sys.argv[1:3]); w, h = a.size
box = (0, int(h * .06), w, h) if h > w else (int(w * .06), 0, w, h)   # without the status bar's clock
a, b = a.crop(box).resize((200, 200)), b.crop(box).resize((200, 200))
d = ImageChops.difference(a, b).point(lambda v: 255 if v > 8 else 0); print(f"{d.histogram()[255] / 400:.1f}")
PM
)
          if awk -v m="${mv_:-0}" -v l="${b:-0.3}" 'BEGIN{exit !(m + 0 >= l + 0)}'; then echo "moving: PASS (${mv_}% of the picture changed in ${a:-4} s)" >> "$OUT/sim.md"; EP=$((EP+1))
          else echo "moving: FAIL (${mv_:-0}% of the picture changed in ${a:-4} s: it stands still)" >> "$OUT/sim.md"; EF=$((EF+1)); fi;;
        expect)   # the text must be in the accessibility tree; retried for up to ~8 s while the screen settles
          hit=1; for i in 1 2 3 4; do UI "$OUT/ui-now.json"; python3 "$HERE/ui.py" has "$OUT/ui-now.json" "$arg" && { hit=0; break; }
            [ $WEB = 1 ] && break; sleep 2; done
          for i in 1 2; do [ $hit = 1 ] || break   # a web page? its text only shows in point lookups
            SCAN "$OUT/ui-now.json"; python3 "$HERE/ui.py" has "$OUT/ui-now.json" "$arg" && { hit=0; WEB=1; } || sleep 3; done
          if [ $hit = 0 ]; then echo "expect \"$arg\": PASS" >> "$OUT/sim.md"; EP=$((EP+1))
          else echo "expect \"$arg\": FAIL. On screen: $(python3 "$HERE/ui.py" labels "$OUT/ui-now.json")" >> "$OUT/sim.md"; EF=$((EF+1)); fi;;
        keyboard)   # "keyboard add": the app's own keyboard extension added in Settings > Keyboards, first in the list
          KB="$BID.keyboard"
          xcrun simctl spawn "$UDID" defaults write -g AppleKeyboards -array "$KB" "en_US@sw=QWERTY;hw=Automatic" >> "$OUT/input.log" 2>&1
          xcrun simctl spawn "$UDID" defaults write -g AppleKeyboardsExpanded -int 1 >> "$OUT/input.log" 2>&1
          xcrun simctl spawn "$UDID" defaults write com.apple.Preferences KeyboardLastUsed -string "$KB" >> "$OUT/input.log" 2>&1
          # the test taps come in through a pretend hardware keyboard and mouse, and iPhone then hides its on-screen keyboard:
          # keep it showing (iPhone's own setting for that), and tell the Simulator app there is no Mac keyboard attached
          xcrun simctl spawn "$UDID" defaults write com.apple.Preferences AutomaticMinimizationEnabled -bool NO >> "$OUT/input.log" 2>&1
          defaults write com.apple.iphonesimulator ConnectHardwareKeyboard -bool false >> "$OUT/input.log" 2>&1
          xcrun simctl spawn "$UDID" launchctl stop com.apple.kbd >> "$OUT/input.log" 2>&1
          { echo "keyboard add: $KB"; echo "  keyboard extensions iOS knows: $(xcrun simctl spawn "$UDID" pluginkit -m -p com.apple.keyboard-service 2>&1 | tr -s ' \n' ' ' | cut -c1-300)"; } >> "$OUT/sim.md";;
        kbtap)   # tap the app's own keyboard at X% Y% of its area (it lies at the bottom, as tall as its log says)
          if [ -z "${KBH:-}" ]; then
            # (the system log is slow to read on GitHub's Macs: a minute or more. The extlog step's copy is read first.)
            KBH=$(grep -aoE 'keyboard height [0-9]+' "$OUT/ext-log.txt" 2>/dev/null | tail -1 | grep -oE '[0-9]+$')
            [ -n "$KBH" ] || KBH=$(timeout 180 xcrun simctl spawn "$UDID" log show --last 15m --style compact --predicate "eventMessage CONTAINS 'droid: keyboard height'" 2>/dev/null | grep -oE 'keyboard height [0-9]+' | tail -1 | grep -oE '[0-9]+$')
            echo "kbtap: the keyboard is ${KBH:-unknown} points tall" >> "$OUT/sim.md"; fi
          if [ -n "${KBH:-}" ]; then RUN "kbtap $a $b" axe tap -x "$(( SW * ${a%\%} / 100 ))" -y "$(( SH - KBH + KBH * ${b%\%} / 100 ))" --udid "$UDID"
          else echo "kbtap $a $b FAILED: the keyboard's height isn't in the log (keyboard not up?)" >> "$OUT/sim.md"; SF=$((SF+1)); fi;;
        open)   # open a link in the Simulator (Safari for http): a page with a text field to type into, say
          RUN "open $a" xcrun simctl openurl "$UDID" "$a"
          case "$a" in http://*|https://*) ;; *)   # an app's own link: the Simulator first asks "Open in <app>?" (a real widget tap doesn't)
            for i in 1 2 3 4 5 6; do sleep 2; UI "$OUT/ui-now.json"
              if xy=$(python3 "$HERE/ui.py" find "$OUT/ui-now.json" "Open" exact); then
                RUN "  answered Open (at $xy)" axe tap -x "${xy% *}" -y "${xy#* }" --udid "$UDID"; break; fi; done;; esac;;
        typed)   # what a fixtures/keyboard page's text box holds, as the page last reported it (it asks the serve step's server)
          got=$(grep -aoE "GET /typed\?v=[^& ]*" "$OUT/serve.log" 2>/dev/null | tail -1 | sed 's/.*v=//' | python3 -c "import sys,urllib.parse; print(urllib.parse.unquote(sys.stdin.read().strip()))")
          if [ "$got" = "$arg" ]; then echo "typed \"$arg\": PASS" >> "$OUT/sim.md"; EP=$((EP+1))
          else echo "typed \"$arg\": FAIL (the text box holds \"$got\")" >> "$OUT/sim.md"; EF=$((EF+1)); fi;;
        memory)   # memory of the app and of its extensions (a keyboard has about 48-70 MB before iOS stops it): macOS footprint
          { echo "memory $a:"; for mp in $(pgrep -f "/$EXE\$" ; pgrep -f "\.appex/$EXE"); do
              pth=$(ps -o command= -p "$mp" 2>/dev/null | cut -c1-200); fp=$(footprint -p "$mp" 2>/dev/null | grep -m1 -iE "^ *(phys_footprint|Footprint):|footprint" | tr -s ' ')
              echo "  pid $mp ${pth##*/Bundle/Application/} : ${fp:-$(ps -o rss= -p "$mp" | awk '{printf "rss %d MB", $1/1024}')}"; done | sort -u; } >> "$OUT/sim.md";;
        groupfiles)   # the pictures the app drew for its iPhone widgets (droid-widgets/ in its app group, or its own folder without one)
          gdir=$(xcrun simctl get_app_container "$UDID" "$BID" "group.$BID" 2>/dev/null); [ -d "$gdir/droid-widgets" ] || gdir="$(xcrun simctl get_app_container "$UDID" "$BID" data 2>/dev/null)/Documents/.."
          n=0; for f in "$gdir"/droid-widgets/*.png; do [ -f "$f" ] && cp "$f" "$OUT/widget-$a-$(basename "$f")" && n=$((n+1)); done
          echo "groupfiles $a: $n widget picture(s) from $(echo "$gdir" | sed 's#.*/Containers/#Containers/#'); $(cat "$gdir"/droid-widgets/*.json 2>/dev/null | head -c 400)" >> "$OUT/sim.md";;
        extlog)   # the extensions' own log lines (they don't write to the app's console): droid lines from the system log
          timeout 120 xcrun simctl spawn "$UDID" log show --last 10m --style compact --predicate "eventMessage CONTAINS 'droid'" > "$OUT/ext-log.txt" 2>&1
          { echo "extlog: $(grep -c . "$OUT/ext-log.txt") lines (ext-log.txt); keyboard lines:"; grep -aE "keyboard|extension|droid-crash|droid-missing|perf: keyboard" "$OUT/ext-log.txt" | grep -v "$EXE\[.*content frame" | grep -v "log run noninteractively" | tail -25 | cut -c1-1500 | sed 's/^/  /'; } >> "$OUT/sim.md";;
        ''|'#'*) ;;
        *) echo "unknown step: $line" >> "$OUT/sim.md"; SF=$((SF+1));;
      esac
    done 3< "$STEPS"
    sleep 1; kill -INT $REC 2>/dev/null; wait $REC 2>/dev/null; rm -f "$OUT/ui-now.json"
    [ -n "${SRV:-}" ] && kill "$SRV" 2>/dev/null
    PH "steps done"
    # running right after the steps? (the recording's GIF work below can take minutes and starve a 3D game of CPU:
    # SuperTuxKart was gone by the end of it in batch 26 with no crash report)
    if ALIVE; then ENDED=running; echo "after the steps: still running" >> "$OUT/sim.md"
    else ENDED=gone; echo "after the steps: NOT running" >> "$OUT/sim.md"; fi
    # the app has shown what it does: stopped now, because a game drawing on a Mac without a graphics chip takes every
    # core, and turning the recording into a GIF beside it took 5 minutes (Beltz, Dec 22) instead of seconds
    [ "$ENDED" = running ] && { xcrun simctl io "$UDID" screenshot "$OUT/sim-end.png" > /dev/null 2>&1; timeout 60 xcrun simctl terminate "$UDID" "$BID" > /dev/null 2>&1; }
    # recording -> frames (AVFoundation, through a small Swift script: no ffmpeg on GitHub's Macs) -> GIF + contact sheet.
    # The full-size .mov is too big to keep (180 MB for a few minutes): a small .mp4 copy is kept instead.
    rm -rf /tmp/simframes; mkdir -p /tmp/simframes
    if WAITFOR frames.done 120 && [ -x "$PREP/frames" ]; then FR=("$PREP/frames"); else FR=(swift "$HERE/frames.swift"); fi   # compiled by prep.sh
    [ -s "$OUT/sim-steps.mov" ] && timeout 240 "${FR[@]}" "$OUT/sim-steps.mov" /tmp/simframes 24 >> "$OUT/record.log" 2>&1
    # on-screen frame rate for any engine: frames per second in which the picture changed (fps.swift)
    { ls -l "$OUT/sim-steps.mov"; [ -s "$OUT/sim-steps.mov" ] && if [ -x "$PREP/fps" ]; then timeout 300 "$PREP/fps" "$OUT/sim-steps.mov"; else timeout 300 swift "$HERE/fps.swift" "$OUT/sim-steps.mov"; fi; echo "fps.swift exit $?"; } > "$OUT/fps.txt" 2>&1
    grep "^fps:" "$OUT/fps.txt" | tee -a "$OUT/sim.md"
    [ -s "$OUT/sim-steps.mov" ] && timeout 240 avconvert --preset PresetLowQuality --source "$OUT/sim-steps.mov" --output "$OUT/sim-steps.mp4" >> "$OUT/record.log" 2>&1
    rm -f "$OUT/sim-steps.mov"
    if WAITFOR pil.done 120 && [ -x "$PREP/pil/bin/python" ]; then PY="$PREP/pil/bin/python"   # set up by prep.sh
    else python3 -m venv /tmp/pilv > /dev/null 2>&1 && timeout 180 /tmp/pilv/bin/pip install -q pillow > /dev/null 2>&1; PY=/tmp/pilv/bin/python; fi
    "$PY" - "$OUT" /tmp/simframes <<'PY' >> "$OUT/record.log" 2>&1
import glob, os, sys
from PIL import Image
out, fr = sys.argv[1], sys.argv[2]
fs = sorted(glob.glob(fr + "/f*.png"))   # frames from the recording, else the step screenshots
if not fs: fs = [f for f in sorted(glob.glob(out + "/sim-*.png"), key=os.path.getmtime) if not f.endswith("sim-sheet.png")]
ims = [Image.open(f).convert("RGB") for f in fs]
ims = [i.resize((200, int(200 * i.height / i.width))) for i in ims]
if ims:
    ims[0].save(out + "/sim-steps.gif", save_all=True, append_images=ims[1:], duration=700, loop=0)
    pick = ims if len(ims) <= 12 else [ims[round(k * (len(ims) - 1) / 11)] for k in range(12)]
    h = max(i.height for i in pick); cols = min(6, len(pick)); rows = (len(pick) + cols - 1) // cols
    sheet = Image.new("RGB", (cols * 204, rows * (h + 4)), "white")
    for n, i in enumerate(pick): sheet.paste(i, ((n % cols) * 204, (n // cols) * (h + 4)))
    sheet.save(out + "/sim-sheet.png")
    print("frames:", len(fs), "from", "recording" if fs[0].startswith(fr) else "screenshots")
PY
    PH "recording turned into GIF and contact sheet"
    [ -s "$OUT/sim-sheet.png" ] && echo "recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; $(tail -1 "$OUT/record.log"))" >> "$OUT/sim.md"
  fi
  [ "$SF" -gt 0 ] && { echo "## input errors (last lines)" >> "$OUT/sim.md"; tail -8 "$OUT/input.log" >> "$OUT/sim.md" 2>/dev/null; }
fi
if [ "${ENDED:-}" = running ] || { [ -z "${ENDED:-}" ] && ALIVE; }; then
  echo "RESULT: still running after ${WAIT}s" | tee -a "$OUT/sim.md"; ok=0
else
  echo "RESULT: NOT running after ${WAIT}s (crashed or quit)" | tee -a "$OUT/sim.md"; ok=1
fi
# crash reports written since launch. ReportCrash can take a minute over a very big app (Flappy Bird's 32-bit build:
# it was still reading the 120 MB executable when this looked, Dec 25), so an app that is gone waits up to 90 s for one
if [ -n "$GONE" ]; then
  for k in $(seq 1 18); do find ~/Library/Logs/DiagnosticReports -name "*.ips" -newermt "@$before" 2>/dev/null | grep -qi "$EXE" && break; sleep 5; done
fi
for f in $(find ~/Library/Logs/DiagnosticReports -name "*.ips" -newermt "@$before" 2>/dev/null | grep -i "$EXE"); do
  cp "$f" "$OUT/"; echo "## crash report $(basename "$f")" >> "$OUT/sim.md"
  python3 - "$f" >> "$OUT/sim.md" <<'P'
import json,sys
t=open(sys.argv[1]).read().split('\n',1)
try:
    d=json.loads(t[1]); e=d.get('exception',{}); print('exception:',e.get('type'),e.get('signal'),d.get('termination',{}).get('indicator'))
    th=[x for x in d.get('threads',[]) if x.get('triggered')]
    imgs=d.get('usedImages',[])
    for fr in (th[0]['frames'][:15] if th else []):
        im=imgs[fr['imageIndex']]['name'] if fr.get('imageIndex') is not None and fr['imageIndex']<len(imgs) else '?'
        print('  ',im,fr.get('symbol','?'),'+%#x' % fr.get('imageOffset',0))
    if d.get('asi'): print('asi:',d['asi'])
    if th and th[0].get('threadState'):   # the faulting thread's registers: x0-x28, fp, lr, sp, pc, far
        ts=th[0]['threadState']; xs=ts.get('x',[])
        print('   regs:',' '.join('x%d=%#x' % (k, r.get('value',0)) for k, r in enumerate(xs[:29])))
        print('   ', ' '.join('%s=%#x' % (n, ts[n].get('value',0)) for n in ('fp','lr','sp','pc','far') if n in ts))
except Exception as x: print('could not read report:',x)
P
done
# engines that log through Apple's system log (Godot, Unity, SDL) don't show in the console file: save that log too
timeout 120 xcrun simctl spawn "$UDID" log show --start "$(date -r "$before" '+%Y-%m-%d %H:%M:%S')" --style compact \
  --predicate "process == '$EXE'" 2>/dev/null | grep -viE '^Timestamp|restoration' | head -20000 > "$OUT/sim-applog.log"   # from the start: the first errors matter most
# an app that is gone: how it ended, in RunningBoard's words (a signal, or an exit code), whatever it wrote itself
if [ -n "$GONE" ]; then
  timeout 120 xcrun simctl spawn "$UDID" log show --start "$(date -r "$before" '+%Y-%m-%d %H:%M:%S')" --style compact \
    --predicate "eventMessage CONTAINS 'Process exited' OR eventMessage CONTAINS 'termination reported'" 2>/dev/null \
    | grep -i "$BID" | sed 's/^/how it ended: /' | cut -c1-400 | tail -3 >> "$OUT/sim.md"
fi
# an app gone in seconds that wrote nothing at all (Flappy Bird's 32-bit build, Dec 25): the system's own words on why
# it ended (launchd, RunningBoard, the kernel's code-signing checks) name the process only by its bundle id or pid
if [ -n "$GONE" ] && [ ! -s "$OUT/sim-console.log" ] && [ ! -s "$OUT/sim-applog.log" ]; then
  echo "## system log about the app (it wrote nothing itself)" >> "$OUT/sim.md"
  timeout 120 xcrun simctl spawn "$UDID" log show --start "$(date -r "$before" '+%Y-%m-%d %H:%M:%S')" --style compact \
    --predicate "eventMessage CONTAINS[c] '$BID' OR eventMessage CONTAINS[c] '$EXE'" 2>/dev/null | grep -viE '^Timestamp' \
    | tee "$OUT/sim-system.log" | grep -iE "exit|termin|kill|crash|signal|denied|fail|dyld|jetsam|memory|code sign|launch" | head -40 >> "$OUT/sim.md"
  timeout 60 log show --last 5m --style compact --predicate "eventMessage CONTAINS[c] '$EXE'" 2>/dev/null | grep -viE '^Timestamp' \
    | grep -iE "exit|termin|kill|crash|signal|denied|fail|dyld|code sign|cs_|amfi" | head -30 >> "$OUT/sim.md"
fi
# the first distinct errors say more than the last ones, which often just repeat; the same error with
# another object name, number or address counts once, with how many times it came
echo "## first distinct errors (app output, then system log)" >> "$OUT/sim.md"
python3 "$HERE/ui.py" errors "$OUT/sim-console.log" "$OUT/sim-applog.log" >> "$OUT/sim.md"
# Android-lite apps: the perf probe's lines (launch to first frame, frame rate and missed frames each second something moved, tap to frame)
PF="$OUT/sim-console.log"; grep -aq "perf: " "$PF" 2>/dev/null || PF="$OUT/sim-applog.log"
if grep -aq "perf: " "$PF" 2>/dev/null; then echo "## smoothness (perf probe)" >> "$OUT/sim.md"; grep -a "perf: " "$PF" | sed 's/.*perf: /perf: /' | head -80 >> "$OUT/sim.md"; fi
echo "## last lines of the app's output" >> "$OUT/sim.md"
tail -40 "$OUT/sim-console.log" >> "$OUT/sim.md" 2>/dev/null
echo "## app's system log (last lines, full in sim-applog.log)" >> "$OUT/sim.md"; tail -25 "$OUT/sim-applog.log" >> "$OUT/sim.md"
PH "logs read, done"
{ echo "## where the time went"; cat "$OUT/sim-timing.txt"; [ -f "$PREP/prep.log" ] && { echo "### prep.sh (background, from job start)"; cat "$PREP/prep.log"; }; } >> "$OUT/sim.md"
# one summary line at the top of sim.md
crashes=$(grep -c '^## crash report' "$OUT/sim.md")
running=$( [ "$ok" = 0 ] && echo 'still running' || echo 'NOT running')
[ "$ok" = 0 ] && [ "$SF" = 0 ] && [ "$EF" = 0 ] && verdict=PASS || { verdict=FAIL; ok=1; }
sum="SUMMARY: $verdict. $(grep -q '^launched' "$OUT/sim.md" && echo launched || echo 'NOT launched'), $running, crash reports $crashes"
[ -n "$STEPS" ] && sum="$sum, steps $SN ok / $SF failed, expects $EP passed / $EF failed"
{ echo "$sum"; echo; cat "$OUT/sim.md"; } > "$OUT/sim.md.new" && mv "$OUT/sim.md.new" "$OUT/sim.md"; echo "$sum"
exit $ok
