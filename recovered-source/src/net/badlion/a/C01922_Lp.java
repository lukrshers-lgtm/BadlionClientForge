/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import net.badlion.a.C01923_Lq;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;

public class C01922_Lp {
    private Set<Integer> ary = new HashSet<Integer>();
    private List<N02727_a> arz = new LinkedList<N02727_a>();

    public void k(int n, boolean bl) {
        if (n < 0) {
            return;
        }
        if (!bl) {
            this.ary.remove(n);
        } else if (!this.ary.contains(n)) {
            this.ary.add(n);
        } else {
            return;
        }
        this.l(n, bl);
    }

    private void l(int n, boolean bl) {
        for (N02727_a n02727_a : this.arz) {
            if (C05125_db.jG.j(n02727_a.alF) != n) continue;
            n02727_a.arA.da(bl);
        }
    }

    public void a(C02565_Xw.N03455_a n03455_a, N02728_b n02728_b) {
        this.arz.add(new N02727_a(n03455_a, n02728_b, null));
    }

    public void a(N02728_b n02728_b) {
        Iterator<N02727_a> iterator = this.arz.iterator();
        while (iterator.hasNext()) {
            N02727_a n02727_a = iterator.next();
            if (!n02727_a.arA.equals(n02728_b)) continue;
            iterator.remove();
        }
    }

    private static class N02727_a {
        private final C02565_Xw.N03455_a alF;
        private final N02728_b arA;

        private N02727_a(C02565_Xw.N03455_a n03455_a, N02728_b n02728_b) {
            this.alF = n03455_a;
            this.arA = n02728_b;
        }

        /* synthetic */ N02727_a(C02565_Xw.N03455_a n03455_a, N02728_b n02728_b, C01923_Lq c01923_Lq) {
            this(n03455_a, n02728_b);
        }
    }

    public static interface N02728_b {
        public void da(boolean var1);
    }
}

