#include "ui.h"

#include <SDL2/SDL.h>
#include <SDL2/SDL_image.h>

/**
 * Initializes SDL, creates the ui and loads the images
 * Every thing this initializes must be inside of given struct UI
 *
 * @param ui The ui struct that contains everything
 * @param imagepath The path to the image to set as background
 */
void UI_Create(struct UI* ui, char* imagepath) {
    ui->win = SDL_CreateWindow(WINDOW_TITLE, WINDOW_X, WINDOW_Y, WINDOW_WIDTH, WINDOW_HEIGHT, 0);
    ui->rendr = SDL_CreateRenderer(ui->win, -1, 0);
    ui->textr = IMG_LoadTexture(ui->rendr, imagepath);
}

/**
 * Destroys SDL, clears the ui and destroys the images
 * Every thing this destroys must be inside of given struct UI
 *
 * @param ui The ui struct that contains everything
 * @returns The exit status code of the app
 */
int UI_Destroy(struct UI* ui, int es) {
    // Destroy first what you created last
    SDL_DestroyTexture(ui->textr);
    SDL_DestroyRenderer(ui->rendr);
    SDL_DestroyWindow(ui->win);

    IMG_Quit();
    SDL_Quit();
    return es;
}

/**
 * Listens for UI events using pointers inside of given struct UI
 *
 * @param ui The ui struct that contains everything
 */
void UI_Events(struct UI* ui) {
    int exit = 0;
    SDL_Event event;
    while(!exit) {
	while(SDL_PollEvent(&event)) {
	    if(event.type == SDL_KEYDOWN && event.key.keysym.sym == SDLK_ESCAPE) { exit = 1; }
	}
    }
}

/**
 * Updates the UI and draws everything using resources from given struct UI
 *
 * @param ui The ui struct that contains everything
 */
void UI_Process(struct UI* ui) {
    SDL_RenderClear(ui->rendr);
    SDL_RenderCopy(ui->rendr, ui->textr, NULL, NULL);
    SDL_RenderPresent(ui->rendr);
}
