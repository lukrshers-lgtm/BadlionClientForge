/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.badlion.clientcommon.util.C06925_aK;

public class C01938_ME {
    public final HashSet<N02748_a> ayD = new HashSet();
    public final Map<Integer, N02748_a> ayE = new HashMap<Integer, N02748_a>();
    public final Map<Integer, N02748_a> ayF = new HashMap<Integer, N02748_a>();
    public final C06925_aK ayG;
    public final List<N02749_b> ayH = new ArrayList<N02749_b>();
    private int ayI;
    private int ayJ;

    public C01938_ME(int n) {
        this.c(new N02748_a(0, n));
        this.ayG = new C06925_aK(n);
        this.ayI = n;
    }

    public N02748_a a(float[] fArray, int n, N02748_a n02748_a) {
        Object object;
        if (n02748_a != null) {
            int n2 = this.ayG.bBA().position();
            this.ayG.a(fArray, 0, n);
            this.ayH.add(new N02749_b(n02748_a.start, n2, n02748_a.size));
            return n02748_a;
        }
        N02748_a n02748_a2 = null;
        int n3 = 0;
        for (N02748_a n02748_a3 : this.ayD) {
            int n4 = n02748_a3.size - n * 4;
            if (n4 < 0 || n02748_a2 != null && n4 >= n3) continue;
            n02748_a2 = n02748_a3;
            n3 = n4;
        }
        if (n02748_a2 != null) {
            if (n3 == 0) {
                this.b(n02748_a2);
                int n5 = this.ayG.bBA().position();
                this.ayG.a(fArray, 0, n);
                this.ayH.add(new N02749_b(n02748_a2.start, n5, n02748_a2.size));
                return n02748_a2;
            }
            object = new N02748_a(n02748_a2.start, n * 4);
            this.a(n02748_a2.start + ((N02748_a)object).size, n02748_a2.size - ((N02748_a)object).size, n02748_a2);
            int n6 = this.ayG.bBA().position();
            this.ayG.a(fArray, 0, n);
            this.ayH.add(new N02749_b(((N02748_a)object).start, n6, ((N02748_a)object).size));
            this.ayJ -= ((N02748_a)object).size;
            return object;
        }
        object = this.ayF.get(this.ayI);
        int n7 = Math.max(n * 4 * 2, 100000);
        if (object == null) {
            object = new N02748_a(this.ayI, n7);
            this.c((N02748_a)object);
        } else {
            this.a(((N02748_a)object).size + n7, (N02748_a)object);
        }
        this.ayI += n7;
        this.ayJ += n7;
        N02748_a n02748_a4 = new N02748_a(((N02748_a)object).start, n * 4);
        this.a(((N02748_a)object).start + n02748_a4.size, ((N02748_a)object).size - n02748_a4.size, (N02748_a)object);
        int n8 = this.ayG.bBA().position();
        this.ayG.a(fArray, 0, n);
        this.ayH.add(new N02749_b(n02748_a4.start, n8, n02748_a4.size));
        this.ayJ -= n02748_a4.size;
        return n02748_a4;
    }

    public void b(N02748_a n02748_a) {
        this.ayD.remove(n02748_a);
        this.ayE.remove(n02748_a.start);
        this.ayF.remove(n02748_a.Pn());
    }

    public void c(N02748_a n02748_a) {
        N02748_a n02748_a2 = this.ayF.get(n02748_a.start);
        N02748_a n02748_a3 = this.ayE.get(n02748_a.Pn());
        if (n02748_a2 != null) {
            if (n02748_a3 != null) {
                this.b(n02748_a3);
                this.a(n02748_a2.size + n02748_a.size + n02748_a3.size, n02748_a2);
            } else {
                this.a(n02748_a2.size + n02748_a.size, n02748_a2);
            }
        } else if (n02748_a3 != null) {
            this.b(n02748_a3);
            n02748_a.size += n02748_a3.size;
            this.ayE.put(n02748_a.start, n02748_a);
            this.ayF.put(n02748_a.Pn(), n02748_a);
            this.ayD.add(n02748_a);
        } else {
            this.ayE.put(n02748_a.start, n02748_a);
            this.ayF.put(n02748_a.Pn(), n02748_a);
            this.ayD.add(n02748_a);
        }
        this.ayJ += n02748_a.size;
    }

    public void a(int n, int n2, N02748_a n02748_a) {
        this.ayD.remove(n02748_a);
        this.ayE.remove(n02748_a.start);
        this.ayF.remove(n02748_a.Pn());
        n02748_a.start = n;
        n02748_a.size = n2;
        this.ayD.add(n02748_a);
        this.ayE.put(n, n02748_a);
        this.ayF.put(n02748_a.Pn(), n02748_a);
    }

    public void a(int n, N02748_a n02748_a) {
        this.ayF.remove(n02748_a.Pn());
        n02748_a.size = n;
        this.ayF.put(n02748_a.Pn(), n02748_a);
    }

    public List<N02749_b> Pl() {
        if (this.ayH.size() > 1) {
            int n;
            N02749_b n02749_b = this.ayH.get(0);
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            int n2 = this.ayH.size();
            for (n = 1; n < n2; ++n) {
                N02749_b n02749_b2 = this.ayH.get(n);
                if (n02749_b.Po() == n02749_b2.ayK && n02749_b.Pp() == n02749_b2.start) {
                    n02749_b.size += n02749_b2.size;
                    arrayList.add(n);
                    continue;
                }
                n02749_b = n02749_b2;
            }
            for (n = arrayList.size() - 1; n > -1; --n) {
                n2 = (Integer)arrayList.get(n);
                this.ayH.remove(n2);
            }
        }
        return this.ayH;
    }

    public int Pm() {
        return this.ayI;
    }

    public static class N02749_b {
        public int start;
        public int ayK;
        public int size;

        public N02749_b(int n, int n2, int n3) {
            this.start = n;
            this.ayK = n2;
            this.size = n3;
        }

        public int Po() {
            return this.ayK + (this.size >>> 2);
        }

        public int Pp() {
            return this.start + this.size;
        }
    }

    public static class N02748_a {
        public int start;
        public int size;

        public N02748_a(int n, int n2) {
            this.start = n;
            this.size = n2;
        }

        public int Pn() {
            return this.start + this.size;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof N02748_a)) {
                return false;
            }
            N02748_a n02748_a = (N02748_a)object;
            return this.start == n02748_a.start && this.size == n02748_a.size;
        }

        public int hashCode() {
            return Objects.hash(this.start);
        }
    }
}

