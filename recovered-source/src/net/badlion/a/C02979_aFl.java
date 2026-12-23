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
import net.badlion.a.C01994_NH;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02975_aFh;
import net.badlion.a.C02978_aFk;
import net.badlion.a.C03089_aHp;
import net.badlion.a.C03093_aHt;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03453_aOi;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C02979_aFl
extends C02975_aFh<N03923_a> {
    private static final Matrix4f cyd = new Matrix4f();
    private static final Vector3f cye = new Vector3f();

    @Override
    protected void a(N03923_a n03923_a, C02899_aEK.N03840_a<?> n03840_a) {
        float f2;
        float f3;
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(n03923_a.Cf.brv(), n03923_a.Cf.brw());
        if (c03379_aNN == null || c03379_aNN.bHL() == null) {
            return;
        }
        C03453_aOi c03453_aOi = c03379_aNN.bHL();
        C02862_aDa c02862_aDa = n03923_a.cyc;
        C03093_aHt<?> c03093_aHt = n03923_a.cyf;
        C02491_Wb c02491_Wb = n03923_a.cyg;
        float f4 = (float)c02862_aDa.btc();
        float f5 = (float)c02862_aDa.btd();
        float f6 = (float)c02862_aDa.bte();
        float f7 = C05125_db.minecraft.US().akf();
        float f8 = c02862_aDa.btm();
        float f9 = c02862_aDa.btn();
        float f10 = f9 + (f9 - f8) * f7;
        if (c03093_aHt.byF() == null || c03093_aHt.byF().byd().size() < 10) {
            return;
        }
        C03089_aHp c03089_aHp = c03093_aHt.byF().byd().get(9);
        float f11 = c03089_aHp.cAn.x;
        float f12 = c03089_aHp.cAn.y;
        float f13 = c03089_aHp.cAn.z;
        Vector3f vector3f = C07002_bi.N(f11 - 6.0f, f12, f13);
        Vector3f vector3f2 = C07002_bi.N(f11 + 6.0f, f12, f13);
        if (c02862_aDa.cB()) {
            cyd.identity().translate(f4, f5, f6).rotate((float)Math.toRadians(180.0f - (f10 - 180.0f)), 0.0f, 1.0f, 0.0f);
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
            cyd.identity().translate(f14, f3, f2).translate(f4, f5, f6).rotate((float)Math.toRadians(180.0f - f10), 0.0f, 1.0f, 0.0f).scale(-1.0f, -1.0f, 1.0f).scale(0.9375f, 0.9375f, 0.9375f).translate(0.0f, -1.5078125f, 0.0f);
        }
        float f15 = c02862_aDa.lL() ? 1.5f : 0.0f;
        f3 = c02862_aDa.lL() ? -0.6f : 0.0f;
        float f16 = f2 = c02862_aDa.bta() ? 0.05f : 0.0f;
        if (c02862_aDa.bsW() == null || c02862_aDa.bsW().getLeastSignificantBits() == 0L) {
            cyd.scale(0.9f, 0.9f, 0.9f);
        }
        cyd.scale(0.055f, 0.055f, 0.055f);
        if (!C05125_db.getInstance().fr().is1_8AndUp() && c02862_aDa.lL()) {
            cyd.translate(0.0f, -3.5f, 0.0f);
        }
        cyd.translate(0.0f, 0.4f, 5.0f);
        if (c02862_aDa.lL()) {
            cyd.rotate((float)Math.toRadians(30.0), 1.0f, 0.0f, 0.0f);
        }
        cyd.translate(0.0f, f15, 0.15f + f2 + f3).rotate((float)Math.toRadians(90.0), 1.0f, 0.0f, 0.0f);
        for (int i = 0; i < 2; ++i) {
            float f17 = ThreadLocalRandom.current().nextFloat();
            if (!(f17 < c03453_aOi.bIZ())) continue;
            cye.set((float)C02535_XS.c(vector3f.x, vector3f2.x), (float)C02535_XS.c(vector3f.y, vector3f2.y), (float)C02535_XS.c(vector3f.z, vector3f2.z));
            cyd.transformPosition(cye);
            Object obj = n03840_a.b(n03923_a);
            ((C01994_NH)obj).a((Vector3fc)cye);
            this.a((C01994_NH)obj);
        }
    }

    public static class N03923_a
    extends C02978_aFk {
        public final C03093_aHt<?> cyf;
        public final C02491_Wb cyg;

        public N03923_a(C02804_aCV c02804_aCV, C02862_aDa c02862_aDa, C03093_aHt<?> c03093_aHt, C02491_Wb c02491_Wb) {
            super(c02804_aCV, c02862_aDa);
            this.cyf = c03093_aHt;
            this.cyg = c02491_Wb;
        }
    }
}

