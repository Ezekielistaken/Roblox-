package com.avatarmenu;

import com.avatarmenu.anim.Emotes;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class AnimationSettingsScreen extends PanelScreen {
	private Button movement;

	public AnimationSettingsScreen(Screen parent) {
		super(Component.literal("Animation Settings"), parent, 240, 206);
	}

	@Override
	protected void init() {
		int x = px(), y = py();
		Emotes.Emote[] all = Emotes.Emote.values();
		for (int i = 0; i < all.length; i++) {
			Emotes.Emote e = all[i];
			int bx = x + 16 + (i % 2) * 108, by = y + 52 + (i / 2) * 28;
			addRenderableWidget(Button.builder(Component.literal(e.label), b -> {
				Emotes.play(e);
				this.minecraft.setScreen(null);
			}).pos(bx, by).size(100, 22).build());
		}
		addRenderableWidget(Button.builder(Component.literal("Stop Emote"), b -> Emotes.stop())
				.pos(x + 16 + 108, y + 52 + 2 * 28).size(100, 22).build());
		movement = addRenderableWidget(Button.builder(onOff("Movement animations", ModState.animations), b -> {
			ModState.animations = !ModState.animations;
			ModState.save();
			movement.setMessage(onOff("Movement animations", ModState.animations));
		}).pos(x + 16, y + 142).size(208, 22).build());
		addRenderableWidget(Button.builder(Component.literal("Back"), b -> onClose())
				.pos(x + 16, y + 172).size(208, 20).build());
	}

	@Override
	public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
		super.render(g, mouseX, mouseY, delta);
		center(g, Component.literal("Pick an emote - moving or jumping cancels it"), px() + pw / 2, py() + 36, 0xFFB0B8D0);
	}
}
