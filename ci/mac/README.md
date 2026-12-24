# ci/mac: getting a Mac without babysitting it

GitHub's free Apple-chip Macs have been short since November 2026: a job that asks for one is tried about every 5
minutes and dropped after 15 ("The job was not acquired by Runner of type hosted even after multiple attempts"). On
Dec 22 about half of the lab's requests were dropped, and each drop waited for somebody to press "re-run".

So a Mac is now asked for the way a taxi is hailed on a busy night:

* **Everything that can be built without a Mac is** (`ci/nomac`): the Simulator app and the IPA come out of ordinary
  Linux machines (4 cores, 16 GB, plentiful). A Mac only *runs* the finished app, for a few minutes, and never has to
  fit a big game's build in its 7 GB of memory.
* **`boss.sh`** (a small Linux job in the batch) asks for Macs at the start of the batch, while the apps are still being
  built, on several kinds of Mac at once (`macos-26`, `xcode-27`, `macos-15` are separate queues). When GitHub drops a
  request it sends a new one by itself; when the work is done it withdraws the ones still queued.
* **`crew.sh`** (on each Mac that turns up, workflow `mac-helper`) takes finished apps one at a time, the smallest first,
  until none are left.
  Two Macs never take the same app: a claim is a git ref (`refs/claims/RUN/NAME`), and only one push can create it.

| file | what it does |
|---|---|
| `boss.sh RUN "NAME NAME ..." WAIT` | runs beside the batch; asks for Macs, replaces dropped requests, sums up |
| `crew.sh RUN "NAME ..." WAIT` | runs on a Mac; checks finished apps and publishes each to `r-droid-NAME-ios` |
| `claims.sh` | the shared claim helpers |

An app is ready when the batch run has an artifact `sim-NAME` holding `NAME.app.zip` and the build's report files.

## A Mac that takes commands (`mac-session`)

For a fault that only shows in the Simulator, a round per try is too slow. This keeps one Mac on and sends it small
scripts, each answered in seconds or minutes:

    gh workflow run mac-session.yml -f minutes=50          # asks for three kinds of Mac, the first one stays
    ci/mac/say.sh look1 look.sh some-file                  # runs look.sh there, prints its output, fetches what it put in $OUT
    ci/mac/say.sh quit                                     # let the Mac go when done

The script finds the files sent along in `$SAY`, the lab's own files in `$LAB`, and a booted iPhone in `/tmp/simprep/udid`.
Finished Simulator apps of any batch are there for the taking (`gh api repos/.../actions/artifacts/ID/zip`), and a change to
the native layer can be tried on one without rebuilding it: compile it as a dylib and load it with
`SIMCTL_CHILD_DYLD_INSERT_LIBRARIES` (`lx_simtex.c` was found and fixed that way in 40 minutes, Dec 24). One session at a
time (its commands and answers are the branches `mac-say` and `mac-said`).
