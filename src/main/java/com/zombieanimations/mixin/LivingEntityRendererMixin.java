package com.zombieanimations.mixin;

import com.zombieanimations.access.ZombieStateAccess;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin {

	/**
	 * Runs every frame for every living entity while its render state is filled in.
	 * Here we still have the real entity, so we work out whether it is a player
	 * and how "hurt" it is right now.
	 */
	@Inject(
		method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
		at = @At("TAIL")
	)
	private void zombieanimations$captureState(LivingEntity entity, LivingEntityRenderState state, float partialTick, CallbackInfo ci) {
		ZombieStateAccess access = (ZombieStateAccess) state;
		access.zombieanimations$setPlayer(entity instanceof Player);

		float amount = 0.0F;
		if (entity.isDeadOrDying()) {
			// Arms stay up while dying.
			amount = 1.0F;
		} else if (entity.hurtTime > 0) {
			// hurtTime counts down from 10 after a hit. Arms snap up instantly,
			// hold for a moment, then ease back down to the zombie pose.
			float t = (entity.hurtTime - partialTick) / 5.0F;
			t = Mth.clamp(t, 0.0F, 1.0F);
			amount = t * t * (3.0F - 2.0F * t); // smoothstep
		}
		access.zombieanimations$setHurtAmount(amount);
	}
}
