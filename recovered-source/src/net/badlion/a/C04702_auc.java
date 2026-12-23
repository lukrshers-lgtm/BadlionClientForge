/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import net.badlion.a.C05169_eS;
import net.badlion.clientcommon.util.C06966_az;

public class C04702_auc {
    private int button;
    private C06966_az showDecimal;
    private List<Long> cgJ = new LinkedList<Long>();
    private double cgK = 0.0;
    private Queue<Double> cgL = new LinkedList<Double>();
    private double cgM = 0.0;

    public C04702_auc(int n, C06966_az c06966_az) {
        this.button = n;
        this.showDecimal = c06966_az;
    }

    public void a(C05169_eS c05169_eS) {
        if (c05169_eS.kI() == this.button) {
            this.cgJ.add(System.currentTimeMillis());
            if (this.showDecimal.booleanValue()) {
                int n = this.cgJ.size();
                if (n > 1) {
                    long l = this.cgJ.get(n - 1) - this.cgJ.get(0);
                    if (l > 0L) {
                        double d2 = 1000.0 / (double)l * (double)n - 1.0;
                        this.cgL.add(d2);
                    }
                } else if (n == 1) {
                    this.cgK = 1.0;
                }
                if (this.cgL.size() > 3) {
                    this.cgL.poll();
                }
                double d3 = 0.0;
                Iterator iterator = this.cgL.iterator();
                while (iterator.hasNext()) {
                    double d4 = (Double)iterator.next();
                    d3 += d4;
                }
                this.cgK += ((d3 /= (double)this.cgL.size()) - this.cgK) * 0.25;
                if (Double.isNaN(this.cgK) || Double.isInfinite(this.cgK)) {
                    this.cgK = 0.0;
                }
                this.cgM = this.cgK;
            }
        }
    }

    public void Cz() {
        long l = System.currentTimeMillis();
        ListIterator<Long> listIterator = this.cgJ.listIterator();
        while (listIterator.hasNext()) {
            long l2 = listIterator.next();
            if (l - l2 <= 1000L) continue;
            listIterator.remove();
        }
        if (this.showDecimal.booleanValue() && this.cgJ.isEmpty() && this.cgK > 0.0) {
            this.bhG();
            double d2 = this.cgM - this.cgK;
            this.cgK = Math.max(0.0, this.cgK - d2 / 4.0 - 0.1);
        }
    }

    public void bhG() {
        this.cgL.clear();
        for (int i = 0; i < 3; ++i) {
            this.cgL.add(1.0);
        }
    }

    public double bhH() {
        if (this.showDecimal.booleanValue()) {
            return Math.floor(this.cgK * 10.0) / 10.0;
        }
        return this.cgJ.size();
    }
}

