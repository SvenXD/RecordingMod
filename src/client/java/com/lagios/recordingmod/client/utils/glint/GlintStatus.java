package com.lagios.recordingmod.client.utils.glint;

import net.minecraft.util.Util;

public class GlintStatus {
    private static long offset = 0;

    public static long now(){ 
        return Util.getMillis() + offset; 
    }
    public static void load(long saved){ 
        offset = saved - Util.getMillis(); 
    }
}
