
package com.example.timecontrol.mixin;

import net.minecraft.entity.damage.DamageSource;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.example.timecontrol.TimeControl;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class EntityMixin {

    @Unique private float timecontrol$yaw;
    @Unique private float timecontrol$pitch;
    @Unique private float timecontrol$headYaw;
    @Unique private float timecontrol$bodyYaw;
    @Unique private boolean timecontrol$rotationSaved;

    @Inject(method = "tick", at = @At("HEAD"))
    private void timecontrol$saveRotation(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;

        timecontrol$rotationSaved =
            TimeControl.FROZEN && !(entity instanceof PlayerEntity);

        if (timecontrol$rotationSaved) {
            timecontrol$yaw = entity.getYaw();
            timecontrol$pitch = entity.getPitch();
            timecontrol$headYaw = entity.getHeadYaw();
            timecontrol$bodyYaw = entity.getBodyYaw();
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void timecontrol$restoreRotation(CallbackInfo ci) {
        if (timecontrol$rotationSaved) {
            LivingEntity entity = (LivingEntity) (Object) this;

            entity.setYaw(timecontrol$yaw);
            entity.setPitch(timecontrol$pitch);
            entity.setHeadYaw(timecontrol$headYaw);
            entity.setBodyYaw(timecontrol$bodyYaw);
        }
    }

    @Inject(method = "travel", at = @At("HEAD"), cancellable = true)
    private void timecontrol$freezeMovement(
        Vec3d movementInput,
        CallbackInfo ci
    ) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (TimeControl.FROZEN && !(entity instanceof PlayerEntity)) {
            entity.setVelocity(0, 0, 0);
            ci.cancel();
        }
    }

    @Inject(
        method = "updateLimbs(F)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void timecontrol$freezeLegAnimation(
        float posDelta,
        CallbackInfo ci
    ) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (TimeControl.FROZEN && !(entity instanceof PlayerEntity)) {
            ci.cancel();
        }
    }

    @Inject(
        method = "updateLimbs(Z)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void timecontrol$freezeFlutterAnimation(
        boolean flutter,
        CallbackInfo ci
    ) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (TimeControl.FROZEN && !(entity instanceof PlayerEntity)) {
            ci.cancel();
        }
    }
        @Inject(
        method = "damage(Lnet/minecraft/entity/damage/DamageSource;F)Z",
        at = @At("HEAD"),
        cancellable = true
    )
    private void timecontrol$blockEnvironmentalDamage(
        DamageSource source,
        float amount,
        CallbackInfoReturnable<Boolean> cir
    ) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (TimeControl.FROZEN
            && !(entity instanceof PlayerEntity)
            && !(source.getAttacker() instanceof PlayerEntity)) {
            cir.setReturnValue(false);
        }
    }
}

