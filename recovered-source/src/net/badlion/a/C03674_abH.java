/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;

final class C03674_abH
implements C02555_Xm.N03443_c {
    C03674_abH() {
    }

    @Override
    public C02555_Xm.N03444_d a(C02555_Xm.N03441_a n03441_a) {
        String string = n03441_a.text;
        C02564_Xv c02564_Xv = n03441_a.aNZ;
        if (c02564_Xv != null && c02564_Xv.getColor() == C02489_WZ.DARK_GRAY.getColor() && string.contains("[NPC]")) {
            return C02555_Xm.N03444_d.aOb;
        }
        return C02555_Xm.N03444_d.aOc;
    }
}

