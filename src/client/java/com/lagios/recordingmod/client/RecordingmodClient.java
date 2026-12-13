package com.lagios.recordingmod.client;

import com.lagios.recordingmod.client.utils.KeyInputs;
import com.lagios.recordingmod.client.utils.TickStatus;
import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.resources.Identifier;

public class RecordingmodClient implements ClientModInitializer {

	public final Category category = Category.register(Identifier.fromNamespaceAndPath("recordingmod", "main"));
	public final KeyInputs keyboard = new KeyInputs("key.recordingMod", category);
    private KeyMapping pauseKey;

	@Override
	public void onInitializeClient() {
		pauseKey = keyboard.y();
	    ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (pauseKey.consumeClick()) {
                TickStatus.toggleTick();
            }
        });
	}
}