

package com.example.timecontrol;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class TimeControlClient implements ClientModInitializer {
    private static KeyBinding freezeKey;
    private static KeyBinding slowKey;
    private static KeyBinding fastKey;
    private static KeyBinding normalKey;

    @Override
    public void onInitializeClient() {
        freezeKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.timecontrol.freeze", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_Z,
            "category.timecontrol"
        ));

        slowKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.timecontrol.slow", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_X,
            "category.timecontrol"
        ));

        fastKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.timecontrol.fast", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C,
            "category.timecontrol"
        ));

        normalKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.timecontrol.normal", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_V,
            "category.timecontrol"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (freezeKey.wasPressed()) {
                if (client.player != null && client.getServer() != null) {
                    boolean holdingCore =
                        client.player.getMainHandStack().isOf(TimeControl.TIME_CORE) ||
                        client.player.getOffHandStack().isOf(TimeControl.TIME_CORE);

                    if (holdingCore) {
                        client.getServer().execute(() -> {
                            TimeControl.FROZEN = !TimeControl.FROZEN;

                            client.player.sendMessage(
                                Text.literal(
                                    TimeControl.FROZEN
                                        ? "TIME FROZEN!"
                                        : "TIME RESUMED!"
                                ),
                                false
                            );
                        });
                    }
                }
            }
        });
    }
}
