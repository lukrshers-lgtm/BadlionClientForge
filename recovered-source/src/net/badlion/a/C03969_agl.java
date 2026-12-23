/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C03964_agg;

class C03969_agl
implements Function<Boolean, Boolean> {
    final /* synthetic */ C03964_agg bdH;

    C03969_agl(C03964_agg c03964_agg) {
        this.bdH = c03964_agg;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue()) {
            C03964_agg.c(this.bdH).setValue(C03964_agg.c(this.bdH).getValue() == false);
        }
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

