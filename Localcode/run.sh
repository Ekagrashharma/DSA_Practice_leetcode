#!/bin/bash

set -euo pipefail

if [ $# -ne 1 ]; then
    echo "Usage: ./run.sh package.ClassName"
    exit 1
fi

CLASS_NAME="$1"

mkdir -p build/classes output

echo "Compiling Java files..."

find src -name "*.java" -print0 |
    xargs -0 javac -d build/classes

echo "Compilation successful!"
echo "Running: $CLASS_NAME"
echo "--------------------------------"
OUTPUT_FILE="output/${CLASS_NAME//./_}.txt"

java -cp build/classes "$CLASS_NAME" | tee "$OUTPUT_FILE"

echo "--------------------------------"
echo "Output saved to output/latest.txt"