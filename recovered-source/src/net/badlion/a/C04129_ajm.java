/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import java.util.stream.Stream;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04122_ajf;
import net.badlion.a.C04124_ajh;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04284_ami;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

public class C04129_ajm
implements C04124_ajh {
    @Override
    public void k(String[] stringArray) {
        Optional<C04205_alI> optional = C04083_ait.bir.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to deselect route: Current room id is unknown", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        Optional<C04284_ami> optional2 = C04083_ait.bir.aMK();
        if (!optional2.isPresent()) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to deselect the route: No route currently selected", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        C04083_ait.bir.f(null);
        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Successfully deselected the route ", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
        c02555_Xm.s(C04122_ajf.a(optional2.get().aMX(), optional.get().aLN(), C02489_WZ.GRAY));
        C05125_db.minecraft.UQ().f(c02555_Xm);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        return Stream.of(new String[0]);
    }
}

