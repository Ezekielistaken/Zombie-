package com.zombieanimations.mixin;

import com.zombieanimations.access.ZombieStateAccess;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LivingEntityRenderState.class)
public class LivingEntityRenderStateMixin implements ZombieStateAccess {
	@Unique
	private boolean zombieanimations$player;

	@Unique
	private float zombieanimations$hurtAmount;

	@Override
	public boolean zombieanimations$isPlayer() {
		return this.zombieanimations$player;
	}

	@Override
	public void zombieanimations$setPlayer(boolean player) {
		this.zombieanimations$player = player;
	}

	@Override
	public float zombieanimations$getHurtAmount() {
		return this.zombieanimations$hurtAmount;
	}

	@Override
	public void zombieanimations$setHurtAmount(float amount) {
		this.zombieanimations$hurtAmount = amount;
	}
}
