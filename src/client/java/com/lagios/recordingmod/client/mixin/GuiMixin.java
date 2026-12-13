package com.lagios.recordingmod.client.mixin;

import net.minecraft.client.gui.Gui;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.lagios.recordingmod.client.utils.TickStatus;

@Mixin(Gui.class)

public class GuiMixin  {
	@Shadow private int tickCount;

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