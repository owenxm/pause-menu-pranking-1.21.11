package com.owenxm.pausemenupranking;

import com.owenxm.pausemenupranking.config.Config;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import java.io.IOException;

public class Pausemenupranking implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		try {
			Config.load();
		} catch (IOException ignored) { }
	}
}
