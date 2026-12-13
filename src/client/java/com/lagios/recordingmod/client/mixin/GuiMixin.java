package com.lagios.recordingmod.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.lagios.recordingmod.client.utils.TickStatus;

@Mixin(Gui.class)

public class GuiMixin  {
	@Inject(at = @At("HEAD"), method = "tick()V", cancellable = true)
	private void recordingMod$pauseTickCount(CallbackInfo ci){
		if(!TickStatus.getTickStatus()){
			ci.cancel();
		}
	}
}