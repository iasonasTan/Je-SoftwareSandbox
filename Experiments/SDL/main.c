#include <stdio.h>
#include <stdlib.h>
#include <SDL2/SDL.h>
#include <SDL2/SDL_image.h>

struct UI {
    SDL_Window* win;
    SDL_Renderer* rendr;
    SDL_Texture* textr;
};

void create(struct UI* ui) {
    ui->win = SDL_CreateWindow("Window", 0, 0, 500, 500, 0);
    ui->rendr = SDL_CreateRenderer(ui->win, -1, 0);
    ui->textr = IMG_LoadTexture(ui->rendr, "img.jpg");    
}

int destroy(struct UI* ui, int es) {
    // Destroy first what you created last
    SDL_DestroyTexture(ui->textr);
    SDL_DestroyRenderer(ui->rendr);
    SDL_DestroyWindow(ui->win);

    IMG_Quit();
    SDL_Quit();
    return es;
}

void events(struct UI* ui) {
    int exit = 0;
    SDL_Event event;
    while(!exit) {
	while(SDL_PollEvent(&event)) {
	    int cond = event.key.keysym.sym == SDLK_LEFT || event.key.keysym.sym == SDLK_RIGHT;
	    if(event.type == SDL_KEYDOWN && cond) { exit = 1; }
	}
    }
}

void process(struct UI* ui) {
    SDL_RenderClear(ui->rendr);
    SDL_RenderCopy(ui->rendr, ui->textr, NULL, NULL);
    SDL_RenderPresent(ui->rendr);
}

int main() {
    struct UI ui;
    create(&ui);

    process(&ui);
    events(&ui);
    
    return destroy(&ui, 0);
}
