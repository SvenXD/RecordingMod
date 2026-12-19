package com.lagios.recordingmod.client.utils.gui;

public class TickStatus {
    private static int value = 0;
    private static boolean saveRequested;
    private static boolean restoreRequested;

    public static void requestSave() {
        saveRequested = true;
    }

    public static boolean consumeSaveRequest() {
        boolean requested = saveRequested;
        saveRequested = false;
        return requested;
    }

    public static int get() {
        return value;
    }

    public static void set(int v) {
        value = v;
    }

    public static void requestRestore() {
        restoreRequested = true;
    }

    public static boolean consumeRestoreRequest() {
        boolean requested = restoreRequested;
        restoreRequested = false;
        return requested;
    }
}
