package mors.bcf.mixin.hardcorerevival;

import moriyashiine.bewitchment.common.registry.BWComponents;
import mors.bcf.config.Config;
import net.blay09.mods.hardcorerevival.HardcoreRevivalManager;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HardcoreRevivalManager.class)
public class HardcoreRevivalManagerMixin {

//    @Inject(method = "wakeup(Lnet/minecraft/entity/player/PlayerEntity;Z)V",
//            at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/HungerManager;setFoodLevel(I)V"),
//            remap = false)
//    private void bcp$setBloodLoss(PlayerEntity player, boolean applyEffects, CallbackInfo ci){
//        if(Config.vampireLoseBloodOnRespawn){
//            BWComponents.BLOOD_COMPONENT.get(player).drainBlood(Config.vampireRescueRespawnBloodLevel, true);
//        }
//    }
}
