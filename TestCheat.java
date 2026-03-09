package com.testcheat;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.LiteralText;
import net.minecraft.text.TextColor;
import net.minecraft.text.Style;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TestCheat implements ModInitializer {
    public static final Logger LOGGER = LogManager.getLogger("TestCheat");

    // === CHEAT TOGGLES ===
    public static boolean FLY_ENABLED       = false;
    public static boolean SPEED_ENABLED     = false;
    public static boolean KILLAURA_ENABLED  = false;
    public static boolean NOFALL_ENABLED    = false;
    public static boolean NOCLIP_ENABLED    = false;
    public static boolean FASTPLACE_ENABLED = false;
    public static boolean REACH_ENABLED     = false;
    public static boolean AUTOEAT_ENABLED   = false;

    // === SETTINGS ===
    public static float FLY_SPEED    = 0.1f;
    public static float MOVE_SPEED   = 0.2f;
    public static float REACH_DIST   = 6.0f;
    public static float KILLAURA_RANGE = 4.5f;

    @Override
    public void onInitialize() {
        LOGGER.info("[TestCheat] Anti-Cheat Tester Loaded!");
        CommandHandler.register();
        LOGGER.info("[TestCheat] Commands: /tc <cheat> <on|off|set>");
    }

    public static void sendMessage(MinecraftClient client, String msg) {
        if (client.player != null) {
            client.player.sendMessage(
                new LiteralText("[TC] " + msg)
                    .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x00FF88))),
                false
            );
        }
    }
}
