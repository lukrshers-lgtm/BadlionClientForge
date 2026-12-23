/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.util.C06910_W;

public class C04573_asF {
    public static boolean bXp = false;

    public static void b(float f2, float f3, C02444_Vh c02444_Vh) {
        C04573_asF.a(f2, f3, 16.0f, 16.0f, c02444_Vh, (C04574_asG)null, null);
    }

    public static void a(float f2, float f3, float f4, float f5, C02444_Vh c02444_Vh, String string, C01809_Ji c01809_Ji) {
        C04574_asG c04574_asG = C04574_asG.COMMON;
        try {
            c04574_asG = C04574_asG.valueOf(string.toUpperCase(Locale.ROOT));
        }
        catch (Exception exception) {
            // empty catch block
        }
        C04573_asF.a(f2, f3, f4, f5, c02444_Vh, c04574_asG, c01809_Ji);
    }

    public static void a(float f2, float f3, float f4, float f5, C02444_Vh c02444_Vh, C04574_asG c04574_asG, C01809_Ji c01809_Ji) {
        if (c02444_Vh != null) {
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (C04617_asx.isOnSkyblock() && c04083_ait.isEnabled() && c04083_ait.itemRarityShowcase.booleanValue()) {
                int n = Integer.MAX_VALUE;
                if (c04574_asG == null) {
                    C04574_asG c04574_asG2 = C04574_asG.fromItem(c02444_Vh);
                    if (c04574_asG2 != null) {
                        n = c04574_asG2.getColorCode().getColor();
                    }
                } else {
                    n = c04574_asG.getColorCode().getColor();
                }
                if (n != Integer.MAX_VALUE) {
                    C05125_db.iW.adX();
                    if (c04083_ait.itemRarityShowcaseRounded.booleanValue()) {
                        C05265_gI.b(f2, f3, f4, f5, f4 / 2.0f, new C02797_aCO(n | 0x50000000));
                    } else if (c01809_Ji != null && c01809_Ji.IA()) {
                        C05265_gI.c(f2, f3, f4, f5, c01809_Ji.IC() ? c01809_Ji.IG() : 0.0f, c01809_Ji.IE() ? c01809_Ji.II() : 0.0f, c01809_Ji.ID() ? c01809_Ji.IH() : 0.0f, c01809_Ji.IF() ? c01809_Ji.IJ() : 0.0f, new C02797_aCO(n | 0x50000000));
                    } else {
                        C05265_gI.c(f2, f3, f4, f5, 0.0f, 0.0f, 0.0f, 0.0f, new C02797_aCO(n | 0x50000000));
                    }
                    C06910_W.bindHexColorRGBA(-1);
                    C05125_db.iW.adW();
                    if (bXp) {
                        C05125_db.iW.aey();
                    }
                }
            }
        }
    }

    public static boolean ak(C02444_Vh c02444_Vh) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c02444_Vh != null && C04617_asx.isOnSkyblock() && c04083_ait.isEnabled() && c04083_ait.itemRarityShowcase.booleanValue();
    }
}

