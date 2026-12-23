/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01413_CJ;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02961_aFT;
import net.badlion.a.C02962_aFU;
import net.badlion.a.C02966_aFY;
import net.badlion.a.C05125_db;
import net.badlion.a.C05471_kC;
import net.badlion.a.C05472_kD;
import net.badlion.a.C05473_kE;
import net.badlion.a.C05474_kF;
import net.badlion.a.C05475_kG;
import net.badlion.a.C05476_kH;
import net.badlion.a.C05477_kI;
import net.badlion.a.C05478_kJ;
import net.badlion.a.C05480_kL;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06304_zo;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05470_kB
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C05470_kB.class);
    private String CT = "";
    private String CU = "";
    private final Set<String> CV = new HashSet<String>();
    private Set<String> CW = new HashSet<String>();
    private final Set<String> CX = new HashSet<String>();
    private Set<String> CY = new HashSet<String>();
    private long CZ;
    private final C06309_zt Da;
    private List<C02961_aFT> Db = new ArrayList<C02961_aFT>();

    public C05470_kB() {
        this.aN(true);
        this.aM(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[6];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("data-pack-menu-title-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Find Data Packs", new Object[0])).bT("data-pack-menu-title"), new C01299_AB("data-pack-menu").f(new C05471_kC(this))});
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("data-pack-menu-search-container")).d(new C06310_zu[]{new C01523_EN(C01883_LC.b("Search packs...", new Object[0]), (C07049_cx<String>)new C05472_kD(this)).bT("data-pack-menu-search")});
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("data-pack-menu-options")).l(this.qE());
        c06310_zuArray[3] = ((C01325_Ab)new C01325_Ab().bT("data-pack-menu-options")).l(this.qF());
        this.Da = (C06309_zt)((C06309_zt)new C06309_zt().bT("data-pack-menu-list")).l(this.getElements());
        c06310_zuArray[4] = this.Da;
        c06310_zuArray[5] = ((C06304_zo)new C06304_zo(C01883_LC.b("Upload your own packs at badlion.net/datapacks", new Object[0])).bT("data-pack-menu-link")).b(new C05473_kE(this));
        Object t = ((C01325_Ab)new C01325_Ab().bT("data-pack-menu")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    public List<C06310_zu<?>> qE() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)new C01331_Ah(C01883_LC.b("Tags:", new Object[0])).bT("data-pack-menu-tag-text"));
        for (C02962_aFU c02962_aFU : C02962_aFU.values()) {
            arrayList.add((C06310_zu<?>)((C01348_Ay)((C01310_AM)((C01310_AM)new C01310_AM().bT("data-pack-menu-tag")).d(new C06310_zu[]{new C01331_Ah(c02962_aFU.getNiceName()).bT("data-pack-menu-tag-text")})).j(new C05475_kG(this, c02962_aFU))).f(new C05474_kF(this, c02962_aFU)));
        }
        return arrayList;
    }

    public List<C06310_zu<?>> qF() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)new C01331_Ah(C01883_LC.b("MC Version:", new Object[0])).bT("data-pack-menu-tag-text"));
        for (String string : C02966_aFY.czq) {
            arrayList.add((C06310_zu<?>)((C01348_Ay)((C01310_AM)((C01310_AM)new C01310_AM().bT("data-pack-menu-tag")).d(new C06310_zu[]{new C01331_Ah(string).bT("data-pack-menu-tag-text")})).j(new C05477_kI(this, string))).f(new C05476_kH(this, string)));
        }
        return arrayList;
    }

    @Override
    public List<C06310_zu<?>> getElements() {
        ArrayList arrayList = new ArrayList();
        for (C02961_aFT c02961_aFT : this.Db) {
            arrayList.add(new C01413_CJ(c02961_aFT));
        }
        return arrayList;
    }

    public void qG() {
        for (C06310_zu<?> object2 : this.Da.getChildren()) {
            object2.rE();
        }
        this.Da.Bi();
        List<C06310_zu<?>> list = this.getElements();
        this.Da.l(list);
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            C06310_zu c06310_zu = (C06310_zu)iterator.next();
            c06310_zu.k(this);
        }
        this.Da.Bl();
    }

    public void a(C02961_aFT c02961_aFT) {
        C05125_db.getInstance().fT().b(c02961_aFT);
        C05125_db.getInstance().fI().f(new C05480_kL(c02961_aFT, this));
        this.close();
    }

    public void qH() {
        C05125_db.jp.l(new C05478_kJ(this));
    }

    @Override
    public void tick() {
        if (this.CZ >= 1L) {
            if (this.Da.getChildren().size() == 0 || !(this.Da.getChildren().get(0) instanceof C01331_Ah)) {
                for (C06310_zu<?> c06310_zu : this.Da.getChildren()) {
                    c06310_zu.rE();
                }
                this.Da.Bi();
                this.Da.y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("Searching...", new Object[0])).bT("data-pack-searching-text"));
                for (C06310_zu<?> c06310_zu : this.Da.getChildren()) {
                    c06310_zu.k(this);
                }
                this.Da.Bl();
            }
            --this.CZ;
        } else if (this.CZ == 0L) {
            boolean bl;
            boolean bl2 = this.CU.isEmpty() || !this.CU.equals(this.CT);
            boolean bl3 = !this.CW.equals(this.CV);
            boolean bl4 = bl = !this.CY.equals(this.CX);
            if (bl2 || bl3 || bl) {
                this.qH();
                this.CU = this.CT;
                this.CW = new HashSet<String>(this.CV);
                this.CY = new HashSet<String>(this.CX);
            } else {
                this.qG();
            }
            this.CZ = -1L;
        }
        super.tick();
    }

    static /* synthetic */ String a(C05470_kB c05470_kB, String string) {
        c05470_kB.CT = string;
        return c05470_kB.CT;
    }

    static /* synthetic */ long a(C05470_kB c05470_kB, long l) {
        c05470_kB.CZ = l;
        return c05470_kB.CZ;
    }

    static /* synthetic */ Set a(C05470_kB c05470_kB) {
        return c05470_kB.CV;
    }

    static /* synthetic */ Set b(C05470_kB c05470_kB) {
        return c05470_kB.CX;
    }

    static /* synthetic */ Logger qI() {
        return LOGGER;
    }

    static /* synthetic */ String c(C05470_kB c05470_kB) {
        return c05470_kB.CT;
    }

    static /* synthetic */ List a(C05470_kB c05470_kB, List list) {
        c05470_kB.Db = list;
        return c05470_kB.Db;
    }
}

