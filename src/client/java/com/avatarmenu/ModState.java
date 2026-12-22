package com.avatarmenu;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import net.fabricmc.loader.api.FabricLoader;

/** Toggle state, saved to config/avatarmenu.properties. */
public final class ModState {
	public static boolean korblox, headless, animations, hideArmor;
	public static boolean particles = true;
	/** 0 = steampunk horns, 1 = volcano */
	public static int headStyle = 0;
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("avatarmenu.properties");

	private ModState() {}

	public static void load() {
		Properties p = new Properties();
		try (InputStream in = Files.newInputStream(FILE)) {
			p.load(in);
		} catch (IOException e) {
			return;
		}
		korblox = Boolean.parseBoolean(p.getProperty("korblox", "false"));
		headless = Boolean.parseBoolean(p.getProperty("headless", "false"));
		animations = Boolean.parseBoolean(p.getProperty("animations", "false"));
		hideArmor = Boolean.parseBoolean(p.getProperty("hideArmor", "false"));
		particles = Boolean.parseBoolean(p.getProperty("particles", "true"));
		try {
			headStyle = Math.floorMod(Integer.parseInt(p.getProperty("headStyle", "0")), 2);
		} catch (NumberFormatException e) {
			headStyle = 0;
		}
	}

	public static void save() {
		Properties p = new Properties();
		p.setProperty("korblox", Boolean.toString(korblox));
		p.setProperty("headless", Boolean.toString(headless));
		p.setProperty("animations", Boolean.toString(animations));
		p.setProperty("hideArmor", Boolean.toString(hideArmor));
		p.setProperty("particles", Boolean.toString(particles));
		p.setProperty("headStyle", Integer.toString(headStyle));
		try (OutputStream out = Files.newOutputStream(FILE)) {
			p.store(out, "Avatar Menu");
		} catch (IOException ignored) {
		}
	}
}
