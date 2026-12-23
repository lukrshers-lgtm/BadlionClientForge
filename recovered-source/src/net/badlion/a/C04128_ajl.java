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
import net.badlion.a.C04284_ami;
import net.badlion.a.C04293_amr;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

public class C04128_ajl
implements C04124_ajh {
    @Override
    public void k(String[] stringArray) {
        if (stringArray.length == 1) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to delete the route: Please specify the name of the route to delete, try doing {2}/route show{1} or {2}/route list{1} if you are unsure!", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        Optional<C04205_alI> optional = C04083_ait.bir.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to delete the route: Current room id is unknown", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        String string = stringArray[1];
        String string2 = c02374_UQ.getName() + "-" + stringArray[1];
        String string3 = optional.get().aLN();
        Optional<C04278_amc> optional2 = C04083_ait.bir.aMz().filter(c04278_amc -> c04278_amc.aMn().equals(string) || c04278_amc.aMn().equals(string2)).findFirst();
        optional2.ifPresent(c04278_amc -> C04083_ait.bir.aMz().forEach(c04278_amc2 -> {
            if (c04278_amc2.aMp().aNc() != null && c04278_amc2.aMp().aNc().stream().anyMatch(c04294_ams -> c04294_ams.a(C04083_ait.bir).map(C04284_ami::aMX).orElse(null) == c04278_amc)) {
                C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}! WARNING: Route ", new Object[]{C02489_WZ.AQUA, C02489_WZ.YELLOW}));
                c02555_Xm.s(C04122_ajf.a(c04278_amc2, string3, C02489_WZ.GRAY));
                c02555_Xm.s(C06942_ab.mr(C01883_LC.b("{0} includes the deleted route in its swapOnComplete (", new Object[]{C02489_WZ.YELLOW})));
                c02555_Xm.s(C04122_ajf.a(c04278_amc2.aMp().swapOnComplete, (C04205_alI)optional.get()));
                c02555_Xm.s(C06942_ab.mr(C01883_LC.b("{0})", new Object[]{C02489_WZ.YELLOW})));
                C05125_db.minecraft.UQ().f(c02555_Xm);
            }
            for (C04284_ami c04284_ami : c04278_amc2.aMi()) {
                C04293_amr c04293_amr = c04284_ami.aMY();
                if (c04293_amr.aNd() == null || !c04293_amr.aNd().stream().anyMatch(c04294_ams -> c04294_ams.a(C04083_ait.bir).map(C04284_ami::aMX).orElse(null) == c04278_amc)) continue;
                C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}! WARNING: Route ", new Object[]{C02489_WZ.AQUA, C02489_WZ.YELLOW}));
                c02555_Xm.s(C04122_ajf.a(c04278_amc2, string3, C02489_WZ.GRAY));
                c02555_Xm.s(C06942_ab.mr(C01883_LC.b("{0} section {1} includes the deleted route in its swapOnLocked (", new Object[]{C02489_WZ.YELLOW, c04284_ami.getIndex() + 1})));
                c02555_Xm.s(C06942_ab.mr(C01883_LC.b("{0})", new Object[]{C02489_WZ.YELLOW})));
                C05125_db.minecraft.UQ().f(c02555_Xm);
            }
        }));
        try {
            boolean bl = C04083_ait.bir.I(string3, string);
            if (!bl) {
                bl = C04083_ait.bir.I(string3, string2);
            }
            if (!bl) {
                C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to delete the route: No route exists under that name in this room, try doing {2}/route show{1} or {2}/route list{1} to see all the routes!", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                C05125_db.minecraft.UQ().f(c02555_Xm);
                return;
            }
            C04083_ait.bir.aMF();
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Successfully deleted the route {2}{3}{1} in the room {2}{4}", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN, C02489_WZ.YELLOW, string, string3}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
        }
        catch (IOException iOException) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to delete the route: {2}", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, iOException.getMessage()}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
        }
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        if (stringArray.length == 2) {
            return C04083_ait.bir.fv(true).map(C04278_amc::aMn);
        }
        return Stream.empty();
    }
}

