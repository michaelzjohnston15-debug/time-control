
package com.example.timecontrol.mixin;

import com.example.timecontrol.TimeControl;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerWorld.class)
public abstract class EntityFreezeMixin {

    @Inject(
        method = "tickEntity",
        at = @At("HEAD"),
        cancellable = true
    )
    private void timecontrol$freezeEntities(
        Entity entity,
        CallbackInfo ci
    ) {
        if (TimeControl.FROZEN
            && !(entity instanceof PlayerEntity)) {
            ci.cancel();
        }
    }
}
