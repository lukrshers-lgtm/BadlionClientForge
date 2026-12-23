/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C05125_db;

public enum C02536_XT {
    CARROT("Carrot", C02449_Vm.CARROT),
    POTATO("Potato", C02449_Vm.POTATO),
    COCOA_BEANS("Cocoa Beans", C02449_Vm.COCOA_BEANS),
    SUGAR_CANE("Sugar Cane", C02449_Vm.REEDS),
    PUMPKIN("Pumpkin", C02382_UY.PUMPKIN),
    MELON("Melon", C02449_Vm.MELON_SLICE),
    CACTUS("Cactus", C02382_UY.CACTUS),
    WHEAT("Wheat", C02449_Vm.WHEAT),
    MUSHROOM("Mushroom", C02382_UY.RED_MUSHROOM),
    NETHER_WART("Nether Wart", C02449_Vm.NETHER_WART),
    NONE("", C02449_Vm.AIR);

    private final String name;
    private final C02444_Vh cropItem;

    private C02536_XT(String string2, C02449_Vm c02449_Vm) {
        this.name = string2;
        this.cropItem = c02449_Vm == C02449_Vm.COCOA_BEANS && !C05125_db.getInstance().fr().is1_14AndUp() ? C05125_db.minecraft.UX().a(C02449_Vm.DYE, 1, 3) : C05125_db.minecraft.UX().b(c02449_Vm);
    }

    private C02536_XT(String string2, C02382_UY c02382_UY) {
        this.name = string2;
        this.cropItem = C05125_db.minecraft.UX().b(c02382_UY);
    }

    public String getName() {
        return this.name;
    }

    public C02444_Vh getCropItem() {
        return this.cropItem;
    }

    public static C02536_XT getTypeByName(String string) {
        for (C02536_XT c02536_XT : C02536_XT.values()) {
            if (!c02536_XT.getName().equals(string)) continue;
            return c02536_XT;
        }
        return NONE;
    }
}

