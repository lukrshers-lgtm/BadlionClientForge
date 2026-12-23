/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.C03981_agx;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C04065_aib;

public class C04066_aic
extends C04065_aib {
    private final C03981_agx bgq;
    private final double bgr;
    private final float bgs;
    private final float bgt;
    private final int gr;

    public C04066_aic(long l, long l2, C03981_agx c03981_agx, double d2, float f2, float f3, int n) {
        super(l, l2);
        this.bgq = c03981_agx;
        this.bgr = d2;
        this.bgs = f2;
        this.bgt = f3;
        this.gr = n;
    }

    @Override
    public Collection<C04065_aib.N05195_a> aBV() {
        ArrayList<C04065_aib.N05195_a> arrayList = new ArrayList<C04065_aib.N05195_a>();
        long l = this.startTime;
        long l2 = (this.endTime - this.startTime) / (long)this.gr;
        double d2 = Math.toRadians(this.bgs);
        double d3 = Math.toRadians(this.bgt);
        double d4 = d2;
        for (int i = 0; i < this.gr; ++i) {
            double d5 = this.bgr * Math.cos(d4);
            double d6 = this.bgr * Math.sin(d4);
            double d7 = Math.toDegrees(d4);
            C03981_agx c03981_agx = new C03981_agx(this.bgq.bdJ.x + d5, this.bgq.bdJ.y, this.bgq.bdJ.z + d6, (float)d7 + 90.0f, this.bgq.bdK.aAe(), C04006_ahV.aBD());
            arrayList.add(new C04065_aib.N05195_a(l, c03981_agx));
            d4 += d3 / (double)(this.gr - 1);
            l += l2;
        }
        return arrayList;
    }
}

