# Shared by boss.sh and crew.sh (sourced): claims are refs under refs/claims/RUN/, pushed with git.
# Creating a ref that exists already is refused by GitHub, so exactly one Mac gets each app.
#   take/NAME  a Mac has this app      done/NAME  its result is published      mac/EPOCH-ID  a Mac that turned up
CR="https://x-access-token:${GH_TOKEN}@github.com/${GITHUB_REPOSITORY}"
CD=$(mktemp -d); git init -q "$CD"
CC=$(git -C "$CD" -c user.name=lab-bot -c user.email=lab-bot@users.noreply.github.com commit-tree -m "claim ${GITHUB_RUN_ID:-0} ${RUNNER_NAME:-x} $(date +%s%N 2>/dev/null) $RANDOM$RANDOM" "$(git -C "$CD" hash-object -t tree -w /dev/null)")
claim() { git -C "$CD" push -q --force-with-lease="refs/claims/$RUN/$1:" "$CR" "$CC:refs/claims/$RUN/$1" > /dev/null 2>&1; }   # true = ours
claims() { git ls-remote "$CR" "refs/claims/$RUN/*" 2>/dev/null | sed "s|.*refs/claims/$RUN/||"; }
unclaim() { git -C "$CD" push -q "$CR" $(for c in "$@"; do echo ":refs/claims/$RUN/$c"; done) > /dev/null 2>&1; }
