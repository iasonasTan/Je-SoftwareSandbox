#pragma once

#include <SDL2/SDL.h>
#include <SDL2/SDL_image.h>

struct UI {
    SDL_Window* win;
    SDL_Renderer* rendr;
    SDL_Texture* textr;
};

void UI_Create(struct UI* ui, char* imagepath);

int UI_Destroy(struct UI* ui, int es);

void UI_Events(struct UI* ui);

void UI_Process(struct UI* ui);
