/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C05543_lV;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05706_oZ;
import net.badlion.a.C05809_qW;
import net.badlion.a.C06154_wx;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.util.C07040_co;

public enum C03084_aHk {
    MODS(C01883_LC.cW("Mods"), C05656_nc::rb),
    SETTINGS(C01883_LC.cW("Settings"), C06154_wx::rb),
    PROFILES(C01883_LC.cW("Profiles"), C05809_qW::rb),
    PREMIUM(C01883_LC.cW("Premium"), C05543_lV::rb),
    SKYBLOCK_STATS(C01883_LC.cW("Stats"), C05706_oZ::rb);

    private final String name;
    private final C07040_co<Class<? extends C06223_yM>> menuSupplier;

    private C03084_aHk(String string2, C07040_co<Class<? extends C06223_yM>> c07040_co) {
        this.name = string2;
        this.menuSupplier = c07040_co;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public C07040_co<Class<? extends C06223_yM>> getMenuSupplier() {
        return this.menuSupplier;
    }
}

