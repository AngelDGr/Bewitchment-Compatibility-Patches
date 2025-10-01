package mors.bcf.mixin.action_hunger;

import moriyashiine.bewitchment.api.component.TransformationComponent;
import moriyashiine.bewitchment.common.registry.BWComponents;
import mors.bcf.config.Config;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ShieldItem;
import net.minecraft.registry.Registries;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TransformationComponent.class)
public abstract class TransformationComponentMixin {

    @Shadow @Final private PlayerEntity obj;

    @Inject(method = "serverTick", at = @At(value = "INVOKE", target = "Lmoriyashiine/bewitchment/api/event/AllowVampireHeal;allowHeal(Lnet/minecraft/entity/player/PlayerEntity;Z)Z"), remap = false)
    private void bcp$loseBloodWhenShield(CallbackInfo ci){
        HungerManager hungerManager = this.obj.getHungerManager();
        boolean isPlayerUsingShield =
                Config.shieldDrainsVampireBlood &&
                        (this.obj.getActiveItem().getItem() instanceof ShieldItem
                                || (Registries.ITEM.getId(this.obj.getActiveItem().getItem()).getPath().contains("shield") || Registries.ITEM.getId(this.obj.getActiveItem().getItem()).getPath().contains("buckler")));

        if(isPlayerUsingShield && (this.obj.age % com.minenash.action_hunger.config.Config.shieldExhaustionRate==0)){
            if (BWComponents.BLOOD_COMPONENT.get(this.obj).drainBlood((int) (com.minenash.action_hunger.config.Config.shieldExhaustionAmount*Config.shieldBloodAmountMultiplier), false)) {
                hungerManager.add(1, 20.0F);
            }
        }
    }
}
