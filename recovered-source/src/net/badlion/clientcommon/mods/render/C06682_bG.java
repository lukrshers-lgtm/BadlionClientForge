/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01953_MT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05285_gc;
import net.badlion.clientcommon.mods.render.C06681_bF;

class C06682_bG
implements C05285_gc.N06649_a {
    final /* synthetic */ boolean cde;
    final /* synthetic */ int cdf;
    final /* synthetic */ float cdg;
    final /* synthetic */ C06681_bF cdh;

    C06682_bG(C06681_bF c06681_bF, boolean bl, int n, float f) {
        this.cdh = c06681_bF;
        this.cde = bl;
        this.cdf = n;
        this.cdg = f;
    }

    @Override
    public int a(String string, int n, C02797_aCO c02797_aCO) {
        if (string != null) {
            if (this.cde) {
                return (int)(C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)this.cdf * this.cdg, string) / this.cdg);
            }
            return C05125_db.minecraft.UP().cq(string);
        }
        return 0;
    }
}

