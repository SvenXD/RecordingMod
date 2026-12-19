package com.lagios.recordingmod.client.mixin.subtitle;

import java.util.List;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.lagios.recordingmod.client.utils.subtitle.SubtitleRequests;
import com.lagios.recordingmod.client.utils.subtitle.SubtitleState;


import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.SubtitleOverlay;
import net.minecraft.util.Util;
import net.minecraft.world.phys.Vec3;

@Mixin(SubtitleOverlay.class)
public class SubtitleOverlayMixin implements SubtitleState{
    
    @Shadow @Final private List<SubtitleOverlay.Subtitle> subtitles;
    @Unique private List<SavedSubtitle> saved;
    
   @Override
    public List<SavedSubtitle> save() {
        long now = Util.getMillis();
        return subtitles.stream().map(s -> new SavedSubtitle(s.getText(), s.range,
            s.playedAt.stream()
                .map(p -> new SavedSound(p.location(), now - p.time()))
                .toList())).toList();
    }

    @Override
    public void load(List<SavedSubtitle> saved) {
        long now = Util.getMillis();
        subtitles.clear();
        for (SavedSubtitle data : saved) {
            var s = new SubtitleOverlay.Subtitle(data.text(), data.range(), Vec3.ZERO);
            s.playedAt.clear();
            for (SavedSound p : data.sounds()) {
                s.playedAt.add(new SubtitleOverlay.SoundPlayedAt(p.location(), now - p.age()));
            }
            subtitles.add(s);
        }
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void recordingMod$saveOrLoad(GuiGraphics graphics, CallbackInfo ci) {
        if (SubtitleRequests.save) {
            SubtitleRequests.save = false;
            saved = save();
        }
        if (SubtitleRequests.load) {
            SubtitleRequests.load = false;
            if (saved != null) load(saved);
        }
    }
}
