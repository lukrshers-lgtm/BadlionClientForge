/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04849_axQ;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04853_axU;
import net.badlion.a.C04925_ayn;
import net.badlion.a.C04934_ayw;
import net.badlion.a.C05125_db;

public class C04924_aym
extends C04853_axU {
    public C04924_aym(String string) {
        super(string);
    }

    protected Collection<N06238_a> bmL() {
        Map map = (Map)C05125_db.iR.fromJson(this.data, new C04925_ayn(this).getType());
        return map.values();
    }

    @Override
    protected Collection<C04852_axT> bmB() {
        HashMap<String, C04852_axT> hashMap = new HashMap<String, C04852_axT>();
        for (N06238_a n06238_a : this.bmL()) {
            String string2 = n06238_a.area == null || n06238_a.area.isEmpty() ? "Imported Waypoints" : n06238_a.area;
            C04852_axT c04852_axT = hashMap.computeIfAbsent(string2, string -> {
                C04852_axT c04852_axT = new C04852_axT();
                c04852_axT.lc((String)string);
                C04849_axQ c04849_axQ = c04852_axT.bmy();
                C04617_asx.N05870_b n05870_b = null;
                for (C04617_asx.N05870_b n05870_b2 : C04617_asx.N05870_b.values()) {
                    if (!n05870_b2.matches((String)string)) continue;
                    n05870_b = n05870_b2;
                    break;
                }
                if (n05870_b != null) {
                    c04849_axQ.a(n05870_b);
                } else {
                    c04849_axQ.b(C04934_ayw.TYPE).setValue(false);
                }
                return c04852_axT;
            });
            C04851_axS c04851_axS = new C04851_axS();
            c04851_axS.B(n06238_a.x.intValue());
            c04851_axS.C(n06238_a.y.intValue());
            c04851_axS.D(n06238_a.z.intValue());
            c04851_axS.setName(n06238_a.options.name);
            c04852_axT.a(c04851_axS);
        }
        return hashMap.values();
    }

    @C02744_aBO
    protected static class N06239_b {
        public String name;

        protected N06239_b() {
        }
    }

    @C02744_aBO
    protected static class N06238_a {
        public Integer x;
        public Integer y;
        public Integer z;
        public String area;
        public N06239_b options;

        protected N06238_a() {
        }
    }
}

