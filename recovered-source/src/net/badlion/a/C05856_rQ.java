/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01326_Ac;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03955_agX;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C05828_qp;
import net.badlion.a.C05857_rR;
import net.badlion.a.C05858_rS;
import net.badlion.a.C05859_rT;
import net.badlion.a.C05860_rU;
import net.badlion.a.C05861_rV;
import net.badlion.a.C05862_rW;
import net.badlion.a.C05863_rX;
import net.badlion.a.C05864_rY;
import net.badlion.a.C05865_rZ;
import net.badlion.a.C05893_sA;
import net.badlion.a.C05921_sc;
import net.badlion.a.C05924_sf;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C05856_rQ
extends C06223_yM {
    private final C06310_zu<?> ME;
    private final AtomicReference<List<N07241_a>> MF = new AtomicReference();
    private final AtomicReference<N07241_a> MG = new AtomicReference();

    public C05856_rQ() {
        this.aM(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01326_Ac().BV();
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        this.ME = ((C01325_Ab)new C01325_Ab().bT("replay-keyframe-menu-center-container")).l(this.wg());
        c06310_zuArray3[0] = this.ME;
        c06310_zuArray3[1] = ((C01325_Ab)new C01325_Ab().bT("replay-loading-menu-bottom-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Overwrite layer", new Object[0])).bT("replay-loading-menu-button")).f(new C05857_rR(this)), ((C01312_AO)new C01312_AO(C01883_LC.b("Save timeline as", new Object[0])).bT("replay-loading-menu-button")).f(new C05860_rU(this)), ((C01312_AO)new C01312_AO(C01883_LC.b("Rename layer", new Object[0])).bT("replay-loading-menu-button")).f(new C05861_rV(this)), ((C01312_AO)new C01312_AO(C01883_LC.b("Delete layer", new Object[0])).bT("replay-loading-menu-button")).f(new C05862_rW(this)), ((C01312_AO)new C01312_AO(C01883_LC.b("Create new layer", new Object[0])).bT("replay-loading-menu-button")).f(new C05863_rX(this))});
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("replay-keyframe-menu-wrapper-container")).d(c06310_zuArray3);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("replay-keyframe-menu-main-container")).d(c06310_zuArray2);
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("full-screen-menu-container")).d(c06310_zuArray);
        this.p(c01325_Ab);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.aL(true);
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.minecraft.k((C02508_Ws)null);
    }

    private void wd() {
        N07241_a n07241_a = this.MG.get();
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        Map<String, C03993_ahI> map = c03897_afS.ayk().azk();
        n07241_a.ML = c03897_afS.ayk().azm();
        map.put(n07241_a.name, n07241_a.ML);
        c03897_afS.bcq.aAE().l(map);
    }

    private void we() {
        String string = this.MG.get().name;
        if (string.isEmpty()) {
            this.b(C01883_LC.b("You can not rename the default timeline!", new Object[0]), null);
            return;
        }
        C05125_db.getInstance().fI().a((C06223_yM)new C05828_qp(string, C01883_LC.cW("Rename"), C01883_LC.cW("Name"), C01883_LC.cW("Cancel"), C01883_LC.cW("Rename"), null, new C05864_rY(this)), true);
    }

    private void save() {
        String string = this.MG.get().name;
        C05125_db.getInstance().fI().a((C06223_yM)new C05828_qp(string.isEmpty() ? C01883_LC.b("Default", new Object[0]) : string, C01883_LC.cW("Save as..."), C01883_LC.cW("Name"), C01883_LC.cW("Cancel"), C01883_LC.cW("Save"), null, new C05865_rZ(this)), true);
    }

    private void wf() {
        C05125_db.getInstance().fI().a((C06223_yM)new C05828_qp(C01883_LC.b("Empty layer", new Object[0]), C01883_LC.cW("Create new layer"), C01883_LC.cW("Name"), C01883_LC.cW("Cancel"), C01883_LC.cW("Save"), null, new C05921_sc(this)), true);
    }

    private void delete() {
        Object object;
        N07241_a n07241_a = this.MG.get();
        if (n07241_a.name.isEmpty()) {
            this.b(C01883_LC.b("You can not delete the default timeline!", new Object[0]), null);
            return;
        }
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        if (c03897_afS.ayk().azn().equalsIgnoreCase(n07241_a.name)) {
            object = c03897_afS.ayk().gc("");
            c03897_afS.ayk().gb("");
            c03897_afS.ayk().a((C03935_agD)object);
        }
        c03897_afS.ayk().azk().remove(n07241_a.name);
        this.wh();
        object = C05125_db.getInstance().fI().r(C05893_sA.class);
        if (object != null) {
            ((C05893_sA)object).f(C05856_rQ.class);
        }
    }

    private Collection<C06310_zu<?>> wg() {
        Map<String, C03993_ahI> map;
        ArrayList arrayList = new ArrayList();
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        C03955_agX c03955_agX = c03897_afS.bcq;
        if (c03955_agX != null && (map = c03897_afS.ayk().azk()) != null) {
            N07241_a n07241_a;
            String string = c03897_afS.ayk().azn();
            N07241_a n07241_a2 = null;
            ArrayList<N07241_a> arrayList2 = new ArrayList<N07241_a>(map.size());
            for (Map.Entry<String, C03993_ahI> entry : map.entrySet()) {
                n07241_a = new N07241_a(entry.getKey(), entry.getValue(), null);
                if (n07241_a.name.equals(string)) {
                    n07241_a2 = n07241_a;
                }
                arrayList2.add(n07241_a);
            }
            Collections.sort(arrayList2, new C05924_sf(this));
            for (N07241_a n07241_a3 : arrayList2) {
                n07241_a = ((C01348_Ay)((C01310_AM)new C01310_AM("replay-keyframe-menu-keyframe").bT("replay-keyframe-menu-keyframe")).j(new C05859_rT(this, n07241_a3))).f(new C05858_rS(this, n07241_a3));
                ((C06310_zu)((Object)n07241_a)).d(new C06310_zu[]{new C01331_Ah(n07241_a3.name.isEmpty() ? C01883_LC.b("Default", new Object[0]) : n07241_a3.name).bT("transparent-text-button-text")});
                arrayList.add((C06310_zu<?>)((Object)n07241_a));
            }
            this.MF.set(arrayList2);
            this.MG.set(n07241_a2);
        }
        return arrayList;
    }

    private void wh() {
        for (C06310_zu<?> c06310_zu : this.ME.getChildren()) {
            c06310_zu.rE();
        }
        this.ME.getChildren().clear();
        this.ME.l(this.wg());
        this.ME.Bl();
    }

    private void b(String string, C07049_cx<Boolean> c07049_cx) {
        C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Warning", new Object[0]), string, C01883_LC.b("Confirm", new Object[0]), null, c07049_cx), true);
    }

    static /* synthetic */ void a(C05856_rQ c05856_rQ) {
        c05856_rQ.wd();
    }

    static /* synthetic */ void b(C05856_rQ c05856_rQ) {
        c05856_rQ.save();
    }

    static /* synthetic */ void c(C05856_rQ c05856_rQ) {
        c05856_rQ.we();
    }

    static /* synthetic */ void d(C05856_rQ c05856_rQ) {
        c05856_rQ.delete();
    }

    static /* synthetic */ void e(C05856_rQ c05856_rQ) {
        c05856_rQ.wf();
    }

    static /* synthetic */ AtomicReference f(C05856_rQ c05856_rQ) {
        return c05856_rQ.MG;
    }

    static /* synthetic */ AtomicReference g(C05856_rQ c05856_rQ) {
        return c05856_rQ.MF;
    }

    static /* synthetic */ void h(C05856_rQ c05856_rQ) {
        c05856_rQ.wh();
    }

    static /* synthetic */ void a(C05856_rQ c05856_rQ, String string, C07049_cx c07049_cx) {
        c05856_rQ.b(string, c07049_cx);
    }

    private static class N07241_a {
        private String name;
        private C03993_ahI ML;
        private C01331_Ah<?> CG = null;

        private N07241_a(String string, C03993_ahI c03993_ahI) {
            this.name = string;
            this.ML = c03993_ahI;
        }

        private void setName(String string) {
            this.name = string;
            if (this.CG != null) {
                this.CG.ca(string.isEmpty() ? C01883_LC.b("Default", new Object[0]) : string);
            }
        }

        static /* synthetic */ void a(N07241_a n07241_a, String string) {
            n07241_a.setName(string);
        }

        /* synthetic */ N07241_a(String string, C03993_ahI c03993_ahI, C05857_rR c05857_rR) {
            this(string, c03993_ahI);
        }
    }
}

