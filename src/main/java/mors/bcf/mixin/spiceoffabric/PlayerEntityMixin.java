package mors.bcf.mixin.spiceoffabric;

import de.siphalor.spiceoffabric.util.IHungerManager;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import mors.bcf.config.Config;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public class PlayerEntityMixin {
    @Unique
    PlayerEntity bcp$This = (PlayerEntity) (Object) this;

    @Inject(method = "tick", at = @At("TAIL"))
    private void bcp$avoidDietIfWerewolf(CallbackInfo ci) {
        if(BewitchmentAPI.isWerewolf(bcp$This, true) && !Config.werewolfHasDiet){
            ((IHungerManager)(bcp$This.getHungerManager())).spiceOfFabric_clearHistory();
        }
    }
}
