/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C03587_aRi;
import net.badlion.a.C03596_aRr;

public class C03585_aRg {
    public final boolean cYX;
    public double cYY;
    public double cYZ;
    public final double cZa;
    public final double cZb;
    public final Map<C03596_aRr, List<C03587_aRi>> cZc;
    public final Map<C03596_aRr, Double> cZd;

    public C03585_aRg(boolean bl, double d2, double d3) {
        this.cYX = bl;
        this.cZa = d2;
        this.cZb = d3;
        this.cYY = d2 + d3;
        this.cYZ = d2 + d3;
        this.cZc = new HashMap<C03596_aRr, List<C03587_aRi>>();
        this.cZd = new HashMap<C03596_aRr, Double>();
    }

    public void a(C03596_aRr c03596_aRr2, C03587_aRi c03587_aRi) {
        if (c03587_aRi.ceK == 0.0) {
            return;
        }
        List list = this.cZc.computeIfAbsent(c03596_aRr2, c03596_aRr -> new ArrayList());
        list.add(c03587_aRi);
        this.cYY += c03587_aRi.ceK;
        if (!c03587_aRi.cZe) {
            this.cYZ += c03587_aRi.ceK;
        }
        this.cZd.merge(c03596_aRr2, c03587_aRi.ceK, Double::sum);
    }

    public String toString() {
        return "ProfileNetworthResult{invApiEnabled=" + this.cYX + ", networth=" + this.cYY + ", unsoulboundedNetworth=" + this.cYZ + ", purse=" + this.cZa + ", bank=" + this.cZb + ", itemBreakdown=" + this.cZc + '}';
    }
}

