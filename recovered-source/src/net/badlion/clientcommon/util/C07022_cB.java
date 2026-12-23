/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.util;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07027_cb;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class C07022_cB {
    public static final C02797_aCO bIr = new C02797_aCO(-1);
    public static final C02797_aCO cJC = new C02797_aCO(0x68000000);

    public static void a(N08611_a n08611_a, boolean bl, boolean bl2, double d2, double d3, double d4) {
        C07022_cB.a(Collections.singletonList(n08611_a), bl, bl2, d2, d3, d4);
    }

    public static void a(List<N08611_a> list, boolean bl, boolean bl2, double d2, double d3, double d4) {
        C07022_cB.a(list, bl, bl2, d2, d3, d4, false);
    }

    public static void a(List<N08611_a> list, boolean bl, boolean bl2, double d2, double d3, double d4, boolean bl3) {
        double d5;
        double d6;
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        if ((d6 = Math.sqrt((d2 -= c02460_Vx.act()) * d2 + (d3 -= c02460_Vx.acu()) * d3 + (d4 -= c02460_Vx.acv()) * d4)) > (d5 = (double)C05125_db.minecraft.getGameSettings().agr() * 12.0)) {
            d2 = d2 / d6 * d5;
            d3 = d3 / d6 * d5;
            d4 = d4 / d6 * d5;
            d6 = d5;
        }
        C07022_cB.a(list, bl, bl2, d2, d3, d4, ((float)d6 * 0.1f + 1.0f) * 0.0266f, bl3 ? cJC : null);
    }

    public static void a(N08611_a n08611_a, boolean bl, boolean bl2, double d2, double d3, double d4, double d5) {
        C07022_cB.a(Collections.singletonList(n08611_a), bl, bl2, d2, d3, d4, d5);
    }

    public static void a(List<N08611_a> list, boolean bl, boolean bl2, double d2, double d3, double d4, double d5) {
        C07022_cB.a(list, bl, bl2, d2, d3, d4, d5, null);
    }

    public static void a(List<N08611_a> list, boolean bl, boolean bl2, double d2, double d3, double d4, double d5, C02797_aCO c02797_aCO) {
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
        float f2 = -c02460_Vx.getPlayerViewY();
        float f3 = c02460_Vx.getPlayerViewX();
        float f4 = 180.0f;
        int n = 0;
        for (N08611_a n08611_a : list) {
            if (bl) {
                n = (int)((float)n + C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 10.0f, n08611_a.getText()) / 2.0f);
                continue;
            }
            n += c02457_Vu.cq(n08611_a.getText()) / 2;
        }
        C05125_db.iW.aet();
        C05125_db.iW.s((float)d2, (float)d3, (float)d4);
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
        }
        C05125_db.iW.A(f2, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.A(f3, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.A(f4, 0.0f, 0.0f, 1.0f);
        C05125_db.iW.y(d5, d5, d5);
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.aeo();
        C05125_db.iW.dM(false);
        C05125_db.iW.adY();
        C05125_db.iW.ael();
        C05125_db.iW.L(1.0f, 3.0f);
        if (c02797_aCO != null && c02797_aCO.isEnabled()) {
            C05125_db.iY.a(-n - 2, -2, n + 1, 9, c02797_aCO);
        }
        C05125_db.iW.L(1.0f, 1.0f);
        if (c02797_aCO != null && c02797_aCO.isEnabled()) {
            C05125_db.iY.f(-n - 1, -1, n, 8, C06910_W.S(38, 0, 0, 0));
        }
        C05125_db.iW.L(1.0f, 7.0f);
        if (c02797_aCO != null && c02797_aCO.isEnabled()) {
            C05125_db.iY.f(-n - 2, -2, n, 9, C06910_W.S(40, c02797_aCO.Ay().getRed(), c02797_aCO.Ay().getGreen(), c02797_aCO.Ay().getBlue()));
        }
        C05125_db.iW.L(1.0f, 5.0f);
        if (c02797_aCO != null && c02797_aCO.isEnabled()) {
            C05125_db.iY.f(-n - 1, -1, n + 1, 8, C06910_W.S(38, 0, 0, 0));
        }
        C05125_db.iW.aem();
        C05125_db.iW.aen();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        double d6 = -n;
        for (N08611_a n08611_a : list) {
            if (bl) {
                float f5 = 2.0f * (float)C07027_cb.bCU();
                C06920_aF.glPushMatrix();
                C06920_aF.glScalef(1.0f / f5, 1.0f / f5, 1.0f);
                d6 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)d6 * f5, -3.0f * f5, 10.0f * f5, n08611_a.getText(), n08611_a.getColor(), bl2) / f5;
                C06920_aF.glPopMatrix();
                continue;
            }
            d6 = c02457_Vu.a(n08611_a.getText(), (int)d6, 0, n08611_a.getColor(), bl2, true);
        }
        C05125_db.iW.aeb();
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C05125_db.iW.aeu();
    }

    public static boolean j(double d2, double d3, double d4, double d5) {
        double d6;
        Vector3d vector3d;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return false;
        }
        Vector3d vector3d2 = C05125_db.minecraft.UQ().Zq();
        Vector3d vector3d3 = C05125_db.minecraft.UQ().WN().normalize(new Vector3d());
        Vector3d vector3d4 = new Vector3d(d2, d3, d4).sub((Vector3dc)vector3d2);
        double d7 = vector3d4.sub((Vector3dc)(vector3d = vector3d3.mul(vector3d4.dot((Vector3dc)vector3d3), new Vector3d())), new Vector3d()).lengthSquared();
        return d7 <= (d6 = C02524_XH.sin(d5) * vector3d4.length() / C02524_XH.cos(d5));
    }

    public static class N08611_a {
        private final String text;
        private final C02797_aCO color;

        public N08611_a(String string, C02797_aCO c02797_aCO) {
            this.text = string;
            this.color = c02797_aCO == null ? bIr : c02797_aCO;
        }

        public C02797_aCO getColor() {
            return this.color;
        }

        public String getText() {
            return this.text;
        }
    }
}

