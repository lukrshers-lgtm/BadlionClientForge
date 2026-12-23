/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;

@C02744_aBO
public class C05140_dq {
    private String serverId = null;
    private String gamemode = null;

    public C05140_dq() {
        C02515_Wz c02515_Wz;
        List<String> list;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null && !(list = (c02515_Wz = c02374_UQ.Zc()).agk()).isEmpty() && list.contains("www.hypixel.net")) {
            String string;
            C02555_Xm c02555_Xm = C05125_db.minecraft.UU().afw().afB();
            String string2 = string = c02555_Xm == null ? "" : c02555_Xm.ajp();
            if (string.contains("You are playing on MC.HYPIXEL.NET")) {
                this.serverId = "HYPIXEL";
                this.gamemode = "UNKNOWN";
                C02514_Wy c02514_Wy = c02515_Wz.dr(1);
                if (c02514_Wy != null) {
                    this.gamemode = C02489_WZ.getTextWithoutFormattingCodes(c02514_Wy.getDisplayName());
                }
            }
        }
    }
}

