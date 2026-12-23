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
import net.badlion.a.C05893_sA;

class C03972_ago
implements Function<Boolean, Boolean> {
    final /* synthetic */ C03964_agg bdH;

    C03972_ago(C03964_agg c03964_agg) {
        this.bdH = c03964_agg;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue()) {
            C05893_sA c05893_sA = C05125_db.getInstance().fI().r(C05893_sA.class);
            if (c05893_sA == null) {
                return false;
            }
            c05893_sA.wx();
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

