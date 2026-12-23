/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02975_aFh;
import net.badlion.a.C02978_aFk;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03453_aOi;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C02982_aFo
extends C02975_aFh<N03929_a> {
    private static final Matrix4f cyd = new Matrix4f();
    private static final Vector3f cye = new Vector3f();

    @Override
    protected void a(N03929_a n03929_a, C02899_aEK.N03840_a<?> n03840_a) {
        float f2;
        float f3;
        C02804_aCV c02804_aCV = n03929_a.Cf;
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(c02804_aCV.brv(), c02804_aCV.brw());
        if (c03379_aNN == null || c03379_aNN.bHL() == null) {
            return;
        }
        C03453_aOi c03453_aOi = c03379_aNN.bHL();
        C02862_aDa c02862_aDa = n03929_a.cyc;
        BetterFramesConfig.N06437_c n06437_c = n03929_a.cloakRenderType;
        float f4 = n03929_a.cwB;
        float f5 = n03929_a.cwC;
        C02491_Wb c02491_Wb = n03929_a.cyg;
        float f6 = (float)c02862_aDa.btc();
        float f7 = (float)c02862_aDa.btd();
        float f8 = (float)c02862_aDa.bte();
        float f9 = C05125_db.minecraft.US().akf();
        float f10 = c02862_aDa.btm();
        float f11 = c02862_aDa.btn();
        float f12 = f11 + (f11 - f10) * f9;
        float f13 = n06437_c.equals((Object)BetterFramesConfig.N06437_c.CURVED_RECTANGLE) ? 8.0f : 4.0f + f4;
        Vector3f vector3f = C07002_bi.N(-6.0f, f13, 18.0f + f5);
        Vector3f vector3f2 = C07002_bi.N(6.0f, f13, 18.0f + f5);
        if (c02862_aDa.cB()) {
            cyd.identity().translate(f6, f7, f8).rotate((float)Math.toRadians(180.0f - (f12 - 180.0f)), 0.0f, 1.0f, 0.0f);
            if (c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY) == null) {
                Matrix4f matrix4f = c02491_Wb.p("low_body");
                cyd.mul((Matrix4fc)matrix4f).rotate((float)Math.toRadians(180.0), 0.0f, 0.0f, 1.0f).translate(0.0f, -0.375f, 0.0f);
            }
        } else {
            float f14 = 0.0f;
            f3 = 0.0f;
            f2 = 0.0f;
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ != null) {
                f14 = c02374_UQ.YI();
                f3 = c02374_UQ.YJ();
                f2 = c02374_UQ.YK();
            }
            cyd.identity().translate(f14, f3, f2).translate(f6, f7, f8).rotate((float)Math.toRadians(180.0f - f12), 0.0f, 1.0f, 0.0f).scale(-1.0f, -1.0f, 1.0f).scale(0.9375f, 0.9375f, 0.9375f).translate(0.0f, -1.5078125f, 0.0f);
        }
        float f15 = c02862_aDa.lL() ? -0.5f : 0.0f;
        f3 = c02862_aDa.lL() ? -0.5f : 0.0f;
        float f16 = f2 = c02862_aDa.bta() ? 0.05f : 0.0f;
        if (c02862_aDa.bsW() == null || c02862_aDa.bsW().getLeastSignificantBits() == 0L) {
            cyd.scale(0.9f, 0.9f, 0.9f);
        }
        cyd.scale(0.055f, 0.055f, 0.055f);
        if (!C05125_db.getInstance().fr().is1_8AndUp() && c02862_aDa.lL()) {
            cyd.translate(0.0f, -3.5f, 0.0f);
        }
        cyd.translate(0.0f, 0.4f, 3.0f);
        if (c02862_aDa.lL()) {
            cyd.rotate((float)Math.toRadians(30.0), 1.0f, 0.0f, 0.0f);
        }
        cyd.translate(0.0f, f15, 0.15f + f2 + f3).rotate((float)Math.toRadians(-180.0), 0.0f, 0.0f, 1.0f).rotate((float)Math.toRadians(90.0), 1.0f, 0.0f, 0.0f);
        for (int i = 0; i < 2; ++i) {
            float f17 = ThreadLocalRandom.current().nextFloat();
            if (!(f17 < c03453_aOi.bIZ())) continue;
            cye.set((float)C02535_XS.c(vector3f.x, vector3f2.x), (float)C02535_XS.c(vector3f.y, vector3f2.y), (float)C02535_XS.c(vector3f.z, vector3f2.z));
            cyd.transformPosition(cye);
            Object obj = n03840_a.b(n03929_a);
            ((C01994_NH)obj).a((Vector3fc)cye);
            ((C01994_NH)obj).H(c02862_aDa.bto(), c02862_aDa.btp());
            this.a((C01994_NH)obj);
        }
    }

    public static class N03929_a
    extends C02978_aFk {
        public final C02491_Wb cyg;
        public final BetterFramesConfig.N06437_c cloakRenderType;
        public final float cwB;
        public final float cwC;

        public N03929_a(C02804_aCV c02804_aCV, C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, BetterFramesConfig.N06437_c n06437_c, float f2, float f3) {
            super(c02804_aCV, c02862_aDa);
            this.cyg = c02491_Wb;
            this.cloakRenderType = n06437_c;
            this.cwB = f2;
            this.cwC = f3;
        }
    }
}

