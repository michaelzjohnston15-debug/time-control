
package com.example.timecontrol.mixin;

import com.example.timecontrol.TimeControl;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class EntityMixin {

    @Inject(method = "travel", at = @At("HEAD"), cancellable = true)
    private void timecontrol$freezeMovement(
        net.minecraft.util.math.Vec3d movementInput,
        CallbackInfo ci
    ) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (TimeControl.FROZEN && !(entity instanceof net.minecraft.entity.player.PlayerEntity)) {
            entity.setVelocity(0, 0, 0);
            ci.cancel();
        }
    }
}
