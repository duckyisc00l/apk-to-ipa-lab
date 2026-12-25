# sourced by robovm.sh and bench.sh: makes sure capstone (the version a32-scan.yml checks) can be imported, and sets
# PYA to the Python that runs a32.py. Isolated mode (-I) where capstone is in the system's packages; where it could only
# go into the user's own (an externally managed Python with no sudo), -E -P keeps that folder on the path.
PYA="python3 -I"
if ! python3 -I -c "import capstone" 2>/dev/null; then
  python3 -m pip install --quiet capstone==5.0.7 2>/dev/null || sudo -n python3 -m pip install --quiet --break-system-packages capstone==5.0.7 2>/dev/null ||
    python3 -m pip install --quiet --break-system-packages capstone==5.0.7 2>/dev/null || python3 -m pip install --quiet --user --break-system-packages capstone==5.0.7 || true
  if ! python3 -I -c "import capstone" 2>/dev/null; then
    if python3 -E -P -c "import capstone" 2>/dev/null; then PYA="python3 -E -P"; else echo "a32: capstone could not be installed"; exit 1; fi
  fi
fi
