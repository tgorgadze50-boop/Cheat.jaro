package com.testcheat.mixin;

import com.testcheat.TestCheat;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public class MovementMixin {

    // ===== FLY + SPEED + NOCLIP =====
    @Inject(method = "tickMovement", at = @At("HEAD"))
    private void onTickMovement(CallbackInfo ci) {
        ClientPlayerEntity player = (ClientPlayerEntity)(Object)this;

        // --- FLY ---
        if (TestCheat.FLY_ENABLED) {
            player.getAbilities().allowFlying = true;
            player.getAbilities().flying = true;
            player.getAbilities().flySpeed = TestCheat.FLY_SPEED;
            player.sendAbilitiesUpdate();
        }

        // --- SPEED ---
        if (TestCheat.SPEED_ENABLED) {
            player.getAbilities().walkSpeed = TestCheat.MOVE_SPEED;
            player.sendAbilitiesUpdate();
        }

        // --- NOCLIP ---
        if (TestCheat.NOCLIP_ENABLED) {
            player.noClip = true;
        }

        // --- AUTOEAT ---
        if (TestCheat.AUTOEAT_ENABLED) {
            if (player.getHungerManager().getFoodLevel() < 18 && player.inventory.getMainHandStack().isFood()) {
                player.setCurrentHand(net.minecraft.util.Hand.MAIN_HAND);
            }
        }
    }

    // ===== NOFALL =====
    @Inject(method = "move", at = @At("HEAD"))
    private void onMove(MovementType type, Vec3d movement, CallbackInfo ci) {
        ClientPlayerEntity player = (ClientPlayerEntity)(Object)this;
        if (TestCheat.NOFALL_ENABLED) {
            player.fallDistance = 0f;
        }
    }
}
