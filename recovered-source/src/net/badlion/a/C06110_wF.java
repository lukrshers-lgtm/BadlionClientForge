/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01488_Df;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;

public enum C06110_wF implements C01488_Df
{
    NONE(C01883_LC.cW("Overview"), C05272_gP.yx, C05272_gP.yH),
    GENERAL(C01883_LC.cW("General"), C05272_gP.yy, C05272_gP.yI),
    GRAPHICS(C01883_LC.cW("Graphics"), C05272_gP.yz, C05272_gP.yJ),
    BETTER_FRAMES(C01883_LC.cW("Betterframes"), C05272_gP.yA, C05272_gP.yK),
    CONTROLS(C01883_LC.cW("Controls"), C05272_gP.yG, C05272_gP.yQ),
    MENUS(C01883_LC.cW("Menus"), C05272_gP.yD, C05272_gP.yN),
    COSMETICS(C01883_LC.cW("Cosmetics"), C05272_gP.yE, C05272_gP.yO),
    EMOTES(C01883_LC.cW("Emotes"), C05272_gP.yF, C05272_gP.yP),
    FRIENDS(C01883_LC.cW("Social"), C05272_gP.yB, C05272_gP.yL);

    private final String name;
    private final C05270_gN texture;
    private final C05270_gN liteTexture;

    private C06110_wF(String string2, C05270_gN c05270_gN, C05270_gN c05270_gN2) {
        this.name = string2;
        this.texture = c05270_gN;
        this.liteTexture = c05270_gN2;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    @Override
    public String getTexture() {
        return this.texture.nz();
    }

    public String getLiteTexture() {
        return this.liteTexture.nz();
    }

    public static C06110_wF[] settings() {
        if (C05125_db.eX()) {
            return C06110_wF.values();
        }
        return new C06110_wF[]{NONE, GENERAL, GRAPHICS, BETTER_FRAMES, FRIENDS, MENUS, COSMETICS, EMOTES};
    }
}

