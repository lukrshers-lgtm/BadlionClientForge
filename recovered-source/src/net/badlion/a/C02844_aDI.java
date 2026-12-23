/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02843_aDH;
import net.badlion.a.C02848_aDM;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02979_aFl;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;

public class C02844_aDI
extends C02843_aDH {
    private final C02848_aDM.N03782_b cvQ = new C02848_aDM.N03782_b("rect.md5anim", 30);
    private final C02848_aDM.N03782_b cvR = new C02848_aDM.N03782_b("curved.md5anim", 30);
    private final C02848_aDM.N03782_b cvS = new C02848_aDM.N03782_b("dynamic.md5anim", 30, 45, 36);
    private final C02979_aFl cvT = new C02979_aFl();

    public C02844_aDI(C02848_aDM c02848_aDM, C02807_aCY c02807_aCY) {
        super("assets/minecraft/blc/textures/cosmetics/cloak/models/", c02848_aDM, c02807_aCY);
    }

    @Override
    public C02848_aDM.N03782_b b(C02862_aDa c02862_aDa, C02804_aCV c02804_aCV) {
        BetterFramesConfig.N06437_c n06437_c = BetterFramesConfig.N06437_c.DYNAMIC_CURVE;
        if (c02804_aCV != null && c02804_aCV.brF() != null) {
            n06437_c = c02804_aCV.brF().buc();
        }
        switch (n06437_c) {
            case RECTANGLE: {
                return this.cvQ;
            }
            case CURVED_RECTANGLE: {
                return this.cvR;
            }
            case DYNAMIC_CURVE: {
                return this.cvS;
            }
        }
        return null;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean a(C02862_aDa var1_1, C02491_Wb var2_2, C02804_aCV var3_3, C02848_aDM.N03783_c var4_4) {
        var5_5 = var1_1.lL() != false ? 1.5f : 0.0f;
        var6_6 = var1_1.lL() != false ? -0.6f : 0.0f;
        var7_7 = var1_1.bta() != false ? 0.9f : 0.0f;
        C06920_aF.glPushMatrix();
        if (var1_1.cB()) {
            var2_2.a(C02491_Wb.N03367_a.BIPED_BODY, 0.0625f);
        }
        if (var1_1.bsW() == null || var1_1.bsW().getLeastSignificantBits() == 0L) {
            C06920_aF.glScaled(0.9, 0.9, 0.9);
        }
        C06920_aF.glScaled(0.055, 0.055, 0.055);
        if (!C05125_db.getInstance().fr().is1_8AndUp() && var1_1.lL()) {
            C05125_db.iW.s(0.0f, -3.5f, 0.0f);
        }
        C05125_db.iW.s(0.0f, 0.4f, 3.0f);
        if (var1_1.lL()) {
            C05125_db.iW.A(30.0f, 1.0f, 0.0f, 0.0f);
        }
        C05125_db.iW.s(0.0f, var5_5, 0.15f + var7_7 + var6_6);
        C05125_db.iW.A(90.0f, 1.0f, 0.0f, 0.0f);
        var8_8 = C05125_db.getInstance().eY().a(var3_3.brv(), var3_3.brw());
        if (var8_8 != null && (var9_9 = var8_8.bHz()) != null) {
            C05125_db.iW.s(var9_9.bpp(), var9_9.bpq(), var9_9.bpr());
            C05125_db.iW.r(var9_9.getScale(), var9_9.getScale(), var9_9.getScale());
        }
        var9_10 = true;
        if (var3_3.brF() != null) {
            var9_10 = var3_3.brF().bud();
        }
        var9_10 &= var1_1.bta() == false;
        super.a(var1_1, var3_3);
        var10_11 = var1_1.c(var4_4);
        var11_12 = var10_11.btX();
        var12_13 = Math.pow(var1_1.btf(), 2.0) + Math.pow(var1_1.bth(), 2.0) + Math.pow(var1_1.Xm(), 2.0) * 2.5;
        if (!(var12_13 >= var11_12.csy / 2.0)) ** GOTO lbl-1000
        v0 = var1_1.lL() != false ? 0.03 : 0.1;
        if (var12_13 > v0) {
            v1 = true;
        } else lbl-1000:
        // 2 sources

        {
            v1 = false;
        }
        var14_14 = v1;
        var15_15 = (long)(((double)C05125_db.getInstance().eY().aAj() + (double)C05125_db.minecraft.US().akf()) * 50.0);
        var11_12.csy = var12_13;
        var11_12.csx = var11_12.csx == -1L ? var15_15 : var11_12.csx;
        var17_16 = C05125_db.minecraft.Vt();
        var18_17 = var10_11.btV();
        var19_18 = var17_16 != false ? 0.0f : (var14_14 != false ? 1.2f : -1.6f) * (float)(var15_15 - var11_12.csx) / (var1_1.lL() != false ? 2000.0f : 1000.0f);
        var18_17.a(var9_10, var1_1.lL(), var19_18, var3_3);
        var11_12.csx = var15_15;
        if (var8_8 != null && var8_8.bHL() != null) {
            this.cvT.o(new C02979_aFl.N03923_a(var3_3, var1_1, var18_17, var2_2));
        }
        C06920_aF.glPopMatrix();
        return true;
    }
}

