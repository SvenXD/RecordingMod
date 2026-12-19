package com.lagios.recordingmod.client.mixin.gui;

import net.minecraft.client.gui.Gui;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.lagios.recordingmod.client.utils.gui.GuiSnapshot;
import com.lagios.recordingmod.client.utils.gui.GuiState;
import com.lagios.recordingmod.client.utils.gui.TickStatus;


@Mixin(Gui.class)

public class GuiMixin implements GuiState {
	@Shadow private int tickCount;
    @Shadow private Component overlayMessageString;
    @Shadow private int overlayMessageTime;
    @Shadow private boolean animateOverlayMessageColor;
    @Shadow private boolean chatDisabledByPlayerShown;
    @Shadow public float vignetteBrightness;
    @Shadow private int toolHighlightTimer;
    @Shadow private ItemStack lastToolHighlight;
    @Shadow private int titleTime;
    @Shadow private Component title;
    @Shadow private Component subtitle;
    @Shadow private int titleFadeInTime;
    @Shadow private int titleStayTime;
    @Shadow private int titleFadeOutTime;
    @Shadow private int lastHealth;
    @Shadow private int displayHealth;
    @Shadow private long lastHealthTime;
    @Shadow private long healthBlinkTime;
    @Shadow private int lastBubblePopSoundPlayed;
    @Shadow private float autosaveIndicatorValue;
    @Shadow private float lastAutosaveIndicatorValue;
    @Shadow private float scopeScale;
	
	@Override
    public GuiSnapshot save() {
        return new GuiSnapshot(tickCount, overlayMessageString, overlayMessageTime,
            animateOverlayMessageColor, chatDisabledByPlayerShown, vignetteBrightness,
            toolHighlightTimer, lastToolHighlight.copy(), titleTime, title, subtitle,
            titleFadeInTime, titleStayTime, titleFadeOutTime, lastHealth, displayHealth,
            lastHealthTime, healthBlinkTime, lastBubblePopSoundPlayed,
            autosaveIndicatorValue, lastAutosaveIndicatorValue, scopeScale);
    }

	@Override
    public void load(GuiSnapshot s) {
        tickCount = s.tickCount();
        overlayMessageString = s.overlay();
        overlayMessageTime = s.overlayTime();
        animateOverlayMessageColor = s.overlayAnimate();
        chatDisabledByPlayerShown = s.chatDisabledShown();
        vignetteBrightness = s.vignette();
        toolHighlightTimer = s.toolTimer();
        lastToolHighlight = s.toolStack().copy();
        titleTime = s.titleTime();
        title = s.title();
        subtitle = s.subtitle();
        titleFadeInTime = s.fadeIn();
        titleStayTime = s.stay();
        titleFadeOutTime = s.fadeOut();
        lastHealth = s.lastHealth();
        displayHealth = s.displayHealth();
        lastHealthTime = s.lastHealthTime();
        healthBlinkTime = s.healthBlinkTime();
        lastBubblePopSoundPlayed = s.lastBubble();
        autosaveIndicatorValue = s.autosave();
        lastAutosaveIndicatorValue = s.lastAutosave();
        scopeScale = s.scopeScale();
    }

	@Inject(at = @At("HEAD"), method = "tick()V")
	private void recordingMod$saveTickCount(CallbackInfo ci){
		if(TickStatus.consumeSaveRequest()){
			//ci.cancel();
			TickStatus.set(this.tickCount);
		}
	}

	@Inject(at = @At("TAIL"), method = "tick()V")
	private void recordingMod$restoreTickCount(CallbackInfo ci){
		if(TickStatus.consumeRestoreRequest()){
			this.tickCount = TickStatus.get();
		}
	}
}