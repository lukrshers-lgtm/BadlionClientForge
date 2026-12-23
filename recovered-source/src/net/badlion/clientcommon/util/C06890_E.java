/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Iterator;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02476_WM;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C04826_awu;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06615_T;
import net.badlion.clientcommon.mods.render.C06648_aZ;

public class C06890_E {
    public static final String caN = "blc_blur_v2.0";
    public static final String cDD = "blc_blur_v2.0-new";
    public static final String cDE = "blc_blur_v2.0-1.21.6";

    public static void bAC() {
        boolean bl = C06890_E.bAD();
        boolean bl2 = C06890_E.isRunning();
        if (bl && !bl2) {
            C06890_E.bAE();
        } else if (!bl && bl2) {
            C06890_E.bAF();
        }
    }

    public static boolean bAD() {
        if (C02470_WG.aid()) {
            return false;
        }
        if (!C05125_db.iW.aev() || !C05125_db.minecraft.Vg()) {
            return false;
        }
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        return c02608_Ym.getMotionBlur().isEnabled() && c02608_Ym.getMotionBlur().bks() || c02608_Ym.getInventoryBlur().beV() || c02608_Ym.getColorSaturation().isEnabled() && c02608_Ym.getColorSaturation().bdU().isTrue();
    }

    public static boolean a(String string, String string2, float ... fArray) {
        int n = 0;
        for (C02476_WM c02476_WM : C05125_db.minecraft.Vb().adJ()) {
            if (!c02476_WM.getProgramFilename().equals(string) || !c02476_WM.ew(string2)) continue;
            if (fArray.length == 3) {
                c02476_WM.a(string2, fArray[0], fArray[1], fArray[2]);
            } else if (fArray.length == 2) {
                c02476_WM.c(string2, fArray[0], fArray[1]);
            } else if (fArray.length == 1) {
                c02476_WM.d(string2, fArray[0]);
            }
            ++n;
        }
        return n > 0;
    }

    public static boolean isRunning() {
        Iterator<C02476_WM> iterator = C05125_db.minecraft.Vb().adJ().iterator();
        if (iterator.hasNext()) {
            C02476_WM c02476_WM = iterator.next();
            String string = c02476_WM.getProgramFilename();
            return C04826_awu.caN.equals(string) || C06648_aZ.cbT.contains(string) || C06615_T.caN.equals(string);
        }
        return false;
    }

    public static void bdR() {
        if (!C06890_E.isRunning() && C06890_E.bAD()) {
            C06890_E.bAE();
        }
    }

    public static void bAE() {
        if (!C06890_E.isRunning()) {
            C05125_db.iW.aen();
            C05125_db.getInstance().getWrapper().setShaderIndex(21);
            if (C05125_db.getInstance().fr().is1_21_6AndUp()) {
                C05125_db.getInstance().getWrapper().loadShader(C05125_db.jd.dY(cDE));
            } else if (C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_21_2.ordinal()) {
                C05125_db.getInstance().getWrapper().loadShader(C05125_db.jd.dY(cDD));
            } else {
                C05125_db.getInstance().getWrapper().loadShader(C05125_db.jd.dY("shaders/post/blc_blur_v2.0.json"));
            }
            C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
            if (c02608_Ym.getMotionBlur().isEnabled() && !c02608_Ym.getInventoryBlur().beV()) {
                c02608_Ym.getMotionBlur().gk(true);
            }
            if (c02608_Ym.getInventoryBlur().isEnabled()) {
                c02608_Ym.getInventoryBlur().gk(true);
            }
            if (c02608_Ym.getColorSaturation().isEnabled() && c02608_Ym.getColorSaturation().bdU().isTrue()) {
                c02608_Ym.getColorSaturation().gk(true);
            }
            C05125_db.iW.aeo();
        }
    }

    public static void bAF() {
        if (C06890_E.isRunning()) {
            C05125_db.minecraft.Vb().adI();
            C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
            if (!c02608_Ym.getMotionBlur().isEnabled()) {
                c02608_Ym.getMotionBlur().bdT();
            }
            if (!c02608_Ym.getInventoryBlur().isEnabled()) {
                c02608_Ym.getInventoryBlur().bdT();
            }
            if (!c02608_Ym.getColorSaturation().isEnabled()) {
                c02608_Ym.getColorSaturation().bdT();
            }
        }
    }
}

