/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C05657_nd {
    SLIDEOUT_SQUARE(C01883_LC.cW("Sidebar Menu")),
    SLIDEOUT(C01883_LC.cW("Sidebar List Menu")),
    CENTER(C01883_LC.cW("Center Menu"));

    private final String niceName;

    private C05657_nd(String string2) {
        this.niceName = string2;
    }

    public String getNiceName() {
        return C01883_LC.translate(this.niceName, new Object[0]);
    }

    public static C05657_nd[] getTypes() {
        return new C05657_nd[]{SLIDEOUT_SQUARE, CENTER};
    }
}

