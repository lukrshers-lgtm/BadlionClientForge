/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05856_rQ;
import net.badlion.a.C05856_rQ$N07241_a;
import net.badlion.a.C05893_sA;
import net.badlion.a.C05919_sa;
import net.badlion.a.C05920_sb;
import net.badlion.clientcommon.util.C07049_cx;

class C05865_rZ
implements C07049_cx<String> {
    final /* synthetic */ C05856_rQ MH;

    C05865_rZ(C05856_rQ c05856_rQ) {
        this.MH = c05856_rQ;
    }

    public void av(String string) {
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        if (string.equals(C01883_LC.b("Default", new Object[0]))) {
            string = "";
        }
        if (!c03897_afS.ayk().azn().equals(string)) {
            Map<String, C03993_ahI> map = c03897_afS.ayk().azk();
            if (map.size() >= 7) {
                C05856_rQ.a(this.MH, C01883_LC.b("You can not create more than 7 timelines!", new Object[0]), new C05919_sa(this));
                return;
            }
            C03935_agD c03935_agD = c03897_afS.ayk().azm();
            List list = (List)C05856_rQ.g(this.MH).get();
            Object object = list.iterator();
            while (object.hasNext()) {
                C05856_rQ$N07241_a c05856_rQ$N07241_a = (C05856_rQ$N07241_a)object.next();
                if (!C05856_rQ$N07241_a.a(c05856_rQ$N07241_a).equals(string)) continue;
                object.remove();
                break;
            }
            list.add(new C05856_rQ$N07241_a(string, c03935_agD, null));
            map.put(string, c03935_agD);
            c03897_afS.ayk().gb(string);
            C05856_rQ.h(this.MH);
            object = C05125_db.getInstance().fI().r(C05893_sA.class);
            if (object != null) {
                ((C05893_sA)object).f(C05856_rQ.class);
            }
        } else {
            C05856_rQ.a(this.MH, C01883_LC.b("You can not use an existing layer name!", new Object[0]), new C05920_sb(this));
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

