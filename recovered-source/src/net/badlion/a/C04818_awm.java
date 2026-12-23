/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.joml.Vector2fc
 */
package net.badlion.a;

import net.badlion.a.C01953_MT;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04744_avR;
import net.badlion.a.C04807_awb;
import net.badlion.a.C04817_awl;
import net.badlion.a.C04843_axK;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04934_ayw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import net.badlion.clientcommon.util.C06920_aF;
import org.joml.Vector2f;
import org.joml.Vector2fc;

public class C04818_awm {
    private final C04817_awl ckh;

    public C04818_awm(C04817_awl c04817_awl) {
        this.ckh = c04817_awl;
    }

    public void L(int n, int n2, int n3, int n4) {
        this.N(n, n2, n3, n4);
        this.O(n, n2, n3, n4);
        this.M(n, n2, n3, n4);
    }

    private void M(int n, int n2, int n3, int n4) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (this.ckh.bkb() != c02374_UQ.kA().anj()) {
            return;
        }
        C02797_aCO c02797_aCO = this.ckh.bka().bjF().bjJ();
        float f2 = (float)c02374_UQ.lO();
        float f3 = (float)c02374_UQ.lQ();
        Vector2f vector2f = this.ckh.a((Vector2fc)new Vector2f(f2, f3), n3, n4);
        C06920_aF.glPushMatrix();
        C06920_aF.glTranslated((float)n + vector2f.x(), (float)n2 + vector2f.y(), 0.0);
        float f4 = 5.0f * Math.max(4.0f, this.ckh.bjX()) * this.ckh.bka().bjF().bjK().floatValue();
        C05265_gI.a(c02797_aCO.Ay());
        C04807_awb c04807_awb = this.ckh.bka().bjF().bjN();
        if (c04807_awb == C04807_awb.CROSS) {
            C05125_db.iW.aeo();
            C05125_db.iW.aea();
            float f5 = this.ckh.bka().bjF().bjK().floatValue();
            float f6 = (float)n - vector2f.x();
            float f7 = (float)n3 - vector2f.x();
            float f8 = (float)n2 - vector2f.y();
            float f9 = (float)n4 - vector2f.y();
            C02496_Wg c02496_Wg = C05125_db.ja;
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
            c02496_Wg.A(f6, -f5, 0.0).endVertex();
            c02496_Wg.A(f6, f5, 0.0).endVertex();
            c02496_Wg.A(f7, f5, 0.0).endVertex();
            c02496_Wg.A(f7, -f5, 0.0).endVertex();
            c02496_Wg.A(-f5, f8, 0.0).endVertex();
            c02496_Wg.A(-f5, f9, 0.0).endVertex();
            c02496_Wg.A(f5, f9, 0.0).endVertex();
            c02496_Wg.A(f5, f8, 0.0).endVertex();
            c02496_Wg.RI();
        } else if (c04807_awb == C04807_awb.ARROW) {
            C06920_aF.glScalef(f4, f4, 1.0f);
            C06920_aF.glRotatef(c02374_UQ.WK(), 0.0f, 0.0f, 1.0f);
            C05125_db.iW.aeo();
            C05125_db.iW.aea();
            C02496_Wg c02496_Wg = C05125_db.ja;
            c02496_Wg.a(4, C02496_Wg.N03373_a.POSITION);
            c02496_Wg.A(0.0, 1.0, 0.0).endVertex();
            c02496_Wg.A(0.75, -1.0, 0.0).endVertex();
            c02496_Wg.A(-0.75, -1.0, 0.0).endVertex();
            c02496_Wg.RI();
        } else if (c04807_awb == C04807_awb.DOT) {
            C06920_aF.glScalef(f4, f4, 1.0f);
            C05125_db.iW.aen();
            C05125_db.iW.aea();
            C05125_db.minecraft.UN().q(C04744_avR.ciZ);
            C05125_db.iY.b(-1, -1, 0.0f, 0.0f, 52, 52, 1, 1, 52.0f, 52.0f);
            C05125_db.iW.aeb();
            C05125_db.iW.aeo();
        } else if (c04807_awb == C04807_awb.HEAD) {
            C06920_aF.glScalef(f4, f4, 1.0f);
            C06920_aF.glRotatef(c02374_UQ.WK(), 0.0f, 0.0f, 1.0f);
            C05125_db.iW.aen();
            C05125_db.iW.aea();
            C06920_aF.glPushMatrix();
            C06920_aF.glRotatef(-c02374_UQ.WK(), 0.0f, 0.0f, 1.0f);
            this.ckh.bka().b(c02374_UQ, -1.0f, -1.0f, 1.5f);
            C06920_aF.glPopMatrix();
            C05125_db.iW.aeb();
            C05125_db.iW.aeo();
        }
        C06920_aF.glPopMatrix();
    }

    private void N(int n, int n2, int n3, int n4) {
        boolean bl = this.ckh.bka().getGraphicModeSettings().iG().isTrue();
        C04843_axK c04843_axK = C05125_db.getInstance().getActiveModProfile().getWaypoints();
        if (c04843_axK.isEnabled() && !c04843_axK.isForceDisabled()) {
            c04843_axK.blF().forEach(c04852_axT -> {
                if (!c04852_axT.isEnabled() || c04852_axT.getName().equals("Deaths")) {
                    return;
                }
                for (C04851_axS c04851_axS : c04852_axT.bmv()) {
                    c04851_axS.i((C04852_axT)c04852_axT).a(C04934_ayw.WORLD_DIMENSION, c04851_axS.i((C04852_axT)c04852_axT).a(C04934_ayw.WORLD_DIMENSION) == this.ckh.bkb());
                    c04851_axS.i((C04852_axT)c04852_axT).a(C04934_ayw.SERVER_DIMENSION, c04851_axS.i((C04852_axT)c04852_axT).a(C04934_ayw.SERVER_DIMENSION) == this.ckh.bkb());
                    if (!c04851_axS.h((C04852_axT)c04852_axT) || c04851_axS.g((C04852_axT)c04852_axT).bmi().isFalse()) {
                        c04851_axS.i((C04852_axT)c04852_axT).c(C04934_ayw.WORLD_DIMENSION);
                        c04851_axS.i((C04852_axT)c04852_axT).c(C04934_ayw.SERVER_DIMENSION);
                        continue;
                    }
                    c04851_axS.i((C04852_axT)c04852_axT).c(C04934_ayw.WORLD_DIMENSION);
                    c04851_axS.i((C04852_axT)c04852_axT).c(C04934_ayw.SERVER_DIMENSION);
                    Vector2f vector2f = this.ckh.a((Vector2fc)new Vector2f((float)c04851_axS.getX(), (float)c04851_axS.lg()), n3, n4);
                    C06920_aF.glPushMatrix();
                    C06920_aF.glTranslated((float)n + vector2f.x(), (float)n2 + vector2f.y(), 0.0);
                    float f2 = 5.0f * Math.max(4.0f, this.ckh.bjX());
                    C06920_aF.glScalef(f2, f2, 1.0f);
                    C02496_Wg c02496_Wg = C05125_db.ja;
                    C05265_gI.a(c04851_axS.g((C04852_axT)c04852_axT).bmj().Ay());
                    c02496_Wg.a(6, C02496_Wg.N03373_a.POSITION);
                    c02496_Wg.A(-1.0, 0.0, 0.0).endVertex();
                    c02496_Wg.A(0.0, 1.0, 0.0).endVertex();
                    c02496_Wg.A(1.0, 0.0, 0.0).endVertex();
                    c02496_Wg.A(0.0, -1.0, 0.0).endVertex();
                    c02496_Wg.RI();
                    C06920_aF.glScalef(0.1f, 0.1f, 1.0f);
                    this.b(c04851_axS.getName(), 0.0f, 15.0f, bl);
                    C06920_aF.glPopMatrix();
                }
            });
        }
    }

    private void O(int n, int n2, int n3, int n4) {
        C04843_axK c04843_axK = C05125_db.getInstance().getActiveModProfile().getWaypoints();
        C04852_axT c04852_axT2 = c04843_axK.blI().stream().filter(c04852_axT -> c04852_axT.getName().equals("Deaths")).findFirst().orElse(null);
        if (c04852_axT2 == null || c04852_axT2.bmv().isEmpty()) {
            return;
        }
        C05125_db.iW.aea();
        C05125_db.iW.aen();
        C05125_db.jl.c(C05272_gP.zA);
        for (C04851_axS c04851_axS : c04852_axT2.bmv()) {
            c04851_axS.i(c04852_axT2).a(C04934_ayw.WORLD_DIMENSION, c04851_axS.i(c04852_axT2).a(C04934_ayw.WORLD_DIMENSION) == this.ckh.bkb());
            c04851_axS.i(c04852_axT2).a(C04934_ayw.SERVER_DIMENSION, c04851_axS.i(c04852_axT2).a(C04934_ayw.SERVER_DIMENSION) == this.ckh.bkb());
            if (c04851_axS.h(c04852_axT2) && c04851_axS.g(c04852_axT2).bmi().isTrue()) {
                this.a(n, n2, n3, n4, c04851_axS);
            }
            c04851_axS.i(c04852_axT2).c(C04934_ayw.WORLD_DIMENSION);
            c04851_axS.i(c04852_axT2).c(C04934_ayw.SERVER_DIMENSION);
        }
        C05125_db.iW.aeo();
        C05125_db.iW.aeb();
    }

    private void a(int n, int n2, int n3, int n4, C04851_axS c04851_axS) {
        boolean bl = this.ckh.bka().getGraphicModeSettings().iG().isTrue();
        Vector2f vector2f = this.ckh.a((Vector2fc)new Vector2f((float)c04851_axS.getX(), (float)c04851_axS.lg()), n3, n4);
        float f2 = 10.0f * Math.max(4.0f, this.ckh.bjX());
        C02496_Wg c02496_Wg = C05125_db.ja;
        C05265_gI.bindHexColorRGBA(-1);
        C06920_aF.glPushMatrix();
        C06920_aF.glTranslatef((float)n + vector2f.x() - f2 / 2.0f, (float)n2 + vector2f.y() - f2 / 2.0f, 1.0f);
        C06920_aF.glScalef(f2, f2, 1.0f);
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        c02496_Wg.A(0.0, 0.0, 0.0).b(0.0, 0.0).endVertex();
        c02496_Wg.A(1.0, 0.0, 0.0).b(1.0, 0.0).endVertex();
        c02496_Wg.A(1.0, 1.0, 0.0).b(1.0, 1.0).endVertex();
        c02496_Wg.A(0.0, 1.0, 0.0).b(0.0, 1.0).endVertex();
        c02496_Wg.RI();
        C06920_aF.glScalef(0.05f, 0.05f, 1.0f);
        this.b(c04851_axS.getName(), 0.0f, 25.0f, bl);
        C06920_aF.glPopMatrix();
    }

    private void b(String string, float f2, float f3, boolean bl) {
        C05125_db.iW.aen();
        if (bl) {
            float f4 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f, string);
            float f5 = 11.0f;
            C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2 - f4 / 2.0f, f3 - f5 / 2.0f, f5, string);
        } else {
            int n = C05125_db.minecraft.UP().cq(string);
            int n2 = C05125_db.minecraft.UP().abV();
            C05125_db.minecraft.UP().a(string, (int)f2 - n / 2, (int)f3 - n2 / 2, C02797_aCO.afV, 1.0f, true);
        }
        C05125_db.iW.aeo();
    }
}

