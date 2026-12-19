package com.lagios.recordingmod.client;

import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.lagios.recordingmod.client.utils.animatedtexture.AnimatedTextureState;
import com.lagios.recordingmod.client.utils.glint.GlintStatus;
import com.lagios.recordingmod.client.utils.gui.GuiSnapshot;
import com.lagios.recordingmod.client.utils.gui.GuiState;
import com.lagios.recordingmod.client.utils.input.KeyInputs;
import com.lagios.recordingmod.client.utils.particle.ParticleSnapshot;
import com.lagios.recordingmod.client.utils.subtitle.SubtitleRequests;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.Identifier;

public class RecordingmodClient implements ClientModInitializer {

	private static final Logger LOGGER = LoggerFactory.getLogger("recordingmod");
	public final Category category = Category.register(Identifier.fromNamespaceAndPath("recordingmod", "main"));
	public final KeyInputs keyboard = new KeyInputs("key.recordingmod", category);
	private KeyMapping m_saveState;
	private KeyMapping m_reload;

	private GuiSnapshot m_GuiSnapshot;
	private long glintTime = 0;

	private boolean shouldUnfreeze = false;
	private boolean saveArmed = false;
	private boolean saveQueued = false;
	
	private boolean shouldRefreshClient = false;
	private boolean readyToResume = false;

	private ChatComponent.State m_ChatState;

	@Override
	public void onInitializeClient() {

		ClientReceiveMessageEvents.ALLOW_GAME.register((message, overlay) -> {
			if (shouldHide(message)) {
				LOGGER.info("[hidden] {}", message.getString());
				return false;
			}
			return true;
		});

		m_saveState = keyboard.saveState();
		m_reload = keyboard.reloadState();

		ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
			if (!(screen instanceof InventoryScreen)) return;

			ScreenKeyboardEvents.afterKeyPress(screen).register((s, keyEvent) -> {
				if (m_saveState.matches(keyEvent)) saveArmed = !saveArmed; // again = cancel
			});

			ScreenEvents.remove(screen).register(s -> {
				if (saveArmed) {
					saveArmed = false;
					saveQueued = true;
				}
			});
		});

		//Handles both presses

		ClientTickEvents.START_CLIENT_TICK.register(client -> {
			if (shouldRefreshClient && client.level != null && !client.level.tickRateManager().isFrozen()) {
				AnimatedTextureState.requestRestore();
				shouldRefreshClient = false;
				readyToResume = true;
				client.getTextureManager().tick();

			}
		});

		ClientTickEvents.END_CLIENT_TICK.register(client -> {

			if (readyToResume && client.level != null) {
				resume(client);
				readyToResume = false;
			}

			boolean savePressed = m_saveState.consumeClick();
			if (savePressed || saveQueued) {
				saveQueued = false;
				saveClientState(client);
			}

			if (m_reload.consumeClick()) { // consume only once per press
				if (!shouldUnfreeze) {
					loadClientState(client);
				} else {
					shouldRefreshClient = true;
					client.player.connection.sendCommand("tick unfreeze");
				//	resume(client);
				}
			}
		});
	}

	private void saveClientState(Minecraft client) {
		var player = client.player;
		var clientLevel = client.level;
		if (player == null || clientLevel == null) return;

		String dim = player.level().dimension().identifier().toString();
		String tpCommand = String.format(java.util.Locale.ROOT,
			"/execute in %s run tp @s %.6f %.6f %.6f %.4f %.4f",
			dim,
			player.getX(), player.getY(), player.getZ(),
			player.getYRot(), player.getXRot()
		);

		player.connection.sendCommand("savestate");

		GLFW.glfwSetClipboardString(client.getWindow().handle(), tpCommand);
		m_GuiSnapshot = ((GuiState) client.gui).save();
		m_ChatState = client.gui.getChat().storeState();

		glintTime = GlintStatus.now();

		AnimatedTextureState.save();
		ParticleSnapshot.save(client.particleEngine, clientLevel);
		SubtitleRequests.save = true;
	}

	// first P: things that stay put while frozen
	private void loadClientState(Minecraft client) {
		var player = client.player;
		var clientLevel = client.level;
		if (player == null || clientLevel == null || m_GuiSnapshot == null) return;

		String tpCommand = GLFW.glfwGetClipboardString(client.getWindow().handle());
		if (tpCommand != null && tpCommand.startsWith("/execute")) {
			player.connection.sendCommand(tpCommand.substring(1));
		}

		
		client.particleEngine.clearParticles();
		AnimatedTextureState.requestRestore();

		client.getTextureManager().tick();

		shouldUnfreeze = true;
	}

	// second P: things that keep running during the freeze
	private void resume(Minecraft client) {
		if (client.player == null) return;

		((GuiState) client.gui).load(m_GuiSnapshot);

			if (m_ChatState != null) {
			client.gui.getChat().restoreState(m_ChatState);
			client.gui.getChat().resetChatScroll();
		}

		GlintStatus.load(glintTime);
		SubtitleRequests.load = true;

		client.particleEngine.clearParticles();
		ParticleSnapshot.restore(client.particleEngine, client.level);

	//	client.player.connection.sendCommand("tick unfreeze");
		shouldUnfreeze = false;
	}

	private static boolean shouldHide(Component message) {
    if (message.getString().startsWith("Snapshot '")) return true;

    if (message.getContents() instanceof TranslatableContents t) {
        String key = t.getKey();

        if (key.startsWith("commands.teleport.success")
                || key.startsWith("commands.save.")
                || key.startsWith("commands.tick.")
                || key.equals("chat.type.admin"))
            return true;

        if (key.equals("multiplayer.player.joined") && t.getArgs().length > 0) {
            Object arg = t.getArgs()[0];
            String who = arg instanceof Component c ? c.getString() : String.valueOf(arg);
            return who.equals(Minecraft.getInstance().getUser().getName());
        }
    }
    return false;
}
}