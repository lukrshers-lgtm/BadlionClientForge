/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;

public enum C04145_akB {
    HEALER(C02449_Vm.POTION, "Healer"),
    ARCHER(C02449_Vm.BOW, "Archer"),
    TANK(C02449_Vm.LEATHER_CHESTPLATE, "Tank"),
    MAGE(C02449_Vm.BLAZE_ROD, "Mage"),
    BERSERKER(C02449_Vm.IRON_SWORD, "Berserk");

    private final char firstLetter = this.name().charAt(0);
    private final C02444_Vh item;
    private final String chatDisplayName;

    private C04145_akB(C02449_Vm c02449_Vm, String string2) {
        this.item = C05125_db.minecraft.UX().b(c02449_Vm);
        this.chatDisplayName = string2;
    }

    public static C04145_akB fromFirstLetter(char c2) {
        for (C04145_akB c04145_akB : C04145_akB.values()) {
            if (c04145_akB.firstLetter != c2) continue;
            return c04145_akB;
        }
        return null;
    }

    public static C04145_akB fromDisplayName(String string) {
        for (C04145_akB c04145_akB : C04145_akB.values()) {
            if (!c04145_akB.chatDisplayName.equals(string)) continue;
            return c04145_akB;
        }
        return null;
    }

    public C02444_Vh getItem() {
        return this.item;
    }

    public char getFirstLetter() {
        return this.chatDisplayName.charAt(0);
    }

    public String toString() {
        return C04569_asB.kg(this.name());
    }
}

