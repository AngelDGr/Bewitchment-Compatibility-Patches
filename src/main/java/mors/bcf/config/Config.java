package mors.bcf.config;

public class Config extends TinyConfig {

    //Misc
    public static String[] silverWeapons = new String[0];

    //Hardcore Revival
    public static boolean canVampiresBeRevived = true;
    public static boolean canEffectiveDamageAvoidVampireRevival = true;
//    public static boolean vampireLoseBloodOnRespawn = true;
//    public static int vampireRescueRespawnBloodLevel = 40;

    //Witcher RPG
    public static boolean vampiresDropSpellBooks = true;
    public static String[] vampiresDroppedSpellbooks = {
            "witcher_rpg:witcher_signs_spell_book",
            "witcher_rpg:witcher_combat_spell_book",
            "witcher_rpg:witcher_master_spell_book",
    };
    public static boolean werewolvesDropSpellBooks = true;
    public static String[] werewolvesDroppedSpellbooks = {
            "witcher_rpg:witcher_signs_spell_book",
            "witcher_rpg:witcher_combat_spell_book",
            "witcher_rpg:witcher_master_spell_book",
    };

    //Spice of Fabric
    public static boolean werewolfHasDiet = false;

    //Action Hunger
    public static boolean shieldDrainsVampireBlood = true;
    public static int shieldBloodAmountMultiplier = 20;
}
