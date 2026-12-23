/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03964_agg;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05856_rQ;
import net.badlion.a.C05893_sA;
import net.badlion.a.C05922_sd;
import net.badlion.a.C05923_se;
import net.badlion.clientcommon.util.C07049_cx;

class C05921_sc
implements C07049_cx<String> {
    final /* synthetic */ C05856_rQ MH;

    C05921_sc(C05856_rQ c05856_rQ) {
        this.MH = c05856_rQ;
    }

    public void av(String string) {
        Map<String, C03993_ahI> map;
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        if (string.isEmpty()) {
            string = C01883_LC.b("Empty layer", new Object[0]);
        }
        if (string.equals(C01883_LC.b("Default", new Object[0]))) {
            string = "";
        }
        if ((map = c03897_afS.ayk().azk()).size() >= 7) {
            C05856_rQ.a(this.MH, C01883_LC.b("You can not create more than 7 timelines!", new Object[0]), new C05922_sd(this));
            return;
        }
        if (!map.containsKey(string)) {
            map.put(string, C03964_agg.bdA.aAv());
            C05856_rQ.h(this.MH);
            C05893_sA c05893_sA = C05125_db.getInstance().fI().r(C05893_sA.class);
            if (c05893_sA != null) {
                c05893_sA.f(C05856_rQ.class);
            }
        } else {
            C05856_rQ.a(this.MH, C01883_LC.b("You can not use an existing layer name!", new Object[0]), new C05923_se(this));
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

