package com.lagios.recordingmod.client.mixin.particle;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

import com.lagios.recordingmod.client.utils.particle.CopyableParticle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;

@Mixin(Particle.class)

public abstract class ParticleMixin implements CopyableParticle {
    @Shadow @Final @Mutable protected ClientLevel level;

    public Particle copyInto(ClientLevel newLevel) {
        try {
            ParticleMixin copy = (ParticleMixin) super.clone();
            copy.level = newLevel;
            return (Particle) (Object) copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
