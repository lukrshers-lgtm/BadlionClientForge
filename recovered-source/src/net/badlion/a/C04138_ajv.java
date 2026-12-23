/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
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
import net.badlion.a.C04284_ami;
import net.badlion.a.C04294_ams;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

public class C04138_ajv
implements C04124_ajh {
    @Override
    public void k(String[] stringArray) {
        Optional<C04284_ami> optional;
        Object object;
        if (stringArray.length == 1) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to select the route: Please specify the name of the route to select, try doing {2}/route show{1} or {2}/route list{1} if you are unsure!", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        Optional<C04205_alI> optional2 = C04083_ait.bir.aMG();
        if (!optional2.isPresent() || !optional2.get().aLT()) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to select the route: Current room id is unknown", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        String string = stringArray[1];
        if (string.contains(":")) {
            object = C04294_ams.hN(string);
            optional = C04083_ait.bir.ah((List<C04294_ams>)object);
        } else {
            object = c02374_UQ.getName() + "-" + stringArray[1];
            optional = C04083_ait.bir.hH(string).map(C04278_amc::aMg);
            if (!optional.isPresent()) {
                optional = C04083_ait.bir.hH((String)object).map(C04278_amc::aMg);
            }
        }
        if (!optional.isPresent()) {
            object = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to select the route: No route exists under that name in this room, try doing {2}/route show{1} or {2}/route list{1} to see all the routes!", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
            C05125_db.minecraft.UQ().f((C02555_Xm)object);
            return;
        }
        C04083_ait.bir.f(optional.get());
        object = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Successfully selected the route ", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
        ((C02555_Xm)object).s(C04122_ajf.a(optional.get().aMX(), optional2.get().aLN(), C02489_WZ.GRAY));
        C05125_db.minecraft.UQ().f((C02555_Xm)object);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        if (stringArray.length == 2) {
            return C04083_ait.bir.fv(true).map(C04278_amc::aMn);
        }
        return Stream.empty();
    }
}

