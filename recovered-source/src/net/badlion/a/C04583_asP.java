/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Collectors;
import net.badlion.a.C02439_Vc;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.NotNull;

public class C04583_asP {
    public static N05819_b b(C02444_Vh c02444_Vh, int n) {
        int n2 = c02444_Vh.kC().k(c02444_Vh);
        if (n2 <= 0) {
            return new N05819_b();
        }
        N05819_b n05819_b = new N05819_b();
        for (int i = 0; i < n2 / 4; ++i) {
            for (float f2 = 1.7f; f2 < 2.3f; f2 += 0.1f) {
                int n3 = Math.round((float)(1 + n) + (float)i * f2);
                List<N05818_a> list = C04583_asP.b(n3, c02444_Vh);
                C04583_asP.a(list, n3, 1.0f / (float)list.size(), n05819_b);
            }
        }
        return n05819_b;
    }

    private static void a(List<N05818_a> list, int n, float f2, N05819_b n05819_b) {
        if (list.isEmpty()) {
            return;
        }
        for (N05818_a n05818_a : list) {
            List<N05818_a> list2 = list.stream().filter(n05818_a2 -> n05818_a2 != n05818_a).filter(n05818_a2 -> n05818_a.bXP.a(((N05818_a)n05818_a2).bXP)).collect(Collectors.toList());
            n05819_b.a(n05818_a, f2);
            C04583_asP.a(list2, n / 2, f2 / 50.0f, n05819_b);
        }
    }

    private static List<N05818_a> b(int n, C02444_Vh c02444_Vh) {
        return C05125_db.minecraft.a(n, c02444_Vh, false);
    }

    public static class N05819_b {
        private final HashMap<N05818_a, Float> bXQ = new HashMap();

        public void a(N05818_a n05818_a2, float f2) {
            this.bXQ.compute(n05818_a2, (n05818_a, f3) -> Float.valueOf(f3 == null ? f2 : f3.floatValue() + f2));
        }

        public SortedMap<N05818_a, Float> bbq() {
            return new TreeMap<N05818_a, Float>(this.bXQ);
        }
    }

    public static class N05818_a
    implements Comparable<N05818_a> {
        private final C02439_Vc bXP;
        private final int level;

        public N05818_a(C02439_Vc c02439_Vc, int n) {
            this.bXP = c02439_Vc;
            this.level = n;
        }

        public C02439_Vc bbp() {
            return this.bXP;
        }

        public int getLevel() {
            return this.level;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            N05818_a n05818_a = (N05818_a)object;
            return this.level == n05818_a.level && this.bXP.ZY() == n05818_a.bXP.ZY();
        }

        public int hashCode() {
            return Objects.hash(this.bXP.ZY(), this.level);
        }

        public int a(@NotNull N05818_a n05818_a) {
            int n = Integer.compare(this.bXP.ZY(), n05818_a.bXP.ZY());
            if (n != 0) {
                return n;
            }
            return Integer.compare(this.level, n05818_a.level);
        }

        @Override
        public /* synthetic */ int compareTo(@NotNull Object object) {
            return this.a((N05818_a)object);
        }
    }
}

