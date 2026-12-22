package com.avatarmenu;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;

/** Shared look (midnight panel, brass border) + Right Shift to close for all menu screens. */
public abstract class PanelScreen extends Screen {
	protected final Screen parent;
	protected final int pw, ph;

	protected PanelScreen(Component title, Screen parent, int pw, int ph) {
		super(title);
		this.parent = parent;
		this.pw = pw;
		this.ph = ph;
	}

	protected int px() { return (this.width - pw) / 2; }
	protected int py() { return (this.height - ph) / 2; }

	protected static Component onOff(String name, boolean on) {
		return Component.literal(name + ": ").append(
				on ? Component.literal("ON").withStyle(ChatFormatting.GREEN)
				   : Component.literal("OFF").withStyle(ChatFormatting.RED));
	}

	protected void center(GuiGraphics g, Component text, int cx, int y, int color) {
		g.drawString(this.font, text, cx - this.font.width(text) / 2, y, color);
	}

	@Override
	public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
		int x = px(), y = py();
		g.fill(x + 3, y + 3, x + pw + 3, y + ph + 3, 0x66000000);
		g.fill(x - 2, y - 2, x + pw + 2, y + ph + 2, 0xFFB5853A);
		g.fill(x, y, x + pw, y + ph, 0xF0121428);
		g.fill(x + 12, y + 28, x + pw - 12, y + 29, 0xFFB5853A);
		center(g, this.title, x + pw / 2, y + 11, 0xFFE8C170);
		super.render(g, mouseX, mouseY, delta);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		InputConstants.Key bound = KeyBindingHelper.getBoundKeyOf(AvatarMenuClient.OPEN_KEY);
		if (event.key() == bound.getValue()) {
			this.minecraft.setScreen(null);
			return true;
		}
		return super.keyPressed(event);
	}

	@Override
	public void onClose() {
		this.minecraft.setScreen(parent);
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}
}
