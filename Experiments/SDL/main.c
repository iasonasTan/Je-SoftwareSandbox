#include <stdio.h>
#include <stdlib.h>
#include <SDL2/SDL.h>
#include <SDL2/SDL_image.h>

struct UI {
    SDL_Window* win;
    SDL_Renderer* rendr;
    SDL_Texture* textr;
};

void UI_create(struct UI* ui, char* imagepath) {
    ui->win = SDL_CreateWindow("Window", 0, 0, 500, 500, 0);
    ui->rendr = SDL_CreateRenderer(ui->win, -1, 0);
    ui->textr = IMG_LoadTexture(ui->rendr, imagepath);
}

int UI_destroy(struct UI* ui, int es) {
    // Destroy first what you created last
    SDL_DestroyTexture(ui->textr);
    SDL_DestroyRenderer(ui->rendr);
    SDL_DestroyWindow(ui->win);

    IMG_Quit();
    SDL_Quit();
    return es;
}

void UI_events(struct UI* ui) {
    int exit = 0;
    SDL_Event event;
    while(!exit) {
	while(SDL_PollEvent(&event)) {
	    if(event.type == SDL_KEYDOWN && event.key.keysym.sym == SDLK_ESCAPE) { exit = 1; }
	}
    }
}

void UI_process(struct UI* ui) {
    SDL_RenderClear(ui->rendr);
    SDL_RenderCopy(ui->rendr, ui->textr, NULL, NULL);
    SDL_RenderPresent(ui->rendr);
}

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
