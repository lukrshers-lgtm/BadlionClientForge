/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.stream.Stream;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04124_ajh;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

public class C04126_ajj
implements C04124_ajh {
    @Override
    public void k(String[] stringArray) {
        if (!C04083_ait.bir.aMC().aMQ()) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 You are not currently recording a route!", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        C04083_ait.bir.aMC().aML();
        C04083_ait.bir.aMF();
        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 The route recording has been cancelled!", new Object[]{C02489_WZ.AQUA, C02489_WZ.YELLOW}));
        C05125_db.minecraft.UQ().f(c02555_Xm);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        return Stream.empty();
    }
}

