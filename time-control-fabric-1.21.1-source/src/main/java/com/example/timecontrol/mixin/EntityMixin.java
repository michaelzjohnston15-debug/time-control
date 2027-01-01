package com.example.timecontrol.mixin;

import com.example.timecontrol.TimeControl;
import net.minecraft.entity.Entity;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void timecontrol$freezeEntities(CallbackInfo ci) {
        Entity entity = (Entity) (Object) this;

        if (TimeControl.FROZEN && !(entity instanceof ServerPlayerEntity)) {
            ci.cancel();
        }
    }
}
