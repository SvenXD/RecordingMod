package com.lagios.recordingmod.client.mixin.glint;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.lagios.recordingmod.client.utils.glint.GlintStatus;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.client.renderer.rendertype.TextureTransform;

@Mixin(TextureTransform.class)

public abstract class GlintMixin {
     @WrapOperation(method = "setupGlintTexturing", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Util;getMillis()J"))
     private static long recordingMod$glintTime(Operation<Long> original) {
        return GlintStatus.now();
    }
}
