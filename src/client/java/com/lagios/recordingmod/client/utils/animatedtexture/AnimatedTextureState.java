package com.lagios.recordingmod.client.utils.animatedtexture;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.WeakHashMap;

public class AnimatedTextureState {
    private static final Map<Object, FrameState> latest = new WeakHashMap<>();
    private static final Map<Object, FrameState> saved = new IdentityHashMap<>();
    private static final Map<Object, Long> restoredGeneration = new WeakHashMap<>();
    private static long restoreGeneration;
    private static boolean restoreRequested;

    public static void record(Object animation, int frame, int subFrame) {
        latest.put(animation, new FrameState(frame, subFrame));
    }

    public static void save() {
        saved.clear();
        saved.putAll(latest);
        restoreRequested = false;
    }

    public static void requestRestore() {
        restoreGeneration++;
        restoreRequested = true;
    }

    public static FrameState restore(Object animation) {
        if (!restoreRequested) {
            return null;
        }

        FrameState state = saved.get(animation);
        if (state == null || Long.valueOf(restoreGeneration).equals(restoredGeneration.get(animation))) {
            return null;
        }

        restoredGeneration.put(animation, restoreGeneration);
        return state;
    }

    public record FrameState(int frame, int subFrame) {}
}
