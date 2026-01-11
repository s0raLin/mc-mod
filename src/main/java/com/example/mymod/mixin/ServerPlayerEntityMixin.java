package com.example.mymod.mixin;

import com.example.mymod.MyMod;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayerEntity.class)
public class ServerPlayerEntityMixin {
    
    @Inject(method = "onSpawn", at = @At("HEAD"))
    private void onPlayerSpawn(CallbackInfo ci) {
        ServerPlayerEntity player = (ServerPlayerEntity) (Object) this;
        MyMod.LOGGER.info("Player {} spawned in the world", player.getName().getString());
        
        // 向玩家发送欢迎消息
        player.sendMessage(
            Text.literal("Welcome to the server with MyMod!").formatted(Formatting.GOLD), 
            false
        );
    }
}