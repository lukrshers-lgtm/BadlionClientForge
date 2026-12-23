/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Math
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import net.badlion.a.C01994_NH;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02492_Wc;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02975_aFh;
import net.badlion.a.C02978_aFk;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Math;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C02987_aFt
extends C02975_aFh<N03939_a> {
    @Override
    protected void a(N03939_a n03939_a, C02899_aEK.N03840_a<?> n03840_a) {
        if (n03939_a.cyc.cB()) {
            return;
        }
        C02862_aDa c02862_aDa = n03939_a.cyc;
        int n = 1;
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(n03939_a.Cf.brL());
        if (c03379_aNN != null) {
            n = c03379_aNN.bHU();
        }
        C02491_Wb c02491_Wb = c02862_aDa.Rc().Wz();
        C02492_Wc c02492_Wc = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY);
        Vector3f vector3f = c02862_aDa.a(c02492_Wc, new Vector3f());
        vector3f.add(0.0f, n03939_a.offsetY, -0.75f);
        float f2 = 270.0f - n03939_a.cyk;
        f2 = n03939_a.aJo ? f2 : -f2;
        Quaternionf quaternionf = C07002_bi.a(C07002_bi.H(Math.toRadians((float)f2), 0.0f, 0.8f, 0.0f));
        float f3 = C05125_db.minecraft.US().akf();
        float f4 = c02862_aDa.btm() + (c02862_aDa.btn() - c02862_aDa.btm()) * f3;
        Quaternionf quaternionf2 = C07002_bi.a(C07002_bi.H(-Math.toRadians((float)f4), 0.0f, 1.0f, 0.0f));
        vector3f.rotate((Quaternionfc)quaternionf);
        vector3f.rotate((Quaternionfc)quaternionf2);
        vector3f.add((float)c02862_aDa.btc(), (float)c02862_aDa.btd(), (float)c02862_aDa.bte());
        for (int i = 0; i < n; ++i) {
            Object obj = n03840_a.b(n03939_a);
            ((C01994_NH)obj).a((Vector3fc)new Vector3f((Vector3fc)vector3f));
            this.a((C01994_NH)obj);
        }
    }

    public static class N03939_a
    extends C02978_aFk {
        public final float cyk;
        public final float offsetY;
        public final boolean aJo;

        public N03939_a(C02804_aCV c02804_aCV, C02862_aDa c02862_aDa, float f2, float f3, boolean bl) {
            super(c02804_aCV, c02862_aDa);
            this.cyk = f2;
            this.offsetY = f3;
            this.aJo = bl;
        }
    }
}

