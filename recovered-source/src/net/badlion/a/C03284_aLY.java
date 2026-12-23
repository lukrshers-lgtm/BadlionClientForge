/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C02462_Vz;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02475_WL;
import net.badlion.a.C05125_db;

public class C03284_aLY {
    private final Map<Object, Object> cPW = new ConcurrentHashMap<Object, Object>();
    private volatile boolean active;

    public void update(boolean bl) {
        this.active = bl;
    }

    public boolean isActive() {
        return this.active;
    }

    public void KN() {
        this.cPW.clear();
    }

    public void d(Object object, Object object2) {
        this.cPW.put(object, object2);
    }

    public Object X(Object object) {
        return this.cPW.get(object);
    }

    public boolean t(C02474_WK c02474_WK) {
        List<C02475_WL> list;
        if (c02474_WK == null) {
            return false;
        }
        C02462_Vz c02462_Vz = C05125_db.minecraft.Va();
        List<C02475_WL> list2 = list = c02462_Vz.acE();
        for (int i = list2.size() - 1; i >= 0; --i) {
            C02475_WL c02475_WL = list2.get(i);
            if (!c02475_WL.t(c02474_WK)) continue;
            return true;
        }
        return false;
    }
}

