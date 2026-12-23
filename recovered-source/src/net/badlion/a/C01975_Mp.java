/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;

public class C01975_Mp {
    private final TreeMap<Long, List<N02806_a>> awh = new TreeMap(Comparator.reverseOrder());
    private final TreeMap<Long, N02806_a> awi = new TreeMap();
    private final TreeMap<Long, N02806_a> awj = new TreeMap();
    private long size;

    public C01975_Mp(long l) {
        this.size = l;
        N02806_a n02806_a = new N02806_a(0L, l);
        this.a(n02806_a);
    }

    public long l(long l) {
        N02806_a n02806_a = this.m(l);
        if (n02806_a == null) {
            return -1L;
        }
        if (n02806_a.size == l) {
            this.awi.put(n02806_a.ath, n02806_a);
            return n02806_a.ath;
        }
        N02806_a n02806_a2 = new N02806_a(n02806_a.ath, l);
        N02806_a n02806_a3 = new N02806_a(n02806_a.ath + l, n02806_a.size - l);
        this.a(n02806_a3);
        this.awi.put(n02806_a2.ath, n02806_a2);
        return n02806_a2.ath;
    }

    public void free(long l) {
        long l2;
        N02806_a n02806_a;
        N02806_a n02806_a2 = this.awi.remove(l);
        Long l3 = this.awj.floorKey(l);
        N02806_a n02806_a3 = n02806_a = l3 != null ? this.awj.get(l3) : null;
        if (n02806_a != null && (l2 = n02806_a.ath + n02806_a.size) != l) {
            n02806_a = null;
        }
        N02806_a n02806_a4 = this.awj.get(n02806_a2.ath + n02806_a2.size);
        if (n02806_a != null) {
            this.b(n02806_a);
            long l4 = n02806_a2.size + n02806_a.size;
            if (n02806_a4 != null) {
                l4 += n02806_a4.size;
                this.b(n02806_a4);
            }
            this.a(new N02806_a(n02806_a.ath, l4));
        } else if (n02806_a4 != null) {
            this.b(n02806_a4);
            long l5 = n02806_a4.size + n02806_a2.size;
            this.a(new N02806_a(n02806_a2.ath, l5));
        } else {
            this.a(n02806_a2);
        }
    }

    private void a(N02806_a n02806_a) {
        this.awj.put(n02806_a.ath, n02806_a);
        this.awh.computeIfAbsent(n02806_a.size, l -> new ArrayList()).add(n02806_a);
    }

    private N02806_a m(long l) {
        Long l2 = this.awh.floorKey(l);
        if (l2 == null) {
            return null;
        }
        List<N02806_a> list = this.awh.get(l2);
        N02806_a n02806_a = list.remove(list.size() - 1);
        this.b(n02806_a);
        return n02806_a;
    }

    private void b(N02806_a n02806_a) {
        this.awj.remove(n02806_a.ath);
        List<N02806_a> list = this.awh.get(n02806_a.size);
        list.remove(n02806_a);
        if (list.isEmpty()) {
            this.awh.remove(n02806_a.size);
        }
    }

    public void bJ(int n) {
        this.awi.put(this.size, new N02806_a(this.size, n));
        this.free(this.size);
        this.size += (long)n;
    }

    public TreeMap<Long, N02806_a> NO() {
        return this.awj;
    }

    public TreeMap<Long, N02806_a> NP() {
        return this.awi;
    }

    public TreeMap<Long, List<N02806_a>> NQ() {
        return this.awh;
    }

    public static class N02806_a {
        public long ath;
        public long size;

        public N02806_a(long l, long l2) {
            this.ath = l;
            this.size = l2;
        }
    }
}

