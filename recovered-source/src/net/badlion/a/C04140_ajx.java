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

public class C04140_ajx
implements C04124_ajh {
    @Override
    public void k(String[] stringArray) {
        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}Please dont use spirit scepter as it will be detected as a superboom usage!", new Object[]{C02489_WZ.AQUA, C02489_WZ.YELLOW}));
        if (C04083_ait.bir.aMC().aMQ()) {
            C04083_ait.bir.aMC().aML();
            C04083_ait.bir.aMF();
            C04083_ait.bir.aMC().startRecording();
            C02555_Xm c02555_Xm2 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Reset current route recording, you are free to record the route now!", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
            C05125_db.minecraft.UQ().f(c02555_Xm2);
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        C04083_ait.bir.aMC().startRecording();
        C04083_ait.bir.aMF();
        C02555_Xm c02555_Xm3 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 You are free to record the route now!", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
        C05125_db.minecraft.UQ().f(c02555_Xm3);
        C05125_db.minecraft.UQ().f(c02555_Xm);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        return Stream.empty();
    }
}

