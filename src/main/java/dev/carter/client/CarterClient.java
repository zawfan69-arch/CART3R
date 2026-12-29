package dev.carter.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class CarterClient implements ClientModInitializer {
    private static KeyBinding menuKey;
    public static boolean triggerBot = false;

    @Override
    public void onInitializeClient() {
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.carterclient.menu",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.carterclient"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.wasPressed()) {
                client.setScreen(new CarterMenu());
            }
        });
    }

    public static class CarterMenu extends Screen {
        protected CarterMenu() {
            super(Text.literal("CART3R"));
        }

        @Override
        protected void init() {
            int x = width / 2 - 100;
            int y = height / 2 - 30;

            addDrawableChild(ButtonWidget.builder(
                Text.literal("TriggerBot: " + (triggerBot ? "ON" : "OFF")),
                button -> {
                    triggerBot = !triggerBot;
                    button.setMessage(Text.literal(
                        "TriggerBot: " + (triggerBot ? "ON" : "OFF")
                    ));
                }
            ).dimensions(x, y, 200, 20).build());

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Close"),
                button -> close()
            ).dimensions(x, y + 30, 200, 20).build());
        }

        @Override
        public boolean shouldPause() {
            return false;
        }
    }
}
