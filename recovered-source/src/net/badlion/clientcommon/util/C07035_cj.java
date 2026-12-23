/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.ArrayList;
import java.util.List;

public class C07035_cj {
    private List<Double> cJk = new ArrayList<Double>();
    private int cJl;

    public C07035_cj(int n) {
        this.cJl = n;
    }

    public boolean isFull() {
        return this.cJk.size() >= this.cJl;
    }

    public void clean() {
        if (this.cJk.size() > 0) {
            ArrayList<Double> arrayList = new ArrayList<Double>();
            double d2 = Double.MAX_VALUE;
            for (double d3 : this.cJk) {
                if (!(d3 < d2)) continue;
                d2 = d3;
            }
            for (double d3 : this.cJk) {
                if (d3 != d2) {
                    arrayList.add(d3);
                    continue;
                }
                d2 = 0.0;
            }
            this.cJk = arrayList;
        }
    }

    public void add(double d2) {
        if (this.cJk.size() >= this.cJl) {
            ArrayList<Double> arrayList = new ArrayList<Double>();
            arrayList.add(d2);
            for (int i = 1; i < this.cJk.size(); ++i) {
                arrayList.add(this.cJk.get(i - 1));
            }
            this.cJk = arrayList;
        } else {
            this.cJk.add(d2);
        }
    }

    public List<Double> bDf() {
        return this.cJk;
    }

    public double getAverage() {
        double d2 = 0.0;
        for (double d3 : this.cJk) {
            d2 += d3;
        }
        return d2 / (double)this.cJk.size();
    }

    public double getMax() {
        double d2 = -1.7976931348623157E308;
        for (double d3 : this.cJk) {
            if (!(d3 > d2)) continue;
            d2 = d3;
        }
        return d2;
    }

    public double bDg() {
        double d2 = 0.0;
        for (double d3 : this.cJk) {
            d2 += d3;
        }
        return d2;
    }

    public int size() {
        return this.cJk.size();
    }

    public void clear() {
        this.cJk.clear();
    }

    public double getMin() {
        double d2 = Double.MAX_VALUE;
        for (double d3 : this.cJk) {
            if (!(d3 < d2)) continue;
            d2 = d3;
        }
        return d2;
    }
}

