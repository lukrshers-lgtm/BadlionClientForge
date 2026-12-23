/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C03986_ahB;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03991_ahG;
import net.badlion.a.C03992_ahH;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C03999_ahO;
import net.badlion.a.C04031_ahu;
import net.badlion.a.C04035_ahy;
import net.badlion.a.C04036_ahz;
import net.badlion.a.C04077_ain;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04033_ahw
extends C04031_ahu {
    private static final Logger LOGGER = LogManager.getLogger(C04033_ahw.class);
    private final double bfD;
    private Map<C03999_ahO<?>, C03986_ahB.N05099_a[]> bfE = new HashMap();
    private Map<C03997_ahM<?>, List<C03989_ahE>> bfF = new HashMap();

    public C04033_ahw(double d2) {
        this.bfD = d2;
    }

    public double aBp() {
        return this.bfD;
    }

    private void a(C03997_ahM c03997_ahM, C03989_ahE c03989_ahE) {
        List<C03989_ahE> list = this.bfF.get(c03997_ahM);
        if (list == null) {
            list = new ArrayList<C03989_ahE>();
            this.bfF.put(c03997_ahM, list);
        }
        if (!list.contains(c03989_ahE)) {
            list.add(c03989_ahE);
        }
    }

    @Override
    protected Map<C03999_ahO, C04035_ahy> o(Map<C03999_ahO, C04035_ahy> map) {
        this.bfF.clear();
        for (C03992_ahH object : this.Df()) {
            for (C03997_ahM c03997_ahM : this.aBo()) {
                if (object.aBc().d(c03997_ahM).isPresent()) {
                    this.a(c03997_ahM, object.aBc());
                }
                if (!object.aBd().d(c03997_ahM).isPresent()) continue;
                this.a(c03997_ahM, object.aBd());
            }
        }
        this.aBq();
        HashMap hashMap = new HashMap();
        for (C03997_ahM c03997_ahM : this.aBo()) {
            for (C03999_ahO c03999_ahO : c03997_ahM.aAy()) {
                C03986_ahB.N05099_a[] n05099_aArray = this.bfE.get(c03999_ahO);
                if (n05099_aArray == null || n05099_aArray.length < 1) {
                    LOGGER.warn("Polynomials {}. Something broke skipping...", (Object)(n05099_aArray == null ? "are null" : "size is less than 1"));
                    continue;
                }
                C03986_ahB.N05099_a n05099_a = n05099_aArray[n05099_aArray.length - 1];
                double d2 = n05099_a.E(1.0);
                double d3 = n05099_a.aBu().E(1.0);
                double d4 = n05099_a.aBu().aBu().E(1.0);
                hashMap.put(c03999_ahO, new C04035_ahy(d2, d3, d4));
            }
        }
        return hashMap;
    }

    protected void aBq() {
        for (Map.Entry<C03997_ahM<?>, List<C03989_ahE>> entry : this.bfF.entrySet()) {
            C03997_ahM<?> c03997_ahM = entry.getKey();
            List<C03989_ahE> list = entry.getValue();
            for (C03999_ahO<?> c03999_ahO : c03997_ahM.aAy()) {
                double d2;
                double d3;
                if (!c03999_ahO.aBx()) continue;
                ArrayList<Double> arrayList = new ArrayList<Double>();
                if (Double.isNaN(c03999_ahO.aBy())) {
                    for (C03989_ahE c03989_ahE : list) {
                        arrayList.add(this.a(c03989_ahE, c03999_ahO));
                    }
                } else {
                    double d4 = c03999_ahO.aBy();
                    d3 = d4 / 2.0;
                    Iterator<C03989_ahE> iterator = list.iterator();
                    Double d5 = null;
                    Integer n = null;
                    while (iterator.hasNext()) {
                        C03989_ahE c03989_ahE = iterator.next();
                        d2 = this.e(this.a(c03989_ahE, c03999_ahO), d4);
                        if (d5 == null) {
                            d5 = d2;
                            n = (int)Math.floor(d2 / d4);
                        }
                        if (Math.abs(d2 - d5) > d3) {
                            Integer n2;
                            Integer n3;
                            if (d5 < d3) {
                                n3 = n;
                                n2 = n = Integer.valueOf(n - 1);
                            } else {
                                n3 = n;
                                n2 = n = Integer.valueOf(n + 1);
                            }
                        }
                        arrayList.add(d2 + (double)n.intValue() * d4);
                        d5 = d2;
                    }
                }
                C03986_ahB.N05099_a[] n05099_aArray = new C03986_ahB.N05099_a[arrayList.size() - 1];
                for (int i = 0; i < arrayList.size() - 1; ++i) {
                    double d6 = (Double)arrayList.get(i);
                    double d7 = (Double)arrayList.get(i + 1);
                    d3 = i > 0 ? (Double)arrayList.get(i - 1) : d6;
                    d2 = i < list.size() - 2 ? (Double)arrayList.get(i + 2) : d7;
                    double d8 = this.bfD * (d7 - d3);
                    double d9 = this.bfD * (d2 - d6);
                    double[] dArray = new double[]{2.0 * d6 - 2.0 * d7 + d8 + d9, -3.0 * d6 + 3.0 * d7 - 2.0 * d8 - d9, d8, d6};
                    n05099_aArray[i] = new C03986_ahB.N05099_a(dArray);
                }
                this.bfE.put(c03999_ahO, n05099_aArray);
            }
        }
    }

    private double e(double d2, double d3) {
        double d4 = Math.floor(d2 / d3);
        return d2 - d4 * d3;
    }

    private <T> double a(C03989_ahE c03989_ahE, C03999_ahO<T> c03999_ahO) {
        return c03999_ahO.E(c03989_ahE.d(c03999_ahO.aBw()).get());
    }

    @Override
    public <T> C04077_ain<T> a(C03997_ahM<T> c03997_ahM, long l) {
        List<C03989_ahE> list = this.bfF.get(c03997_ahM);
        if (list == null) {
            return C04077_ain.aCn();
        }
        Object var5_4 = null;
        C03991_ahG c03991_ahG = null;
        C03991_ahG c03991_ahG2 = null;
        int n = 0;
        int n2 = 0;
        for (C03989_ahE c03989_ahE : list) {
            if (c03989_ahE.getTime() == l) {
                return c03989_ahE.d(c03997_ahM);
            }
            if (c03989_ahE.getTime() < l) {
                n = n2;
                c03991_ahG = c03989_ahE;
                var5_4 = c03989_ahE.d(c03997_ahM).get();
            } else if (c03989_ahE.getTime() > l) {
                c03991_ahG2 = c03989_ahE;
                break;
            }
            ++n2;
        }
        if (c03991_ahG == null || c03991_ahG2 == null) {
            return C04077_ain.aCn();
        }
        if (this.b((C03989_ahE)c03991_ahG, (C03989_ahE)c03991_ahG2)) {
            return c03991_ahG.d(c03997_ahM);
        }
        long l2 = c03991_ahG.getTime();
        long l3 = c03991_ahG2.getTime();
        double d2 = (double)(l - l2) / (double)(l3 - l2);
        Object var16_14 = var5_4;
        for (C03999_ahO<Object> c03999_ahO : c03997_ahM.aAy()) {
            if (!c03999_ahO.aBx()) continue;
            C03986_ahB.N05099_a[] n05099_aArray = this.bfE.get(c03999_ahO);
            var16_14 = c03999_ahO.a(var16_14, n05099_aArray[n].E(d2));
        }
        return C04077_ain.F(var16_14);
    }

    @Override
    public C04036_ahz aBr() {
        C04033_ahw c04033_ahw = new C04033_ahw(this.bfD);
        for (C03997_ahM c03997_ahM : this.aBo()) {
            c04033_ahw.f(c03997_ahM);
        }
        return c04033_ahw;
    }

    public boolean equals(Object object) {
        if (object instanceof C04033_ahw) {
            C04033_ahw c04033_ahw = (C04033_ahw)object;
            boolean bl = c04033_ahw.bfD == this.bfD;
            boolean bl2 = this.c(c04033_ahw);
            return bl && bl2;
        }
        return super.equals(object);
    }
}

