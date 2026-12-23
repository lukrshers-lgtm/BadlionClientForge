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
import net.badlion.a.C01312_AO;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01349_Az;
import net.badlion.a.C01489_Dg;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01723_IB;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02667_Zs;
import net.badlion.a.C04237_alo;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04893_ayH;
import net.badlion.a.C04898_ayM;
import net.badlion.a.C04900_ayO;
import net.badlion.a.C04936_ayy;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05657_nd;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.tuple.Pair;

public class C04896_ayK
extends C04237_alo<C04896_ayK> {
    private final C04852_axT Fu;
    private final UUID coh;
    private final List<Pair<String, C06310_zu<?>>> cnV;

    public C04896_ayK(C04852_axT c04852_axT, float f2, C01570_FH c01570_FH, MutableBoolean mutableBoolean, Runnable runnable, List<Pair<String, C06310_zu<?>>> list, UUID uUID) {
        super(f2, c01570_FH, mutableBoolean, runnable, new ArrayList(list));
        this.Fu = c04852_axT;
        this.cnV = list;
        this.coh = uUID;
    }

    public static C04896_ayK a(float f2, Runnable runnable, C04852_axT c04852_axT, List<C04852_axT> list, C02613_Yr c02613_Yr, Runnable runnable2) {
        float f3 = f2;
        float f4 = C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? (f3 -= 16.0f) - 16.0f : (f3 -= 12.0f) - 22.0f;
        ArrayList arrayList = new ArrayList();
        C01570_FH c01570_FH = new C01570_FH(f4, c04852_axT.getName() + " [" + c04852_axT.bmv().size() + "]", new C01346_Aw(c04852_axT.getEnabled(), mutableBoolean -> c04852_axT.bms()));
        int n = 0;
        if (list != null) {
            ++n;
            c01570_FH.a(0, (C06310_zu<?>)((C01349_Az)new C01349_Az("waypoint-group-list-btn", C05272_gP.vk).f(() -> {
                list.remove(c04852_axT);
                runnable.run();
            })).cd(C01883_LC.b("Click again to delete", new Object[0])).bT("waypoint-group-list-button-elm"));
        }
        c01570_FH.EH().aa(f4 - (float)(C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? 390 : 250) + (float)(n == 0 ? 25 : 0));
        c01570_FH.a(n, (C06310_zu<?>)((C01300_AC)new C01300_AC("waypoint-group-list-btn", C05272_gP.vv).f(() -> C05125_db.getInstance().fI().a((C06223_yM)new C04893_ayH(null, c04852_axT, runnable), true))).bT("waypoint-group-list-button-elm"));
        C01723_IB c01723_IB = null;
        C01489_Dg c01489_Dg = null;
        if (C05125_db.getInstance().fu().hl() == C05657_nd.CENTER) {
            c01723_IB = (C01723_IB)new C01723_IB(c04852_axT.bmx(), C04936_ayy.values(), c04936_ayy -> {
                c04852_axT.a((C04936_ayy)((Object)c04936_ayy));
                c04852_axT.bms();
                c04852_axT.cno = -1;
            }, C04936_ayy::prettyName).bT("waypoint-group-list-rendermode");
            c01570_FH.a(3 + n, c01723_IB);
        } else {
            c01489_Dg = (C01489_Dg)new C01489_Dg<C04936_ayy>(c04852_axT.bmx(), C04936_ayy.values(), c04936_ayy -> {
                c04852_axT.a((C04936_ayy)((Object)c04936_ayy));
                c04852_axT.bms();
                c04852_axT.cno = -1;
            }, C04936_ayy::prettyName).c("waypoint-group-list-rendermode", "mod-option-lite-dropdown", "waypoint-group-list-rendermode-sidebar");
            c01570_FH.a(3 + n, c01489_Dg);
        }
        if (!(c04852_axT instanceof C04900_ayO)) {
            arrayList.add(new C02667_Zs(C01883_LC.b("Name", new Object[0]), c04852_axT.getName(), string -> {
                c04852_axT.lc((String)string);
                c01570_FH.cp(string + " [" + c04852_axT.bmv().size() + "]");
                c01570_FH.Bl();
            }).a(c02613_Yr, f2));
        }
        arrayList.add(C04896_ayK.a(() -> {
            c04852_axT.sort();
            runnable.run();
        }, f2));
        if (c04852_axT.bmu().isTrue()) {
            arrayList.add(new C02587_YR.N03483_d("", new C04898_ayM(f3, c04852_axT, runnable, c02613_Yr, runnable2)).a(c02613_Yr, f3));
        }
        arrayList.add(new C02587_YR.N03480_a(C01883_LC.b("Add Waypoint", new Object[0]), () -> {
            C04851_axS c04851_axS = new C04851_axS();
            c04851_axS.B(C05125_db.minecraft.UQ().lO() - 0.5);
            c04851_axS.C(C05125_db.minecraft.UQ().lP());
            c04851_axS.D(C05125_db.minecraft.UQ().lQ() - 0.5);
            c04852_axT.a(c04851_axS);
            if (!c04851_axS.h(c04852_axT)) {
                c04851_axS.bmp();
            }
            runnable.run();
        }).a(c02613_Yr, f3 + (float)(C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? 16 : 8) + 24.0f - 8.0f));
        C01723_IB c01723_IB2 = c01723_IB;
        C01489_Dg c01489_Dg2 = c01489_Dg;
        return new C04896_ayK(c04852_axT, f3, c01570_FH, c04852_axT.bmu(), runnable, arrayList, c04852_axT instanceof C04900_ayO ? ((C04900_ayO)c04852_axT).e((Boolean bl) -> {
            if (bl.booleanValue()) {
                runnable.run();
                return;
            }
            ((C01346_Aw)c01570_FH.EF()).L(c04852_axT.getEnabled());
            if (c01723_IB2 != null) {
                c01723_IB2.j(c04852_axT.bmx().ordinal(), false);
            }
            if (c01489_Dg2 != null) {
                c01489_Dg2.i(c04852_axT.bmx());
            }
        }) : null);
    }

    public C04852_axT bmX() {
        return this.Fu;
    }

    public void bmY() {
        if (!this.isOpen()) {
            return;
        }
        C04898_ayM c04898_ayM = null;
        for (Pair<String, C06310_zu<?>> pair : this.cnV) {
            if (c04898_ayM != null) {
                this.x((C06310_zu)pair.getRight());
                ((C06310_zu)pair.getRight()).rE();
                c04898_ayM.r(c04898_ayM.getHeight() + ((C06310_zu)pair.getRight()).getHeight() + 8.0f, Float.MAX_VALUE);
                c04898_ayM = null;
            }
            if (!(pair.getRight() instanceof C04898_ayM)) continue;
            c04898_ayM = (C04898_ayM)pair.getRight();
        }
        this.Bl();
    }

    private static Pair<String, C06310_zu<?>> a(Runnable runnable, float f2) {
        C01312_AO c01312_AO = (C01312_AO)new C01312_AO(C01883_LC.b("Sort", new Object[0])).f(runnable::run);
        C01570_FH c01570_FH = new C01570_FH(f2, C01883_LC.b("Waypoints:", new Object[0]), null, null, null, null, "", c01312_AO, true);
        c01312_AO.bT("waypoint-group-list-sort-button");
        return Pair.of((Object)C01883_LC.b("Waypoints:", new Object[0]), (Object)c01570_FH);
    }

    @Override
    public void nQ() {
        super.nQ();
        if (this.coh != null) {
            ((C04900_ayO)this.Fu).F(this.coh);
            ((C04900_ayO)this.Fu).bna();
        }
    }
}

