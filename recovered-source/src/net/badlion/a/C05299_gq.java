/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C05203_f;
import net.badlion.a.C05259_gC;
import net.badlion.a.C05260_gD;
import net.badlion.clientcommon.util.C07047_cv;

public class C05299_gq {
    private C05203_f box;
    private double sc;
    private double sd;
    private List<C05203_f> se = new ArrayList<C05203_f>();
    private Map<C05260_gD.N06620_a, C07047_cv<C05259_gC, C05260_gD.N06620_a, Double>> sf = new HashMap<C05260_gD.N06620_a, C07047_cv<C05259_gC, C05260_gD.N06620_a, Double>>();

    C05299_gq(C05203_f c05203_f, double d2, double d3) {
        this.box = c05203_f;
        this.sc = d2;
        this.sd = d3;
    }

    public C05203_f mz() {
        return this.box;
    }

    public double mA() {
        return this.sc;
    }

    public double mB() {
        return this.sd;
    }

    protected void q(int n, int n2) {
        this.sc = -((float)n - this.box.getX());
        this.sd = -((float)n2 - this.box.getY());
    }

    public void e(Map<C05260_gD.N06620_a, C07047_cv<C05259_gC, C05260_gD.N06620_a, Double>> map) {
        this.sf = map;
    }

    public Map<C05260_gD.N06620_a, C07047_cv<C05259_gC, C05260_gD.N06620_a, Double>> mC() {
        return this.sf;
    }

    public void c(C05203_f c05203_f) {
        this.se.add(c05203_f);
    }

    public List<C05203_f> mD() {
        return this.se;
    }

    public int hashCode() {
        return this.box.hashCode();
    }

    public boolean equals(Object object) {
        return object.equals(this.box) || super.equals(object);
    }
}

