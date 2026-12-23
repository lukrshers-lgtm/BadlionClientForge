/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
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

public class C04133_ajq
implements C04124_ajh {
    @Override
    public void k(String[] stringArray) {
        Object object;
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
        if (stringArray.length >= 2) {
            String string;
            boolean bl = C04083_ait.bir.aMz().anyMatch(c04278_amc -> c04278_amc == ((C04284_ami)optional2.get()).aMX());
            if (!bl) {
                C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Route is default and therefore not modifiable, see {2}/route clone [name]{1} to create a modifiable copy of the route", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                C05125_db.minecraft.UQ().f(c02555_Xm);
                return;
            }
            switch (string = stringArray[1]) {
                case "hidden": {
                    Object object2;
                    object = null;
                    if (stringArray.length > 2) {
                        switch (stringArray[2].toLowerCase(Locale.ROOT)) {
                            case "yes": 
                            case "enable": 
                            case "true": {
                                object = true;
                                break;
                            }
                            case "no": 
                            case "disable": 
                            case "false": {
                                object = false;
                            }
                        }
                    }
                    if (object == null) {
                        object2 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route meta hidden [true|false]", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                        C05125_db.minecraft.UQ().f((C02555_Xm)object2);
                        return;
                    }
                    try {
                        optional2.get().aMX().aMp().hidden = (Boolean)object;
                        C04083_ait.bir.a(optional.get().aLN(), optional2.get().aMX());
                        C04083_ait.bir.a(optional2.get().aMX(), optional.get().aLN(), optional2.get().aMX().aMn());
                        C04083_ait.bir.f(optional2.get());
                        object2 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Set route meta hidden to: {2}", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN, "" + object}));
                        C05125_db.minecraft.UQ().f((C02555_Xm)object2);
                        break;
                    }
                    catch (IOException iOException) {
                        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to update the route: {2}", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, iOException.getMessage()}));
                        C05125_db.minecraft.UQ().f(c02555_Xm);
                        return;
                    }
                }
                case "swaponcomplete": {
                    if (stringArray.length == 2) {
                        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route meta swaponcomplete [null|<value>]", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                        C05125_db.minecraft.UQ().f(c02555_Xm);
                        return;
                    }
                    object = stringArray[2];
                    object = ((String)object).equals("null") ? null : C04122_ajf.gw((String)object);
                    try {
                        optional2.get().aMX().aMp().swapOnComplete = object;
                        C04083_ait.bir.a(optional.get().aLN(), optional2.get().aMX());
                        C04083_ait.bir.a(optional2.get().aMX(), optional.get().aLN(), optional2.get().aMX().aMn());
                        C04083_ait.bir.f(optional2.get());
                        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Set route meta SwapOnComplete to: ", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
                        c02555_Xm.s(C04122_ajf.a((String)object, optional.get()));
                        C05125_db.minecraft.UQ().f(c02555_Xm);
                        break;
                    }
                    catch (IOException iOException) {
                        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to update the route: {2}", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, iOException.getMessage()}));
                        C05125_db.minecraft.UQ().f(c02555_Xm);
                        return;
                    }
                }
                default: {
                    C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Unknown meta value: {2}{3}", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW, string}));
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                    return;
                }
            }
        }
        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Meta for current route: (", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
        c02555_Xm.s(C04122_ajf.a(optional2.get().aMX(), optional.get().aLN(), C02489_WZ.WHITE));
        c02555_Xm.s(C06942_ab.a(C01883_LC.b(")", new Object[0]), C02489_WZ.GREEN));
        boolean bl = optional2.get().aMX().aMp().hidden;
        String string = C01883_LC.b("ENABLED", new Object[0]);
        String string2 = C01883_LC.b("DISABLED", new Object[0]);
        c02555_Xm.s(C06942_ab.mr(C01883_LC.b("\n{0} - {1}Hidden{0}: {2}{3} ", new Object[]{C02489_WZ.GRAY, C02489_WZ.YELLOW, bl ? C02489_WZ.GREEN : C02489_WZ.RED, bl ? string : string2})));
        c02555_Xm.s(C06942_ab.a(C01883_LC.b("[TOGGLE]", new Object[0]), C02489_WZ.GRAY).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click to {0}", bl ? C01883_LC.b("Disable", new Object[0]) : C01883_LC.b("Enable", new Object[0])))).b(C02380_UW.N03246_a.RUN_COMMAND, "/route meta hidden " + (bl ? "disable" : "enable")));
        object = optional2.get().aMX().aMp().swapOnComplete;
        c02555_Xm.s(C06942_ab.mr(C01883_LC.b("\n{0} - {1}SwapOnComplete{0}: ", new Object[]{C02489_WZ.GRAY, C02489_WZ.YELLOW})));
        c02555_Xm.s(C04122_ajf.a((String)object, optional.get()));
        c02555_Xm.s(C06942_ab.mp(" "));
        c02555_Xm.s(C06942_ab.a("[EDIT]", C02489_WZ.GRAY).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click to modify", new Object[0]))).b(C02380_UW.N03246_a.SUGGEST_COMMAND, "/route meta swaponcomplete "));
        if (object != null) {
            c02555_Xm.s(C06942_ab.mp(" "));
            c02555_Xm.s(C06942_ab.a("[REMOVE]", C02489_WZ.GRAY).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click to remove", new Object[0]))).b(C02380_UW.N03246_a.RUN_COMMAND, "/route meta swaponcomplete null"));
        }
        C05125_db.minecraft.UQ().f(c02555_Xm);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        if (stringArray.length == 2) {
            return Stream.of("hidden", "swaponcomplete");
        }
        if (stringArray.length == 3 && stringArray[1].equalsIgnoreCase("hidden")) {
            return Stream.of("true", "false");
        }
        if (stringArray.length == 3 && stringArray[1].equalsIgnoreCase("swaponcomplete")) {
            return Stream.of("null");
        }
        return Stream.empty();
    }
}

