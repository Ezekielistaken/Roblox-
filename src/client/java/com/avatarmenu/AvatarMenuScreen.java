package com.avatarmenu;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class AvatarMenuScreen extends PanelScreen {
	private Button korblox, headless, animations, hideArmor;

	public AvatarMenuScreen() {
		super(Component.literal("Avatar Menu"), null, 240, 176);
	}

	@Override
	protected void init() {
		int x = px(), y = py();
		// the two middle buttons
		korblox = addRenderableWidget(Button.builder(onOff("Korblox", ModState.korblox), b -> {
			ModState.korblox = !ModState.korblox;
			ModState.save();
			refresh();
		}).pos(x + 16, y + 40).size(100, 24).build());
		headless = addRenderableWidget(Button.builder(onOff("Headless", ModState.headless), b -> {
			ModState.headless = !ModState.headless;
			ModState.save();
			refresh();
		}).pos(x + 124, y + 40).size(100, 24).build());
		animations = addRenderableWidget(Button.builder(onOff("Animations", ModState.animations), b -> {
			ModState.animations = !ModState.animations;
			ModState.save();
			refresh();
		}).pos(x + 16, y + 72).size(208, 24).build());
		hideArmor = addRenderableWidget(Button.builder(onOff("Hide Armor", ModState.hideArmor), b -> {
			ModState.hideArmor = !ModState.hideArmor;
			ModState.save();
			refresh();
		}).pos(x + 16, y + 104).size(208, 24).build());
	}

	private void refresh() {
		korblox.setMessage(onOff("Korblox", ModState.korblox));
		headless.setMessage(onOff("Headless", ModState.headless));
		animations.setMessage(onOff("Animations", ModState.animations));
		hideArmor.setMessage(onOff("Hide Armor", ModState.hideArmor));
	}

	@Override
	public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
		super.render(g, mouseX, mouseY, delta);
		int x = px(), y = py();
		center(g, Component.literal("Right-click Headless / Animations for settings"), x + pw / 2, y + 140, 0xFFB0B8D0);
		center(g, Component.literal("Right Shift to close"), x + pw / 2, y + 154, 0xFF8890A8);
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
		if (event.button() == 1) { // right click
			if (headless.isHovered()) {
				this.minecraft.setScreen(new HeadlessSettingsScreen(this));
				return true;
			}
			if (animations.isHovered()) {
				this.minecraft.setScreen(new AnimationSettingsScreen(this));
				return true;
			}
		}
		return super.mouseClicked(event, doubleClick);
	}
}
