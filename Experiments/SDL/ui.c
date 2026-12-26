#include "ui.h"

#include <SDL2/SDL.h>
#include <SDL2/SDL_image.h>

void UI_Create(struct UI* ui, char* imagepath) {
    ui->win = SDL_CreateWindow("Window", 0, 0, 500, 500, 0);
    ui->rendr = SDL_CreateRenderer(ui->win, -1, 0);
    ui->textr = IMG_LoadTexture(ui->rendr, imagepath);
}

int UI_Destroy(struct UI* ui, int es) {
    // Destroy first what you created last
    SDL_DestroyTexture(ui->textr);
    SDL_DestroyRenderer(ui->rendr);
    SDL_DestroyWindow(ui->win);

    IMG_Quit();
    SDL_Quit();
    return es;
}

void UI_Events(struct UI* ui) {
    int exit = 0;
    SDL_Event event;
    while(!exit) {
	while(SDL_PollEvent(&event)) {
	    if(event.type == SDL_KEYDOWN && event.key.keysym.sym == SDLK_ESCAPE) { exit = 1; }
	}
    }
}

void UI_Process(struct UI* ui) {
    SDL_RenderClear(ui->rendr);
    SDL_RenderCopy(ui->rendr, ui->textr, NULL, NULL);
    SDL_RenderPresent(ui->rendr);
}
