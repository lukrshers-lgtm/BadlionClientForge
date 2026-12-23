/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02378_UU;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C04787_awH;
import net.badlion.a.C05125_db;

public class C04788_awI {
    public static C02378_UU a(C02378_UU c02378_UU, int n, int n2, int n3) {
        if (c02378_UU == null) {
            return null;
        }
        try {
            C02425_VO c02425_VO = C05125_db.minecraft.Vq().b(c02378_UU);
            c02378_UU = C05125_db.minecraft.Vq().f(c02425_VO);
            C02554_Xl c02554_Xl = c02378_UU.ZC();
            c02378_UU.c(c02554_Xl.M(-n, -n2, -n3));
        }
        catch (Throwable throwable) {
            throw new C04787_awH(c02378_UU, throwable);
        }
        return c02378_UU;
    }

    public static C02367_UJ a(C02367_UJ c02367_UJ, int n, int n2, int n3) {
        if (c02367_UJ == null) {
            return null;
        }
        try {
            C02425_VO c02425_VO = C05125_db.minecraft.Vq().j(c02367_UJ);
            if (c02425_VO != null && (c02367_UJ = C05125_db.minecraft.Vq().a(c02425_VO, C05125_db.minecraft.Vs().anq())) != null) {
                c02367_UJ.x(c02367_UJ.lO() - (double)n, c02367_UJ.lP() - (double)n2, c02367_UJ.lQ() - (double)n3);
            }
        }
        catch (Throwable throwable) {
            throw new C04787_awH(c02367_UJ, throwable);
        }
        return c02367_UJ;
    }
}

