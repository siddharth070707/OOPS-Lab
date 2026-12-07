#!/bin/bash
set -e

LAB=${LAB:-/lab}
OUT_BASE=${OUT_BASE:-$LAB/classes}
LIB_DIR=${LIB_DIR:-$LAB/lib}
FX_MODS="--module-path ${FX_PATH:-/usr/share/openjfx/lib} --add-modules javafx.controls,javafx.media"
CP="$LIB_DIR/*"

cd "$LAB"
for d in Exp*/; do
    d=${d%/}
    out="$OUT_BASE/$d"
    mkdir -p "$out"
    opts=""
    case "$d" in
        Exp14_*|Exp15_*) opts="$FX_MODS" ;;
    esac
    echo "Compiling $d"
    javac -cp "$CP" $opts -d "$out" $(find "$d/src" -name '*.java' | sort)
done
