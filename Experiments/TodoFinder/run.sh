#!/bin/bash
set -e

SOURCE_FILE="main.d"
OUTPUT_FILE="find_todo"
SOURCE_DIR="src"

echo "Compiling..."
cd "$SOURCE_DIR"
dmd "$SOURCE_FILE" -of="../$OUTPUT_FILE"
cd ..

echo "Running..."
./"$OUTPUT_FILE" .
