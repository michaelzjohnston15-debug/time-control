
package com.example.timecontrol.mixin;

import com.example.timecontrol.TimeControl;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.fluid.Fluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerWorld.class)
public abstract class FluidMixin {

    @Inject(
        method = "tickFluid",
        at = @At("HEAD"),
        cancellable = true
    )
    private void timecontrol$freezeFluids(
        BlockPos pos,
        Fluid fluid,
        CallbackInfo ci
    ) {
        if (TimeControl.FROZEN) {
            ci.cancel();
        }
    }
}
