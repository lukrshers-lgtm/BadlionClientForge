/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C04096_ajF;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06500_O;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07015_bv;
import net.badlion.clientcommon.util.Pair;

public class C04092_ajB
extends C04096_ajF {
    public C04092_ajB() {
        super("HOTM Stats", "hotmdata", new String[0]);
    }

    @Override
    public void a(List<C02555_Xm> list, Pair<String, UUID> pair, C03119_aIS c03119_aIS) {
        C03119_aIS.N04119_q n04119_q = c03119_aIS.miningStats;
        list.add(this.a("HOTM", n04119_q.heartOfTheMountain));
        list.add(C06942_ab.bBb());
        if (n04119_q.treePerks != null) {
            list.add(this.r(n04119_q.treePerks));
        }
        list.add(this.D(C01883_LC.b("Nucleus Runs Completed: ", new Object[0]), "" + n04119_q.nucleusRuns));
        list.add(this.D(C01883_LC.b("Mithril Powder: ", new Object[0]), this.F(n04119_q.mithrilPowder) + "/" + this.F(n04119_q.totalMithrilPowder)));
        list.add(this.D(C01883_LC.b("Gemstone Powder: ", new Object[0]), this.F(n04119_q.gemstonePowder) + "/" + this.F(n04119_q.totalGemstonePowder)));
        list.add(this.D(C01883_LC.b("Glacite Powder: ", new Object[0]), this.F(n04119_q.glacitePowder) + "/" + this.F(n04119_q.totalGlacitePowder)));
    }

    private C02555_Xm r(Map<String, Object> map) {
        C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("Unlocked Perks:{0}", "\n\n"), C04096_ajF.bjf);
        if (!map.isEmpty()) {
            int n = 0;
            for (C06500_O.N07977_c n07977_c : C06500_O.N07977_c.values()) {
                Object object = map.get(n07977_c.getId());
                if (object == null) continue;
                String string = n07977_c.getName();
                C02555_Xm c02555_Xm2 = C06942_ab.a(string + ": ", C04096_ajF.bjf);
                if (object instanceof Boolean) {
                    boolean bl = (Boolean)object;
                    c02555_Xm = C06942_ab.a(c02555_Xm, c02555_Xm2, C06942_ab.a((bl ? C01883_LC.b("Enabled", new Object[0]) : C01883_LC.b("Disabled", new Object[0])) + "\n", C04096_ajF.bjg));
                } else if (object instanceof Double) {
                    double d2 = (Double)object;
                    c02555_Xm = C06942_ab.a(c02555_Xm, c02555_Xm2, C06942_ab.a(C07015_bv.aJ((int)d2) + "\n", C04096_ajF.bjg));
                }
                if (n++ < 16) {
                    continue;
                }
                break;
            }
        } else {
            c02555_Xm = C06942_ab.a(c02555_Xm, C06942_ab.a(C01883_LC.b("No Perks Unlocked.", new Object[0]), C02489_WZ.RED));
        }
        return this.a(C01883_LC.b("Tree Perks ", new Object[0]), C01883_LC.b("(Hover)", new Object[0]), c02555_Xm);
    }
}

