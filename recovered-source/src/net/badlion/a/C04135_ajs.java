/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
import java.util.Optional;
import java.util.stream.Stream;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04122_ajf;
import net.badlion.a.C04124_ajh;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04278_amc;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

public class C04135_ajs
implements C04124_ajh {
    @Override
    public void k(String[] stringArray) {
        Optional<C04278_amc> optional;
        if (stringArray.length == 1) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to save the route: Please give the route a name, eg {2}/route save Normal{1} or {2}/route save Alternate{1} or {2}/route save AotvLess{1} ect", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        Optional<C04205_alI> optional2 = C04083_ait.bir.aMG();
        if (!optional2.isPresent() || !optional2.get().aLT()) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to save the route: Current room id is unknown", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        String string = c02374_UQ.getName() + "-" + stringArray[1];
        String string2 = optional2.get().aLN();
        try {
            optional = C04083_ait.bir.aMC().J(string2, string);
        }
        catch (IOException iOException) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to save the route: {2}", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, iOException.getMessage()}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        if (!optional.isPresent()) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to save the route: No route currently being recorded!", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        C04083_ait.bir.aMF();
        C04278_amc c04278_amc = optional.get();
        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 The route has been saved to ", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
        c02555_Xm.s(C04122_ajf.a(c04278_amc, string2, C02489_WZ.GRAY));
        C05125_db.minecraft.UQ().f(c02555_Xm);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        return Stream.empty();
    }
}

