
package com.example.timecontrol.mixin;

import com.example.timecontrol.TimeControl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(net.minecraft.entity.LimbAnimator.class)
public abstract class LimbAnimatorMixin {

    @Inject(
        method = "updateLimbs(FF)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void timecontrol$freezeAnimation(
        float speed,
        float multiplier,
        CallbackInfo ci
    ) {
        if (TimeControl.FROZEN) {
            ci.cancel();
        }
    }
}
