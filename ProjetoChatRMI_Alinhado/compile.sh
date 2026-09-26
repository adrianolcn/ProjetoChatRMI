#!/usr/bin/env bash
set -e
mkdir -p out
find src/main/java -name '*.java' -print0 | xargs -0 javac -d out
echo "Compilacao concluida."
