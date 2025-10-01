package mors.bcf.mixin.hardcorerevival;

import com.llamalad7.mixinextras.sugar.Local;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.api.component.BloodComponent;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.registry.BWDamageSources;
import mors.bcf.config.Config;
import net.blay09.mods.balm.api.event.LivingDamageEvent;
import net.blay09.mods.hardcorerevival.handler.KnockoutHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(KnockoutHandler.class)
public class KnockoutHandlerMixin {

    @ModifyVariable(
            method = "onPlayerDamage(Lnet/blay09/mods/balm/api/event/LivingDamageEvent;)V",
            at = @At(value = "STORE"),
            ordinal = 0,
            remap = false
    )
    private static boolean bcp$disableKnockoutForVampire(boolean original, @Local(argsOnly = true) LivingDamageEvent event, @Local ServerPlayerEntity player) {
        float damageAmount = event.getDamageAmount();
        var   damageSource   = event.getDamageSource();

        //If the player has the config canVampiresBeRevived as false and the player is a vampire, it never triggers
        if(BewitchmentAPI.isVampire(player, true) && !Config.canVampiresBeRevived)
            return false;

        //To handle the revival when vampire
        if(BewitchmentAPI.isVampire(player, true)){
            BloodComponent bloodComponent = BWComponents.BLOOD_COMPONENT.get(player);

            //If effective damage can avoid vampire revival, it never triggers if is effective
            if(BWDamageSources.isEffective(damageSource, true) && Config.canEffectiveDamageAvoidVampireRevival){
                return false;
            }

            //If it has less blood than the received damage and is not effective damage, it should trigger the kill only when is more than the actual blood
            if(!BWDamageSources.isEffective(damageSource, true)){
                return original && ((bloodComponent.getBlood()<damageAmount));
            }
        }

        return original;
    }
}
