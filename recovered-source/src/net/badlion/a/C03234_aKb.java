/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.TreeMap;
import net.badlion.a.C03233_aKa;
import net.badlion.a.C03235_aKc;
import net.badlion.a.C03236_aKd;
import net.badlion.a.C03241_aKi;

public abstract class C03234_aKb<T extends C03241_aKi<?, ?>> {
    protected abstract boolean a(C03233_aKa<T> var1);

    protected abstract boolean b(C03233_aKa<T> var1);

    protected abstract boolean c(C03233_aKa<T> var1);

    protected abstract int d(C03233_aKa<T> var1);

    public C03236_aKd<T> aQ(List<T> list) {
        Stack stack = new Stack();
        stack.push(new C03236_aKd());
        C03233_aKa c03233_aKa = new C03233_aKa();
        c03233_aKa.cKl = list;
        c03233_aKa.cKm = 0;
        for (C03241_aKi c03241_aKi : list) {
            c03233_aKa.cKk = c03241_aKi;
            ++c03233_aKa.cKm;
            if (this.a(c03233_aKa)) {
                C03236_aKd c03236_aKd = new C03236_aKd();
                ((C03236_aKd)stack.peek()).d(c03236_aKd);
                stack.push(c03236_aKd);
                continue;
            }
            if (this.b(c03233_aKa)) {
                if (stack.size() == 1) {
                    throw new C03235_aKc(c03233_aKa.cKm, "Invalid closing token");
                }
                stack.pop();
                continue;
            }
            ((C03236_aKd)stack.peek()).a(c03241_aKi);
        }
        if (stack.size() != 1) {
            c03233_aKa.cKm = 0;
            for (C03241_aKi c03241_aKi : list) {
                c03233_aKa.cKk = c03241_aKi;
                ++c03233_aKa.cKm;
                if (!this.a(c03233_aKa)) continue;
                throw new C03235_aKc(c03233_aKa.cKm, "Non-closed group");
            }
            throw new C03235_aKc(-1, "Non-closed group");
        }
        Iterator<T> iterator = (C03236_aKd)stack.pop();
        this.a(c03233_aKa, (C03236_aKd<T>)((Object)iterator));
        return iterator;
    }

    private void a(C03233_aKa<T> c03233_aKa, C03236_aKd<T> c03236_aKd) {
        TreeMap treeMap = new TreeMap(Comparator.reverseOrder());
        List<C03236_aKd.N04263_a<T>> list = c03236_aKd.bDN();
        for (int i = 0; i < list.size(); ++i) {
            C03236_aKd.N04263_a<T> n04263_a = list.get(i);
            if (n04263_a.bDO() == C03236_aKd.N04264_b.GROUP) {
                this.a(c03233_aKa, n04263_a.bDP());
                continue;
            }
            if (n04263_a.bDO() != C03236_aKd.N04264_b.TOKEN) continue;
            c03233_aKa.cKk = n04263_a.bDQ();
            c03233_aKa.cKm = c03233_aKa.cKl.indexOf(c03233_aKa.cKk);
            int n2 = this.d(c03233_aKa);
            if (n2 == 0) continue;
            treeMap.computeIfAbsent(n2, n -> new ArrayList()).add(i);
        }
        for (C03236_aKd.N04263_a<T> n04263_a : treeMap.values()) {
            Iterator iterator = n04263_a.iterator();
            while (iterator.hasNext()) {
                C03236_aKd.N04263_a<T> n04263_a2;
                int n3;
                int n4 = (Integer)iterator.next();
                int n5 = 0;
                int n6 = list.size() - 1;
                for (n3 = n4 - 1; n3 >= 0; --n3) {
                    n04263_a2 = list.get(n3);
                    if (n04263_a2 == null || n04263_a2.bDO() != C03236_aKd.N04264_b.TOKEN) continue;
                    c03233_aKa.cKk = n04263_a2.bDQ();
                    c03233_aKa.cKm = c03233_aKa.cKl.indexOf(c03233_aKa.cKk);
                    if (!this.c(c03233_aKa)) continue;
                    n5 = n3 + 1;
                    break;
                }
                for (n3 = n4 + 1; n3 < list.size(); ++n3) {
                    n04263_a2 = list.get(n3);
                    if (n04263_a2 == null || n04263_a2.bDO() != C03236_aKd.N04264_b.TOKEN) continue;
                    c03233_aKa.cKk = n04263_a2.bDQ();
                    c03233_aKa.cKm = c03233_aKa.cKl.indexOf(c03233_aKa.cKk);
                    if (!this.c(c03233_aKa)) continue;
                    n6 = n3 - 1;
                    break;
                }
                C03236_aKd c03236_aKd2 = new C03236_aKd();
                for (int i = n5; i <= n6; ++i) {
                    C03236_aKd.N04263_a n04263_a3 = list.set(i, null);
                    c03236_aKd2.a(n04263_a3);
                }
                list.set(n4, new C03236_aKd.N04263_a(c03236_aKd2));
            }
        }
        this.c(c03236_aKd);
    }

    private void c(C03236_aKd<T> c03236_aKd) {
        Iterator<C03236_aKd.N04263_a<T>> iterator = c03236_aKd.bDN().iterator();
        while (iterator.hasNext()) {
            C03236_aKd.N04263_a<T> n04263_a = iterator.next();
            if (n04263_a == null) {
                iterator.remove();
                continue;
            }
            if (n04263_a.bDO() != C03236_aKd.N04264_b.GROUP) continue;
            this.c(n04263_a.bDP());
        }
    }
}

