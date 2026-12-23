/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C03964_agg;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C05125_db;

class C03973_agp
implements Function<Boolean, Boolean> {
    final /* synthetic */ C03964_agg bdH;

    C03973_agp(C03964_agg c03964_agg) {
        this.bdH = c03964_agg;
    }

    public Boolean d(Boolean bl) {
        C04006_ahV c04006_ahV = C05125_db.getInstance().fC().wr().aBP();
        if (c04006_ahV != null) {
            c04006_ahV.eZ(bl);
        }
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

