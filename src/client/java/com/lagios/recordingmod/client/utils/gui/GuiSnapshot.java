package com.lagios.recordingmod.client.utils.gui;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public record GuiSnapshot(
    int tickCount, Component overlay, int overlayTime, boolean overlayAnimate,
    boolean chatDisabledShown, float vignette, int toolTimer, ItemStack toolStack,
    int titleTime, Component title, Component subtitle, int fadeIn, int stay, int fadeOut,
    int lastHealth, int displayHealth, long lastHealthTime, long healthBlinkTime,
    int lastBubble, float autosave, float lastAutosave, float scopeScale) {}
