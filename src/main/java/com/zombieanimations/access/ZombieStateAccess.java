package com.zombieanimations.access;

/**
 * Extra data we attach to the vanilla render state while it is being built,
 * so the model can read it later when it poses the arms.
 */
public interface ZombieStateAccess {
	/** True if the entity being rendered is a player. */
	boolean zombieanimations$isPlayer();

	void zombieanimations$setPlayer(boolean player);

	/** 0 = calm (arms straight out), 1 = just got hurt (arms straight up). */
	float zombieanimations$getHurtAmount();

	void zombieanimations$setHurtAmount(float amount);
}
