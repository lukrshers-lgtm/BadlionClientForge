/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04278_amc;
import net.badlion.a.C04284_ami;
import net.badlion.a.C04293_amr;
import net.badlion.a.C04294_ams;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

public class C04122_ajf {
    public static C02555_Xm a(C04278_amc c04278_amc, String string, C02489_WZ c02489_WZ) {
        String string2 = (Object)((Object)C02489_WZ.RED) + C01883_LC.b("NO", new Object[0]);
        String string3 = (Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("YES", new Object[0]);
        return C06942_ab.a(c04278_amc.aMn(), c02489_WZ).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Room Id: {0}", (Object)((Object)C02489_WZ.YELLOW) + string) + "\n" + C01883_LC.b("Route Name: {0}", (Object)((Object)C02489_WZ.YELLOW) + c04278_amc.aMn()) + "\n" + C01883_LC.b("AOTE needed: {0}", c04278_amc.aMm().aMT() ? string3 : string2) + "\n" + C01883_LC.b("Etherwarp needed: {0}", c04278_amc.aMm().aMS() ? string3 : string2) + "\n" + C01883_LC.b("Pickaxe needed: {0}", c04278_amc.aMm().aMM().getFullDisplayString()) + "\n" + C01883_LC.b("Pearls Needed: {0}", c04278_amc.aMm().aMU() ? string3 : string2)));
    }

    public static C02555_Xm a(String string, C04205_alI c04205_alI) {
        C02555_Xm c02555_Xm = C06942_ab.mp("");
        if (string == null) {
            c02555_Xm.s(C06942_ab.a("null", C02489_WZ.GRAY));
            return c02555_Xm;
        }
        boolean bl = true;
        for (String string2 : string.split(";")) {
            if (!bl) {
                c02555_Xm.s(C06942_ab.a(";", C02489_WZ.GRAY));
            }
            bl = false;
            C04294_ams c04294_ams = C04294_ams.hO(string2);
            if (c04294_ams == null) {
                c02555_Xm.s(C06942_ab.a(string2, C02489_WZ.RED));
                continue;
            }
            Optional<C04284_ami> optional = c04294_ams.a(C04083_ait.bir);
            if (optional.isPresent()) {
                c02555_Xm.s(C04122_ajf.a(optional.get().aMX(), c04205_alI.aLN(), C02489_WZ.AQUA));
            } else {
                c02555_Xm.s(C06942_ab.a(c04294_ams.aNf(), C02489_WZ.RED).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mp(C01883_LC.b("Unable to find route!", new Object[0]))));
            }
            c02555_Xm.s(C06942_ab.a(":", C02489_WZ.WHITE));
            c02555_Xm.s(C06942_ab.a(String.valueOf(c04294_ams.aNg()), C02489_WZ.YELLOW));
        }
        return c02555_Xm;
    }

    public static C02555_Xm a(C04293_amr.N05454_a n05454_a) {
        String string = n05454_a.text;
        if (string.length() > 50) {
            string = string.substring(0, 47) + (Object)((Object)C02489_WZ.GRAY) + "...";
        }
        return C06942_ab.mr(string).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Name: {0}", n05454_a.text) + "\n" + C01883_LC.b("X: {0}", Math.round(n05454_a.pos.x)) + "\n" + C01883_LC.b("Y: {0}", Math.round(n05454_a.pos.y)) + "\n" + C01883_LC.b("Z: {0}", Math.round(n05454_a.pos.z))));
    }

    public static String gw(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = true;
        for (String string2 : string.split(";")) {
            C04294_ams c04294_ams;
            if (!bl) {
                stringBuilder.append(";");
            }
            bl = false;
            if (!string2.contains(":")) {
                string2 = string2 + ":0";
            }
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            String string3 = c02374_UQ.getName() + "-" + string2;
            C04294_ams c04294_ams2 = C04294_ams.hO(string2);
            if (c04294_ams2 != null && !c04294_ams2.a(C04083_ait.bir).isPresent() && (c04294_ams = C04294_ams.hO(string3)) != null && c04294_ams.a(C04083_ait.bir).isPresent()) {
                string2 = string3;
            }
            stringBuilder.append(string2);
        }
        return stringBuilder.toString();
    }
}

