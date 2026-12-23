/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import java.util.function.Predicate;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02538_XV;
import net.badlion.a.C02541_XY;
import net.badlion.a.C04617_asx;

public enum C04333_ane {
    HARD_STONE(50, c02541_XY -> (c02541_XY.alX().alM() || c02541_XY.alX().e(C02382_UY.MONSTER_EGG)) && c02541_XY.t("variant", "stone"), C04333_ane::isHardstoneSpawningArea),
    PURE_COAL(600, c02541_XY -> c02541_XY.alX().e(C02382_UY.COAL_BLOCK), C04333_ane::isMithrilSpawningArea),
    PURE_IRON(600, c02541_XY -> c02541_XY.alX().e(C02382_UY.IRON_BLOCK), C04333_ane::isMithrilSpawningArea),
    PURE_GOLD(600, c02541_XY -> c02541_XY.alX().e(C02382_UY.GOLD_BLOCK), C04333_ane::isMithrilSpawningArea),
    PURE_LAPIS(600, c02541_XY -> c02541_XY.alX().e(C02382_UY.LAPIS_BLOCK), C04333_ane::isMithrilSpawningArea),
    PURE_REDSTONE(600, c02541_XY -> c02541_XY.alX().e(C02382_UY.REDSTONE_BLOCK), C04333_ane::isMithrilSpawningArea),
    PURE_EMERALD(600, c02541_XY -> c02541_XY.alX().e(C02382_UY.EMERALD_BLOCK), C04333_ane::isMithrilSpawningArea),
    PURE_DIAMOND(600, c02541_XY -> c02541_XY.alX().e(C02382_UY.DIAMOND_BLOCK), C04333_ane::isMithrilSpawningArea),
    MITHRIL_GREY(500, c02541_XY -> c02541_XY.alX().e(C02382_UY.WOOL) && c02541_XY.aml() == C02538_XV.GRAY || c02541_XY.alX().e(C02382_UY.GRAY_WOOL) || (c02541_XY.alX().e(C02382_UY.STAINED_HARDENED_CLAY) || c02541_XY.alX().e(C02382_UY.TERRACOTTA)) && c02541_XY.aml() == C02538_XV.CYAN || c02541_XY.alX().e(C02382_UY.CYAN_TERRACOTTA), C04333_ane::isMithrilSpawningArea),
    MITHRIL_GREEN(800, c02541_XY -> c02541_XY.alX().e(C02382_UY.PRISMARINE) || c02541_XY.alX().e(C02382_UY.PRISMARINE_BRICKS) || c02541_XY.alX().e(C02382_UY.DARK_PRISMARINE), C04333_ane::isMithrilSpawningArea),
    MITHRIL_BLUE(1500, c02541_XY -> c02541_XY.alX().e(C02382_UY.WOOL) && c02541_XY.aml() == C02538_XV.LIGHT_BLUE || c02541_XY.alX().e(C02382_UY.LIGHT_BLUE_WOOL), C04333_ane::isMithrilSpawningArea),
    TITANIUM(2000, C02541_XY::amn, C04333_ane::isMithrilSpawningArea),
    RUBY(2300, c02541_XY -> c02541_XY.alX().aba() && c02541_XY.aml() == C02538_XV.RED, C04333_ane::isNormalGemstoneSpawningArea),
    AMBER(3000, c02541_XY -> c02541_XY.alX().aba() && c02541_XY.aml() == C02538_XV.ORANGE, C04333_ane::isNormalGemstoneSpawningArea),
    AMETHYST(3000, c02541_XY -> c02541_XY.alX().aba() && c02541_XY.aml() == C02538_XV.PURPLE, C04333_ane::isNormalGemstoneSpawningArea),
    JADE(3000, c02541_XY -> c02541_XY.alX().aba() && c02541_XY.aml() == C02538_XV.LIME, C04333_ane::isNormalGemstoneSpawningArea),
    SAPPHIRE(3000, c02541_XY -> c02541_XY.alX().aba() && c02541_XY.aml() == C02538_XV.LIGHT_BLUE, C04333_ane::isNormalGemstoneSpawningArea),
    OPAL(3000, c02541_XY -> c02541_XY.alX().aba() && c02541_XY.aml() == C02538_XV.WHITE, C04617_asx::isInNether),
    TOPAZ(3800, c02541_XY -> c02541_XY.alX().aba() && c02541_XY.aml() == C02538_XV.YELLOW, C04333_ane::isNormalGemstoneSpawningArea),
    JASPER(4800, c02541_XY -> c02541_XY.alX().aba() && c02541_XY.aml() == C02538_XV.PINK, C04333_ane::isNormalGemstoneSpawningArea),
    GLACITE(6000, c02541_XY -> c02541_XY.alX().akR(), C04333_ane::isTunnelsArea),
    UMBER(5600, c02541_XY -> c02541_XY.alX().e(C02382_UY.STAINED_HARDENED_CLAY) && c02541_XY.aml() == C02538_XV.BROWN || c02541_XY.alX().e(C02382_UY.HARDENED_CLAY) || c02541_XY.alX().e(C02382_UY.DOUBLE_STONE_SLAB2), C04333_ane::isTunnelsArea),
    TUNGSTEN(5600, c02541_XY -> c02541_XY.alX().e(C02382_UY.MONSTER_EGG) && c02541_XY.t("variant", "cobblestone") || c02541_XY.alX().e(C02382_UY.CLAY), C04333_ane::isTunnelsArea),
    ONYX(5200, c02541_XY -> c02541_XY.alX().aba() && c02541_XY.aml() == C02538_XV.BLACK, C04333_ane::isNormalGemstoneSpawningArea),
    AQUAMARINE(5200, c02541_XY -> c02541_XY.alX().aba() && c02541_XY.aml() == C02538_XV.BLUE, C04333_ane::isNormalGemstoneSpawningArea),
    CITRINE(5200, c02541_XY -> c02541_XY.alX().aba() && c02541_XY.aml() == C02538_XV.BROWN, C04333_ane::isNormalGemstoneSpawningArea),
    PERIDOT(5200, c02541_XY -> c02541_XY.alX().aba() && c02541_XY.aml() == C02538_XV.GREEN, C04333_ane::isNormalGemstoneSpawningArea),
    SULPHUR(500, c02541_XY -> c02541_XY.alX().e(C02382_UY.SPONGE) || c02541_XY.alX().e(C02382_UY.WET_SPONGE), C04617_asx::isInNether);

    private final int blockStrength;
    private final Predicate<C02541_XY> isType;
    private final Predicate<C04617_asx> spawnsOnIsland;

    private C04333_ane(int n2, Predicate<C02541_XY> predicate) {
        this(n2, predicate, c04617_asx -> true);
    }

    private C04333_ane(int n2, Predicate<C02541_XY> predicate, Predicate<C04617_asx> predicate2) {
        this.blockStrength = n2;
        this.isType = predicate;
        this.spawnsOnIsland = predicate2;
    }

    public int getBlockStrength() {
        return this.blockStrength;
    }

    public static Optional<C04333_ane> getType(C02541_XY c02541_XY) {
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        if (c04617_asx == null) {
            return Optional.empty();
        }
        for (C04333_ane c04333_ane : C04333_ane.values()) {
            if (!c04333_ane.spawnsOnIsland.test(c04617_asx) || !c04333_ane.isType.test(c02541_XY)) continue;
            return Optional.of(c04333_ane);
        }
        return Optional.empty();
    }

    private static boolean isMithrilSpawningArea(C04617_asx c04617_asx) {
        return c04617_asx.isDwarvenMines() || c04617_asx == C04617_asx.GLACITE_MINESHAFT;
    }

    private static boolean isNormalGemstoneSpawningArea(C04617_asx c04617_asx) {
        return c04617_asx.isCrystalHollows() || c04617_asx.isGlaciteMineshaftsArea() || c04617_asx == C04617_asx.GLACITE_MINESHAFT;
    }

    private static boolean isTunnelsArea(C04617_asx c04617_asx) {
        return c04617_asx.isGlaciteMineshaftsArea() || c04617_asx == C04617_asx.GLACITE_MINESHAFT;
    }

    private static boolean isHardstoneSpawningArea(C04617_asx c04617_asx) {
        return c04617_asx.isCrystalHollows() || c04617_asx.isGlaciteMineshaftsArea() || c04617_asx == C04617_asx.GLACITE_MINESHAFT;
    }
}

