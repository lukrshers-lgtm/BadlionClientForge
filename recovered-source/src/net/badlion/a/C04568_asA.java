/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;

public enum C04568_asA {
    GENTLE("Gentle"),
    ODD("Odd"),
    FAST("Fast"),
    FAIR("Fair"),
    EPIC("Epic"),
    SHARP("Sharp"),
    HEROIC("Heroic"),
    SPICY("Spicy"),
    LEGENDARY("Legendary"),
    JERRY("Jerry's"),
    DIRTY("Dirty"),
    FABLED("Fabled"),
    SUSPICIOUS("Suspicious"),
    GILDED("Gilded"),
    WARPED("Warped"),
    WITHERED("Withered"),
    BULKY("Bulky"),
    STIFF("Stiff"),
    LUCKY("Lucky"),
    DEADLY("Deadly"),
    FINE("Fine"),
    GRAND("Grand"),
    HASTY("Hasty"),
    NEAT("Neat"),
    RAPID("Rapid"),
    UNREAL("Unreal"),
    AWKWARD("Awkward"),
    RICH("Rich"),
    HEADSTRONG("Headstrong"),
    PRECISE("Precise"),
    SPIRITUAL("Spiritual"),
    CLEAN("Clean"),
    FIERCE("Fierce"),
    HEAVY("Heavy"),
    LIGHT("Light"),
    MYTHIC("Mythic"),
    PURE("Pure"),
    SMART("Smart"),
    TITANIC("Titanic"),
    WISE("Wise"),
    CANDIED("Candied"),
    SUBMERGED("Submerged"),
    REINFORCED("Reinforced"),
    CUBIC("Cubic"),
    UNDEAD("Undead"),
    RIDICULOUS("Ridiculous"),
    NECROTIC("Necrotic"),
    SPIKED("Spiked"),
    JADED("Jaded"),
    LOVING("Loving"),
    PERFECT("Perfectg"),
    RENOWNED("Renowned"),
    GIANT("Giant"),
    EMPOWERED("Empowered"),
    ANCIENT("Ancient"),
    BIZAREE("Bizaree"),
    ITCHY("Itchy"),
    OMINOUS("Ominous"),
    PLEASANT("Pleasant"),
    PRETTY("Pretty"),
    SHINY("Shiny"),
    SIMPLE("Simple"),
    STRANGE("Strange"),
    VIVID("Vivid"),
    GODLY("Godly"),
    DEMONIC("Demonic"),
    FORCEFUL("Forceful"),
    HURTFUL("Hurtful"),
    KEEN("Keen"),
    STRONG("Strong"),
    SUPERIOR("Superior"),
    UNPLEASANT("Unpleasant"),
    ZEALOUS("Zealous"),
    SHADED("Shaded"),
    SWEET("Sweet"),
    SILKY("Silky"),
    BLOODY("Bloody"),
    MOIL("Moil"),
    TOIL("Toil"),
    BLESSED("Blessed"),
    BOUNTIFUL("Bountiful"),
    MAGNETIC("Magnetic"),
    FRUITFUL("Fruitful"),
    REFINED("Refined"),
    STELLAR("Stellar"),
    MITHRAIC("Mithraic"),
    AUSPICIOUS("Auspicious"),
    FLEET("Fleet"),
    HEATED("Heated"),
    AMBERED("Ambered"),
    VERY_WISE_DRAGON("Very Wise Dragon"),
    VERY_STRONG_DRAGON("Very Strong Dragon"),
    HIGHLY_SUPERIOR_DRAGON("Highly Superior Dragon"),
    EXTREMELY_HEAVY("Extremely Heavy"),
    NOT_SO_HEAVY("No So Heavy"),
    THICC_SUPER_HEAVY("Thicc Super Heavy"),
    ABSOLUTELY_PERFECT("Absolutely Perfect"),
    EVEN_MORE_REFINED("Even More Refined");

    private final String name;

    private C04568_asA(String string2) {
        this.name = string2;
    }

    public static boolean isReforged(String string) {
        try {
            if (string.contains(" ")) {
                C04568_asA.valueOf(string.split(" ")[0].toUpperCase(Locale.ROOT));
            } else if (string.contains("_")) {
                C04568_asA.valueOf(string.split("_")[0].toUpperCase(Locale.ROOT));
            }
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }
}

