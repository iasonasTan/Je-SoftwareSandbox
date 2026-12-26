#include <stdio.h>
#include <stdlib.h>

#include "ui.h"

int main(int argc, char **argv) {
    // Exit with error message if there's no image param
    if(argc < 2) {
        printf("Fatal error: No image path argument.\n");
        return 1;
    }

    struct UI ui;
    UI_Create(&ui, argv[1]);

    UI_Process(&ui);
    UI_Events(&ui);

    return UI_Destroy(&ui, 0);
}
