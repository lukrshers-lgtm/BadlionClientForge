/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02537_XU;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02604_Yi;
import net.badlion.a.C03795_adW;
import net.badlion.a.C03867_aep;
import net.badlion.a.C05125_db;

public class C03866_aeo {
    private final Map<C03795_adW, N04971_a> map = new HashMap<C03795_adW, N04971_a>();
    private final C02599_Yd qA = C05125_db.minecraft.kA();

    private N04971_a b(C03795_adW c03795_adW) {
        return this.map.computeIfAbsent(c03795_adW, c03795_adW2 -> new N04971_a(c03795_adW, null));
    }

    public N04971_a bj(int n, int n2) {
        return this.b(new C03795_adW(n, n2));
    }

    public C02537_XU anj() {
        return this.qA.anj();
    }

    public C02599_Yd kA() {
        return this.qA;
    }

    public class N04971_a {
        private final C03795_adW aXA;
        private C02604_Yi aYA;

        private N04971_a(C03795_adW c03795_adW) {
            this.aXA = c03795_adW;
        }

        public List<N04971_a> eB(int n) {
            ArrayList<N04971_a> arrayList = new ArrayList<N04971_a>();
            for (int i = -n; i <= n; ++i) {
                for (int j = -n; j <= n; ++j) {
                    arrayList.add(C03866_aeo.this.bj(j + this.aXA.auU(), i + this.aXA.auV()));
                }
            }
            return arrayList;
        }

        public int auN() {
            return this.aXA.auU();
        }

        public int auO() {
            return this.aXA.auV();
        }

        public C02604_Yi ava() {
            return this.aYA;
        }

        public void a(C02604_Yi c02604_Yi) {
            this.aYA = c02604_Yi;
        }

        /* synthetic */ N04971_a(C03795_adW c03795_adW, C03867_aep c03867_aep) {
            this(c03795_adW);
        }
    }
}

