
package com.example.timecontrol.mixin;

import com.example.timecontrol.TimeControl;
import net.minecraft.entity.passive.BeeEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BeeEntity.class)
public abstract class BeeEntityMixin {

    @Inject(
        method = "tickMovement",
        at = @At("HEAD"),
        cancellable = true
    )
    private void timecontrol$freezeBee(CallbackInfo ci) {
        if (TimeControl.FROZEN) {
            ci.cancel();
        }
    }
}
