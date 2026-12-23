/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.badlion.a.C02804_aCV;

public class C02872_aDk {
    private static final Random random = new Random();
    private C02804_aCV cuH;
    private List<N03810_a> cuI = new ArrayList<N03810_a>();

    public void ai(C02804_aCV c02804_aCV) {
        this.cuH = c02804_aCV;
    }

    public void bue() {
        if (this.cuH == null) {
            return;
        }
        for (N03810_a n03810_a : this.cuI) {
            if (this.cuH.brw() != n03810_a.CH().brw() || this.cuH.brv() != n03810_a.CH().brv()) continue;
            n03810_a.buj();
            return;
        }
        this.cuI.add(new N03810_a(this.cuH));
    }

    public void bP(int n, int n2) {
        if (n2 > n) {
            this.bue();
        } else if (this.bui() && this.bug() > n2) {
            this.buf();
        }
    }

    public void buf() {
        int n = random.nextInt(this.cuI.size());
        N03810_a n03810_a = this.cuI.get(n);
        n03810_a.buk();
        if (n03810_a.getCount() == 0) {
            this.cuI.remove(n);
        }
    }

    public int bug() {
        int n = 0;
        for (N03810_a n03810_a : this.cuI) {
            n += n03810_a.getCount();
        }
        return n;
    }

    public List<N03810_a> buh() {
        return this.cuI;
    }

    public boolean bui() {
        return !this.cuI.isEmpty();
    }

    public class N03810_a {
        private final C02804_aCV Cf;
        private int count;

        public N03810_a(C02804_aCV c02804_aCV) {
            this.Cf = c02804_aCV;
            this.count = 1;
        }

        public final C02804_aCV CH() {
            return this.Cf;
        }

        public int getCount() {
            return this.count;
        }

        private void buj() {
            ++this.count;
        }

        private void buk() {
            --this.count;
        }
    }
}

