/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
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
import net.badlion.a.C04284_ami;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

public class C04136_ajt
implements C04124_ajh {
    @Override
    public void k(String[] stringArray) {
        Optional<C04205_alI> optional = C04083_ait.bir.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Current room id is unknown", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        Optional<C04284_ami> optional2 = C04083_ait.bir.aMK();
        if (!optional2.isPresent()) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: No route currently active", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        if (stringArray.length == 2) {
            switch (stringArray[1].toLowerCase(Locale.ROOT)) {
                case "prev": {
                    if (optional2.get().getIndex() == 0) {
                        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to go to prev section: Selected section is already first", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                        C05125_db.minecraft.UQ().f(c02555_Xm);
                        break;
                    }
                    int n = optional2.get().getIndex();
                    C04284_ami c04284_ami = optional2.get().aMX().aMi().get(n - 1);
                    C04083_ait.bir.f(c04284_ami);
                    optional2 = C04083_ait.bir.aMK();
                    C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Successfully swapped to prev section", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                    break;
                }
                case "next": {
                    if (optional2.get().getIndex() == optional2.get().aMX().aMi().size() - 1) {
                        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to go to next section: Selected section is already last", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                        C05125_db.minecraft.UQ().f(c02555_Xm);
                        break;
                    }
                    int n = optional2.get().getIndex();
                    C04284_ami c04284_ami = optional2.get().aMX().aMi().get(n + 1);
                    C04083_ait.bir.f(c04284_ami);
                    optional2 = C04083_ait.bir.aMK();
                    C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Successfully swapped to next section", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                    break;
                }
                default: {
                    try {
                        int n = Integer.parseInt(stringArray[1]);
                        if (n >= optional2.get().aMX().aMi().size()) {
                            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to go to section: Selected section index is too large", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                            C05125_db.minecraft.UQ().f(c02555_Xm);
                            break;
                        }
                        if (n < 0) {
                            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to go to section: Selected section index is too small", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                            C05125_db.minecraft.UQ().f(c02555_Xm);
                            break;
                        }
                        C04284_ami c04284_ami = optional2.get().aMX().aMi().get(n + 1);
                        C04083_ait.bir.f(c04284_ami);
                        optional2 = C04083_ait.bir.aMK();
                        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Successfully swapped to the section", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
                        C05125_db.minecraft.UQ().f(c02555_Xm);
                        break;
                    }
                    catch (NumberFormatException numberFormatException) {
                        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to go to section: Invalid number", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                        C05125_db.minecraft.UQ().f(c02555_Xm);
                    }
                }
            }
        }
        Object object = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Current route section: ", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
        ((C02555_Xm)object).s(C04122_ajf.a(optional2.get().aMX(), optional.get().aLN(), C02489_WZ.GRAY));
        ((C02555_Xm)object).s(C06942_ab.mr((Object)((Object)C02489_WZ.GRAY) + ":" + optional2.get().getIndex() + " "));
        ((C02555_Xm)object).s(C06942_ab.a(C01883_LC.b("[PREV]", new Object[0]), C02489_WZ.GREEN).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click to go to prev section!", new Object[0]))).b(C02380_UW.N03246_a.RUN_COMMAND, "/route section prev"));
        ((C02555_Xm)object).s(C06942_ab.mp(" "));
        ((C02555_Xm)object).s(C06942_ab.a(C01883_LC.b("[NEXT]", new Object[0]), C02489_WZ.GREEN).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click to go to next section!", new Object[0]))).b(C02380_UW.N03246_a.RUN_COMMAND, "/route section next"));
        C05125_db.minecraft.UQ().f((C02555_Xm)object);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        if (stringArray.length == 2) {
            return Stream.of("prev", "next");
        }
        return Stream.empty();
    }
}

