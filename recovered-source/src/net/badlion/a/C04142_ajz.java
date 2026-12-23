/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C04096_ajF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.Pair;

public class C04142_ajz
extends C04096_ajF {
    public C04142_ajz() {
        super("Catacombs Stats", "catacombs", new String[]{"cata"});
    }

    @Override
    public void a(List<C02555_Xm> list, Pair<String, UUID> pair, C03119_aIS c03119_aIS) {
        C03119_aIS.N04111_i n04111_i = c03119_aIS.dungeonStats;
        list.add(this.a(C01883_LC.b("Catacombs", new Object[0]), c03119_aIS.playerSkills.catacombs));
        list.add(this.D(C01883_LC.b("Secrets Found: ", new Object[0]), C01883_LC.b("" + n04111_i.totalSecrets, new Object[0])));
        list.add(C06942_ab.bBb());
        C03119_aIS.N04110_h n04110_h = n04111_i.archer;
        C03119_aIS.N04110_h n04110_h2 = n04111_i.berserk;
        C03119_aIS.N04110_h n04110_h3 = n04111_i.healer;
        C03119_aIS.N04110_h n04110_h4 = n04111_i.mage;
        C03119_aIS.N04110_h n04110_h5 = n04111_i.tank;
        double d2 = (double)(n04110_h.level + n04110_h2.level + n04110_h3.level + n04110_h4.level + n04110_h5.level) / 5.0;
        list.add(this.D(C01883_LC.b("Class Average Level: ", new Object[0]), C01883_LC.b("" + d2, new Object[0])));
        list.add(this.a("Archer", n04110_h));
        list.add(this.a("Berserk", n04110_h2));
        list.add(this.a("Healer", n04110_h3));
        list.add(this.a("Mage", n04110_h4));
        list.add(this.a("Tank", n04110_h5));
        list.add(C06942_ab.bBb());
        list.add(this.a(n04111_i));
        for (N05280_a n05280_a : N05280_a.values()) {
            list.add(this.a(n04111_i, n05280_a));
        }
    }

    private C02555_Xm a(C03119_aIS.N04111_i n04111_i) {
        return this.a(C01883_LC.b("Total Runs: ", new Object[0]), "" + n04111_i.totalRuns, C06942_ab.b(C06942_ab.a(C01883_LC.b("Runs Count Per Floor: {0}", "\n\n"), C04096_ajF.bjf), this.D(C01883_LC.b("Floor {0}: ", 1), n04111_i.bonzoKills + "\n"), this.D(C01883_LC.b("Floor {0}: ", 2), n04111_i.scarfKills + "\n"), this.D(C01883_LC.b("Floor {0}: ", 3), n04111_i.professorKills + "\n"), this.D(C01883_LC.b("Floor {0}: ", 4), n04111_i.thornKills + "\n"), this.D(C01883_LC.b("Floor {0}: ", 5), n04111_i.lividKills + "\n"), this.D(C01883_LC.b("Floor {0}: ", 6), n04111_i.sadanKills + "\n"), this.D(C01883_LC.b("Floor {0}: ", 7), n04111_i.necronKills + "\n"), this.D(C01883_LC.b("Floor {0}: ", "M1"), n04111_i.bonzoMKills + "\n"), this.D(C01883_LC.b("Floor {0}: ", "M2"), n04111_i.scarfMKills + "\n"), this.D(C01883_LC.b("Floor {0}: ", "M3"), n04111_i.professorMKills + "\n"), this.D(C01883_LC.b("Floor {0}: ", "M4"), n04111_i.thornMKills + "\n"), this.D(C01883_LC.b("Floor {0}: ", "M5"), n04111_i.lividMKills + "\n"), this.D(C01883_LC.b("Floor {0}: ", "M6"), n04111_i.sadanMKills + "\n"), this.D(C01883_LC.b("Floor {0}: ", "M7"), n04111_i.necronMKills + "")));
    }

    private C02555_Xm a(C03119_aIS.N04111_i n04111_i, N05280_a n05280_a) {
        C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("Best {0} Times: {1}", n05280_a.getName(), "\n\n"), C04096_ajF.bjf);
        for (int i = 0; i < n04111_i.floorStats.length; ++i) {
            C03119_aIS.N04112_j n04112_j = n04111_i.floorStats[i];
            int n = i + 1;
            String string = i > 6 ? "M" + (n - 7) : "" + n;
            String string2 = "";
            switch (n05280_a) {
                case REGULAR: {
                    string2 = n04112_j.bestTime == 0 ? "N/A" : this.fe(n04112_j.bestTime);
                    break;
                }
                case S: {
                    string2 = n04112_j.bestSTime == 0 ? "N/A" : this.fe(n04112_j.bestSTime);
                    break;
                }
                case SS: {
                    string2 = n04112_j.bestSSTime == 0 ? "N/A" : this.fe(n04112_j.bestSSTime);
                }
            }
            c02555_Xm = C06942_ab.a(c02555_Xm, this.D(C01883_LC.b("Floor {0}: ", string), string2));
            if (i == n04111_i.floorStats.length - 1) continue;
            c02555_Xm = C06942_ab.a(c02555_Xm, C06942_ab.mp("\n"));
        }
        return this.a(C01883_LC.b("Best {0} Times", n05280_a.getName()), C01883_LC.b(" (Hover)", new Object[0]), c02555_Xm);
    }

    private C02555_Xm a(String string, int n, C03119_aIS.N04112_j n04112_j) {
        C02555_Xm c02555_Xm = null;
        if (n04112_j != null) {
            c02555_Xm = C06942_ab.b(C06942_ab.a(C01883_LC.b("Best Time: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a(this.fe(n04112_j.bestTime) + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Best S Time: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a(this.fe(n04112_j.bestSTime) + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Best S+ Time: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a(this.fe(n04112_j.bestSSTime) + "", C04096_ajF.bjg));
        }
        return this.a(string + ": ", n + "", c02555_Xm);
    }

    private static enum N05280_a {
        REGULAR(C01883_LC.cW("Overall")),
        S("S"),
        SS("S+");

        private final String name;

        private N05280_a(String string2) {
            this.name = string2;
        }

        public String getName() {
            return this.name;
        }
    }
}

