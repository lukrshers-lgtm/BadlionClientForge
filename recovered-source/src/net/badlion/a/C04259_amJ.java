/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04256_amG;
import net.badlion.a.C04260_amK;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;

public class C04259_amJ {
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.enableVisitorCopperValues.getValue();
    }

    public void a(C04256_amG.N05410_a n05410_a, List<String> list) {
        int n = n05410_a.aNI();
        for (int i = 0; i < list.size(); ++i) {
            String string = list.get(i);
            String string2 = C02489_WZ.getTextWithoutFormattingCodes(string).trim();
            for (C04260_amK c04260_amK : n05410_a.aNJ()) {
                if (!string2.contains(c04260_amK.getName())) continue;
                list.set(i, string + " " + this.N(n));
            }
            if (string2.contains("Garden Experience")) {
                list.set(i, string + " " + this.M((float)n / (float)n05410_a.aNK()));
            }
            if (!string2.contains("Copper")) continue;
            list.set(i, string + " " + this.M((float)n / (float)n05410_a.aNL()));
        }
    }

    private String M(double d2) {
        return (Object)((Object)C02489_WZ.GRAY) + "(" + (Object)((Object)C02489_WZ.GOLD) + C06431_C.g(d2, 1) + (Object)((Object)C02489_WZ.GRAY) + " per)";
    }

    private String N(double d2) {
        return (Object)((Object)C02489_WZ.GRAY) + "(" + (Object)((Object)C02489_WZ.GOLD) + C06431_C.g(d2, 1) + (Object)((Object)C02489_WZ.GRAY) + ")";
    }
}

