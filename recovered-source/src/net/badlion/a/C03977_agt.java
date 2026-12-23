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
import net.badlion.a.C05656_nc;
import net.badlion.a.C06223_yM;

class C03977_agt
implements Function<Boolean, Boolean> {
    final /* synthetic */ C03964_agg bdH;

    C03977_agt(C03964_agg c03964_agg) {
        this.bdH = c03964_agg;
    }

    public Boolean d(Boolean bl) {
        C06223_yM c06223_yM;
        if (bl.booleanValue() && (c06223_yM = C05125_db.getInstance().fI().k(C05656_nc.rb())) != null) {
            ((C05656_nc)c06223_yM).d(this.bdH);
        }
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

