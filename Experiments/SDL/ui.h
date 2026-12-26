#pragma once

#include <SDL2/SDL.h>
#include <SDL2/SDL_image.h>

struct UI {
    SDL_Window* win;
    SDL_Renderer* rendr;
    SDL_Texture* textr;
};

void UI_create(struct UI* ui, char* imagepath);

int UI_destroy(struct UI* ui, int es);

void UI_events(struct UI* ui);

void UI_process(struct UI* ui);
