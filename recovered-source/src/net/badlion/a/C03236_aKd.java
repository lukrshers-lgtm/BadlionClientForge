/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03241_aKi;

public class C03236_aKd<T extends C03241_aKi<?, ?>> {
    private final List<N04263_a<T>> nodes = new ArrayList<N04263_a<T>>();

    public void d(C03236_aKd<T> c03236_aKd) {
        this.nodes.add(new N04263_a<C03236_aKd<T>>(c03236_aKd));
    }

    public void a(T t) {
        this.nodes.add(new N04263_a<T>(t));
    }

    public void a(N04263_a<T> n04263_a) {
        this.nodes.add(n04263_a);
    }

    public List<N04263_a<T>> bDN() {
        return this.nodes;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (N04263_a<T> n04263_a : this.nodes) {
            if (n04263_a.bDO() == N04264_b.GROUP) {
                stringBuilder.append("(").append(n04263_a.bDP().toString()).append(")");
            } else {
                stringBuilder.append(n04263_a.bDQ().getValue());
            }
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }

    @C02744_aBO
    public static enum N04264_b {
        GROUP,
        TOKEN;

    }

    public static class N04263_a<T extends C03241_aKi<?, ?>> {
        private N04264_b cKo;
        private C03236_aKd<T> cKp = null;
        private T cKq = null;

        public N04263_a(C03236_aKd<T> c03236_aKd) {
            this.cKp = c03236_aKd;
            this.cKo = N04264_b.GROUP;
        }

        public N04263_a(T t) {
            this.cKq = t;
            this.cKo = N04264_b.TOKEN;
        }

        public N04264_b bDO() {
            return this.cKo;
        }

        public C03236_aKd<T> bDP() {
            return this.cKp;
        }

        public T bDQ() {
            return this.cKq;
        }

        public String toString() {
            if (this.cKo == N04264_b.GROUP) {
                return this.cKp.toString();
            }
            return this.cKq.toString();
        }
    }
}

