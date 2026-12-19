package com.lagios.recordingmod.client.mixin.particle;

import java.util.Queue;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleGroup;

@Mixin(ParticleGroup.class)
public interface ParticleGroupAccessor {
    @Accessor("particles")
    Queue<Particle> recordingMod$getParticles();
}
