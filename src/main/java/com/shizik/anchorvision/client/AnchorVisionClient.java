package com.shizik.anchorvision.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import com.shizik.anchorvision.config.AnchorVisionConfig;
import com.shizik.anchorvision.client.render.CombatVisualsRenderer;

public class AnchorVisionClient implements ClientModInitializer {
    public static KeyMapping toggleKeyBinding;
    public static KeyMapping configKeyBinding;
    public static boolean isEnabled = true;

    @Override
    public void onInitializeClient() {
        AnchorVisionConfig.load();

        toggleKeyBinding = KeyBindingHelper.registerKeyBinding(
            new KeyMapping("key.anchorvision.toggle", 66, "category.anchorvision")
        );

        configKeyBinding = KeyBindingHelper.registerKeyBinding(
            new KeyMapping("key.anchorvision.config", 67, "category.anchorvision")
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKeyBinding.consumeClick()) {
                isEnabled = !isEnabled;
            }
            while (configKeyBinding.consumeClick()) {
                if (client.screen == null) {
                    client.setScreen(new AnchorVisionConfigScreen(null));
                }
            }
        });

        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            if (client.level != null && client.player != null) {
                CombatVisualsRenderer.updateCombatStatus(client.player);
            }
        });
    }
}
