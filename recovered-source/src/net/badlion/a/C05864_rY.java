/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05856_rQ;
import net.badlion.a.C05856_rQ$N07241_a;
import net.badlion.clientcommon.util.C07049_cx;

class C05864_rY
implements C07049_cx<String> {
    final /* synthetic */ C05856_rQ MH;

    C05864_rY(C05856_rQ c05856_rQ) {
        this.MH = c05856_rQ;
    }

    public void av(String string) {
        C05856_rQ$N07241_a c05856_rQ$N07241_a = (C05856_rQ$N07241_a)C05856_rQ.f(this.MH).get();
        if (string.equals("Default")) {
            string = "";
        }
        if (!C05856_rQ$N07241_a.a(c05856_rQ$N07241_a).equals(string)) {
            C03897_afS c03897_afS = C05125_db.getInstance().fC();
            Map<String, C03993_ahI> map = c03897_afS.ayk().azk();
            map.remove(C05856_rQ$N07241_a.a(c05856_rQ$N07241_a));
            Iterator iterator = ((List)C05856_rQ.g(this.MH).get()).iterator();
            while (iterator.hasNext()) {
                C05856_rQ$N07241_a c05856_rQ$N07241_a2 = (C05856_rQ$N07241_a)iterator.next();
                if (!C05856_rQ$N07241_a.a(c05856_rQ$N07241_a2).equals(string)) continue;
                iterator.remove();
                break;
            }
            C05856_rQ$N07241_a.a(c05856_rQ$N07241_a, string);
            map.put(C05856_rQ$N07241_a.a(c05856_rQ$N07241_a), C05856_rQ$N07241_a.b(c05856_rQ$N07241_a));
            c03897_afS.ayk().gb(string);
            C05856_rQ.h(this.MH);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

