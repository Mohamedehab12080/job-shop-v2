#!/bin/bash
# Keep this window open after the run - on success AND on error - so the output
# (and any error) stays visible instead of the console closing immediately.
pause() {
    code=$?
    echo
    if [ "$code" -eq 0 ]; then
        echo "Generation completed successfully."
    else
        echo "Generation FAILED (exit code $code) - see the errors above."
    fi
    # Only wait for a keypress when run interactively (double-click / terminal),
    # so non-interactive runs (CI, IDE) don't hang.
    if [ -t 0 ]; then
        read -r -n 1 -s -p "Press any key to close..."
        echo
    fi
}
trap pause EXIT

algoora swagger generate -Mlib-service-context --debug
