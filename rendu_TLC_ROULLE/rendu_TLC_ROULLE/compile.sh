#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
JAR_PATH="$SCRIPT_DIR/target/whilec.jar"
RUNTIME_DIR="$SCRIPT_DIR/runtime"

if [[ $# -lt 1 ]]; then
    echo "Usage : $0 <programme.while> [-o <executable>] [--ast] [--sym] [--tac] [--no-opt] [--keep-c]"
    exit 1
fi

INPUT=""
OUTPUT="a.out"
KEEP_C=0
COMPILER_ARGS=()

while [[ $# -gt 0 ]]; do
    case "$1" in
        -o|--output)
            OUTPUT="$2"
            shift 2
            ;;
        --keep-c)
            KEEP_C=1
            shift
            ;;
        --ast|--sym|--tac|--no-opt|-h|--help)
            COMPILER_ARGS+=("$1")
            shift
            ;;
        *)
            INPUT="$1"
            shift
            ;;
    esac
done

if [[ ! -f "$JAR_PATH" ]]; then
    echo "[info] JAR absent, compilation du compilateur avec Maven..."
    (cd "$SCRIPT_DIR" && mvn -q package)
fi

TMP_C="${OUTPUT}.generated.c"
java -jar "$JAR_PATH" "$INPUT" -o "$TMP_C" "${COMPILER_ARGS[@]}"

gcc -std=c99 -O2 -Wall -Wextra -I"$RUNTIME_DIR" "$TMP_C" "$RUNTIME_DIR/while_runtime.c" -o "$OUTPUT"

if [[ $KEEP_C -eq 0 ]]; then
    rm -f "$TMP_C"
else
    echo "[info] Fichier C conserve : $TMP_C"
fi

echo "[ok] Executable genere : $OUTPUT"
