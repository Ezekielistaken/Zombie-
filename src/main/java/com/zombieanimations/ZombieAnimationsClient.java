package com.zombieanimations;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ZombieAnimationsClient implements ClientModInitializer {
	public static final String MOD_ID = "zombie_animations";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		// All the work happens in the mixins (see com.zombieanimations.mixin).
		LOGGER.info("Zombie Animations loaded: arms out, brains optional.");
	}
}
