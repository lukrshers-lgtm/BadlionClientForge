/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import java.util.stream.Stream;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04122_ajf;
import net.badlion.a.C04124_ajh;
import net.badlion.a.C04205_alI;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

public class C04132_ajp
implements C04124_ajh {
    @Override
    public void k(String[] stringArray) {
        Optional<C04205_alI> optional = C04083_ait.bir.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Current room id is unknown", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Routes in current room:", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
        C04083_ait.bir.fv(true).forEach(c04278_amc -> {
            c02555_Xm.s(C06942_ab.mr(C01883_LC.b("\n{0} - ", new Object[]{C02489_WZ.GRAY})));
            boolean bl = C04083_ait.bir.aMz().anyMatch(c04278_amc2 -> c04278_amc2 == c04278_amc);
            boolean bl2 = false;
            if (!bl) {
                c02555_Xm.s(C06942_ab.a("[B]", C02489_WZ.YELLOW).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Builtin!", new Object[0]))));
                bl2 = true;
            }
            if (c04278_amc.aMp().hidden) {
                c02555_Xm.s(C06942_ab.a("[H]", C02489_WZ.YELLOW).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Hidden!", new Object[0]))));
                bl2 = true;
            }
            if (bl2) {
                c02555_Xm.s(C06942_ab.mr(C01883_LC.b(" ", new Object[]{C02489_WZ.GRAY})));
            }
            c02555_Xm.s(C04122_ajf.a(c04278_amc, ((C04205_alI)optional.get()).aLM(), C02489_WZ.GREEN));
            c02555_Xm.s(C06942_ab.mr(C01883_LC.b(" ", new Object[]{C02489_WZ.GRAY})));
            c02555_Xm.s(C06942_ab.a(C01883_LC.b("[SELECT]", new Object[0]), C02489_WZ.YELLOW).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click to select this route!", new Object[0]))).b(C02380_UW.N03246_a.RUN_COMMAND, "/route select " + c04278_amc.aMn()));
        });
        C05125_db.minecraft.UQ().f(c02555_Xm);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        return Stream.empty();
    }
}

