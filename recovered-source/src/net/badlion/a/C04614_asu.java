/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04610_asq;
import net.badlion.a.C05125_db;

public enum C04614_asu {
    REVENANT_FLESH("Revenant Flesh", "REVENANT_FLESH", C04574_asG.UNCOMMON),
    FOUL_FLESH("Foul Flesh", "FOUL_FLESH", C04574_asG.RARE),
    PESTILENCE_RUNE("Pestilence Rune", "RUNE", "ZOMBIE_SLAYER", C04574_asG.RARE),
    UNDEAD_CATALYST("Undead Catalyst", "UNDEAD_CATALYST", C04574_asG.RARE),
    SMITE_SIX("Smite 6", "ENCHANTED_BOOK", "smite;6", C04574_asG.RARE),
    BEHEADED_HORROR("Beheaded Horror", "BEHEADED_HORROR", C04574_asG.EPIC),
    REVENANT_CATALYST("Revenant Catalyst", "REVENANT_CATALYST", C04574_asG.EPIC),
    SNAKE_RUNE("Snake Rune", "RUNE", "SNAKE", C04574_asG.LEGENDARY),
    SCYTHE_BLADE("Scythe Blade", "SCYTHE_BLADE", C04574_asG.LEGENDARY),
    REVENANT_VISCERA("Revenant Viscera", "REVENANT_VISCERA", C04574_asG.RARE),
    SMITE_SEVEN("Smite 7", "ENCHANTED_BOOK", "smite;7", C04574_asG.RARE),
    SHARD_OF_THE_SHREDDED("Shard of the Shredded", "SHARD_OF_THE_SHREDDED", C04574_asG.LEGENDARY),
    WARDEN_HEART("Warden Heart", "WARDEN_HEART", C04574_asG.LEGENDARY),
    TARANTULA_WEB("Tarantula Web", "TARANTULA_WEB", C04574_asG.UNCOMMON),
    TOXIC_ARROW_POISON("Toxic Arrow Poison", "TOXIC_ARROW_POISON", C04574_asG.RARE),
    SPIDER_CATALYST("Spider Catalyst", "SPIDER_CATALYST", C04574_asG.RARE),
    BANE_OF_ARTHROPODS_SIX("Bane of Arthropods 6", "ENCHANTED_BOOK", "bane_of_arthropods;6", C04574_asG.RARE),
    BITE_RUNE("Bite Rune", "RUNE", "BITE", C04574_asG.EPIC),
    FLY_SWATTER("Fly Swatter", "FLY_SWATTER", C04574_asG.EPIC),
    TARANTULA_TALISMAN("Tarantula Talisman", "TARANTULA_TALISMAN", C04574_asG.EPIC),
    DIGESTED_MOSQUITO("Digested Mosquito", "DIGESTED_MOSQUITO", C04574_asG.LEGENDARY),
    WOLF_TOOTH("Wolf Tooth", "WOLF_TOOTH", C04574_asG.UNCOMMON),
    HAMSTER_WHEEL("Hamster Wheel", "HAMSTER_WHEEL", C04574_asG.RARE),
    SPIRIT_RUNE("Spirit Rune", "RUNE", "SPIRIT", C04574_asG.RARE),
    CRITICAL_SIX("Critical 6", "ENCHANTED_BOOK", "critical;6", C04574_asG.RARE),
    FUR_BALL("Furball", "FURBALL", C04574_asG.RARE),
    GRIZZLY_BAIT("Grizzly Bait", "GRIZZLY_BAIT", C04574_asG.RARE),
    RED_CLAW_EGG("Red Claw Egg", "RED_CLAW_EGG", C04574_asG.EPIC),
    OVERFLUX_CAPACITOR("Overflux Capacitor", "OVERFLUX_CAPACITOR", C04574_asG.EPIC),
    COUTURE_RUNE("Couture Rune", "RUNE", "COUTURE", C04574_asG.LEGENDARY),
    NULL_SPHERE("Null Sphere", "NULL_SPHERE", C04574_asG.UNCOMMON),
    TWILIGHT_ARROW_POISON("Twilight Arrow Poison", "TWILIGHT_ARROW_POISON", C04574_asG.UNCOMMON),
    ENDERSNAKE_RUNE("Endersnake Rune", "RUNE", "ENDERSNAKE", C04574_asG.EPIC),
    SUMMONING_EYE("Summoning Eye", "SUMMONING_EYE", C04574_asG.EPIC),
    MANA_STEAL_ONE("Mana Steal 1", "ENCHANTED_BOOK", "mana_steal;1", C04574_asG.RARE),
    TRANSMISSION_TUNER("Transmission Tuner", "TRANSMISSION_TUNER", C04574_asG.EPIC),
    NULL_ATOM("Null Atom", "NULL_ATOM", C04574_asG.RARE),
    HAZMAT_ENDERMAN("Hazmat Enderman", "HAZMAT_ENDERMAN", C04574_asG.LEGENDARY),
    POCKET_ESPRESSO_MACHINE("Pocket Espresso Machine", "POCKET_ESPRESSO_MACHINE", C04574_asG.COMMON),
    SMARTY_PANTS_ONE("Smarty Pants", "ENCHANTED_BOOK", "smarty_pants;1", C04574_asG.RARE),
    END_RUNE("End Rune", "RUNE", "DRAGON", C04574_asG.EPIC),
    HANDY_BLOOD_CHALICE("Handy Blood Chalice", "HANDY_BLOOD_CHALICE", C04574_asG.COMMON),
    SINFUL_DICE("Sinful Dice", "SINFUL_DICE", C04574_asG.EPIC),
    EXCEEDINGLY_RARE_ENDER_ARTIFACT_UPGRADER("Exceedingly Rare Ender Artifact Upgrader", "EXCEEDINGLY_RARE_ENDER_ARTIFACT_UPGRADER", C04574_asG.LEGENDARY),
    VOID_CONQUEROR_ENDERMAN_SKIN("Void Conqueror Enderman Skin", "PET_SKIN_ENDERMAN_SLAYER", C04574_asG.RARE),
    ETHERWARP_MERGER("Etherwarp Merger", "ETHERWARP_MERGER", C04574_asG.EPIC),
    JUDGEMENT_CORE("Judgement Core", "JUDGEMENT_CORE", C04574_asG.LEGENDARY),
    ENCHANT_RUNE("Enchant Rune", "RUNE", "ENCHANT", C04574_asG.LEGENDARY),
    ENDER_SLAYER_ONE("Ender Slayer", "ENCHANTED_BOOK", "ender_slayer;7", C04574_asG.EPIC),
    DERELICT_ASHE("Derelict Ashe", "DERELICT_ASHE", C04574_asG.UNCOMMON),
    LAVATEARS_RUNE("Lavatears Rune", "RUNE", "LAVATEARS", C04574_asG.LEGENDARY),
    WISPSP_ICE_FLAVORED_WATER_1_SPLASH_POTION("Wisp's Ice-Flavored Water I Splash Potion", "POTION", "wisp_ice;1", C04574_asG.COMMON),
    MAGMA_ARROWS_BUNDLE("Bundle of Magma Arrows", "ARROW_BUNDLE_MAGMA", C04574_asG.EPIC),
    MANA_DISINTEGRATOR("Mana Disintegrator", "MANA_DISINTEGRATOR", C04574_asG.RARE),
    SCORCHED_BOOKS("Scorched Books", "SCORCHED_BOOKS", C04574_asG.MYTHIC),
    KELVIN_INVERTER("Kelvin Inverter", "KELVIN_INVERTER", C04574_asG.RARE),
    BLAZE_ROD_DISTILLATE("Blaze Rod Distillate", "BLAZE_ROD_DISTILLATE", C04574_asG.RARE),
    GLOWSTONE_DISTILLATE("Glowstone Distillate", "GLOWSTONE_DUST_DISTILLATE", C04574_asG.RARE),
    MAGMA_CREAM_DISTILLATE("Magma Cream Distillate", "MAGMA_CREAM_DISTILLATE", C04574_asG.RARE),
    NETHER_WART_DISTILLATE("Nether Wart Distillate", "NETHER_STALK_DISTILLATE", C04574_asG.RARE),
    CRUDE_GABAGOOL_DISTILLATE("Gabagool Distillate", "CRUDE_GABAGOOL_DISTILLATE", C04574_asG.RARE),
    SCORCHED_POWER_CRYSTAL("Scorched Power Crystal", "SCORCHED_POWER_CRYSTAL", C04574_asG.LEGENDARY),
    ARCHFIEND_DICE("Archfiend Dice", "ARCHFIEND_DICE", C04574_asG.EPIC),
    FIRE_ASPECT_THREE("Fire Aspect III", "ENCHANTED_BOOK", "fire_aspect;3", C04574_asG.RARE),
    FIERY_BURST_RUNE("Fiery Burst Rune", "RUNE", "FIERY_BURST", C04574_asG.LEGENDARY),
    FLAWED_OPAL_GEMSTONE("\u2742 Flawed Opal Gemstone", "FLAWED_OPAL_GEM", C04574_asG.UNCOMMON),
    DONT_TELL_ME_TWICE("Duplex I", "ENCHANTED_BOOK", "ultimate_reiterate;1", C04574_asG.RARE),
    HIGH_CLASS_ARCHFIEND_DICE("High Class Archfiend Dice", "HIGH_CLASS_ARCHFIEND_DICE", C04574_asG.LEGENDARY),
    WILSONS_ENGINEERING_PLANS("Wilson's Engineering Plans", "WILSON_ENGINEERING_PLANS", C04574_asG.LEGENDARY),
    SUBZERO_INVERTER("Subzero Inverter", "SUBZERO_INVERTER", C04574_asG.LEGENDARY),
    FUMING_POTATO_BOOK("Fuming Potato Books", "FUMING_POTATO_BOOK", C04574_asG.EPIC),
    RECOMBOBULATOR("Recombobulators", "RECOMBOBULATOR_3000", C04574_asG.LEGENDARY),
    BONZOS_STAFF("Bonzo's Staff", "BONZO_STAFF", C04574_asG.RARE),
    BONZOS_MASK("Bonzo's Masks", "BONZO_MASK", C04574_asG.RARE),
    SCARFS_STUDIES("Scarf's Studies", "SCARF_STUDIES", C04574_asG.RARE),
    ADAPTIVE_BLADE("Adaptive Blades", "STONE_BLADE", C04574_asG.EPIC),
    ADAPTIVE_HELMET("Adaptive Helmets", "ADAPTIVE_HELMET", C04574_asG.EPIC),
    ADAPTIVE_CHESTPLATE("Adaptive Chestplates", "ADAPTIVE_CHESTPLATE", C04574_asG.EPIC),
    ADAPTIVE_LEGGINGS("Adaptive Leggings", "ADAPTIVE_LEGGINGS", C04574_asG.EPIC),
    ADAPTIVE_BOOTS("Adaptive Boots", "ADAPTIVE_BOOTS", C04574_asG.EPIC),
    SPIRIT_WING("Spirit Wings", "SPIRIT_WING", C04574_asG.EPIC),
    SPIRIT_BONE("Spirit Bones", "SPIRIT_BONE", C04574_asG.EPIC),
    SPIRIT_BOOTS("Spirit Boots", "THORN_BOOTS", C04574_asG.EPIC),
    SPIRIT_SWORD("Spirit Swords", "SPIRIT_SWORD", C04574_asG.EPIC),
    SPIRIT_BOW("Spirit Bows", "SPIRIT_BOW", C04574_asG.LEGENDARY),
    EPIC_SPIRIT_PET("Epic Spirit Pets", "SPIRIT;3", C04574_asG.EPIC),
    LEGENDARY_SPIRIT_PET("Legendary Spirit Pets", "SPIRIT;4", C04574_asG.LEGENDARY),
    WARPED_STONE("Warped Stones", "AOTE_STONE", C04574_asG.RARE),
    DARK_ORB("Dark Orbs", "DARK_ORB", C04574_asG.RARE),
    SHADOW_ASSASSIN_HELMET("Shadow Helmets", "SHADOW_ASSASSIN_HELMET", C04574_asG.EPIC),
    SHADOW_ASSASSIN_CHESTPLATE("Shadow Chestplates", "SHADOW_ASSASSIN_CHESTPLATE", C04574_asG.EPIC),
    SHADOW_ASSASSIN_LEGGINGS("Shadow Leggings", "SHADOW_ASSASSIN_LEGGINGS", C04574_asG.EPIC),
    SHADOW_ASSASSIN_BOOTS("Shadow Boots", "SHADOW_ASSASSIN_BOOTS", C04574_asG.EPIC),
    LAST_BREATH("Last Breaths", "LAST_BREATH", C04574_asG.LEGENDARY),
    LIVID_DAGGER("Livid Daggers", "LIVID_DAGGER", C04574_asG.LEGENDARY),
    SHADOW_FURY("Shadow Fury", "SHADOW_FURY", C04574_asG.LEGENDARY),
    ANCIENT_ROSE("Ancient Roses", "GOLEM_POPPY", C04574_asG.RARE),
    PRECURSOR_EYE("Precursor Eyes", "PRECURSOR_EYE", C04574_asG.LEGENDARY),
    GIANTS_SWORD("Giant's Swords", "GIANTS_SWORD", C04574_asG.LEGENDARY),
    NECROMANCER_LORD_HELMET("Necrolord Helmets", "NECROMANCER_LORD_HELMET", C04574_asG.LEGENDARY),
    NECROMANCER_LORD_CHESTPLATE("Necrolord Chestplates", "NECROMANCER_LORD_CHESTPLATE", C04574_asG.LEGENDARY),
    NECROMANCER_LORD_LEGGINGS("Necrolord Leggings", "NECROMANCER_LORD_LEGGINGS", C04574_asG.LEGENDARY),
    NECROMANCER_LORD_BOOTS("Necrolord Boots", "NECROMANCER_LORD_BOOTS", C04574_asG.LEGENDARY),
    NECROMANCER_SWORD("Necro Swords", "NECROMANCER_SWORD", C04574_asG.LEGENDARY),
    PRECURSOR_GEAR("Precursor Gear", "PRECURSOR_GEAR", C04574_asG.EPIC),
    WITHER_BLOOD("Wither Blood", "WITHER_BLOOD", C04574_asG.EPIC),
    WITHER_CLOAK_SWORD("Wither Cloak Swords", "WITHER_CLOAK", C04574_asG.EPIC),
    IMPLOSIONS("Implosions", "IMPLOSION_SCROLL", C04574_asG.EPIC),
    WITHER_SHIELD("Wither Shields", "WITHER_SHIELD_SCROLL", C04574_asG.EPIC),
    SHADOW_WARPS("Shadow Warps", "SHADOW_WARP_SCROLL", C04574_asG.EPIC),
    NECRONS_HANDLE("Necron's Handles", "NECRON_HANDLE", C04574_asG.EPIC),
    WITHER_HELMET("Wither Helmets", "WITHER_HELMET", C04574_asG.LEGENDARY),
    WITHER_CHESTPLATE("Wither Chestplates", "WITHER_CHESTPLATE", C04574_asG.LEGENDARY),
    WITHER_LEGGINGS("Wither Leggings", "WITHER_LEGGINGS", C04574_asG.LEGENDARY),
    WITHER_BOOTS("Wither Boots", "WITHER_BOOTS", C04574_asG.LEGENDARY),
    ROUGH_RUBY_GEM("Rough Ruby Gem", "ROUGH_RUBY_GEM", C04574_asG.COMMON),
    ROUGH_AMBER_GEM("Rough Amber Gem", "ROUGH_AMBER_GEM", C04574_asG.COMMON),
    ROUGH_SAPPHIRE_GEM("Rough Sapphire Gem", "ROUGH_SAPPHIRE_GEM", C04574_asG.COMMON),
    ROUGH_JADE_GEM("Rough Jade Gem", "ROUGH_JADE_GEM", C04574_asG.COMMON),
    ROUGH_AMETHYST_GEM("Rough Amethyst Gem", "ROUGH_AMETHYST_GEM", C04574_asG.COMMON),
    ROUGH_TOPAZ_GEM("Rough Topaz Gem", "ROUGH_TOPAZ_GEM", C04574_asG.COMMON),
    ROUGH_JASPER_GEM("Rough Jasper Gem", "ROUGH_JASPER_GEM", C04574_asG.COMMON),
    CONTROL_SWITCH("Control Switch", "CONTROL_SWITCH", C04574_asG.RARE),
    FTX_3070("FTX 3070", "FTX_3070", C04574_asG.RARE),
    ELECTRON_TRANSMITTER("Electron Transmitter", "ELECTRON_TRANSMITTER", C04574_asG.RARE),
    ROBOTRON_REFLECTOR("Robotron Reflector", "ROBOTRON_REFLECTOR", C04574_asG.RARE),
    SYNTHETIC_HEART("Synthetic Heart", "SYNTHETIC_HEART", C04574_asG.RARE),
    SUPERLITE_MOTOR("Superlite Motor", "SUPERLITE_MOTOR", C04574_asG.RARE);

    private static final Map<C04614_asu, C02444_Vh> items;
    private final String displayName;
    private final String skyblockID;
    private final String extraId;
    private final C04574_asG rarity;

    private C04614_asu(String string2, String string3, C04574_asG c04574_asG) {
        this(string2, string3, null, c04574_asG);
    }

    private C04614_asu(String string2, String string3, String string4, C04574_asG c04574_asG) {
        this.displayName = string2;
        this.skyblockID = string3;
        this.extraId = string4;
        this.rarity = c04574_asG;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getSkyblockID() {
        return this.skyblockID;
    }

    public String getExtraId() {
        return this.extraId;
    }

    public C04574_asG getRarity() {
        return this.rarity;
    }

    public static Optional<C02444_Vh> toItem(C04614_asu c04614_asu) {
        if (!C04083_ait.bhy.aGi()) {
            C04083_ait.bhy.aFZ();
            return Optional.ofNullable(items.get((Object)c04614_asu));
        }
        return Optional.ofNullable(items.computeIfAbsent(c04614_asu, C04614_asu::toItemInternal));
    }

    private static C02444_Vh toItemInternal(C04614_asu c04614_asu) {
        C04364_aoI c04364_aoI = C04083_ait.bhy.aFL().get(c04614_asu.getSkyblockID());
        if (c04364_aoI == null) {
            return null;
        }
        return c04364_aoI.BB();
    }

    static {
        items = new EnumMap<C04614_asu, C02444_Vh>(C04614_asu.class);
        items.put(PESTILENCE_RUNE, C04610_asq.i("", "3b525679-ed3f-31dd-8972-0fd6dd964759", "a8c4811395fbf7f620f05cc3175cef1515aaf775ba04a01045027f0693a90147"));
        items.put(SMITE_SIX, C04610_asq.c("", "smite", 6));
        items.put(SNAKE_RUNE, C04610_asq.i("", "b8480d6d-7769-33ea-8dba-3cb5a01a69c0", "2c4a65c689b2d36409100a60c2ab8d3d0a67ce94eea3c1f7ac974fd893568b5d"));
        items.put(SMITE_SEVEN, C04610_asq.c("", "smite", 7));
        items.put(BANE_OF_ARTHROPODS_SIX, C04610_asq.c("", "bane_of_arthropods", 6));
        items.put(BITE_RUNE, C04610_asq.i("", "d4f365d2-e20c-366c-8cba-653d52ace982", "43a1ad4fcc42fb63c681328e42d63c83ca193b333af2a426728a25a8cc600692"));
        items.put(SPIRIT_RUNE, C04610_asq.i("", "9e0afa8f-22b3-38d3-b5eb-b5328a73d963", "c738b8af8d7ce1a26dc6d40180b3589403e11ef36a66d7c4590037732829542e"));
        items.put(CRITICAL_SIX, C04610_asq.c("", "critical", 6));
        if (C05125_db.getInstance().fr().is1_16AndUp()) {
            items.put(GRIZZLY_BAIT, C04610_asq.a(C02449_Vm.SALMON, 0, "", false));
        } else {
            items.put(GRIZZLY_BAIT, C04610_asq.a(C02449_Vm.FISH, 1, "", false));
        }
        items.put(COUTURE_RUNE, C04610_asq.i("", "0120ccd2-5ee3-314a-b771-35128cc17d22", "734fb3203233efbae82628bd4fca7348cd071e5b7b52407f1d1d2794e31799ff"));
        items.put(ENDERSNAKE_RUNE, C04610_asq.i("", "9de9bfa4-30c2-383c-8a67-44c7ba4206ab", "c3a9acbb7d3d49b1d54d26111104d0da57d8b4ab37885b4bbd240ac71074cad2"));
        items.put(MANA_STEAL_ONE, C04610_asq.c("", "mana_steal", 1));
        items.put(SMARTY_PANTS_ONE, C04610_asq.c("", "smarty_pants", 1));
        items.put(END_RUNE, C04610_asq.i("", "9d07e315-87f9-31e7-98a2-0372ebd8e660", "3b11fb90db7f57beb435954013b1c7ef776c6bd96cbf3308aa8ebac29591ebbd"));
        items.put(ENCHANT_RUNE, C04610_asq.i("", "1a34ecd4-6a5f-35aa-b5d3-617be4684d9a", "59ffacec6ee5a23d9cb24a2fe9dc15b24488f5f71006924560bf12148421ae6d"));
        items.put(ENDER_SLAYER_ONE, C04610_asq.c("", "ender_slayer", 7));
        items.put(LAVATEARS_RUNE, C04610_asq.i("", "9a960dcb-e362-3642-bf8e-510574a20cd7", "8c8ccd5f863d82bb097b926bc5f4cca97b19f46e11b3a3a59d001adb89886773"));
        items.put(WISPSP_ICE_FLAVORED_WATER_1_SPLASH_POTION, C04610_asq.a("", 16397, "minecraft:water_breathing"));
        items.put(FIRE_ASPECT_THREE, C04610_asq.c("", "fire_aspect", 3));
        items.put(FIERY_BURST_RUNE, C04610_asq.i("", "983fd05e-d9e2-3dbc-9185-28e3138ccb34", "8d620e4e3d3abfed6ad81a58a56bcd085d9e9efc803cabb21fa6c9e3969e2d2e"));
        items.put(DONT_TELL_ME_TWICE, C04610_asq.c("", "reiterate", 1));
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            items.put(TOXIC_ARROW_POISON, C04610_asq.a(C02449_Vm.LIME_DYE, 0, "", false));
            items.put(RED_CLAW_EGG, C04610_asq.a(C02449_Vm.MOOSHROOM_SPAWN_EGG, 0, "", false));
            items.put(TWILIGHT_ARROW_POISON, C04610_asq.a(C02449_Vm.MAGENTA_DYE, 0, "", false));
        } else {
            items.put(TOXIC_ARROW_POISON, C04610_asq.a(C02449_Vm.DYE, 10, "", false));
            items.put(RED_CLAW_EGG, C04610_asq.a(C02449_Vm.SPAWN_EGG, 96, "", false));
            items.put(TWILIGHT_ARROW_POISON, C04610_asq.a(C02449_Vm.DYE, 13, "", false));
        }
    }
}

