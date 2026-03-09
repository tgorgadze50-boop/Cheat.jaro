package com.testcheat;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.client.command.v1.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v1.FabricClientCommandSource;
import net.minecraft.client.MinecraftClient;

import static net.fabricmc.fabric.api.client.command.v1.ClientCommandManager.argument;
import static net.fabricmc.fabric.api.client.command.v1.ClientCommandManager.literal;

public class CommandHandler {

    public static void register() {
        ClientCommandManager.DISPATCHER.register(
            literal("tc")
                // /tc fly on|off
                .then(literal("fly")
                    .then(literal("on").executes(ctx -> { TestCheat.FLY_ENABLED = true; msg(ctx.getSource(), "Fly ON"); return 1; }))
                    .then(literal("off").executes(ctx -> { TestCheat.FLY_ENABLED = false; msg(ctx.getSource(), "Fly OFF"); return 1; }))
                    .then(literal("speed").then(argument("val", FloatArgumentType.floatArg(0.01f, 2.0f))
                        .executes(ctx -> { TestCheat.FLY_SPEED = FloatArgumentType.getFloat(ctx, "val"); msg(ctx.getSource(), "Fly speed = " + TestCheat.FLY_SPEED); return 1; })))
                )
                // /tc speed on|off
                .then(literal("speed")
                    .then(literal("on").executes(ctx -> { TestCheat.SPEED_ENABLED = true; msg(ctx.getSource(), "Speed ON"); return 1; }))
                    .then(literal("off").executes(ctx -> { TestCheat.SPEED_ENABLED = false; msg(ctx.getSource(), "Speed OFF"); return 1; }))
                    .then(literal("set").then(argument("val", FloatArgumentType.floatArg(0.05f, 5.0f))
                        .executes(ctx -> { TestCheat.MOVE_SPEED = FloatArgumentType.getFloat(ctx, "val"); msg(ctx.getSource(), "Speed = " + TestCheat.MOVE_SPEED); return 1; })))
                )
                // /tc killaura on|off
                .then(literal("killaura")
                    .then(literal("on").executes(ctx -> { TestCheat.KILLAURA_ENABLED = true; msg(ctx.getSource(), "KillAura ON"); return 1; }))
                    .then(literal("off").executes(ctx -> { TestCheat.KILLAURA_ENABLED = false; msg(ctx.getSource(), "KillAura OFF"); return 1; }))
                    .then(literal("range").then(argument("val", FloatArgumentType.floatArg(1.0f, 20.0f))
                        .executes(ctx -> { TestCheat.KILLAURA_RANGE = FloatArgumentType.getFloat(ctx, "val"); msg(ctx.getSource(), "KillAura range = " + TestCheat.KILLAURA_RANGE); return 1; })))
                )
                // /tc nofall on|off
                .then(literal("nofall")
                    .then(literal("on").executes(ctx -> { TestCheat.NOFALL_ENABLED = true; msg(ctx.getSource(), "NoFall ON"); return 1; }))
                    .then(literal("off").executes(ctx -> { TestCheat.NOFALL_ENABLED = false; msg(ctx.getSource(), "NoFall OFF"); return 1; }))
                )
                // /tc noclip on|off
                .then(literal("noclip")
                    .then(literal("on").executes(ctx -> { TestCheat.NOCLIP_ENABLED = true; msg(ctx.getSource(), "NoClip ON"); return 1; }))
                    .then(literal("off").executes(ctx -> { TestCheat.NOCLIP_ENABLED = false; msg(ctx.getSource(), "NoClip OFF"); return 1; }))
                )
                // /tc reach on|off|set
                .then(literal("reach")
                    .then(literal("on").executes(ctx -> { TestCheat.REACH_ENABLED = true; msg(ctx.getSource(), "Reach ON"); return 1; }))
                    .then(literal("off").executes(ctx -> { TestCheat.REACH_ENABLED = false; msg(ctx.getSource(), "Reach OFF"); return 1; }))
                    .then(literal("set").then(argument("val", FloatArgumentType.floatArg(3.0f, 20.0f))
                        .executes(ctx -> { TestCheat.REACH_DIST = FloatArgumentType.getFloat(ctx, "val"); msg(ctx.getSource(), "Reach = " + TestCheat.REACH_DIST); return 1; })))
                )
                // /tc fastplace on|off
                .then(literal("fastplace")
                    .then(literal("on").executes(ctx -> { TestCheat.FASTPLACE_ENABLED = true; msg(ctx.getSource(), "FastPlace ON"); return 1; }))
                    .then(literal("off").executes(ctx -> { TestCheat.FASTPLACE_ENABLED = false; msg(ctx.getSource(), "FastPlace OFF"); return 1; }))
                )
                // /tc autoeat on|off
                .then(literal("autoeat")
                    .then(literal("on").executes(ctx -> { TestCheat.AUTOEAT_ENABLED = true; msg(ctx.getSource(), "AutoEat ON"); return 1; }))
                    .then(literal("off").executes(ctx -> { TestCheat.AUTOEAT_ENABLED = false; msg(ctx.getSource(), "AutoEat OFF"); return 1; }))
                )
                // /tc status
                .then(literal("status").executes(ctx -> {
                    FabricClientCommandSource src = ctx.getSource();
                    msg(src, "=== TestCheat Status ===");
                    msg(src, "Fly: "       + (TestCheat.FLY_ENABLED       ? "§aON" : "§cOFF") + " (speed: " + TestCheat.FLY_SPEED + ")");
                    msg(src, "Speed: "     + (TestCheat.SPEED_ENABLED     ? "§aON" : "§cOFF") + " (val: "   + TestCheat.MOVE_SPEED + ")");
                    msg(src, "KillAura: "  + (TestCheat.KILLAURA_ENABLED  ? "§aON" : "§cOFF") + " (range: " + TestCheat.KILLAURA_RANGE + ")");
                    msg(src, "NoFall: "    + (TestCheat.NOFALL_ENABLED    ? "§aON" : "§cOFF"));
                    msg(src, "NoClip: "    + (TestCheat.NOCLIP_ENABLED    ? "§aON" : "§cOFF"));
                    msg(src, "Reach: "     + (TestCheat.REACH_ENABLED     ? "§aON" : "§cOFF") + " (dist: "  + TestCheat.REACH_DIST + ")");
                    msg(src, "FastPlace: " + (TestCheat.FASTPLACE_ENABLED ? "§aON" : "§cOFF"));
                    msg(src, "AutoEat: "   + (TestCheat.AUTOEAT_ENABLED   ? "§aON" : "§cOFF"));
                    return 1;
                }))
                // /tc help
                .then(literal("help").executes(ctx -> {
                    FabricClientCommandSource src = ctx.getSource();
                    msg(src, "=== TestCheat Commands ===");
                    msg(src, "/tc fly on|off|speed <val>");
                    msg(src, "/tc speed on|off|set <val>");
                    msg(src, "/tc killaura on|off|range <val>");
                    msg(src, "/tc nofall on|off");
                    msg(src, "/tc noclip on|off");
                    msg(src, "/tc reach on|off|set <val>");
                    msg(src, "/tc fastplace on|off");
                    msg(src, "/tc autoeat on|off");
                    msg(src, "/tc status");
                    return 1;
                }))
        );
    }

    private static void msg(FabricClientCommandSource src, String text) {
        TestCheat.sendMessage(MinecraftClient.getInstance(), text);
    }
}
