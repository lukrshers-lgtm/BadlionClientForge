/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.keystrokes.animations;

import net.badlion.a.C01883_LC;

public enum C06812_b {
    SYNCED(C01883_LC.cW("Synced")),
    STACKED(C01883_LC.cW("Stacked"));

    private final String name;

    private C06812_b(String string2) {
        this.name = string2;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }
}

