#!/bin/bash

LIBRARIES="-lSDL2 -lSDL2_image"
SOURCE="main.c ui.c"
OUTPUT="main"

if [[ -f "$OUTPUT" ]] ; then
    rm "$OUTPUT"
fi

gcc $LIBRARIES $SOURCE -o $OUTPUT

./"$OUTPUT" ./img.jpg
