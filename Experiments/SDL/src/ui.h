#pragma once

#include <SDL2/SDL.h>
#include <SDL2/SDL_image.h>

#define WINDOW_TITLE "SDL IMAGE VIEWER"
#define WINDOW_X 100
#define WINDOW_Y 10
#define WINDOW_WIDTH 500
#define WINDOW_HEIGHT 500

/**
 * Contains UI/SDL stuff. Every texture should be in there
 */
struct UI {
    /**
     * The main app window
     */
    SDL_Window* win;

    /**
     * The main renderer
     */
    SDL_Renderer* rendr;

    /**
     * The background texture
     */
    SDL_Texture* textr;
};

/**
 * Initializes SDL, creates the ui and loads the images
 * Every thing this initializes must be inside of given struct UI
 *
 * @param ui The ui struct that contains everything
 * @param imagepath The path to the image to set as background
 */
void UI_Create(struct UI* ui, char* imagepath);

/**
 * Destroys SDL, clears the ui and destroys the images
 * Every thing this destroys must be inside of given struct UI
 *
 * @param ui The ui struct that contains everything
 * @returns The exit status code of the app
 */
int UI_Destroy(struct UI* ui, int es);

/**
 * Listens for UI events using pointers inside of given struct UI
 *
 * @param ui The ui struct that contains everything
 */
void UI_Events(struct UI* ui);

/**
 * Updates the UI and draws everything using resources from given struct UI
 *
 * @param ui The ui struct that contains everything
 */
void UI_Process(struct UI* ui);
