package mors.bcf;

import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class BCP_Tags {
    public static final TagKey<Item> SILVER_WEAPONS = TagKey.of(RegistryKeys.ITEM, new Identifier(BCP_Main.MOD_ID, "silver_weapon"));
}
