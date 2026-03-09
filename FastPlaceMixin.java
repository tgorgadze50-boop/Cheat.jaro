package com.testcheat.mixin;

import com.testcheat.TestCheat;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public class FastPlaceMixin {

    @Shadow private int blockBreakingCooldown;

    @Inject(method = "isBreakingBlock", at = @At("RETURN"), cancellable = true)
    private void onIsBreaking(CallbackInfoReturnable<Boolean> cir) {
        if (TestCheat.FASTPLACE_ENABLED) {
            this.blockBreakingCooldown = 0;
        }
    }
}
