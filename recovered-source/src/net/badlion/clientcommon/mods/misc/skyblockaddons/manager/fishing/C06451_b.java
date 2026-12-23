/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing;

import net.badlion.a.C01883_LC;

public enum C06451_b {
    EXCLAMATION_MARK(C01883_LC.cW("Exclamation Marker")),
    NUMBERS(C01883_LC.cW("Distance Marker"));

    private final String name;

    private C06451_b(String string2) {
        this.name = string2;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }
}

