#ifndef IMGUI_IMPL_ANDROID_GL2
#define IMGUI_IMPL_ANDROID_GL2

#include "ImGui/imgui.h"
#include "ImGui/imgui_internal.h"

static unsigned int g_FontTexture = 0;

IMGUI_API bool ImGui_ImplAndroidGLES2_Init();
IMGUI_API void ImGui_ImplAndroidGLES2_Shutdown();
IMGUI_API void ImGui_ImplAndroidGLES2_NewFrame(
    int width, int height, unsigned int millis
);
IMGUI_API void ImGui_ImplAndroidGLES2_InvalidateDeviceObjects();
IMGUI_API bool ImGui_ImplAndroidGLES2_CreateDeviceObjects();

#endif // IMGUI_IMPL_ANDROID_GL2
