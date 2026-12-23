/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 *  org.joml.Vector4f
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04843_axK;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04936_ayy;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07022_cB;
import net.badlion.clientcommon.util.C07034_ci;
import org.joml.Vector3dc;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;

public class C04841_axI {
    public static void c(C04852_axT c04852_axT) {
        if (!c04852_axT.isEnabled()) {
            c04852_axT.cno = -1;
            return;
        }
        if (c04852_axT.bmx() == C04936_ayy.ORDERED_LINES) {
            C04841_axI.d(c04852_axT);
            return;
        }
        for (C04851_axS c04851_axS : c04852_axT.bmv()) {
            C04841_axI.a(c04851_axS, c04852_axT);
        }
    }

    private static void a(C04851_axS c04851_axS, C04852_axT c04852_axT) {
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
        if (c02457_Vu == null || c02460_Vx == null) {
            return;
        }
        if (!c04851_axS.h(c04852_axT)) {
            return;
        }
        if (c04851_axS.g(c04852_axT).bmc().isTrue()) {
            C04841_axI.b(c04851_axS, c04852_axT);
        }
        if (c04851_axS.g(c04852_axT).bme().isTrue()) {
            float f2 = C05125_db.minecraft.US().akf();
            C02797_aCO c02797_aCO = c04851_axS.g(c04852_axT).getColor().brl();
            c02797_aCO.dL(c02797_aCO.getAlpha() / 3.0f);
            C07034_ci.a(c04851_axS.getX(), c04851_axS.getY(), c04851_axS.lg(), 1.0, 1.0, 1.0, c04851_axS.g(c04852_axT).getColor(), false, 4.0f, false, f2);
            C07034_ci.a(c04851_axS.getX(), c04851_axS.getY(), c04851_axS.lg(), 1.0, 1.0, 1.0, c02797_aCO, true, true, f2);
        }
        if (c04851_axS.g(c04852_axT).bml().isTrue()) {
            double d2 = c04851_axS.getX() - c02460_Vx.act() + 0.5;
            double d3 = c04851_axS.getY() - c02460_Vx.acu() + 0.5;
            double d4 = c04851_axS.lg() - c02460_Vx.acv() + 0.5;
            double d5 = Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
            String string = c04851_axS.getName() + " [" + (int)d5 + "m]";
            double d6 = (double)C05125_db.minecraft.getGameSettings().agr() * 12.0;
            if (d5 > d6) {
                d2 = d2 / d5 * d6;
                d3 = d3 / d5 * d6;
                d4 = d4 / d5 * d6;
                d5 = d6;
            }
            List<C07022_cB.N08611_a> list = Collections.singletonList(new C07022_cB.N08611_a(string, c04851_axS.g(c04852_axT).getTextColor()));
            C07022_cB.a(list, c04851_axS.g(c04852_axT).iG().booleanValue(), !c04851_axS.g(c04852_axT).Ic().isEnabled(), d2, d3 + (c04851_axS.g(c04852_axT).bme().isTrue() ? 1.5 : 0.0), d4, ((float)d5 * 0.1f + 1.0f) * 0.0266f, c04851_axS.g(c04852_axT).Ic());
        }
    }

    private static void d(C04852_axT c04852_axT) {
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c04852_axT.bmv().isEmpty() || c02460_Vx == null || c02374_UQ == null) {
            return;
        }
        if (c04852_axT.bmz() >= c04852_axT.bmv().size()) {
            c04852_axT.cno = 0;
        }
        C04851_axS c04851_axS = c04852_axT.bmv().get(c04852_axT.bmz());
        C04851_axS c04851_axS2 = null;
        int n = c04852_axT.bmz();
        while (c04851_axS2 == null) {
            if (++n >= c04852_axT.bmv().size()) {
                n = 0;
            }
            if ((c04851_axS2 = c04852_axT.bmv().get(n)) == c04851_axS) {
                C04841_axI.a(c04851_axS, c04852_axT);
                return;
            }
            if (c04851_axS2.isEnabled()) continue;
            c04851_axS2 = null;
        }
        if (!c04851_axS.h(c04852_axT)) {
            if (System.currentTimeMillis() - C04843_axK.blD() > 10000L) {
                c04852_axT.cno = n;
            }
            return;
        }
        C04841_axI.a(c04851_axS, c04852_axT);
        C04841_axI.a(c04851_axS2, c04852_axT);
        double d2 = c04851_axS.getX() - c02460_Vx.act();
        double d3 = c04851_axS.getY() - c02460_Vx.acu();
        double d4 = c04851_axS.lg() - c02460_Vx.acv();
        double d5 = c04851_axS2.getX() - c02460_Vx.act();
        double d6 = c04851_axS2.getY() - c02460_Vx.acu();
        double d7 = c04851_axS2.lg() - c02460_Vx.acv();
        double d8 = d2 * d2 + d3 * d3 + d4 * d4;
        double d9 = d5 * d5 + d6 * d6 + d7 * d7;
        if (d9 < d8 && d9 < 49.0 && System.currentTimeMillis() - C04843_axK.blD() > 5000L) {
            c04852_axT.cno = n;
        }
        float f2 = C05125_db.minecraft.US().akf();
        double d10 = 0.0;
        double d11 = 0.0;
        double d12 = 0.0;
        switch (c04852_axT.bmw().bmm()) {
            case FEET: {
                d10 = c02374_UQ.WH() + (c02374_UQ.lO() - c02374_UQ.WH()) * (double)f2;
                d11 = c02374_UQ.WI() + (c02374_UQ.lP() - c02374_UQ.WI()) * (double)f2 + 0.2;
                d12 = c02374_UQ.WJ() + (c02374_UQ.lQ() - c02374_UQ.WJ()) * (double)f2;
                break;
            }
            case CROSSHAR: {
                d10 = c02374_UQ.WH() + (c02374_UQ.lO() - c02374_UQ.WH()) * (double)f2;
                d11 = c02374_UQ.WI() + (c02374_UQ.lP() - c02374_UQ.WI()) * (double)f2 + (double)c02374_UQ.Zu();
                d12 = c02374_UQ.WJ() + (c02374_UQ.lQ() - c02374_UQ.WJ()) * (double)f2;
                break;
            }
            case WAYPOINT: {
                d10 = c04851_axS.getX() + 0.5;
                d11 = c04851_axS.getY() + 0.5;
                d12 = c04851_axS.lg() + 0.5;
            }
        }
        C07034_ci.a(d10, d11, d12, c04851_axS2.getX() + 0.5, c04851_axS2.getY() + 0.5, c04851_axS2.lg() + 0.5, c04852_axT.bmw().getColor(), 3.0f, true, false, f2);
    }

    private static void b(C04851_axS c04851_axS, C04852_axT c04852_axT) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        Vector3dc vector3dc = C05125_db.ja.aff();
        double d2 = c04851_axS.getX() - vector3dc.x();
        double d3 = c04851_axS.getY() - vector3dc.y() + (double)(c04851_axS.g(c04852_axT).bme().isTrue() ? 1 : 0);
        double d4 = c04851_axS.lg() - vector3dc.z();
        C05125_db.iW.aew();
        int n = (int)(c02599_Yd.and() - c04851_axS.boG);
        c04851_axS.boG = c02599_Yd.and();
        if (n > 1) {
            c04851_axS.boF -= (float)n / 40.0f;
            if (c04851_axS.boF < 0.0f) {
                c04851_axS.boF = 0.0f;
            }
        }
        c04851_axS.boF += 0.025f;
        if (c04851_axS.boF > 1.0f) {
            c04851_axS.boF = 1.0f;
        }
        float f2 = c04851_axS.boF;
        C05125_db.iW.i(516, 0.1f);
        int n2 = c04851_axS.g(c04852_axT).bmd().isFalse() ? 0 : -((int)Math.ceil(c04851_axS.getY() + (double)(C05125_db.getInstance().fr().is1_18AndUp() ? 64 : 0)));
        int n3 = 255 - (int)Math.ceil(d3);
        if (f2 > 0.0f) {
            C02496_Wg c02496_Wg = C05125_db.ja;
            if (c04851_axS.g(c04852_axT).blU() == C04843_axK.N06148_b.MATRIX) {
                C05125_db.minecraft.UN().q(C04843_axK.cmP);
            } else {
                C05125_db.minecraft.UN().q(C04843_axK.cmO);
            }
            if (!C05125_db.getInstance().fr().is1_17AndUp()) {
                GL11.glTexParameterf((int)3553, (int)10242, (float)10497.0f);
                GL11.glTexParameterf((int)3553, (int)10243, (float)10497.0f);
            }
            C05125_db.iW.adX();
            C05125_db.iW.aek();
            C05125_db.iW.aeb();
            C05125_db.iW.dM(true);
            C05125_db.iW.n(770, 1, 1, 0);
            double d5 = (float)C05125_db.minecraft.kA().and() + C05125_db.minecraft.US().akf();
            double d6 = C02524_XH.x(-d5 * 0.2 - (double)C02524_XH.w(-d5 * 0.1));
            double d7 = d5 * 0.025 * -1.5;
            double d8 = 0.5 + C02524_XH.cos(d7 + 2.356194490192345) * 0.2;
            double d9 = 0.5 + C02524_XH.sin(d7 + 2.356194490192345) * 0.2;
            double d10 = 0.5 + C02524_XH.cos(d7 + 0.7853981633974483) * 0.2;
            double d11 = 0.5 + C02524_XH.sin(d7 + 0.7853981633974483) * 0.2;
            double d12 = 0.5 + C02524_XH.cos(d7 + 3.9269908169872414) * 0.2;
            double d13 = 0.5 + C02524_XH.sin(d7 + 3.9269908169872414) * 0.2;
            double d14 = 0.5 + C02524_XH.cos(d7 + 5.497787143782138) * 0.2;
            double d15 = 0.5 + C02524_XH.sin(d7 + 5.497787143782138) * 0.2;
            double d16 = -1.0 + d6;
            double d17 = (double)((float)n3 * f2) * 2.5 + d16;
            C05125_db.iW.dg(7425);
            int n4 = 0;
            Vector4f[] vector4fArray = C04841_axI.I(c04851_axS.g(c04852_axT).getColor());
            if (c04851_axS.g(c04852_axT).blU() == C04843_axK.N06148_b.BEACON) {
                c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
                c02496_Wg.A(d2 + d8, d3 + (double)n2, d4 + d9).b(1.0, d17).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d8, d3 + (double)n3, d4 + d9).b(1.0, d16).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d10, d3 + (double)n3, d4 + d11).b(0.0, d16).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d10, d3 + (double)n2, d4 + d11).b(0.0, d17).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d14, d3 + (double)n2, d4 + d15).b(1.0, d17).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d14, d3 + (double)n3, d4 + d15).b(1.0, d16).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d12, d3 + (double)n3, d4 + d13).b(0.0, d16).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d12, d3 + (double)n2, d4 + d13).b(0.0, d17).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d10, d3 + (double)n2, d4 + d11).b(1.0, d17).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d10, d3 + (double)n3, d4 + d11).b(1.0, d16).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d14, d3 + (double)n3, d4 + d15).b(0.0, d16).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d14, d3 + (double)n2, d4 + d15).b(0.0, d17).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d12, d3 + (double)n2, d4 + d13).b(1.0, d17).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d12, d3 + (double)n3, d4 + d13).b(1.0, d16).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d8, d3 + (double)n3, d4 + d9).b(0.0, d16).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4++].w).endVertex();
                c02496_Wg.A(d2 + d8, d3 + (double)n2, d4 + d9).b(0.0, d17).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4].z, vector4fArray[n4].w).endVertex();
                c02496_Wg.RI();
                n4 = 0;
            }
            C05125_db.iW.aea();
            C05125_db.iW.n(770, 771, 1, 0);
            C05125_db.iW.dM(false);
            double d18 = -1.0 + d6;
            double d19 = (double)((float)n3 * f2) + d18;
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
            c02496_Wg.A(d2 + 0.2, d3 + (double)n2, d4 + 0.2).b(1.0, d19).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)n3, d4 + 0.2).b(1.0, d18).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)n3, d4 + 0.2).b(0.0, d18).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)n2, d4 + 0.2).b(0.0, d19).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)n2, d4 + 0.8).b(1.0, d19).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)n3, d4 + 0.8).b(1.0, d18).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)n3, d4 + 0.8).b(0.0, d18).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)n2, d4 + 0.8).b(0.0, d19).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)n2, d4 + 0.2).b(1.0, d19).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)n3, d4 + 0.2).b(1.0, d18).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)n3, d4 + 0.8).b(0.0, d18).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)n2, d4 + 0.8).b(0.0, d19).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)n2, d4 + 0.8).b(1.0, d19).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)n3, d4 + 0.8).b(1.0, d18).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)n3, d4 + 0.2).b(0.0, d18).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)n2, d4 + 0.2).b(0.0, d19).B(vector4fArray[n4].x, vector4fArray[n4].y, vector4fArray[n4++].z, 0.125f).endVertex();
            c02496_Wg.RI();
            C05125_db.iW.adW();
            C05125_db.iW.aen();
            C05125_db.iW.dM(true);
            C05125_db.iW.aej();
        }
        C05125_db.iW.aex();
    }

    private static Vector4f[] I(C02797_aCO c02797_aCO) {
        Vector4f[] vector4fArray = new Vector4f[16];
        int n = 0;
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 0.0, 0.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 0.0, 0.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 1.0, 0.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 1.0, 0.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 1.0, 1.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 1.0, 1.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 0.0, 1.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 0.0, 1.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 1.0, 0.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 1.0, 0.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 1.0, 1.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 1.0, 1.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 0.0, 1.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 0.0, 1.0);
        vector4fArray[n++] = C04841_axI.a(c02797_aCO, 0.0, 0.0);
        vector4fArray[n] = C04841_axI.a(c02797_aCO, 0.0, 0.0);
        return vector4fArray;
    }

    private static Vector4f a(C02797_aCO c02797_aCO, double d2, double d3) {
        C06908_U c06908_U = c02797_aCO.brk() ? new C06908_U(C06910_W.a(c02797_aCO.bre(), d2 * 10.0, d3 * 10.0)) : c02797_aCO.Ay();
        return new Vector4f((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, (float)c06908_U.getAlpha() / 255.0f);
    }
}

