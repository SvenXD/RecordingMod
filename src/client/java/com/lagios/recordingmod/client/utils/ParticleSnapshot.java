package com.lagios.recordingmod.client.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

import com.lagios.recordingmod.client.mixin.ParticleEngineAccessor;
import com.lagios.recordingmod.client.mixin.ParticleGroupAccessor;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;

public final class ParticleSnapshot {
    private static List<Particle> particles = List.of();

    private ParticleSnapshot() {}

    public static void save(ParticleEngine engine, ClientLevel level) {
        ParticleEngineAccessor access = (ParticleEngineAccessor) engine;
        List<Particle> copies = new ArrayList<>();

        for (ParticleGroup<Particle> group : access.recordingMod$getParticles().values()) {
            Queue<Particle> layer = ((ParticleGroupAccessor) group).recordingMod$getParticles();
            for (Particle particle : layer) {
                copies.add(((CopyableParticle) particle).copyInto(level));
            }
        }

        for (Particle particle : access.recordingMod$getParticlesToAdd()) {
            copies.add(((CopyableParticle) particle).copyInto(level));
        }

        particles = List.copyOf(copies);
    }

    public static void restore(ParticleEngine engine, ClientLevel level) {
        engine.clearParticles();

        for (Particle particle : particles) {
            engine.add(((CopyableParticle) particle).copyInto(level));
        }
    }
}
