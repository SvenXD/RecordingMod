package com.lagios.recordingmod.client.utils;

public interface GuiState {
    GuiSnapshot save();
    void load(GuiSnapshot s);
}