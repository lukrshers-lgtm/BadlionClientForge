/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05649_nV;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;

public class C05651_nX
extends C06223_yM {
    private final C04364_aoI Hw;
    private N07026_a[] HM;

    public C05651_nX(C04364_aoI c04364_aoI) {
        this.Hw = c04364_aoI;
        Object t = ((C06309_zt)new C06309_zt().bT("sim-crafting-main-container")).d(new C06310_zu[]{new C01324_Aa(false, "sim", C02489_WZ.getTextWithoutFormattingCodes(c04364_aoI.BB().getDisplayName()), new C06310_zu[0]), ((C01325_Ab)new C01325_Ab().bT("sim-crafting-content-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sim-crafting-grid")).l(this.to()), ((C06310_zu)new C01328_Ae(C05272_gP.xs).bx(true)).bT("sim-crafting-arrow"), ((C01325_Ab)new C01325_Ab().bT("sim-crafting-result")).d(new C06310_zu[]{new C05649_nV(this, this.Hw)}), this.tn()})});
        this.aG(true);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private C06309_zt tn() {
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("sim-center-menu-bottom-container");
        if (this.Hw.aSd() != null && !this.Hw.aSd().isEmpty()) {
            c06309_zt.y((C06310_zu<?>)new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + this.Hw.aSd()).bT("sim-center-menu-bottom-container-label"));
        }
        double d2 = 0.0;
        double d3 = 0.0;
        int n = 0;
        for (N07026_a n07026_a : this.HM) {
            if (n07026_a == null) continue;
            C06431_C.N07862_a n07862_a = C04083_ait.bhy.aGl().get(n07026_a.sW().getInternalName());
            if (n07862_a == null) {
                ++n;
                continue;
            }
            d2 += n07862_a.cleanAverage * (double)n07026_a.getSize();
            d3 += n07862_a.average * (double)n07026_a.getSize();
        }
        if (d2 > 0.0) {
            c06309_zt.y((C06310_zu<?>)new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Total Clean Avg: {0}", C06431_C.format(d2))).bT("sim-center-menu-bottom-container-label"));
        }
        if (d3 > 0.0) {
            c06309_zt.y((C06310_zu<?>)new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Total Avg: {0}", C06431_C.format(d3))).bT("sim-center-menu-bottom-container-label"));
        }
        if (n > 0) {
            c06309_zt.y((C06310_zu<?>)new C01331_Ah((Object)((Object)C02489_WZ.RED) + C01883_LC.b("No prices found for {0} items.", n)).bT("sim-center-menu-bottom-container-label"));
        }
        return c06309_zt;
    }

    private Collection<C06310_zu<?>> to() {
        ArrayList arrayList = new ArrayList();
        for (N07026_a n07026_a : this.HM = this.tp()) {
            Object t = new C01325_Ab().bT("sim-crafting-grid-slot");
            arrayList.add((C06310_zu<?>)t);
            if (n07026_a == null || n07026_a.sW() == null) {
                ((C06310_zu)t).bT("sim-crafting-grid-slot-outline");
                continue;
            }
            ((C06310_zu)t).y((C06310_zu<?>)new C05649_nV(this, n07026_a.sW(), n07026_a.getSize()).bT("sim-crafting-item"));
        }
        return arrayList;
    }

    private N07026_a[] tp() {
        String[] stringArray = new String[]{"1", "2", "3"};
        String[] stringArray2 = new String[]{"A", "B", "C"};
        N07026_a[] n07026_aArray = new N07026_a[9];
        for (int i = 0; i < 9; ++i) {
            C04364_aoI c04364_aoI;
            String string;
            String string2 = stringArray2[i / 3] + stringArray[i % 3];
            int n = 1;
            String string3 = string = this.Hw.aRV().has(string2) ? this.Hw.aRV().get(string2).getAsString() : null;
            if (string == null) continue;
            String[] stringArray3 = string.split(":");
            if (stringArray3.length == 2) {
                try {
                    n = Integer.parseInt(stringArray3[1]);
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
                string = stringArray3[0];
            }
            if ((c04364_aoI = C04083_ait.bhy.aFL().get(string)) == null) continue;
            n07026_aArray[i] = new N07026_a(c04364_aoI, n);
        }
        return n07026_aArray;
    }

    @Override
    public void render() {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().isEnabled() && C05125_db.getInstance().fr().is1_8()) {
            C05125_db.iW.s(0.0f, 0.0f, -100.0f);
            C05265_gI.a(0.0f, 0.0f, (float)C05125_db.minecraft.UI(), (float)C05125_db.minecraft.UJ(), this.TW.HJ());
            C05125_db.iW.s(0.0f, 0.0f, 100.0f);
        }
        super.render();
    }

    public C04364_aoI sW() {
        return this.Hw;
    }

    public static class N07026_a {
        private final C04364_aoI Hw;
        private final int size;

        public N07026_a(C04364_aoI c04364_aoI, int n) {
            this.Hw = c04364_aoI;
            this.size = n;
        }

        public C04364_aoI sW() {
            return this.Hw;
        }

        public int getSize() {
            return this.size;
        }
    }
}

