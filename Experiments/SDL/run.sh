#!/bin/bash

# Define variables

# App parameters for debugging
DEBUG_PARAMS="dev/img.jpg"

# The needed libraries to include
LIBRARIES="-lSDL2 -lSDL2_image"

# The source files to compile
SOURCE="src/main.c src/ui.c"

# The output executable
OUTPUT="out/main"

# Remove the old output file if it exists
if [[ -f "$OUTPUT" ]] ; then
    rm "$OUTPUT"
fi

# Compile source files
gcc $LIBRARIES $SOURCE -o $OUTPUT

# Run generated executable with default dev arguments if it exists
if [[ -f "$OUTPUT" ]] ; then
    ./"$OUTPUT" "$DEBUG_PARAMS"
fi
