/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.tuple.Pair
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01349_Az;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C04237_alo;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04893_ayH;
import net.badlion.a.C04899_ayN;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05657_nd;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06943_ac;
import net.badlion.clientcommon.util.C07038_cm;
import net.badlion.clientcommon.util.C07040_co;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.tuple.Pair;

public class C04895_ayJ
extends C04237_alo<C04895_ayJ> {
    private final List<UUID> cog;
    private final C04851_axS waypoint;

    public C04895_ayJ(float f2, C01570_FH c01570_FH, MutableBoolean mutableBoolean, Runnable runnable, List<Pair<String, C06310_zu<?>>> list, C04851_axS c04851_axS, List<UUID> list2) {
        super(f2, c01570_FH, mutableBoolean, runnable, list);
        this.waypoint = c04851_axS;
        this.cog = list2;
    }

    public static C04895_ayJ a(float f2, C04851_axS c04851_axS, C04852_axT c04852_axT, Runnable runnable, C02613_Yr c02613_Yr) {
        ArrayList<UUID> arrayList = new ArrayList<UUID>();
        float f3 = f2;
        f3 = C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? (f3 -= 16.0f) : (f3 -= 12.0f);
        C01570_FH c01570_FH = new C01570_FH(f2, "", new C01346_Aw(c04851_axS.getEnabled(), mutableBoolean -> c04851_axS.bms()));
        if (c04851_axS instanceof C04899_ayN) {
            arrayList.add(((C04899_ayN)c04851_axS).M(() -> ((C01346_Aw)c01570_FH.EF()).L(c04851_axS.getEnabled())));
        }
        c01570_FH.a(0, (C06310_zu<?>)((C01349_Az)new C01349_Az("waypoint-group-list-btn", C05272_gP.vk).f(() -> {
            c04852_axT.b(c04851_axS);
            runnable.run();
        })).cd(C01883_LC.b("Click again to delete", new Object[0])).bT("waypoint-group-list-button-elm"));
        c01570_FH.a(1, (C06310_zu<?>)((C01300_AC)new C01300_AC("waypoint-group-list-btn", C05272_gP.vv).f(() -> C05125_db.getInstance().fI().a((C06223_yM)new C04893_ayH(c04851_axS, c04852_axT, runnable), true))).bT("waypoint-group-list-button-elm"));
        int n = 3;
        float f4 = 345.0f;
        float f5 = 60.0f;
        if (C05125_db.getInstance().fu().hl() != C05657_nd.CENTER) {
            f4 = 100.0f;
            f5 = 43.0f;
        }
        int n2 = n++;
        C04895_ayJ.a(arrayList, c04851_axS, c01570_FH, n2, C01883_LC.b("Waypoint", new Object[0]), c04851_axS::getName, C04895_ayJ.a(c04851_axS::setName, c04851_axS), f4);
        C04895_ayJ.a(c01570_FH, n++, "X:");
        C04895_ayJ.a(arrayList, c04851_axS, c01570_FH, n++, C01883_LC.b("0", new Object[0]), () -> C07038_cm.format(c04851_axS.getX()), C04895_ayJ.a((String string) -> {
            try {
                c04851_axS.B(Double.parseDouble(string));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }, c04851_axS), f5);
        C04895_ayJ.a(c01570_FH, n++, "Y:");
        C04895_ayJ.a(arrayList, c04851_axS, c01570_FH, n++, C01883_LC.b("0", new Object[0]), () -> C07038_cm.format(c04851_axS.getY()), C04895_ayJ.a((String string) -> {
            try {
                c04851_axS.C(Double.parseDouble(string));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }, c04851_axS), f5);
        C04895_ayJ.a(c01570_FH, n++, "Z:");
        C04895_ayJ.a(arrayList, c04851_axS, c01570_FH, n++, C01883_LC.b("0", new Object[0]), () -> C07038_cm.format(c04851_axS.lg()), C04895_ayJ.a((String string) -> {
            try {
                c04851_axS.D(Double.parseDouble(string));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }, c04851_axS), f5);
        return new C04895_ayJ(f3, c01570_FH, null, runnable, new ArrayList(), c04851_axS, arrayList);
    }

    private static void a(List<UUID> list, C04851_axS c04851_axS, C01570_FH c01570_FH, int n, String string, C07040_co<String> c07040_co, C06943_ac<String> c06943_ac, float f2) {
        C01518_EI c01518_EI = (C01518_EI)new C01518_EI(string, c07040_co.get()).bT("waypoint-element-name-input");
        c01518_EI.M(f2);
        c01518_EI.z(c06943_ac::accept);
        c01518_EI.Eg().bT("input-field");
        if (c04851_axS instanceof C04899_ayN) {
            list.add(((C04899_ayN)c04851_axS).M(() -> c01518_EI.Eg().a((String)c07040_co.get(), true, false)));
        }
        c01570_FH.a(n, c01518_EI);
    }

    private static void a(C01570_FH c01570_FH, int n, String string) {
        C01331_Ah c01331_Ah = (C01331_Ah)new C01331_Ah(string).bT("waypoint-element-name-text");
        c01570_FH.a(n, c01331_Ah);
    }

    public C04851_axS bmW() {
        return this.waypoint;
    }

    private static C06943_ac<String> a(C06943_ac<String> c06943_ac, C04851_axS c04851_axS) {
        return string -> {
            c06943_ac.accept((String)string);
            c04851_axS.bms();
        };
    }

    @Override
    public void nQ() {
        super.nQ();
        if (!this.cog.isEmpty()) {
            for (UUID uUID : this.cog) {
                ((C04899_ayN)this.waypoint).F(uUID);
            }
            ((C04899_ayN)this.waypoint).bna();
        }
    }
}

