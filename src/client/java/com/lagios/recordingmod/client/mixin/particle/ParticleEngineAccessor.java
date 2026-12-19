package com.lagios.recordingmod.client.mixin.particle;

import java.util.Map;
import java.util.Queue;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.particle.ParticleRenderType;

@Mixin(ParticleEngine.class)
public interface ParticleEngineAccessor {
    @Accessor("particles")
    Map<ParticleRenderType, ParticleGroup<Particle>> recordingMod$getParticles();

    @Accessor("particlesToAdd")
    Queue<Particle> recordingMod$getParticlesToAdd();

    @Invoker("createParticleGroup")
    ParticleGroup<Particle> recordingMod$createParticleGroup(ParticleRenderType type);
}
