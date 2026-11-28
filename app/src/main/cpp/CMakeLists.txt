cmake_minimum_required(VERSION 3.10.2)

project("_ozMod")

add_library(
    _ozMod
    SHARED
    native-lib.cpp
    imgui_impl_android.cpp
    ImGui/imgui.cpp
    ImGui/imgui_demo.cpp
    ImGui/imgui_draw.cpp
    ImGui/imgui_tables.cpp
    ImGui/imgui_widgets.cpp
    Substrate/SubstrateDebug.cpp
    Substrate/SubstrateHook.cpp
    Substrate/SubstratePosixMemory.cpp
    Substrate/SymbolFinder.cpp
    Substrate/hde64.c
)

find_library(log-lib log)

target_link_libraries(
    _ozMod
    -landroid
    EGL
    GLESv2
    GLESv3
    GLESv1_CM
    ${log-lib}
)
