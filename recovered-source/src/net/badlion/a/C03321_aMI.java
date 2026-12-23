/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C03319_aMG;
import net.badlion.a.C03349_aMk;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.Pair;

class C03321_aMI
implements C07040_co<Map<Integer, C03349_aMk>> {
    final /* synthetic */ C03319_aMG cRk;

    C03321_aMI(C03319_aMG c03319_aMG) {
        this.cRk = c03319_aMG;
    }

    @Override
    public Map<Integer, C03349_aMk> get() {
        Map map = (Map)C03319_aMG.a(this.cRk).get();
        Map map2 = (Map)C03319_aMG.b(this.cRk).get();
        if (map == null || map.isEmpty() || map2 == null || map2.isEmpty()) {
            return null;
        }
        HashMap<Integer, C03349_aMk> hashMap = new HashMap<Integer, C03349_aMk>();
        for (Integer n : map.keySet()) {
            Integer n2 = (Integer)map.get(n);
            Integer n3 = (Integer)map2.get(n);
            if (n2 == null || n3 == null) continue;
            C03349_aMk c03349_aMk = (C03349_aMk)hashMap.get(n);
            if (c03349_aMk == null) {
                hashMap.put(n, new C03349_aMk(n2, n3));
                continue;
            }
            c03349_aMk.ranges.add(Pair.of(n2, n3));
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        return hashMap;
    }
}

