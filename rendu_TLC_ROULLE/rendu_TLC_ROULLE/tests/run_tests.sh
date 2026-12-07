#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
PASS=0
FAIL=0

assert_eq() {
    local name="$1" expected="$2" actual="$3"
    if [[ "$expected" == "$actual" ]]; then
        echo "[PASS] $name"
        PASS=$((PASS + 1))
    else
        echo "[FAIL] $name"
        echo "  Attendu : $expected"
        echo "  Obtenu  : $actual"
        FAIL=$((FAIL + 1))
    fi
}

TMP_DIR="$(mktemp -d)"
trap 'rm -rf "$TMP_DIR"' EXIT

echo "=== Tests valides ==="
"$ROOT/compile.sh" "$ROOT/tests/valid/nop.while" -o "$TMP_DIR/nop" >/dev/null
assert_eq "nop" "nil" "$("$TMP_DIR/nop")"

"$ROOT/compile.sh" "$ROOT/tests/valid/arith.while" -o "$TMP_DIR/arith" >/dev/null
assert_eq "arith(7,3)" $'10\n4\n21' "$("$TMP_DIR/arith" 7 3)"
assert_eq "arith(2,5) sub floor 0" $'7\n0\n10' "$("$TMP_DIR/arith" 2 5)"

"$ROOT/compile.sh" "$ROOT/tests/valid/booleans.while" -o "$TMP_DIR/bool" >/dev/null
assert_eq "and(1,1)" "true" "$("$TMP_DIR/bool" 1 1)"
assert_eq "and(1,0)" "false" "$("$TMP_DIR/bool" 1 0)"

"$ROOT/compile.sh" "$ROOT/tests/valid/swap.while" -o "$TMP_DIR/swap" >/dev/null
assert_eq "swap(3,9)" $'9\n3' "$("$TMP_DIR/swap" 3 9)"

"$ROOT/compile.sh" "$ROOT/tests/valid/multi_return.while" -o "$TMP_DIR/divmod" >/dev/null
assert_eq "divmod(17,5)" $'3\n2' "$("$TMP_DIR/divmod" 17 5)"

"$ROOT/compile.sh" "$ROOT/tests/valid/loops.while" -o "$TMP_DIR/loops" >/dev/null
assert_eq "loops(4, (list a b c))" $'8\n(cons c (cons b (cons a nil)))' "$("$TMP_DIR/loops" 4 "(list a b c)")"

"$ROOT/compile.sh" "$ROOT/tests/valid/equality.while" -o "$TMP_DIR/eq" >/dev/null
assert_eq "eq same" "true" "$("$TMP_DIR/eq" "(cons a b)" "(cons a b)")"
assert_eq "eq diff" "false" "$("$TMP_DIR/eq" "(cons a b)" "(cons a c)")"

"$ROOT/compile.sh" "$ROOT/tests/valid/strings.while" -o "$TMP_DIR/str" >/dev/null
assert_eq "strings" $'bonjourlemonde\n(cons raw (cons a (cons b (cons c nil))))' "$("$TMP_DIR/str")"

echo ""
echo "=== Tests invalides (doivent etre rejetes) ==="
for f in "$ROOT"/tests/invalid/*.while; do
    base="$(basename "$f")"
    if "$ROOT/compile.sh" "$f" -o "$TMP_DIR/bad" >/dev/null 2>&1; then
        echo "[FAIL] $base (accepte a tort)"
        FAIL=$((FAIL + 1))
    else
        echo "[PASS] $base (rejete)"
        PASS=$((PASS + 1))
    fi
done

echo ""
echo "Bilan : $PASS reussi(s), $FAIL echec(s)."
[[ $FAIL -eq 0 ]]
