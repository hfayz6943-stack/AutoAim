package com.autoaim;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class AutoAimClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        KeyBinding menuKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.autoaim.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_I,
                KeyBinding.Category.MISC
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.wasPressed()) {
                if (client.player != null) {
                    client.player.sendMessage(
                        Text.literal("AutoAim Menu"),
                        false
                    );
                }
            }
        });
    }
}
