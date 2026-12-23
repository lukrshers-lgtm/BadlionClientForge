/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02525_XI;
import net.badlion.a.C04596_asc;

public class C04595_asb {
    private final List<N05834_b> nodes;

    public C04595_asb(N05833_a[][] n05833_aArray) {
        int n = n05833_aArray.length;
        int n2 = n05833_aArray[0].length;
        int n3 = n2 / 2;
        N05834_b n05834_b = null;
        ArrayList<N05834_b> arrayList = new ArrayList<N05834_b>();
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n2; ++j) {
                if (n05833_aArray[i][j].value() != 0) continue;
                boolean bl = i == 0 && j == n3;
                N05834_b n05834_b2 = new N05834_b(i, j, bl, n05833_aArray[i][j].bac(), null);
                if (i == n - 1 && j == n3) {
                    n05834_b = n05834_b2;
                }
                arrayList.add(n05834_b2);
            }
        }
        for (N05834_b n05834_b3 : arrayList) {
            for (N05834_b n05834_b2 : arrayList) {
                if (!n05834_b3.a(n05834_b2)) continue;
                n05834_b3.bae().add(n05834_b2);
            }
        }
        this.nodes = this.a(n05834_b, arrayList, new ArrayList<N05834_b>());
    }

    private List<N05834_b> a(N05834_b n05834_b, List<N05834_b> list, List<N05834_b> list2) {
        if (list.isEmpty()) {
            return null;
        }
        list.remove(n05834_b);
        list2.add(n05834_b);
        for (N05834_b n05834_b2 : n05834_b.bae()) {
            if (list2.contains(n05834_b2)) continue;
            if (list.size() == 1 && list.get(0).bad()) {
                list2.add(list.get(0));
                return list2;
            }
            ArrayList<N05834_b> arrayList = new ArrayList<N05834_b>(list);
            ArrayList<N05834_b> arrayList2 = new ArrayList<N05834_b>(list2);
            List<N05834_b> list3 = this.a(n05834_b2, arrayList, arrayList2);
            if (list3 == null) continue;
            return list3;
        }
        return null;
    }

    public List<N05834_b> bab() {
        return this.nodes;
    }

    public static class N05834_b {
        private final int x;
        private final int y;
        private final boolean bVN;
        private final List<N05834_b> bVO = new ArrayList<N05834_b>();
        private final C02525_XI kZ;

        private N05834_b(int n, int n2, boolean bl, C02525_XI c02525_XI) {
            this.x = n;
            this.y = n2;
            this.bVN = bl;
            this.kZ = c02525_XI;
        }

        public boolean a(N05834_b n05834_b) {
            return Math.abs(this.x - n05834_b.x) == 1 && Math.abs(this.y - n05834_b.y) == 0 || Math.abs(this.x - n05834_b.x) == 0 && Math.abs(this.y - n05834_b.y) == 1;
        }

        public boolean bad() {
            return this.bVN;
        }

        public List<N05834_b> bae() {
            return this.bVO;
        }

        public C02525_XI baf() {
            return this.kZ;
        }

        /* synthetic */ N05834_b(int n, int n2, boolean bl, C02525_XI c02525_XI, C04596_asc c04596_asc) {
            this(n, n2, bl, c02525_XI);
        }
    }

    public static class N05833_a {
        private final int value;
        private final C02525_XI bVM;

        public N05833_a(int n, C02525_XI c02525_XI) {
            this.value = n;
            this.bVM = c02525_XI;
        }

        public int value() {
            return this.value;
        }

        public C02525_XI bac() {
            return this.bVM;
        }
    }
}

