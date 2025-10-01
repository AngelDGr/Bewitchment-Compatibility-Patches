package mors.bcf.mixin;

import moriyashiine.bewitchment.api.BewitchmentAPI;
import mors.bcf.BCP_Tags;
import mors.bcf.config.Config;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.registry.Registries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Arrays;

@Mixin(BewitchmentAPI.class)
public class BewitchmentAPIMixin {

    @Inject(method = "isSourceFromSilver", at = @At("TAIL"), cancellable = true)
    private static void bcp$isSilverItem(DamageSource source, CallbackInfoReturnable<Boolean> cir) {
        Entity var2 = source.getSource();
        if (var2 instanceof LivingEntity livingEntity) {
            //If it is inside the tag or the player put it into the config
            if (livingEntity.getMainHandStack().isIn(BCP_Tags.SILVER_WEAPONS)
                || Arrays.stream(Config.silverWeapons)
                    .anyMatch(silverWeaponName -> silverWeaponName.equals(Registries.ITEM.getId(livingEntity.getMainHandStack().getItem()).toString()))
             ) {
                cir.setReturnValue(true);
            }
        }
    }
}
