/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02474_WK;
import net.badlion.a.C05125_db;

public class C07051_cz {
    public static final C02474_WK cJA = C05125_db.jd.dY("blc/textures/menu/home/bl-client-logo.png");

    public static void m(int n, int n2, int n3, int n4, int n5, int n6) {
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.getInstance().getWrapper().getActiveModProfile().getShowProtection().render(n5, n6);
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        C05125_db.jl.a(cJA);
        BetterFramesConfig.N06442_h n06442_h = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getWatermarkLocation();
        if (n06442_h == BetterFramesConfig.N06442_h.ABOVE_INVENTORY && n2 - 27 - 2 < 0) {
            n06442_h = BetterFramesConfig.N06442_h.BOTTOM_RIGHT;
        } else if (n06442_h == BetterFramesConfig.N06442_h.UNDER_INVENTORY && n2 + n4 + 2 + 27 > n6) {
            n06442_h = BetterFramesConfig.N06442_h.BOTTOM_RIGHT;
        }
        switch (n06442_h) {
            case ABOVE_INVENTORY: {
                C05125_db.iY.b(n + n3 / 2 - 53, n2 - 27 - 2, 0.0f, 0.0f, 106, 24, 106.0f, 24.0f);
                break;
            }
            case UNDER_INVENTORY: {
                C05125_db.iY.b(n + (n3 - 106), n2 + n4 + 2, 0.0f, 0.0f, 106, 24, 106.0f, 24.0f);
                break;
            }
            case BOTTOM_RIGHT: {
                C05125_db.iY.b(n5 - 106 - 5, n6 - 27 - 2, 0.0f, 0.0f, 106, 24, 106.0f, 24.0f);
            }
        }
        C05125_db.iW.aeb();
    }
}

