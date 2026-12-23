/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01953_MT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05285_gc;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableInt;

class C06689_bN
implements C05285_gc.N06649_a {
    final /* synthetic */ boolean cde;
    final /* synthetic */ int cdi;
    final /* synthetic */ boolean cdj;
    final /* synthetic */ boolean cdk;
    final /* synthetic */ MutableInt[] cdl;
    final /* synthetic */ int[] cdm;
    final /* synthetic */ C06681_bF cdh;

    C06689_bN(C06681_bF c06681_bF, boolean bl, int n, boolean bl2, boolean bl3, MutableInt[] mutableIntArray, int[] nArray) {
        this.cdh = c06681_bF;
        this.cde = bl;
        this.cdi = n;
        this.cdj = bl2;
        this.cdk = bl3;
        this.cdl = mutableIntArray;
        this.cdm = nArray;
    }

    @Override
    public int a(String string, int n, C02797_aCO c02797_aCO) {
        if (string != null) {
            if (this.cde) {
                float f;
                boolean bl = this.cdh.bfG();
                float f2 = 2.0f * (float)this.cdh.getScaleY();
                float f3 = 11.0f * f2;
                C06920_aF.glPushMatrix();
                C06920_aF.glScalef(1.0f / f2, 1.0f / f2, 1.0f);
                if (bl) {
                    f = f3;
                    f3 = 240.0f;
                    float f4 = f2 * 11.0f / f3;
                    f2 = f2 / f * f3;
                    C06920_aF.glPushMatrix();
                    C06920_aF.glScalef(f4, f4, 1.0f);
                }
                f = (int)(C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)(this.cdi + n) * f2, 0.0f, f3, string, c02797_aCO, this.cdj) / f2);
                f -= (float)(this.cdi + n);
                if (bl) {
                    C06920_aF.glPopMatrix();
                }
                C06920_aF.glPopMatrix();
                return (int)f;
            }
            if (!this.cdk) {
                int n2 = C05125_db.minecraft.UP().cq(string);
                int n3 = this.cdm[0];
                this.cdm[0] = n3 + 1;
                C05125_db.jn.a(this.cdl[n3], string, this.cdi + n, 2, c02797_aCO, this.cdj);
                return n2;
            }
            int n4 = C05125_db.minecraft.UP().cq(string);
            C05125_db.minecraft.UP().a(string, this.cdi + n, 2, c02797_aCO, this.cdj, false);
            return n4;
        }
        return 0;
    }
}

