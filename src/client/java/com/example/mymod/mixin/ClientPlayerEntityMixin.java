package com.example.mymod.mixin;

import com.example.mymod.MyMod;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin {
    
    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        // 这里可以添加客户端特定的逻辑
        // 例如：每1000 tick记录一次
        ClientPlayerEntity player = (ClientPlayerEntity) (Object) this;
        if (player.age % 1000 == 0 && player.age > 0) {
            MyMod.LOGGER.debug("Client player has been alive for {} ticks", player.age);
        }
    }
}