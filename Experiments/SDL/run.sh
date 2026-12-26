#!/bin/bash

LIBRARIES="-lSDL2 -lSDL2_image"
SOURCE="main.c"
OUTPUT="main"

rm "$OUTPUT"

gcc $LIBRARIES $SOURCE -o $OUTPUT

./"$OUTPUT"
