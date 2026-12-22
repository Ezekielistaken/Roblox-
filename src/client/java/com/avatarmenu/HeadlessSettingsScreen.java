package com.avatarmenu;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class HeadlessSettingsScreen extends PanelScreen {
	private static final String[] STYLES = {"Steampunk Horns", "Volcano"};
	private Button style, particles;

	public HeadlessSettingsScreen(Screen parent) {
		super(Component.literal("Headless Settings"), parent, 240, 140);
	}

	@Override
	protected void init() {
		int x = px(), y = py();
		style = addRenderableWidget(Button.builder(styleLabel(), b -> {
			ModState.headStyle = (ModState.headStyle + 1) % STYLES.length;
			ModState.save();
			style.setMessage(styleLabel());
		}).pos(x + 16, y + 40).size(208, 22).build());
		particles = addRenderableWidget(Button.builder(onOff("Effects / particles", ModState.particles), b -> {
			ModState.particles = !ModState.particles;
			ModState.save();
			particles.setMessage(onOff("Effects / particles", ModState.particles));
		}).pos(x + 16, y + 68).size(208, 22).build());
		addRenderableWidget(Button.builder(Component.literal("Back"), b -> onClose())
				.pos(x + 16, y + 106).size(208, 20).build());
	}

	private Component styleLabel() {
		return Component.literal("Head accessory: " + STYLES[ModState.headStyle]);
	}
}
