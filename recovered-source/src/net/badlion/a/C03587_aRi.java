/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.badlion.a.C03584_aRf;
import net.badlion.a.C03586_aRh;

public class C03587_aRi {
    public String name;
    public double ceK = 0.0;
    public final boolean cZe;
    public final Map<C03586_aRh, List<N04641_a>> cZf = new HashMap<C03586_aRh, List<N04641_a>>();
    private final transient C03584_aRf cZg;

    public C03587_aRi(String string, boolean bl, C03584_aRf c03584_aRf) {
        this.name = string;
        this.cZe = bl;
        this.cZg = c03584_aRf;
    }

    public void a(double d2, C03586_aRh c03586_aRh2, int n, String string) {
        this.ceK += d2;
        if (this.cZg.bJW() && d2 != 0.0) {
            N04641_a n04641_a = new N04641_a(n, string, d2, c03586_aRh2);
            List list = this.cZf.computeIfAbsent(c03586_aRh2, c03586_aRh -> new ArrayList());
            list.add(n04641_a);
        }
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof C03587_aRi)) {
            return false;
        }
        C03587_aRi c03587_aRi = (C03587_aRi)object;
        return Double.compare(this.ceK, c03587_aRi.ceK) == 0 && this.cZe == c03587_aRi.cZe && Objects.equals(this.name, c03587_aRi.name) && Objects.equals(this.cZf, c03587_aRi.cZf) && Objects.equals(this.cZg, c03587_aRi.cZg);
    }

    public int hashCode() {
        return Objects.hash(this.name, this.ceK, this.cZe, this.cZf, this.cZg);
    }

    public static class N04641_a {
        public final int count;
        public final String cZh;
        public final double cZi;
        public final C03586_aRh cZj;

        public N04641_a(int n, String string, double d2, C03586_aRh c03586_aRh) {
            this.count = n;
            this.cZh = string;
            this.cZi = d2;
            this.cZj = c03586_aRh;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof N04641_a)) {
                return false;
            }
            N04641_a n04641_a = (N04641_a)object;
            return this.count == n04641_a.count && Double.compare(this.cZi, n04641_a.cZi) == 0 && Objects.equals(this.cZh, n04641_a.cZh) && this.cZj == n04641_a.cZj;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.count, this.cZh, this.cZi, this.cZj});
        }
    }
}

