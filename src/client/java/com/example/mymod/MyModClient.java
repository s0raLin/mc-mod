package com.example.mymod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.lwjgl.glfw.GLFW;

public class MyModClient implements ClientModInitializer {
    
    private static KeyBinding keyBinding;

    @Override
    public void onInitializeClient() {
        MyMod.LOGGER.info("MyMod client initialized!");

        // 注册按键绑定
        keyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.mymod.hello", // 翻译键
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_H, // 默认按键 H
            "category.mymod.general" // 分类
        ));

        // 注册客户端tick事件来处理按键
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (keyBinding.wasPressed()) {
                if (client.player != null) {
                    client.player.sendMessage(
                        Text.literal("Hello from client side!").formatted(Formatting.AQUA), 
                        false
                    );
                }
            }
        });
    }
}