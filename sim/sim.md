SUMMARY: FAIL. stopped after 80 minutes (last lines below)
app: com.duckyisc00l.antennapodsoak (AntennaPodSoak)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
env for the app: LAB_LEAKS=1
com.duckyisc00l.antennapodsoak: 21192
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
no screen recording (# norecord)
serve fixtures/podcast on port 8765
trytap "Allow": not there
expect "Subscriptions": PASS
tapon "Subscriptions" (at 281 808) (input stopped part way: may have gone through)
tapon "Add podcast" (at 358 732) FAILED: Error: The input was refused. No input was sent.
tapon "Add podcast by RSS address" FAILED: not on screen. On screen: 3:34 AM | Dynamic Island, Empty | 100% battery power | Not charging | To subscribe to a podcast, press the plus icon below. | Add podcast | Home | Queue | Subscriptions | More
trytap "RSS address": not there
type "http://127.0.0.1:8765/feed.xml" (input stopped part way: may have gone through)
tapon "Confirm" FAILED: not on screen. On screen: 3:36 AM | Dynamic Island, Empty | 100% battery power | Not charging | To subscribe to a podcast, press the plus icon below. | Add podcast | Home | Queue | Subscriptions | More
tapon "Subscribe" (at 200 476) (try 3)
trytap "Download": not there
shot subscribed
tapon "Home" (at 40 808) (input stopped part way: may have gone through)
memory start:
  pid 21192 AA521CEB-ED25-444C-B58F-0A71214397D4/AntennaPodSoak.app/AntennaPodSoak : AntennaPodSoak [21192]: 64-bit Footprint: 170 MB (16384 bytes per page)
tapon "Queue"
tapon "Inbox" (at 201 808) (try 2)
swipe 50%,75% -> 50%,35% (input stopped part way: may have gone through)
tapon "Subscriptions"
trytap "Lab Test Cast": not there
swipe 50%,75% -> 50%,35%
tapon "Home"
tapon "More"
tapon "Settings" (at 253 750) (try 2)
swipe 50%,80% -> 50%,25% (input stopped part way: may have gone through)
key escape (input stopped part way: may have gone through)
trytap "Navigate up": tapped
tapon "Home" (at 45 94) (try 8)
memory round:
  pid 21192 AA521CEB-ED25-444C-B58F-0A71214397D4/AntennaPodSoak.app/AntennaPodSoak : AntennaPodSoak [21192]: 64-bit Footprint: 175 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (21192), not restarted
tapon "Queue"
tapon "Inbox" (at 201 808)
swipe 50%,75% -> 50%,35% (try 6)
tapon "Subscriptions" (at 281 808)
trytap "Lab Test Cast": not there
swipe 50%,75% -> 50%,35%
tapon "Home"
tapon "More"
tapon "Settings"
swipe 50%,80% -> 50%,25% (input stopped part way: may have gone through)
key escape (input stopped part way: may have gone through)
trytap "Navigate up" (at 12 94) (try 5)
tapon "Home" (at 45 94)
memory round:
  pid 21192 AA521CEB-ED25-444C-B58F-0A71214397D4/AntennaPodSoak.app/AntennaPodSoak : AntennaPodSoak [21192]: 64-bit Footprint: 175 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (21192), not restarted
tapon "Queue"
tapon "Inbox" (at 201 808)
swipe 50%,75% -> 50%,35%
tapon "Subscriptions"
trytap "Lab Test Cast": not there
swipe 50%,75% -> 50%,35% FAILED: Error: The input was refused. No input was sent.
tapon "Home" (at 40 808) (try 5)
tapon "More" (at 361 808)
tapon "Settings"
swipe 50%,80% -> 50%,25% (try 3)
key escape (try 2)
trytap "Navigate up": tapped
tapon "Home" (at 45 94) (input stopped part way: may have gone through)
memory round:
  pid 21192 AA521CEB-ED25-444C-B58F-0A71214397D4/AntennaPodSoak.app/AntennaPodSoak : AntennaPodSoak [21192]: 64-bit Footprint: 177 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (21192), not restarted
tapon "Queue"
tapon "Inbox" (at 201 808) (try 7)
swipe 50%,75% -> 50%,35% (try 6)
tapon "Subscriptions" (at 281 808) (try 6)
trytap "Lab Test Cast": not there
swipe 50%,75% -> 50%,35% (input stopped part way: may have gone through)
tapon "Home"
tapon "More" (at 361 808) (try 5)
tapon "Settings"
swipe 50%,80% -> 50%,25% (try 2)
key escape
trytap "Navigate up" (at 12 94)
tapon "Home" (at 45 94) (try 6)
memory round:
  pid 21192 AA521CEB-ED25-444C-B58F-0A71214397D4/AntennaPodSoak.app/AntennaPodSoak : AntennaPodSoak [21192]: 64-bit Footprint: 177 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (21192), not restarted
tapon "Queue" (at 120 808)
tapon "Inbox" (at 201 808) (try 5)
swipe 50%,75% -> 50%,35%
tapon "Subscriptions" (at 281 808) FAILED: Error: The input was refused. No input was sent.
trytap "Lab Test Cast": not there
swipe 50%,75% -> 50%,35% (try 7)
tapon "Home" (at 40 808) (try 3)
tapon "More" (at 361 808) (try 5)
tapon "Settings" (at 253 750) (try 3)
swipe 50%,80% -> 50%,25% (try 5)
key escape FAILED: Error: The input was refused. No input was sent.
trytap "Navigate up": tapped
tapon "Home" (at 45 94) FAILED: Error: The input was refused. No input was sent.
memory round:
  pid 21192 AA521CEB-ED25-444C-B58F-0A71214397D4/AntennaPodSoak.app/AntennaPodSoak : AntennaPodSoak [21192]: 64-bit Footprint: 177 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (21192), not restarted
tapon "Queue" (at 120 808) (input stopped part way: may have gone through)
tapon "Inbox" (at 201 808) (try 3)
swipe 50%,75% -> 50%,35% (try 5)
tapon "Subscriptions" (at 281 808) FAILED: Error: The input was refused. No input was sent.
trytap "Lab Test Cast": not there
swipe 50%,75% -> 50%,35% (input stopped part way: may have gone through)
tapon "Home"
tapon "More"
tapon "Settings" (at 253 750) (try 4)
swipe 50%,80% -> 50%,25% (try 8)
key escape (try 3)
trytap "Navigate up" (at 12 94) (input stopped part way: may have gone through)
tapon "Home"
memory round:
  pid 21192 AA521CEB-ED25-444C-B58F-0A71214397D4/AntennaPodSoak.app/AntennaPodSoak : AntennaPodSoak [21192]: 64-bit Footprint: 178 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (21192), not restarted
tapon "Queue" (at 120 808) (try 3)
tapon "Inbox" (at 201 808) FAILED: Error: The input was refused. No input was sent.
swipe 50%,75% -> 50%,35% FAILED: Error: The input was refused. No input was sent.
tapon "Subscriptions" (at 281 808) (try 9)
trytap "Lab Test Cast": not there
swipe 50%,75% -> 50%,35% FAILED: Error: The input was refused. No input was sent.
tapon "Home" (at 40 808) (try 2)
tapon "More" (at 361 808)
tapon "Settings" (at 68 94)
swipe 50%,80% -> 50%,25% (input stopped part way: may have gone through)
key escape (try 7)
trytap "Navigate up": not there
tapon "Home" FAILED: not on screen. On screen: Return to AntennaPod | breadcrumb | Welcome to our community | Dynamic Island, Empty | We're happy to have you here. If you need help, please searc | Open advanced search | Search | AntennaPod is not developed by an organisation, but by volun | Dismiss this banner | 100% battery power | Not charging | ! We are happy to help. If you want to help others, you can  | contribute code | or | translate the app | , | Latest | AntennaPod Forum | Screenshot 1 | Screenshot 3 | MightyPork's profile, latest poster | Auto download limiter | 1 reply, jump to first post | 1 | Feature request | 0 votes | 1d | Chuck6421's profile, latest poster | Bug report | Autoplay cannot be disabled | 2d | Michael_Bertrand's profile, latest poster | Is there a button to restart play while an episode is playin | 3 replies, jump to first post | 3 | Screenshot 4 | Log In | Screenshot 5 | Back | BackButton | Address | ‎forum.antennapod.org | TabBarItemTitle | More | MoreMenuButton | AntMusic's profile, latest poster | 1 vote | 3d
memory round:
  pid 21192 AA521CEB-ED25-444C-B58F-0A71214397D4/AntennaPodSoak.app/AntennaPodSoak : AntennaPodSoak [21192]: 64-bit Footprint: 140 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (21192), not restarted
tapon "Queue" (at 202 301) (try 5)
tapon "Inbox" FAILED: not on screen. On screen: Return to Settings | breadcrumb | Interruptions | Headphones or Bluetooth disconnect | Dynamic Island, Empty | 1 | Playback control | Fast-forward skip time | Customize the number of seconds to jump backwards when the r | 100% battery power | Not charging | Customize the speeds available for variable speed playback | Previous button | Add episodes to: Back
swipe 50%,75% -> 50%,35% (input stopped part way: may have gone through)
tapon "Subscriptions" FAILED: not on screen. On screen: Return to Settings | breadcrumb | Interruptions | Headphones or Bluetooth disconnect | Dynamic Island, Empty | 1 | Playback control | Fast-forward skip time | Customize the number of seconds to jump backwards when the r | 100% battery power | Not charging | Customize the speeds available for variable speed playback | Previous button | Add episodes to: Back
trytap "Lab Test Cast": not there
swipe 50%,75% -> 50%,35%
tapon "Home" FAILED: not on screen. On screen: Return to Settings | breadcrumb | Interruptions | Headphones or Bluetooth disconnect | Dynamic Island, Empty | 1 | Playback control | Fast-forward skip time | Customize the number of seconds to jump backwards when the r | 100% battery power | Not charging | Customize the speeds available for variable speed playback | Previous button | Add episodes to: Back
tapon "More" FAILED: not on screen. On screen: Return to Settings | breadcrumb | Interruptions | Headphones or Bluetooth disconnect | Dynamic Island, Empty | 1 | Playback control | Fast-forward skip time | Customize the number of seconds to jump backwards when the r | 100% battery power | Not charging | Customize the speeds available for variable speed playback | Previous button | Add episodes to: Back
tapon "Settings" (at 40 39) (try 6)
swipe 50%,80% -> 50%,25% (input stopped part way: may have gone through)
key escape (try 5)
trytap "Navigate up": not there
tapon "Home" (at 201 99)
memory round:
  pid 21192 AA521CEB-ED25-444C-B58F-0A71214397D4/AntennaPodSoak.app/AntennaPodSoak : AntennaPodSoak [21192]: 64-bit Footprint: 140 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (21192), not restarted
tapon "Queue"
tapon "Inbox" FAILED: not on screen. On screen: Return to Settings | breadcrumb | Interruptions | Headphones or Bluetooth disconnect | Dynamic Island, Empty | 1 | Playback control | Fast-forward skip time | Customize the number of seconds to jump backwards when the r | 100% battery power | Not charging | Customize the speeds available for variable speed playback | Previous button | Add episodes to: Back
swipe 50%,75% -> 50%,35% (try 4)
tapon "Subscriptions" FAILED: not on screen. On screen: Return to Settings | breadcrumb | Interruptions | Headphones or Bluetooth disconnect | Dynamic Island, Empty | 1 | Playback control | Fast-forward skip time | Customize the number of seconds to jump backwards when the r | 100% battery power | Not charging | Customize the speeds available for variable speed playback | Previous button | Add episodes to: Back
trytap "Lab Test Cast": not there
swipe 50%,75% -> 50%,35% (try 2)
tapon "Home" FAILED: not on screen. On screen: Return to Settings | breadcrumb | Interruptions | Headphones or Bluetooth disconnect | Dynamic Island, Empty | 1 | Playback control | Fast-forward skip time | Customize the number of seconds to jump backwards when the r | 100% battery power | Not charging | Customize the speeds available for variable speed playback | Previous button | Add episodes to: Back
tapon "More" FAILED: not on screen. On screen: Return to Settings | breadcrumb | Interruptions | Headphones or Bluetooth disconnect | Dynamic Island, Empty | 1 | Playback control | Fast-forward skip time | Customize the number of seconds to jump backwards when the r | 100% battery power | Not charging | Customize the speeds available for variable speed playback | Previous button | Add episodes to: Back
tapon "Settings" (at 40 39) (try 2)
swipe 50%,80% -> 50%,25% (try 3)
key escape (try 8)
trytap "Navigate up": not there
tapon "Home" (at 201 99) (input stopped part way: may have gone through)
memory round:
  pid 21192 AA521CEB-ED25-444C-B58F-0A71214397D4/AntennaPodSoak.app/AntennaPodSoak : AntennaPodSoak [21192]: 64-bit Footprint: 140 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (21192), not restarted
tapon "Queue" (at 201 759) (input stopped part way: may have gone through)
tapon "Inbox" FAILED: not on screen. On screen: Return to Settings | breadcrumb | Interruptions | Headphones or Bluetooth disconnect | Dynamic Island, Empty | 1 | Playback control | Fast-forward skip time | Customize the number of seconds to jump backwards when the r | 100% battery power | Not charging | Customize the speeds available for variable speed playback | Previous button | Add episodes to: Back
