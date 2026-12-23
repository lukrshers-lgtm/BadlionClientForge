/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import net.badlion.a.C02442_Vf;

public enum C04298_amw {
    WOOD(2, 0, "WOOD"),
    STONE(4, 1, "STONE"),
    IRON(6, 2, "IRON"),
    GOLD(12, 0, "GOLD"),
    DIAMOND(8, 3, "DIAMOND", "EMERALD");

    private final int miningSpeedMulti;
    private final int miningLevel;
    private final List<String> toolMaterial;

    private C04298_amw(int n2, int n3, String ... stringArray) {
        this.miningSpeedMulti = n2;
        this.miningLevel = n3;
        this.toolMaterial = Arrays.asList(stringArray);
    }

    public static Optional<C04298_amw> of(C02442_Vf c02442_Vf) {
        String string = c02442_Vf.aax();
        return Arrays.stream(C04298_amw.values()).filter(c04298_amw -> c04298_amw.toolMaterial.contains(string)).findFirst();
    }

    public int getMiningSpeedMulti() {
        return this.miningSpeedMulti;
    }

    public int getMiningLevel() {
        return this.miningLevel;
    }
}

