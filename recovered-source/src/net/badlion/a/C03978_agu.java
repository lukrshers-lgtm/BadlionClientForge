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
import net.badlion.a.C05328_hS;
import net.badlion.a.C05959_tN;
import net.badlion.a.C05960_tO;

class C03978_agu
implements Function<Boolean, Boolean> {
    final /* synthetic */ C03964_agg bdH;

    C03978_agu(C03964_agg c03964_agg) {
        this.bdH = c03964_agg;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && !C05125_db.getInstance().fI().q(C05959_tN.class) && !C05125_db.getInstance().fI().p(C05328_hS.class)) {
            C05125_db.getInstance().fI().f(new C05960_tO());
        }
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

