#!/bin/bash

// Define variables

// The needed libraries to include
LIBRARIES="-lSDL2 -lSDL2_image"

// The source files to compile
SOURCE="main.c ui.c"

// The output executable
OUTPUT="main"

// Remove the old output file if it exists
if [[ -f "$OUTPUT" ]] ; then
    rm "$OUTPUT"
fi

// Compile source files
gcc $LIBRARIES $SOURCE -o $OUTPUT

// Run generated executable with default dev arguments if it exists
if [[ -f "$OUTPUT" ]] ; then
    ./"$OUTPUT" ./img.jpg
fi
