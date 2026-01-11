package com.example.mymod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MyMod implements ModInitializer {
    public static final String MOD_ID = "mymod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Hello Fabric world from MyMod!");

        // 注册命令
        registerCommands();
        
        // 注册事件监听器
        registerEvents();
    }

    private void registerCommands() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("hello")
                .executes(context -> {
                    context.getSource().sendFeedback(
                        () -> Text.literal("Hello from MyMod!").formatted(Formatting.GREEN), 
                        false
                    );
                    return 1;
                })
                .then(CommandManager.argument("player", net.minecraft.command.argument.EntityArgumentType.player())
                    .executes(context -> {
                        var player = net.minecraft.command.argument.EntityArgumentType.getPlayer(context, "player");
                        var sender = context.getSource().getPlayer();
                        
                        if (sender != null) {
                            player.sendMessage(Text.literal("Hello from " + sender.getName().getString() + "!").formatted(Formatting.GREEN));
                            sender.sendMessage(Text.literal("Sent hello to " + player.getName().getString() + "!").formatted(Formatting.YELLOW));
                        }
                        return 1;
                    })
                )
            );
        });
    }

    private void registerEvents() {
        // 玩家加入事件
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            var player = handler.getPlayer();
            server.getPlayerManager().broadcast(
                Text.literal(player.getName().getString() + " joined the server!").formatted(Formatting.YELLOW),
                false
            );
            LOGGER.info("{} joined the server", player.getName().getString());
        });

        // 玩家离开事件
        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            var player = handler.getPlayer();
            server.getPlayerManager().broadcast(
                Text.literal(player.getName().getString() + " left the server!").formatted(Formatting.GRAY),
                false
            );
            LOGGER.info("{} left the server", player.getName().getString());
        });
    }
}