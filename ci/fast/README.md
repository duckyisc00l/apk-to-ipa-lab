# Fast routes: no Xcode compile per game

Most engines ship the same engine binary for every game; only the game's data changes. So the iPhone app is
compiled **once per engine version** ("shell", stored as an asset of the `engine-shells` release, or
`web-shell` for the web route), and each game's data is dropped into it **on Linux** with `pack.py`.
A Mac is only used the first time an engine version (or React Native add-on set) is seen.

| Route | What is swapped in | Shell key |
|---|---|---|
| `route-web-fast` | `www/` + Info.plist (`AppKind`, `AppStartPage`) | `web-shell` (rebuilt by `fast-shell.yml` when `ci/web/template` changes) |
| `route-love-fast` | `game.love` (with the keyboard shim) | `love-<LÖVE release>` |
| `route-godot-fast` | `<name>.pck`, exported on Linux with the same Godot + iOS preset | `godot-<version>` |
| `route-renpy-fast` | `base/game/` | `renpy-<version>` |
| `route-gamemaker-fast` | `game/` (data file + files beside it) | `gamemaker-<Butterscotch commit>-<hash of ci/gamemaker>` |
| `route-unreal-rebuild`, `route-unreal-ue5` | level rebuilt as a Godot 4 project → its `.pck` (via the reusable `godot-fast-ipa.yml`) | `godot-<version>` |
| `route-rn-fast` | `main.jsbundle`, `prelude.js`, images, fonts; module name via `RNModuleName` | `rn-<RN version>-<engine>-<hash of add-ons>` |

Every fast route is `prep` (Linux) → `shell` (Mac, skipped when the shell exists) → `pack` (Linux).

Not shell-able (the game's own code must be compiled): Unity (IL2CPP), Flutter, .NET, libGDX (MobiVM),
Cocos (bindings generated per game), SwiftUI rewrites, Godot games with C# or iOS GDExtensions (use `route-godot`).
Their Mac jobs put `ci/fast/bin` first on PATH: that `xcodebuild` wrapper adds arm64-only, no dSYM, no index store and
whole-module Swift to phone builds.

Tools:
- `pack.py`: shell zip + `--put/--merge/--replace/--rmtree/--set/--icon` → unsigned IPA.
- `shells.sh has|get|put`: the `engine-shells` release.
- `inject.py`: web route (reads a `ci/web/make.py` project).
- `rn_runtime_name.py`, `godot_orient.py`: helpers.

To force a shell rebuild, delete its asset from the `engine-shells` release.

## Simulator check (no compile)

Each fast route also keeps a Simulator shell (`<key>-sim.zip`; `web-shell-sim.zip` for web), built once on an
Intel Mac. The pack job puts the same game data into it (`sim/app.zip`), and `fast-sim.yml` runs it:
an Apple-chip Mac (`macos-15`) if one starts within 4 minutes, else Intel (`ci/sim/race.sh`).
`ci/sim/prep.sh` gets AXe, the frame grabber and Pillow ready in the background, and boots the simulator only
in jobs that build nothing (`SIM_PREP_BOOT=1`). Every run's `sim.md` ends with "where the time went".
Unity: `unity-build` mode `both` exports phone + Simulator projects in one Unity run and builds them on two Macs.
