/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03992_ahH;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C03999_ahO;
import net.badlion.a.C04031_ahu;
import net.badlion.a.C04035_ahy;
import net.badlion.a.C04036_ahz;
import net.badlion.a.C04077_ain;

public class C03985_ahA
extends C04031_ahu {
    private Map<C03997_ahM, Set<C03989_ahE>> bfF = new HashMap<C03997_ahM, Set<C03989_ahE>>();

    private void a(C03997_ahM c03997_ahM, C03989_ahE c03989_ahE) {
        Set<C03989_ahE> set = this.bfF.get(c03997_ahM);
        if (set == null) {
            set = new LinkedHashSet<C03989_ahE>();
            this.bfF.put(c03997_ahM, set);
        }
        set.add(c03989_ahE);
    }

    @Override
    protected Map<C03999_ahO, C04035_ahy> o(Map<C03999_ahO, C04035_ahy> map) {
        this.bfF.clear();
        for (C03992_ahH object2 : this.Df()) {
            for (C03997_ahM c03997_ahM : this.aBo()) {
                if (object2.aBc().d(c03997_ahM).isPresent()) {
                    this.a(c03997_ahM, object2.aBc());
                }
                if (!object2.aBd().d(c03997_ahM).isPresent()) continue;
                this.a(c03997_ahM, object2.aBd());
            }
        }
        C03989_ahE c03989_ahE = this.Df().get(this.Df().size() - 1).aBd();
        HashMap<C03999_ahO, C04035_ahy> hashMap = new HashMap<C03999_ahO, C04035_ahy>();
        for (C03997_ahM c03997_ahM : this.aBo()) {
            C04077_ain c04077_ain = c03989_ahE.d(c03997_ahM);
            if (!c04077_ain.isPresent()) continue;
            Object t = c04077_ain.get();
            for (C03999_ahO c03999_ahO : c03997_ahM.aAy()) {
                hashMap.put(c03999_ahO, new C04035_ahy(c03999_ahO.E(t), 1.0, 0.0));
            }
        }
        return hashMap;
    }

    @Override
    public <T> C04077_ain<T> a(C03997_ahM<T> c03997_ahM, long l) {
        C03989_ahE c03989_ahE42;
        Set<C03989_ahE> set = this.bfF.get(c03997_ahM);
        if (set == null) {
            return C04077_ain.aCn();
        }
        C03989_ahE c03989_ahE2 = null;
        C03989_ahE c03989_ahE3 = null;
        for (C03989_ahE c03989_ahE42 : set) {
            if (c03989_ahE42.getTime() == l) {
                return c03989_ahE42.d(c03997_ahM);
            }
            if (c03989_ahE42.getTime() < l) {
                c03989_ahE2 = c03989_ahE42;
                continue;
            }
            if (c03989_ahE42.getTime() <= l) continue;
            c03989_ahE3 = c03989_ahE42;
            break;
        }
        if (c03989_ahE2 == null || c03989_ahE3 == null) {
            return C04077_ain.aCn();
        }
        if (this.b(c03989_ahE2, c03989_ahE3)) {
            return c03989_ahE2.d(c03997_ahM);
        }
        Iterator<C03989_ahE> iterator = c03989_ahE2.d(c03997_ahM).get();
        c03989_ahE42 = c03989_ahE3.d(c03997_ahM).get();
        double d2 = (double)(l - c03989_ahE2.getTime()) / (double)(c03989_ahE3.getTime() - c03989_ahE2.getTime());
        Iterator<C03989_ahE> iterator2 = iterator;
        for (C03999_ahO<Object> c03999_ahO : c03997_ahM.aAy()) {
            if (!c03999_ahO.aBx()) continue;
            double d3 = c03999_ahO.E(iterator);
            double d4 = c03999_ahO.E(c03989_ahE42);
            double d5 = c03999_ahO.aBy();
            if (!Double.isNaN(d5) && (d3 = this.e(d3, d5)) < d5 / 2.0 ^ (d4 = this.e(d4, d5)) < d5 / 2.0) {
                d4 = d3 < d5 / 2.0 ? (d4 -= d5) : (d4 += d5);
            }
            double d6 = (d4 - d3) * d2 + d3;
            if (!Double.isNaN(d5)) {
                d6 = this.e(d6, d5);
            }
            iterator2 = c03999_ahO.a(iterator2, d6);
        }
        return C04077_ain.F(iterator2);
    }

    private double e(double d2, double d3) {
        double d4 = Math.floor(d2 / d3);
        return d2 - d4 * d3;
    }

    @Override
    public C04036_ahz aBr() {
        C03985_ahA c03985_ahA = new C03985_ahA();
        for (C03997_ahM c03997_ahM : this.aBo()) {
            c03985_ahA.f(c03997_ahM);
        }
        return c03985_ahA;
    }

    public boolean equals(Object object) {
        return object instanceof C03985_ahA && this.c((C04036_ahz)object);
    }
}

