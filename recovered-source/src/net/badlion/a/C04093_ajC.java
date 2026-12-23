/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C04039_aiB;
import net.badlion.a.C04096_ajF;
import net.badlion.a.C05687_oG;
import net.badlion.clientcommon.util.Pair;

public class C04093_ajC
extends C04096_ajF {
    public C04093_ajC() {
        super("Networth", "networth", new String[]{"nw"});
    }

    @Override
    public void a(List<C02555_Xm> list, Pair<String, UUID> pair, C03119_aIS c03119_aIS) {
        Optional<C04039_aiB.N05161_b> optional;
        double d2 = 0.0;
        double d3 = 0.0;
        double d4 = 0.0;
        if (c03119_aIS.profileId != null && (optional = C05687_oG.b(UUID.fromString(c03119_aIS.profileId), pair.getB())).isPresent()) {
            d2 = optional.get().skyhelperMuseumNw;
            d3 = optional.get().averageMuseumNw;
            d4 = optional.get().binMuseumNw;
        }
        list.add(this.D(C01883_LC.b("Skyhelper: ", new Object[0]), this.F(c03119_aIS.generalStats.skyhelperSkyhelperNetworth + d2)));
        list.add(this.D(C01883_LC.b("Average: ", new Object[0]), this.F(c03119_aIS.generalStats.skyhelperAverageNetworth + d3)));
        list.add(this.D(C01883_LC.b("Lowest BIN: ", new Object[0]), this.F(c03119_aIS.generalStats.skyhelperLowestBinNetworth + d4)));
    }
}

