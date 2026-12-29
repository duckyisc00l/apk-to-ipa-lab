SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 6 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'English (US)' -> opened ChooseLexiconActivity
- tap 'Sprint' -> opened ChooseGameModeActivity
- tap 'High Score' -> opened HighScoresActivity
- tap 'New Game' -> opened GameActivity
- tap 'Multiplayer' -> opened NewMultiplayerActivity
- tap 'About' -> nothing changed
- tap 'Preferences' -> opened SettingsActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 24 views measured
- one-view relayout: 0.56 ms, 20 views measured

## Speed on the bench (taps)
- tap response: median 19.3 ms, worst 120.8 ms over 7 taps
- frame rate after taps: 58.9 fps (12 of 630 frames dropped)

## Notes (system actions)
- open https://github.com/lexica/lexica

## Log (last 200 lines)
```
droid: start com.serwylo.lexica density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
I/MigrateScoresFromPrefs: Sorry, we need to clear your current game. Apologies if you had a wonderful game going, it is just too difficult to migrate this to the new game mode system. Hopefully the improvements gained by this new structure make it worth it! Thanks.
I/MigrateScoresFromPrefs: Creating default game modes.
I/MigrateScoresFromPrefs: Inserting game mode: Sprint
I/MigrateScoresFromPrefs: Inserting game mode: Marathon
I/MigrateScoresFromPrefs: Inserting game mode: Beginner
I/MigrateScoresFromPrefs: Inserting game mode: Letter Points
I/MigrateScoresFromPrefs: Looking through legacy preferences to find high scores and migrate to the database.
I/MigrateScoresFromPrefs: Cannot record other stats like max possible score for that run because they are not available in the older version of Lexica.
I/GameModeRepository: No current game mode stored (perhaps first run?). Choosing the first game mode from the list of modes.
I/GameModeRepository: Remembering the current game mode: Game Mode [id: 1, type: SPRINT]
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Game: Initializing en_US dictionary
D/Game: Generated new board with 191 words
D/Game: Tick 179985
D/Game: Tick 179961
D/Game: Tick 179937
D/Game: Tick 179912
D/Game: Tick 179888
D/Game: Tick 179864
D/Game: Tick 179840
D/Game: Tick 179816
D/Game: Tick 179791
D/Game: Tick 179767
D/Game: Tick 179743
D/Game: Tick 179719
D/Game: Tick 179695
D/Game: Tick 179670
D/Game: Tick 179646
D/Game: Tick 179633
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/Game: Initializing en_US dictionary
D/Game: Generated new board with 81 words
D/NewMultiplayerActivity: Preparing multiplayer game: https://lexica.github.io/m/?b=cyx1LGwsdCxpLGQseixuLHIsZSxnLG4sYSxvLHQsbw&l=en_US&t=180&m=3&mv=20017&v=30018&s=w
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
headless: open https://github.com/lexica/lexica
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
```
