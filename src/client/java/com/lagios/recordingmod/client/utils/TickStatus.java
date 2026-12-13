package com.lagios.recordingmod.client.utils;

public class TickStatus {
    private static boolean isTickActive = true;

    public static boolean getTickStatus(){
        return isTickActive;
    }

    public static void toggleTick(){
        isTickActive = !isTickActive;
    }
}
