/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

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

public class C04131_ajo
implements C04124_ajh {
    @Override
    public void k(String[] stringArray) {
        if (stringArray.length == 1) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to find route: Please specify the name of the route to find!", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        Optional<C04205_alI> optional = C04083_ait.bir.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to find route: Current room id is unknown", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        String string = stringArray[1];
        String string2 = c02374_UQ.getName() + "-" + stringArray[1];
        Optional<C04278_amc> optional2 = C04083_ait.bir.hH(string);
        if (!optional2.isPresent()) {
            optional2 = C04083_ait.bir.hH(string2);
        }
        if (optional2.isPresent()) {
            C04278_amc c04278_amc = optional2.get();
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Route found: ", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
            c02555_Xm.s(C04122_ajf.a(c04278_amc, optional.get().aLN(), C02489_WZ.GRAY));
            C05125_db.minecraft.UQ().f(c02555_Xm);
        } else {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to find route: No route found with that name!", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
        }
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        return Stream.empty();
    }
}

