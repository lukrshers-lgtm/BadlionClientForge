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
import net.badlion.clientcommon.util.Pair;

public class C04097_ajG
extends C04096_ajF {
    public C04097_ajG() {
        super("Slayer Stats", "slayer", new String[0]);
    }

    @Override
    public void a(List<C02555_Xm> list, Pair<String, UUID> pair, C03119_aIS c03119_aIS) {
        C03119_aIS.N04099_A n04099_A = c03119_aIS.slayerStats;
        C03119_aIS.N04126_x n04126_x = c03119_aIS.playerSkills;
        list.add(this.b(C01883_LC.b("Revenant", new Object[0]), n04126_x.zombieSlayer, n04099_A.zombieKilled1, n04099_A.zombieKilled2, n04099_A.zombieKilled3, n04099_A.zombieKilled4, n04099_A.zombieKilled5));
        list.add(this.b(C01883_LC.b("Tarantula", new Object[0]), n04126_x.spiderSlayer, n04099_A.spiderKilled1, n04099_A.spiderKilled2, n04099_A.spiderKilled3, n04099_A.spiderKilled4));
        list.add(this.b(C01883_LC.b("Sven", new Object[0]), n04126_x.wolfSlayer, n04099_A.wolfKilled1, n04099_A.wolfKilled2, n04099_A.wolfKilled3, n04099_A.wolfKilled4));
        list.add(this.b(C01883_LC.b("Enderman", new Object[0]), n04126_x.endermanSlayer, n04099_A.endermanKilled1, n04099_A.endermanKilled2, n04099_A.endermanKilled3, n04099_A.endermanKilled4));
        list.add(this.b(C01883_LC.b("Blaze", new Object[0]), n04126_x.blazeSlayer, n04099_A.blazeKilled1, n04099_A.blazeKilled2, n04099_A.blazeKilled3, n04099_A.blazeKilled4));
    }
}

