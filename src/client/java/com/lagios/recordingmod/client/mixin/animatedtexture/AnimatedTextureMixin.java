package com.lagios.recordingmod.client.mixin.animatedtexture;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.lagios.recordingmod.client.utils.animatedtexture.AnimatedTextureState;

import net.minecraft.client.renderer.texture.SpriteContents;

@Mixin(SpriteContents.AnimationState.class)

public abstract class AnimatedTextureMixin {

    @Shadow private int frame;
    @Shadow private int subFrame;
    @Shadow private boolean isDirty;

    @Inject(method = "tick", at = @At("TAIL"), cancellable = false)
    private void onTick(CallbackInfo ci) {
        AnimatedTextureState.FrameState saved = AnimatedTextureState.restore(this);
        if (saved != null) {
            this.frame = saved.frame();
            this.subFrame = saved.subFrame();
            this.isDirty = true;
        }

        AnimatedTextureState.record(this, frame, subFrame);
    }
}
