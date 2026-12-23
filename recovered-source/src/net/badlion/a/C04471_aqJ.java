/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;

public class C04471_aqJ {
    private static final Integer[] bPR = new Integer[]{10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34};
    private static final Pattern bPS = Pattern.compile("(?:\\w+: [a-zA-Z]+ \\(\\d+\\))|(?:\\w+ \\(\\d+\\))");
    private final Map<Integer, N05670_a> bPT = new HashMap<Integer, N05670_a>();

    public void aw(List<C02444_Vh> list) {
        int n;
        C02444_Vh c02444_Vh;
        this.bPT.clear();
        Integer[] integerArray = bPR;
        int n2 = integerArray.length;
        for (int i = 0; i < n2 && (c02444_Vh = list.get(n = integerArray[i].intValue())) != null && c02444_Vh.kC().aae(); ++i) {
            List<String> list2 = c02444_Vh.dB(false);
            boolean bl = true;
            int n3 = 0;
            for (String string : list2) {
                String string2 = C02489_WZ.stripColorCodesIncludingInvalid(string);
                if (string2.startsWith("Requires") || string2.startsWith("\u2717 ") || string2.startsWith("Complete previous floor first!")) {
                    bl = false;
                    continue;
                }
                if (!bPS.matcher(string2.trim()).matches()) continue;
                ++n3;
            }
            this.bPT.put(n, new N05670_a(bl, n3));
        }
    }

    public void aqW() {
        this.bPT.clear();
    }

    public N05670_a gE(int n) {
        return this.bPT.get(n);
    }

    public static class N05670_a {
        private final boolean bPU;
        private final int bPV;

        public N05670_a(boolean bl, int n) {
            this.bPU = bl;
            this.bPV = n;
        }

        public boolean aXh() {
            return this.bPU;
        }

        public int aXi() {
            return this.bPV;
        }
    }
}

