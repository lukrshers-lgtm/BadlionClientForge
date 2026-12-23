/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03981_agx;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C05125_db;

public abstract class C04065_aib {
    private Collection<N05195_a> bgp;
    protected long startTime;
    protected long endTime;

    public C04065_aib(long l, long l2) {
        this.startTime = l;
        this.endTime = l2;
    }

    public final void init() {
        this.bgp = this.aBV();
    }

    public final Collection<C03989_ahE> c(C03935_agD c03935_agD) {
        ArrayList<C03989_ahE> arrayList = new ArrayList<C03989_ahE>();
        int n = C05125_db.minecraft.kA().anj().getId();
        for (N05195_a n05195_a : this.bgp) {
            C03989_ahE c03989_ahE = c03935_agD.aAp().B(n05195_a.time);
            if (c03989_ahE != null) continue;
            c03935_agD.a(n05195_a.time, n05195_a.bdL, -1, n);
            arrayList.add(c03935_agD.aAp().B(n05195_a.time));
        }
        c03935_agD.aAp().aBb();
        return arrayList;
    }

    public Collection<N05195_a> aBU() {
        return this.bgp;
    }

    protected abstract Collection<N05195_a> aBV();

    public static class N05195_a {
        private long time;
        private C03981_agx bdL;

        public N05195_a(long l, C03981_agx c03981_agx) {
            this.time = l;
            this.bdL = c03981_agx;
        }

        public long getTime() {
            return this.time;
        }

        public C03981_agx aBW() {
            return this.bdL;
        }
    }
}

