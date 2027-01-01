
package com.example.timecontrol.mixin;

import com.example.timecontrol.TimeControl;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ProjectileEntity.class)
public abstract class ProjectileMixin {

    @Inject(
        method = "tick",
        at = @At("HEAD"),
        cancellable = true
    )
    private void timecontrol$freezeProjectiles(CallbackInfo ci) {
        if (TimeControl.FROZEN) {
            ci.cancel();
        }
    }
}
