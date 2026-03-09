package com.testcheat.mixin;

import com.testcheat.TestCheat;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ClientPlayerInteractionManager.class)
public class KillAuraMixin {

    private int killAuraCooldown = 0;

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        if (!TestCheat.KILLAURA_ENABLED) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;

        if (killAuraCooldown > 0) { killAuraCooldown--; return; }

        float range = TestCheat.KILLAURA_RANGE;
        Box searchBox = mc.player.getBoundingBox().expand(range);
        List<Entity> entities = mc.world.getOtherEntities(mc.player, searchBox);

        for (Entity e : entities) {
            if (!(e instanceof LivingEntity)) continue;
            if (e instanceof PlayerEntity && ((PlayerEntity) e).isCreative()) continue;
            if (!e.isAlive()) continue;

            double dist = mc.player.distanceTo(e);
            if (dist > range) continue;

            // Attack!
            mc.player.swingHand(net.minecraft.util.Hand.MAIN_HAND);
            ((ClientPlayerInteractionManager)(Object)this).attackEntity(mc.player, e);
            killAuraCooldown = 6; // ~3 ticks cooldown (configurable)
            break;
        }
    }
}
