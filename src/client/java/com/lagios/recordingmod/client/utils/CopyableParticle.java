package com.lagios.recordingmod.client.utils;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;

public interface CopyableParticle extends Cloneable {
    Particle copyInto(ClientLevel level);
}
