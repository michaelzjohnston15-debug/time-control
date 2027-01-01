
package com.example.timecontrol.mixin;

import com.example.timecontrol.TimeControl;
import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobEntity.class)
public abstract class MobEntityMixin {

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void timecontrol$freezeMob(CallbackInfo ci) {
        if (TimeControl.FROZEN) {
            ci.cancel();
        }
    }
}
