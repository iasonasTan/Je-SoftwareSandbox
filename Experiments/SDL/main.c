#include <stdio.h>
#include <stdlib.h>

#include "ui.h"

int main(int argc, char **argv) {
    if(argc < 2) {
        printf("Fatal error: No image path argument.\n");
        return 1;
    }

    struct UI ui;
    UI_create(&ui, argv[1]);

    UI_process(&ui);
    UI_events(&ui);

    return UI_destroy(&ui, 0);
}
