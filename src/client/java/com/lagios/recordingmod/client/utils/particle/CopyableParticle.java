package com.lagios.recordingmod.client.utils.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;

public interface CopyableParticle extends Cloneable {
    Particle copyInto(ClientLevel level);
}
