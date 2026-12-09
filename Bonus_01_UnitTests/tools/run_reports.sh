#!/usr/bin/env bash
# Runs the lecturer's generate_reports.py with JDK 21 (Homebrew openjdk@21),
# skipping its SSL trust-store step (not needed on macOS; it would write ~/.m2/truststore.jks),
# then prints the extracted metrics.
# Usage: tools/run_reports.sh [log_file]
set -u
HERE="$(cd "$(dirname "$0")/.." && pwd)"
export JAVA_HOME="/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
cd "$HERE"
python3 -c "
import generate_reports as g
g.setup_ssl_trust_store = lambda: print('[INFO] SSL trust store step skipped')
g.main()
"
status=$?
echo
echo "================ METRICS ================"
python3 "$HERE/tools/extract_metrics.py" "$HERE/commons-csv"
exit $status
