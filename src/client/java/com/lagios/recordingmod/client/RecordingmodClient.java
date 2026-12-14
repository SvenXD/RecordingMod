package com.lagios.recordingmod.client;

import org.lwjgl.glfw.GLFW;

import com.lagios.recordingmod.client.utils.AnimatedTextureState;
import com.lagios.recordingmod.client.utils.GlintStatus;
import com.lagios.recordingmod.client.utils.GuiSnapshot;
import com.lagios.recordingmod.client.utils.GuiState;
import com.lagios.recordingmod.client.utils.KeyInputs;
import com.lagios.recordingmod.client.utils.ParticleSnapshot;
import com.lagios.recordingmod.client.utils.SubtitleRequests;
import com.lagios.recordingmod.client.utils.TickStatus;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.resources.Identifier;

public class RecordingmodClient implements ClientModInitializer {

	public final Category category = Category.register(Identifier.fromNamespaceAndPath("recordingmod", "main"));
	public final KeyInputs keyboard = new KeyInputs("key.recordingMod", category);
	private KeyMapping m_saveState;
    private KeyMapping m_reload;

	private GuiSnapshot m_GuiSnapshot;
	private long glintTime = 0;


	@Override
	public void onInitializeClient() {

		m_saveState = keyboard.y();
		m_reload = keyboard.p();

	    ClientTickEvents.END_CLIENT_TICK.register(client -> {
			var p = client.player;
			Minecraft mc = Minecraft.getInstance();
			var clientLevel = client.level;


			if (p == null || clientLevel == null) {
				return;
			}

        	if (m_saveState.consumeClick()) {
                TickStatus.requestSave();

				String dim = p.level().dimension().identifier().toString(); // e.g. "minecraft:overworld"
				String tpCommand = String.format(
					"/execute in %s run tp @s %.3f %.3f %.3f %.2f %.2f",
					dim,
					p.getX(), p.getY(), p.getZ(),
					p.getYRot(), p.getXRot()
				);

				GLFW.glfwSetClipboardString(client.getWindow().handle(), tpCommand);
				m_GuiSnapshot = ((GuiState) mc.gui).save();
				glintTime = GlintStatus.now();

				AnimatedTextureState.save();
				ParticleSnapshot.save(mc.particleEngine, clientLevel);

				SubtitleRequests.save = true;
            }

			if(m_reload.consumeClick()){

				String tpCommand = GLFW.glfwGetClipboardString(client.getWindow().handle());

				if(tpCommand != null){
					client.player.connection.sendCommand(tpCommand.substring(1));
				}
				TickStatus.requestRestore();
				((GuiState) mc.gui).load(m_GuiSnapshot);
				GlintStatus.load(glintTime);

				AnimatedTextureState.requestRestore();
				ParticleSnapshot.restore(mc.particleEngine, clientLevel);
				SubtitleRequests.load = true;
			}
        });
	}
}