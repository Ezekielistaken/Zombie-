package com.zombieanimations.mixin;

import com.zombieanimations.access.ZombieStateAccess;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * HumanoidModel is the shared model for players AND the armor layered on top of them,
 * so posing the arms here keeps skin, sleeves, and armor perfectly in sync.
 */
@Mixin(HumanoidModel.class)
public abstract class HumanoidModelMixin {
	@Shadow
	public ModelPart rightArm;

	@Shadow
	public ModelPart leftArm;

	private static final float ARMS_FORWARD = -(float) (Math.PI / 2.0); // exactly 90 degrees, straight out in front
	private static final float ARMS_UP = -(float) Math.PI;              // straight up at the sky
	private static final float UP_SPREAD = 0.15F;                       // tiny outward tilt when raised

	@Inject(
		method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V",
		at = @At("TAIL")
	)
	private void zombieanimations$poseArms(HumanoidRenderState state, CallbackInfo ci) {
		ZombieStateAccess access = (ZombieStateAccess) state;
		if (!access.zombieanimations$isPlayer()) {
			return; // only players get zombie arms; real zombies, skeletons etc. stay vanilla
		}

		float hurt = access.zombieanimations$getHurtAmount();
		float age = state.ageInTicks;

		// Gentle zombie sway so it does not look frozen.
		float swayRoll = Mth.cos(age * 0.09F) * 0.05F + 0.05F;
		float swayPitch = Mth.sin(age * 0.067F) * 0.05F;

		float rightPitch = ARMS_FORWARD + swayPitch;
		float leftPitch = ARMS_FORWARD - swayPitch;

		this.rightArm.xRot = Mth.lerp(hurt, rightPitch, ARMS_UP);
		this.leftArm.xRot = Mth.lerp(hurt, leftPitch, ARMS_UP);

		this.rightArm.yRot = 0.0F;
		this.leftArm.yRot = 0.0F;

		this.rightArm.zRot = Mth.lerp(hurt, swayRoll, UP_SPREAD);
		this.leftArm.zRot = -Mth.lerp(hurt, swayRoll, UP_SPREAD);
	}
}
