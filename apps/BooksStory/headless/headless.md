SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'To a world where words charm,' -> nothing changed
- tap 'incredible adventures! Let's s' -> nothing changed
- tap 'Language preferences' -> nothing changed
- tap 'Deutsch' -> the screen changed
- tap 'English' -> the screen changed
- tap 'Español' -> the screen changed
- tap 'Français' -> the screen changed
- tap 'Italiano' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 7.0 ms, worst 27.3 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start ua.acclorite.book_story density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/INFO: Successfully initialized setting: [letter_spacing].
I/INFO: Updating setting: [letter_spacing].
I/INFO: Updating setting: [font].
I/INFO: Successfully initialized setting: [font_size].
I/INFO: Updating setting: [font_size].
I/INFO: Successfully initialized setting: [guide].
I/INFO: Updating setting: [language].
I/INFO: Updating setting: [guide].
I/INFO: Successfully initialized setting: [font_style].
I/INFO: Updating setting: [font_style].
I/INFO: Successfully initialized setting: [keep_screen_on].
I/INFO: Updating setting: [keep_screen_on].
I/INFO: Successfully initialized setting: [cutout_padding].
I/INFO: Successfully initialized setting: [pure_dark].
I/INFO: Updating setting: [pure_dark].
I/INFO: Successfully initialized setting: [hide_bars_on_fast_scroll].
I/INFO: Updating setting: [hide_bars_on_fast_scroll].
I/INFO: Updating setting: [paragraph_indentation_int].
I/INFO: Updating setting: [vertical_padding].
I/INFO: Successfully initialized setting: [line_height].
I/INFO: Updating setting: [line_height].
I/INFO: Successfully initialized setting: [side_padding].
I/INFO: Updating setting: [side_padding].
I/INFO: Updating setting: [cutout_padding].
I/INFO: Updating setting: [font_thickness].
I/INFO: Updating setting: [paragraph_height].
I/INFO: Updating setting: [fast_color_preset_change].
I/INFO: Successfully initialized setting: [font_thickness].
I/INFO: Updating setting: [double_click_translation].
I/INFO: Successfully initialized setting: [paragraph_height].
I/INFO: Updating setting: [text_alignment].
I/INFO: Updating setting: [fullscreen].
I/INFO: Successfully initialized setting: [vertical_padding].
I/INFO: Successfully initialized setting: [theme].
I/INFO: Updating setting: [theme].
I/INFO: Successfully initialized setting: [double_press_exit].
I/INFO: Updating setting: [double_press_exit].
I/INFO: Successfully initialized setting: [theme_contrast].
I/INFO: Updating setting: [theme_contrast].
I/INFO: Successfully initialized setting: [absolute_dark].
I/INFO: Updating setting: [absolute_dark].
I/INFO: Successfully initialized setting: [double_click_translation].
I/INFO: Successfully initialized setting: [text_alignment].
I/INFO: Successfully initialized setting: [paragraph_indentation_int].
I/INFO: Successfully initialized setting: [font].
I/INFO: Successfully initialized setting: [fast_color_preset_change].
I/INFO: Successfully initialized setting: [dark_theme].
I/INFO: Updating setting: [dark_theme].
I/INFO: Successfully initialized setting: [language].
I/INFO: Successfully initialized setting: [fullscreen].
I/INFO: Successfully initialized setting: [perception_expander_thickness].
I/INFO: Updating setting: [perception_expander_thickness].
I/INFO: Successfully initialized setting: [custom_screen_brightness].
I/INFO: Updating setting: [custom_screen_brightness].
I/INFO: Successfully initialized setting: [perception_expander_padding].
I/INFO: Updating setting: [perception_expander_padding].
I/INFO: Successfully initialized setting: [screen_brightness].
I/INFO: Updating setting: [screen_brightness].
I/INFO: Successfully initialized setting: [perception_expander].
I/INFO: Successfully initialized setting: [horizontal_gesture].
I/INFO: Successfully initialized setting: [horizontal_gesture_scroll].
I/INFO: Successfully initialized setting: [horizontal_gesture_sensitivity].
I/INFO: Updating setting: [horizontal_gesture_sensitivity].
I/INFO: Updating setting: [horizontal_gesture_scroll].
I/INFO: Successfully initialized setting: [horizontal_gesture_alpha_anim_bool].
I/INFO: Updating setting: [horizontal_gesture_alpha_anim_bool].
I/INFO: Updating setting: [perception_expander].
I/INFO: Updating setting: [horizontal_gesture].
I/INFO: Successfully initialized setting: [highlighted_reading_thickness].
I/INFO: Successfully initialized setting: [chapter_title_alignment].
I/INFO: Updating setting: [highlighted_reading_thickness].
I/INFO: Successfully initialized setting: [images].
I/INFO: Successfully initialized setting: [bottom_bar_padding].
I/INFO: Updating setting: [images].
I/INFO: Updating setting: [chapter_title_alignment].
I/INFO: Updating setting: [bottom_bar_padding].
I/INFO: Successfully initialized setting: [images_captions].
I/INFO: Updating setting: [images_captions].
I/INFO: Successfully initialized setting: [images_corners_roundness].
I/INFO: Updating setting: [images_corners_roundness].
I/INFO: Successfully initialized setting: [horizontal_gesture_pull_anim].
I/INFO: Updating setting: [horizontal_gesture_pull_anim].
I/INFO: Successfully initialized setting: [highlighted_reading].
I/INFO: Updating setting: [highlighted_reading].
I/INFO: Successfully initialized setting: [screen_orientation].
I/INFO: Successfully initialized all 43 settings.
I/INFO: Updating setting: [screen_orientation].
I/INFO: Successfully initialized setting: [images_alignment].
I/INFO: Updating setting: [images_alignment].
I/INFO: Successfully initialized setting: [progress_bar].
I/INFO: Successfully initialized setting: [images_color_effects].
I/INFO: Updating setting: [progress_bar].
I/INFO: Successfully initialized setting: [progress_bar_padding].
I/INFO: Updating setting: [progress_bar_padding].
I/INFO: Successfully initialized setting: [progress_bar_alignment].
I/INFO: Successfully initialized setting: [progress_count].
I/INFO: Successfully initialized setting: [images_width].
I/INFO: Updating setting: [images_color_effects].
I/INFO: Successfully initialized setting: [library_auto_grid_size].
I/INFO: Updating setting: [progress_count].
I/INFO: Updating setting: [progress_bar_alignment].
I/INFO: Updating setting: [images_width].
I/INFO: Successfully initialized setting: [library_grid_size].
I/INFO: Successfully initialized setting: [library_title_position].
I/INFO: Updating setting: [library_auto_grid_size].
I/INFO: Successfully initialized setting: [progress_bar_font_size].
I/INFO: Updating setting: [library_grid_size].
I/INFO: Updating setting: [library_title_position].
I/INFO: Updating setting: [progress_bar_font_size].
I/INFO: Successfully initialized setting: [library_layout].
I/INFO: Updating setting: [library_layout].
I/INFO: Successfully initialized setting: [library_show_read_button].
I/INFO: Successfully initialized setting: [library_show_progress].
I/INFO: Updating setting: [library_show_progress].
I/INFO: Updating setting: [library_show_read_button].
I/INFO: Successfully initialized setting: [library_show_book_count].
I/INFO: Updating setting: [library_show_book_count].
I/INFO: Successfully initialized setting: [library_show_category_tabs].
I/INFO: Successfully initialized setting: [library_show_default_tab].
I/INFO: Updating setting: [library_show_default_tab].
I/INFO: Updating setting: [library_show_category_tabs].
I/INFO: Successfully initialized setting: [library_sort_order_descending].
I/INFO: Updating setting: [library_sort_order_descending].
I/INFO: Updating setting: [library_per_category_sort].
I/INFO: Updating setting: [browse_layout].
I/INFO: Successfully initialized setting: [browse_layout].
I/INFO: Successfully initialized setting: [browse_auto_grid_size].
I/INFO: Updating setting: [browse_auto_grid_size].
I/INFO: Updating setting: [library_sort_order].
I/INFO: Successfully initialized setting: [library_sort_order].
I/INFO: Successfully initialized setting: [library_per_category_sort].
I/INFO: Successfully initialized setting: [browse_sort_order].
I/INFO: Successfully initialized setting: [browse_sort_order_descending].
I/INFO: Updating setting: [browse_sort_order].
I/INFO: Updating setting: [browse_sort_order_descending].
I/INFO: Successfully initialized setting: [browse_grid_size].
I/INFO: Updating setting: [browse_grid_size].
I/INFO: Successfully initialized setting: [browse_pinned_paths].
I/INFO: Successfully initialized setting: [browse_included_filter_items].
I/INFO: Updating setting: [browse_pinned_paths].
I/INFO: Updating setting: [browse_included_filter_items].
I/INFO: Successfully initialized all 70 settings.
I/INFO: Searching for books with query: "".
I/INFO: Getting all history.
I/INFO: Successfully found [0] books.
I/INFO: Searching for files with query: "".
I/INFO: Successfully got 0 grouped history entries.
I/INFO: Successfully found [0] files.
I/INFO: Getting color presets.
I/INFO: Successfully got [0] color presets.
I/INFO: Updating [-1] color preset.
I/INFO: Successfully updated [-1] color preset.
I/INFO: Getting color presets.
I/INFO: Successfully got [1] color presets.
I/INFO: Selecting [1] color preset.
I/INFO: Successfully selected [1] color preset.
I/INFO: Getting color presets.
I/INFO: Successfully got [1] color presets.
I/INFO: Getting all categories.
I/INFO: Successfully got [1] categories.
D/ProfileInstaller: Installing profile for ua.acclorite.book_story
I/INFO: Updating setting: [language].
I/INFO: Updating setting: [language].
I/INFO: Updating setting: [language].
I/INFO: Updating setting: [language].
I/INFO: Updating setting: [language].
```
