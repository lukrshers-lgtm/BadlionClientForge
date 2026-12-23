/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01488_Df;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02570_YA;
import net.badlion.a.C02571_YB;
import net.badlion.a.C02619_Yx;
import net.badlion.a.C02620_Yy;
import net.badlion.a.C02621_Yz;
import net.badlion.a.C05270_gN;
import net.badlion.clientcommon.util.C07040_co;

public enum C02618_Yw implements C01488_Df
{
    ALL(C01883_LC.cW("All"), new C02619_Yx()),
    POPULAR(C01883_LC.cW("Popular"), new C02620_Yy()),
    PVP(C01883_LC.cW("PvP"), new C02621_Yz()),
    HYPIXEL(C01883_LC.cW("Hypixel"), new C02570_YA()),
    VISUAL(C01883_LC.cW("Visual"), new C02571_YB());

    private final String name;
    private final C07040_co<C05270_gN> texture;

    private C02618_Yw(String string2, C07040_co<C05270_gN> c07040_co) {
        this.name = string2;
        this.texture = c07040_co;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    @Override
    public String getTexture() {
        return this.texture.get().nz();
    }
}

