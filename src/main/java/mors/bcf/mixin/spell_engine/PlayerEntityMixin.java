package mors.bcf.mixin.spell_engine;

import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.TrinketsApi;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import mors.bcf.config.Config;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Pair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Arrays;

@Mixin(PlayerEntity.class)
public class PlayerEntityMixin {

    @Unique
    PlayerEntity bcp$This = (PlayerEntity) (Object) this;

    @Inject(method = "tick", at = @At("TAIL"))
    private void bcp$dropWitcherBooks(CallbackInfo info) {

        if(!bcp$This.getWorld().isClient){
            var trinkets =TrinketsApi.getTrinketComponent(bcp$This);

            if(trinkets.isPresent()){
                for(Pair<SlotReference, ItemStack> pair: trinkets.get().getAllEquipped()){
                    ItemStack equippedBook = pair.getRight();
                    if(BewitchmentAPI.isVampire(bcp$This, true)
                        && Config.vampiresDropSpellBooks
                            && Arrays.stream(Config.vampiresDroppedSpellbooks)
                            .anyMatch(spellbookName -> spellbookName.equals(Registries.ITEM.getId(equippedBook.getItem()).toString()))
                    ){

                        bcp$This.dropStack(equippedBook.copy(), 1);

                        equippedBook.decrement(1);

                    } else if(BewitchmentAPI.isWerewolf(bcp$This, true)
                            && Config.werewolvesDropSpellBooks
                            && Arrays.stream(Config.werewolvesDroppedSpellbooks)
                            .anyMatch(spellbookName -> spellbookName.equals(Registries.ITEM.getId(equippedBook.getItem()).toString()))
                    ){
                        bcp$This.dropStack(equippedBook.copy(), 1);
                        equippedBook.decrement(1);
                    }
                }
            }
        }

    }
}
