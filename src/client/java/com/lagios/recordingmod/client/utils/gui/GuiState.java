package com.lagios.recordingmod.client.utils.gui;

public interface GuiState {
    GuiSnapshot save();
    void load(GuiSnapshot s);
}