/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C03987_ahC;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03992_ahH;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C03999_ahO;
import net.badlion.a.C04031_ahu;
import net.badlion.a.C04035_ahy;
import net.badlion.a.C04077_ain;

public abstract class C03986_ahB
extends C04031_ahu {
    private final int bfI;
    private Map<C03997_ahM<?>, List<C03989_ahE>> bfF = new HashMap();
    private Map<C03999_ahO, N05100_b> bfJ = new HashMap<C03999_ahO, N05100_b>();

    protected C03986_ahB(int n) {
        this.bfI = n;
    }

    @Override
    protected Map<C03999_ahO, C04035_ahy> o(Map<C03999_ahO, C04035_ahy> map) {
        this.bfF.clear();
        for (C03992_ahH object : this.Df()) {
            for (C03997_ahM c03997_ahM : this.aBo()) {
                if (object.aBc().d(c03997_ahM).isPresent()) {
                    this.a(this.bfF, c03997_ahM, object.aBc());
                }
                if (!object.aBd().d(c03997_ahM).isPresent()) continue;
                this.a(this.bfF, c03997_ahM, object.aBd());
            }
        }
        this.bfJ.clear();
        map = new HashMap<C03999_ahO, C04035_ahy>(map);
        for (Map.Entry entry : this.bfF.entrySet()) {
            this.a((C03997_ahM)entry.getKey(), (List)entry.getValue(), map);
        }
        return map;
    }

    private <U> void a(C03997_ahM<U> c03997_ahM, List<C03989_ahE> list, Map<C03999_ahO, C04035_ahy> map) {
        for (C03999_ahO<U> c03999_ahO : c03997_ahM.aAy()) {
            if (!c03999_ahO.aBx()) continue;
            double[] dArray = new double[list.size()];
            double[] dArray2 = new double[list.size()];
            int n = 0;
            for (C03989_ahE c03989_ahE : list) {
                dArray[n] = c03989_ahE.getTime();
                dArray2[n++] = c03999_ahO.E(c03989_ahE.d(c03997_ahM).get());
            }
            N05100_b n05100_b = this.a(c03999_ahO, dArray, dArray2, map.get(c03999_ahO));
            double d2 = dArray[dArray.length - 1];
            N05099_a n05099_a = n05100_b.bfL[n05100_b.bfL.length - 1];
            double d3 = n05099_a.E(d2) + n05100_b.yOffset;
            n05099_a = n05099_a.aBu();
            double d4 = n05099_a.E(d2);
            double d5 = n05099_a.aBu().E(d2);
            map.put(c03999_ahO, new C04035_ahy(d3, d4, d5));
            this.bfJ.put(c03999_ahO, n05100_b);
        }
    }

    private void a(Map<C03997_ahM<?>, List<C03989_ahE>> map, C03997_ahM c03997_ahM, C03989_ahE c03989_ahE) {
        List<C03989_ahE> list = map.get(c03997_ahM);
        if (list == null) {
            list = new ArrayList<C03989_ahE>();
            map.put(c03997_ahM, list);
        }
        if (!list.contains(c03989_ahE)) {
            list.add(c03989_ahE);
        }
    }

    protected <U> N05100_b a(C03999_ahO<U> c03999_ahO, double[] dArray, double[] dArray2, C04035_ahy c04035_ahy) {
        double d2;
        int n;
        double d3;
        int n2 = this.bfI + 1;
        int n3 = dArray.length - 1;
        if (n3 == 0) {
            return new N05100_b(0.0, new N05099_a[]{new N05099_a(new double[]{dArray2[0]})}, null);
        }
        int n4 = 0;
        while (n4 < dArray.length) {
            int n5 = n4++;
            dArray[n5] = dArray[n5] / 1000.0;
        }
        if (Double.isNaN(c03999_ahO.aBy())) {
            d3 = 0.0;
            double[] dArray3 = dArray2;
            int n6 = dArray3.length;
            for (n = 0; n < n6; ++n) {
                double d4 = dArray3[n];
                d3 += d4;
            }
            d2 = d3 / (double)dArray2.length;
            int n7 = 0;
            while (n7 < dArray2.length) {
                int n8 = n7++;
                dArray2[n8] = dArray2[n8] - d2;
            }
            if (c04035_ahy != null) {
                c04035_ahy = new C04035_ahy(c04035_ahy.getValue() - d2, c04035_ahy.aBs(), c04035_ahy.aBt());
            }
        } else {
            d3 = c03999_ahO.aBy();
            double d5 = d3 / 2.0;
            double d6 = c04035_ahy != null ? c04035_ahy.getValue() : dArray2[0];
            int n9 = (int)Math.floor(d6 / d3);
            double d7 = this.e(d6, d3);
            for (int i = 1; i < dArray2.length; ++i) {
                double d8 = this.e(dArray2[i], d3);
                if (Math.abs(d8 - d7) > d5) {
                    n9 = d7 < d5 ? --n9 : ++n9;
                }
                dArray2[i] = d8 + (double)n9 * d3;
                d7 = d8;
            }
            d2 = 0.0;
        }
        double[][] dArray4 = new double[n3 * n2][n3 * n2 + 1];
        this.a(dArray4, dArray, dArray2, n3, c04035_ahy);
        C03986_ahB.a(dArray4);
        N05099_a[] n05099_aArray = new N05099_a[n3];
        for (int i = 0; i < n3; ++i) {
            double[] dArray5 = new double[this.bfI + 1];
            for (n = 0; n <= this.bfI; ++n) {
                dArray5[n] = dArray4[i * n2 + n][n3 * n2];
            }
            n05099_aArray[i] = new N05099_a(dArray5);
        }
        return new N05100_b(d2, n05099_aArray, null);
    }

    private double e(double d2, double d3) {
        double d4 = Math.floor(d2 / d3);
        return d2 - d4 * d3;
    }

    protected abstract void a(double[][] var1, double[] var2, double[] var3, int var4, C04035_ahy var5);

    protected static void a(double[][] dArray) {
        int n;
        for (n = 0; n < dArray.length; ++n) {
            int n2;
            double d2;
            if (dArray[n][n] == 0.0) {
                for (int i = n + 1; i < dArray.length; ++i) {
                    if (dArray[i][n] == 0.0) continue;
                    double[] dArray2 = dArray[i];
                    dArray[i] = dArray[n];
                    dArray[n] = dArray2;
                    break;
                }
            }
            if ((d2 = dArray[n][n]) != 1.0) {
                dArray[n][n] = 1.0;
                n2 = n + 1;
                while (n2 < dArray[n].length) {
                    double[] dArray3 = dArray[n];
                    int n3 = n2++;
                    dArray3[n3] = dArray3[n3] / d2;
                }
            }
            for (n2 = n + 1; n2 < dArray.length; ++n2) {
                d2 = dArray[n2][n];
                if (d2 == 0.0) continue;
                dArray[n2][n] = 0.0;
                for (int i = n + 1; i < dArray[n2].length; ++i) {
                    dArray[n2][i] = dArray[n2][i] - dArray[n][i] * d2;
                }
            }
        }
        for (n = dArray.length - 1; n >= 0; --n) {
            for (int i = n - 1; i >= 0; --i) {
                if (dArray[i][n] == 0.0) continue;
                int n4 = dArray[i].length - 1;
                double[] dArray4 = dArray[i];
                int n5 = n4;
                dArray4[n5] = dArray4[n5] - dArray[i][n] / dArray[n][n] * dArray[n][n4];
                dArray[i][n] = 0.0;
            }
        }
    }

    @Override
    public <T> C04077_ain<T> a(C03997_ahM<T> c03997_ahM, long l) {
        List<C03989_ahE> list = this.bfF.get(c03997_ahM);
        if (list == null) {
            return C04077_ain.aCn();
        }
        C03989_ahE c03989_ahE = null;
        C03989_ahE object = null;
        int n = 0;
        for (C03989_ahE object2 : list) {
            if (object2.getTime() == l) {
                return object2.d(c03997_ahM);
            }
            if (object2.getTime() < l) {
                c03989_ahE = object2;
            } else if (object2.getTime() > l) {
                object = object2;
                --n;
                break;
            }
            ++n;
        }
        if (c03989_ahE == null || object == null) {
            return C04077_ain.aCn();
        }
        if (this.b(c03989_ahE, object)) {
            return c03989_ahE.d(c03997_ahM);
        }
        Iterator<C03989_ahE> iterator = c03989_ahE.d(c03997_ahM).get();
        for (C03999_ahO<Iterator<C03989_ahE>> c03999_ahO : c03997_ahM.aAy()) {
            if (!c03999_ahO.aBx()) continue;
            double d2 = this.bfJ.get(c03999_ahO).d(l, n);
            if (!Double.isNaN(c03999_ahO.aBy())) {
                d2 = this.e(d2, c03999_ahO.aBy());
            }
            iterator = c03999_ahO.a(iterator, d2);
        }
        return C04077_ain.F(iterator);
    }

    public static class N05099_a {
        public final double[] bfK;

        public N05099_a(double[] dArray) {
            this.bfK = dArray;
        }

        public double E(double d2) {
            double d3 = 0.0;
            for (double d4 : this.bfK) {
                d3 = d3 * d2 + d4;
            }
            return d3;
        }

        public N05099_a aBu() {
            if (this.bfK.length == 0) {
                return this;
            }
            N05099_a n05099_a = new N05099_a(new double[this.bfK.length - 1]);
            for (int i = 0; i < this.bfK.length - 1; ++i) {
                n05099_a.bfK[i] = this.bfK[i] * (double)(this.bfK.length - 1 - i);
            }
            return n05099_a;
        }
    }

    private static class N05100_b {
        private final double yOffset;
        private final N05099_a[] bfL;

        private N05100_b(double d2, N05099_a[] n05099_aArray) {
            this.yOffset = d2;
            this.bfL = n05099_aArray;
        }

        public double d(double d2, int n) {
            return this.bfL[n].E(d2 / 1000.0) + this.yOffset;
        }

        /* synthetic */ N05100_b(double d2, N05099_a[] n05099_aArray, C03987_ahC c03987_ahC) {
            this(d2, n05099_aArray);
        }
    }
}

