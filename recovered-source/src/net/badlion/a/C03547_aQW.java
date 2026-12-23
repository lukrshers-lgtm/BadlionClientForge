/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03542_aQR;
import net.badlion.a.C03544_aQT;
import net.badlion.a.C03581_aRc;
import net.badlion.a.C03584_aRf;
import net.badlion.a.C03586_aRh;
import net.badlion.a.C03587_aRi;
import net.badlion.a.C03590_aRl;
import net.badlion.a.C03594_aRp;
import net.badlion.a.C03600_aRv;

public class C03547_aQW {
    private final C03542_aQR cXR;
    private final C03544_aQT cXK;

    public C03547_aQW(C03542_aQR c03542_aQR) {
        this.cXR = c03542_aQR;
        this.cXK = c03542_aQR.bJR();
    }

    public C03587_aRi a(C03594_aRp c03594_aRp, C03584_aRf c03584_aRf) {
        C03587_aRi c03587_aRi = new C03587_aRi(c03594_aRp.cZZ, C03581_aRc.cYQ.contains(c03594_aRp.cZZ), c03584_aRf);
        this.a(c03594_aRp, c03587_aRi);
        if (c03594_aRp.heldItem != null) {
            c03587_aRi.a(this.cXK.getPrice(c03594_aRp.heldItem) * 1.0, C03586_aRh.PET_HELD_ITEM, 1, c03594_aRp.heldItem);
        }
        double d2 = c03594_aRp.bBQ * 1000000;
        double d3 = c03594_aRp.bBN - d2;
        if (c03594_aRp.bBQ > 0 && !C03581_aRc.cYR.contains(c03594_aRp.cZZ) && d3 >= c03594_aRp.dab) {
            double d4 = c03587_aRi.ceK * 0.65;
            double d5 = c03594_aRp.level == 100 ? Math.max(d4, c03587_aRi.ceK - 5000000.0) : Math.max(d4, c03587_aRi.ceK - 2500000.0);
            c03587_aRi.a(d5 - c03587_aRi.ceK, C03586_aRh.PET_CANDY, 1, "");
        }
        return c03587_aRi;
    }

    private void a(C03594_aRp c03594_aRp, C03587_aRi c03587_aRi) {
        C03590_aRl c03590_aRl = c03594_aRp.daa;
        if ("PET_ITEM_TIER_BOOST".equals(c03594_aRp.heldItem)) {
            c03590_aRl = c03590_aRl.commoner();
        }
        C03600_aRv<String, Double> c03600_aRv = this.at("LVL_1_" + c03590_aRl.name() + "_" + c03594_aRp.cZZ, c03594_aRp.skin);
        C03600_aRv<String, Double> c03600_aRv2 = this.at("LVL_100_" + c03590_aRl.name() + "_" + c03594_aRp.cZZ, c03594_aRp.skin);
        C03600_aRv<String, Double> c03600_aRv3 = this.at("LVL_200_" + c03590_aRl.name() + "_" + c03594_aRp.cZZ, c03594_aRp.skin);
        double d2 = c03600_aRv.getB();
        double d3 = c03600_aRv2.getB();
        double d4 = c03600_aRv3.getB();
        if (c03594_aRp.level >= 200) {
            c03587_aRi.a(d4, C03586_aRh.PET_BASE, 1, c03600_aRv3.getA());
            return;
        }
        if (c03594_aRp.level >= 100) {
            double d5 = (d4 - d3) / 100.0;
            c03587_aRi.a(d3 + d5 * (double)(c03594_aRp.level - 100), C03586_aRh.PET_BASE, 1, c03600_aRv2.getA());
            return;
        }
        double d6 = (d3 - d2) / c03594_aRp.dab;
        c03587_aRi.a(d2 + d6 * c03594_aRp.bBN, C03586_aRh.PET_BASE, 1, c03600_aRv.getA());
    }

    private C03600_aRv<String, Double> at(String string, String string2) {
        String string3;
        double d2;
        double d3 = this.cXK.getPrice(string);
        if (string2 != null && (d2 = this.cXK.getPrice(string3 = string + "_SKINNED_" + string2)) > d3) {
            return C03600_aRv.e(string3, d2);
        }
        return C03600_aRv.e(string, d3);
    }
}

