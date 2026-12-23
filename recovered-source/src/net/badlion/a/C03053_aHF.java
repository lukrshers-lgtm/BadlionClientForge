/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.List;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C03054_aHG;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;

public class C03053_aHF {
    public static void a(List<? extends C03054_aHG> list, boolean bl, float f2, Function<C03054_aHG, Float> function) {
        C03053_aHF.a(list, bl, f2, function, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void a(List<? extends C03054_aHG> list, boolean bl, float f2, Function<C03054_aHG, Float> function, Runnable runnable) {
        for (C03054_aHG iterator : list) {
            float c03054_aHG = ((Float)function.apply((Object)iterator)).floatValue();
            iterator.cO(c03054_aHG);
        }
        C06920_aF.glPushMatrix();
        try {
            String string;
            C05125_db.iW.aea();
            C05125_db.iW.n(770, 771, 1, 0);
            C05125_db.iW.dg(7425);
            C05125_db.iW.i(516, 0.0f);
            Object object = null;
            C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
            C05125_db.iW.dM(false);
            C05125_db.iW.adY();
            for (C03054_aHG c03054_aHG : list) {
                string = c03054_aHG.getTexture();
                if (!string.equals(object)) {
                    C05125_db.jl.lZ(string);
                    object = string;
                }
                c03054_aHG.cM(f2);
            }
            C05125_db.ja.RI();
            if (runnable != null) {
                runnable.run();
            }
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
            if (bl) {
                C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
                object = null;
                for (C03054_aHG c03054_aHG : list) {
                    string = c03054_aHG.getTexture();
                    if (!string.equals(object)) {
                        C05125_db.jl.lZ(string);
                        object = string;
                    }
                    c03054_aHG.cM(1.0f);
                }
                C05125_db.ja.RI();
            }
        }
        finally {
            C06920_aF.glPopMatrix();
        }
    }
}

