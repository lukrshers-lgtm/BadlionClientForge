/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C03964_agg;
import net.badlion.a.C04071_aih;
import net.badlion.a.C05125_db;

class C03967_agj
implements Function<Boolean, Boolean> {
    final /* synthetic */ C03964_agg bdH;

    C03967_agj(C03964_agg c03964_agg) {
        this.bdH = c03964_agg;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue()) {
            C04071_aih c04071_aih;
            if (this.bdH.azo().running) {
                this.bdH.azo().stop();
            }
            if ((c04071_aih = C05125_db.getInstance().fC().ayu().ayW()) == C04071_aih.PLAY) {
                C05125_db.getInstance().fC().ayo();
            } else {
                C05125_db.getInstance().fC().ayp();
            }
        }
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

