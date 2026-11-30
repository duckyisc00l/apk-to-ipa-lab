#!/bin/bash
# Make a LÖVE game ask iOS for its keyboard. Usage: ci/love/shim.sh in.love out.love
# A phone has no always-on keyboard: iOS only shows it after love.keyboard.setTextInput(true), and games written for
# a PC never call it. The shim renames the game's main.lua and adds a new main.lua that loads it, then wraps the
# touch/mouse callbacks: the first touch turns text input on if the game has love.textinput.
set -e
in="$(cd "$(dirname "$1")" && pwd)/$(basename "$1")"; out="$(cd "$(dirname "$2")" && pwd)/$(basename "$2")"
d=$(mktemp -d); (cd "$d" && unzip -q "$in")
root=$(dirname "$(find "$d" -maxdepth 3 -name main.lua | awk '{print length, $0}' | sort -n | head -1 | cut -d' ' -f2-)")
mv "$root/main.lua" "$root/main_game.lua"
cat > "$root/main.lua" <<'LUA'
-- iOS keyboard shim (added by the apk-to-ipa lab)
love.filesystem.load("main_game.lua")()
local function want()
  if love.textinput and love.keyboard and love.keyboard.hasTextInput and not love.keyboard.hasTextInput() then
    love.keyboard.setTextInput(true)
  end
end
for _, name in ipairs({ "touchpressed", "mousepressed" }) do
  local orig = love[name]
  love[name] = function(...) want(); if orig then return orig(...) end end
end
LUA
cat >> "$root/main.lua" <<'LUA'

-- (added by the apk-to-ipa lab) 1. log what LÖVE receives, with a frame number: a key whose down and up arrive in the same
-- frame (AXe's instant `key` step) shows as two EV lines with the same frame. Games that read "pressed this frame" miss it.
local frame = 0
for _, n in ipairs({ "keypressed", "keyreleased", "textinput", "mousepressed", "mousereleased", "touchpressed" }) do
  local h = love.handlers and love.handlers[n]
  if h then love.handlers[n] = function(a, ...)
    print(string.format("EV:%s %s frame=%d t=%.3f", n, tostring(a), frame, love.timer.getTime())); return h(a, ...) end end
end
-- 2. optional fit (env TC_FIT=WxH at packing time): a PC game drawn for a fixed window (800x600) is cropped on a phone screen,
-- because LÖVE iOS always opens a full-screen window and the game does not scale. Draw it scaled and centred instead.
local wrapped
local function wrapdraw()
  if not FIT_W or love.draw == wrapped then return end
  local orig = love.draw
  wrapped = function(...)
    local w, h = love.graphics.getDimensions()
    local sc = math.min(w / FIT_W, h / FIT_H); local ox, oy = (w - FIT_W * sc) / 2, (h - FIT_H * sc) / 2
    love.graphics.push(); love.graphics.translate(ox, oy); love.graphics.scale(sc); love.graphics.setScissor(ox, oy, FIT_W * sc, FIT_H * sc)
    if orig then orig(...) end
    love.graphics.setScissor(); love.graphics.pop()
  end
  love.draw = wrapped
end
local uo = love.update
love.update = function(...) frame = frame + 1; wrapdraw(); if uo then return uo(...) end end
wrapdraw()
LUA
fit="${TC_FIT:-}"; if [ -n "$fit" ]; then fw="${fit%x*}"; fh="${fit#*x}"; else fw=nil; fh=nil; fi
{ echo "local FIT_W, FIT_H = $fw, $fh"; cat "$root/main.lua"; } > "$root/main.new" && mv "$root/main.new" "$root/main.lua"
rm -f "$out"; (cd "$d" && zip -qr "$out" .)
