/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C03964_agg;
import net.badlion.a.C05125_db;

class C03966_agi
implements Function<Boolean, Boolean> {
    final /* synthetic */ C03964_agg bdH;

    C03966_agi(C03964_agg c03964_agg) {
        this.bdH = c03964_agg;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue()) {
            C05125_db.getInstance().getWrapper().getActiveModProfile().getFullbright().toggle();
            C05125_db.minecraft.Vb().adM();
        }
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

