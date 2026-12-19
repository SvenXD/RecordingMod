package com.lagios.recordingmod.client.utils.subtitle;

import java.util.List;


import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.Vec3;

public interface SubtitleState {
    List<SavedSubtitle> save();
    void load(List<SavedSubtitle> saved);

    public record SavedSound(Vec3 location, long age) {}
    public record SavedSubtitle(Component text, float range, List<SavedSound> sounds) {}
}
