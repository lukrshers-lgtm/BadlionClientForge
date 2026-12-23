/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02491_Wb;
import net.badlion.a.C02492_Wc;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02837_aDB;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C04080_aiq;
import net.badlion.a.C05125_db;
import net.badlion.a.C06203_xt;

public class C02958_aFQ
implements C02837_aDB {
    private C02492_Wc czi;
    private C02492_Wc czj;
    private C02492_Wc czk;
    private C02492_Wc czl;
    private double czm;
    private double czn;

    public void c(C02491_Wb c02491_Wb) {
        this.czi = C05125_db.jd.a(c02491_Wb, -56, 0);
        this.czi.t(-12.0f, 5.0f, 2.0f);
        this.czi.aZ(254, 256);
        this.czi.b(-112.0f, 0.0f, 2.0f, 112, 0, 56);
        c02491_Wb.a(this.czi);
        this.czj = C05125_db.jd.a(c02491_Wb, -56, 56);
        this.czj.t(-12.0f, 5.0f, 2.0f);
        this.czj.aZ(254, 256);
        this.czj.b(-112.0f, 0.0f, 2.0f, 112, 0, 56);
        c02491_Wb.a(this.czj);
        this.czk = C05125_db.jd.a(c02491_Wb, -56, 112);
        this.czk.t(-12.0f, 5.0f, 2.0f);
        this.czk.aZ(254, 256);
        this.czk.b(-112.0f, 0.0f, 2.0f, 112, 0, 56);
        c02491_Wb.a(this.czk);
        this.czl = C05125_db.jd.a(c02491_Wb, -56, 168);
        this.czl.t(-12.0f, 5.0f, 2.0f);
        this.czl.aZ(254, 256);
        this.czl.b(-112.0f, 0.0f, 2.0f, 112, 0, 56);
        c02491_Wb.a(this.czl);
    }

    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV) {
        C05125_db.iW.aet();
        C05125_db.iW.aer();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.aep();
        C05125_db.iW.adX();
        if (c02862_aDa.cB()) {
            c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY, 0.0625f);
        }
        double d2 = c02862_aDa.btf();
        double d3 = c02862_aDa.bth();
        float f2 = c02862_aDa.bti();
        double d4 = C02524_XH.sin(f2 * (float)Math.PI / 180.0f);
        double d5 = -C02524_XH.cos(f2 * (float)Math.PI / 180.0f);
        float f3 = (float)(d2 * d4 + d3 * d5);
        float f4 = 1.0f;
        long l = System.currentTimeMillis();
        if (C06203_xt.Sb) {
            this.czn = 1000.0;
        } else if (!C05125_db.minecraft.Vt()) {
            this.czn = ((double)l - this.czm + this.czn) % 10000.0;
        }
        this.czm = l;
        f4 = (float)((double)f4 + this.czn / 2000.0 % 1.0);
        f4 = C04080_aiq.cW(f4);
        C05125_db.iW.s(0.0f, -2.05f, -2.98f);
        float f5 = 1.5f;
        float f6 = 0.0f;
        C05125_db.iW.aet();
        float f7 = c02862_aDa.lL() ? 0.2f : 0.0f;
        boolean bl = c02862_aDa.bta();
        C05125_db.iW.s(-0.04f, 1.1f + f7, !bl ? -0.04f : 0.0f);
        C05125_db.iW.A(-f6 * f5 * 1.0f, 0.0f, 0.0f, 1.0f);
        C05125_db.iW.s(0.0f, -0.9f, 0.0f);
        C05125_db.iW.A(-50.0f, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.s(0.043f, -1.25f, 3.43f);
        boolean bl2 = C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_15.ordinal();
        double d6 = bl2 ? 0.16 : 0.01;
        C05125_db.iW.y(d6, d6, d6);
        float f8 = C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getActualWingsScale();
        C05125_db.iW.r(f8, f8, f8);
        C05125_db.iW.aej();
        for (int i = 0; i < 2; ++i) {
            float f9 = f4 * (float)Math.PI * 4.0f;
            this.czl.cj(0.025f - (float)C02524_XH.cos(f9) * 0.2f);
            this.czl.ck(Math.min(f3, 0.2f) % 1.0f);
            this.czl.cl((float)(C02524_XH.sin(f9) / 2.0 + 0.65) * 0.8f);
            this.czl.d(1.0f, c02862_aDa.dH());
            this.czk.cj(0.025f - (float)C02524_XH.cos(f9) * 0.2f + 0.05f);
            this.czk.ck(Math.min(f3, 0.2f) % 1.0f);
            this.czk.cl((float)(C02524_XH.sin(f9) / 2.0 + 0.65) * 0.8f);
            this.czk.d(1.0f, c02862_aDa.dH());
            this.czj.cj(0.025f - (float)C02524_XH.cos(f9) * 0.2f + 0.1f);
            this.czj.ck(Math.min(f3, 0.2f) % 1.0f);
            this.czj.cl((float)(C02524_XH.sin(f9) / 2.0 + 0.65) * 0.8f);
            this.czj.d(1.0f, c02862_aDa.dH());
            this.czi.cj(0.025f - (float)C02524_XH.cos(f9) * 0.2f + 0.15f);
            this.czi.ck(Math.min(f3, 0.2f) % 1.0f);
            this.czi.cl((float)(C02524_XH.sin(f9) / 2.0 + 0.65) * 0.8f);
            this.czi.d(1.0f, c02862_aDa.dH());
            C05125_db.iW.s(bl2 ? -0.16875f : -2.7f, 0.0f, 0.0f);
            C05125_db.iW.r(-1.0f, 1.0f, 1.0f);
            if (i != 0) continue;
            C05125_db.iW.de(1028);
        }
        C05125_db.iW.adW();
        C05125_db.iW.y(1.0 / d6, 1.0 / d6, 1.0 / d6);
        C05125_db.iW.aeu();
        C05125_db.iW.de(1029);
        C05125_db.iW.aeq();
        C05125_db.iW.aeu();
        return true;
    }
}

