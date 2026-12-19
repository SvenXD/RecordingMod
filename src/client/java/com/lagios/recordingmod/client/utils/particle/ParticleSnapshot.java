package com.lagios.recordingmod.client.utils.particle;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

import com.lagios.recordingmod.client.mixin.particle.ParticleEngineAccessor;
import com.lagios.recordingmod.client.mixin.particle.ParticleGroupAccessor;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;

public final class ParticleSnapshot {
    private static List<Particle> activeParticles = List.of();
    private static List<Particle> queuedParticles = List.of();

    private ParticleSnapshot() {}

    public static void save(ParticleEngine engine, ClientLevel level) {
        ParticleEngineAccessor access = (ParticleEngineAccessor) engine;
        List<Particle> active = new ArrayList<>();
        List<Particle> queued = new ArrayList<>();

        for (ParticleGroup<Particle> group : access.recordingMod$getParticles().values()) {
            Queue<Particle> layer = ((ParticleGroupAccessor) group).recordingMod$getParticles();
            for (Particle particle : layer) {
                active.add(((CopyableParticle) particle).copyInto(level));
            }
        }

        for (Particle particle : access.recordingMod$getParticlesToAdd()) {
            queued.add(((CopyableParticle) particle).copyInto(level));
        }

        activeParticles = List.copyOf(active);
        queuedParticles = List.copyOf(queued);
    }

    public static void restore(ParticleEngine engine, ClientLevel level) {
        engine.clearParticles();
        ParticleEngineAccessor access = (ParticleEngineAccessor) engine;
        var groups = access.recordingMod$getParticles();

        for (Particle particle : activeParticles) {
            Particle copy = ((CopyableParticle) particle).copyInto(level);
            ParticleGroup<Particle> group = groups.computeIfAbsent(
                copy.getGroup(),
                access::recordingMod$createParticleGroup
            );
            ((ParticleGroupAccessor) group).recordingMod$getParticles().add(copy);
        }

        for (Particle particle : queuedParticles) {
            engine.add(((CopyableParticle) particle).copyInto(level));
        }
    }
}