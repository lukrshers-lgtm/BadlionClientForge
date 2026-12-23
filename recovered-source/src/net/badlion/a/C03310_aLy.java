/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03230_aKX;
import net.badlion.a.C03260_aLA;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;

public class C03310_aLy {
    public static final C03354_aMp<C03310_aLy> cNy = (string, n04384_a) -> {
        if ("<skip>".equals(string)) {
            return cNA;
        }
        if ("<default>".equals(string)) {
            return cNB;
        }
        ArrayList<C02474_WK> arrayList = new ArrayList<C02474_WK>();
        for (String string2 : C03355_aMq.a(C03355_aMq.cQs).parse(string, n04384_a)) {
            if (string2.startsWith("./") || string2.startsWith("../")) {
                arrayList.add(C03341_aMc.ak("minecraft/optifine/" + n04384_a.bGq(), string2 + (string2.endsWith(".png") ? "" : ".png")));
                continue;
            }
            if (string2.contains("-")) {
                String[] stringArray = string2.split("-");
                int n = Integer.parseInt(stringArray[0]);
                int n2 = Integer.parseInt(stringArray[1]);
                for (int i = n; i <= n2; ++i) {
                    arrayList.add(C03341_aMc.ak("minecraft/optifine/" + n04384_a.bGq(), "./" + i + ".png"));
                }
                continue;
            }
            if (string2.endsWith(".png")) {
                arrayList.add(string2.contains("/") ? C03341_aMc.ak("minecraft", string2) : C03341_aMc.ak("minecraft/optifine/" + n04384_a.bGq(), "./" + string2));
                continue;
            }
            if (string2.contains("/")) {
                arrayList.add(C03341_aMc.ak("minecraft", string2 + ".png"));
                continue;
            }
            arrayList.add(C03341_aMc.ak("minecraft/optifine/" + n04384_a.bGq(), "./" + string2 + ".png"));
        }
        return new C03310_aLy(arrayList);
    };
    public static final C03310_aLy cNA = new C03310_aLy(null);
    public static final C03310_aLy cNB = new C03310_aLy(null);
    private final List<C02474_WK> cMr;

    public C03310_aLy(List<C02474_WK> list) {
        this.cMr = list;
    }

    public List<C02474_WK> bFb() {
        return this.cMr;
    }

    public boolean b(C03230_aKX c03230_aKX) {
        C03260_aLA c03260_aLA = c03230_aKX.cMF.get();
        if (c03260_aLA == null) {
            return false;
        }
        if (c03260_aLA.isOverlay() && this.bFz()) {
            return false;
        }
        if (this.bFz() || this.bFy()) {
            return true;
        }
        if (this.cMr == null || this.cMr.isEmpty()) {
            return false;
        }
        switch (c03260_aLA) {
            case CTM: 
            case OVERLAY_CTM: {
                return this.cMr.size() >= 47;
            }
            case CTM_COMPACT: {
                return this.cMr.size() >= 5;
            }
            case HORIZONTAL: 
            case VERTICAL: {
                return this.cMr.size() >= 4;
            }
            case HORIZONTAL_AND_VERTICAL: 
            case VERTICAL_AND_HORIZONTAL: {
                return this.cMr.size() >= 7;
            }
            case TOP: 
            case FIXED: 
            case OVERLAY_FIXED: {
                return this.cMr.size() >= 1;
            }
            case RANDOM: 
            case OVERLAY_RANDOM: {
                return c03230_aKX.cMX.get() == null || this.cMr.size() == c03230_aKX.cMX.get().size();
            }
            case REPEAT: 
            case OVERLAY_REPEAT: {
                Integer n = c03230_aKX.cNa.get();
                Integer n2 = c03230_aKX.cNb.get();
                if (n == null || n2 == null) {
                    return false;
                }
                return this.cMr.size() == n * n2;
            }
            case OVERLAY: {
                return this.cMr.size() >= 17;
            }
        }
        return true;
    }

    public boolean bFy() {
        return this == cNA;
    }

    public boolean bFz() {
        return this == cNB;
    }

    public String toString() {
        return this.bFz() ? "<default>" : (this.bFy() ? "<skip>" : (this.cMr == null || this.cMr.isEmpty() ? "[]" : Arrays.toString(this.cMr.toArray())));
    }
}

