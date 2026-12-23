/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04146_akC;
import net.badlion.a.C04152_akI;
import net.badlion.a.C04153_akJ;
import net.badlion.a.C04614_asu;

@C02744_aBO
public class C04151_akH {
    private int witherDoorsOpened = 0;
    private int bloodRoomsOpened = 0;
    private int deaths = 0;
    private int puzzleFails = 0;
    private final Map<C04146_akC, N05290_a> floorData = new HashMap<C04146_akC, N05290_a>();
    private Map<C04153_akJ, C04152_akI> timers = new HashMap<C04153_akJ, C04152_akI>();

    public int aJo() {
        return this.witherDoorsOpened;
    }

    public void aJH() {
        ++this.witherDoorsOpened;
    }

    public int aJI() {
        return this.bloodRoomsOpened;
    }

    public void aJJ() {
        ++this.bloodRoomsOpened;
    }

    public int aJK() {
        return this.deaths;
    }

    public void aJL() {
        ++this.deaths;
    }

    public int aJp() {
        return this.puzzleFails;
    }

    public void aJM() {
        ++this.puzzleFails;
    }

    public N05290_a a(C04146_akC c04146_akC) {
        N05290_a n05290_a = this.floorData.get((Object)c04146_akC);
        if (n05290_a == null) {
            n05290_a = new N05290_a();
            this.floorData.put(c04146_akC, n05290_a);
        }
        return n05290_a;
    }

    public C04152_akI c(C04153_akJ c04153_akJ) {
        C04152_akI c04152_akI;
        if (this.timers == null) {
            this.timers = new HashMap<C04153_akJ, C04152_akI>();
        }
        if ((c04152_akI = this.timers.get((Object)c04153_akJ)) == null) {
            c04152_akI = new C04152_akI();
            this.timers.put(c04153_akJ, c04152_akI);
        }
        return c04152_akI;
    }

    @C02744_aBO
    public static class N05290_a {
        private final Map<C04614_asu, Integer> dropCount = new HashMap<C04614_asu, Integer>();
        private double coinsSpent;
        private long timeSpent;

        public double aJs() {
            return this.coinsSpent;
        }

        public void I(double d2) {
            this.coinsSpent = d2;
        }

        public long aJN() {
            return this.timeSpent;
        }

        public void K(long l) {
            this.timeSpent = l;
        }

        public int a(C04614_asu c04614_asu) {
            Integer n = this.dropCount.get((Object)c04614_asu);
            if (n == null) {
                n = 0;
                this.dropCount.put(c04614_asu, n);
            }
            return n;
        }

        public void b(C04614_asu c04614_asu) {
            Integer n = this.dropCount.get((Object)c04614_asu);
            if (n == null) {
                this.dropCount.put(c04614_asu, 1);
            } else {
                this.dropCount.put(c04614_asu, n + 1);
            }
        }
    }
}

