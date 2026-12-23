/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01593_Fe;
import net.badlion.a.C01699_He;
import net.badlion.a.C01711_Hq;
import net.badlion.a.C01712_Hr;
import net.badlion.a.C01713_Hs;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03936_agE;
import net.badlion.a.C03947_agP;
import net.badlion.a.C03959_agb;
import net.badlion.a.C03963_agf;
import net.badlion.a.C03964_agg;
import net.badlion.a.C03981_agx;
import net.badlion.a.C03988_ahD;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C03991_ahG;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C04007_ahW;
import net.badlion.a.C04071_aih;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05823_qk;
import net.badlion.a.C05856_rQ;
import net.badlion.a.C05894_sB;
import net.badlion.a.C05895_sC;
import net.badlion.a.C05897_sE;
import net.badlion.a.C05898_sF;
import net.badlion.a.C05899_sG;
import net.badlion.a.C05900_sH;
import net.badlion.a.C05901_sI;
import net.badlion.a.C05902_sJ;
import net.badlion.a.C05903_sK;
import net.badlion.a.C05904_sL;
import net.badlion.a.C05905_sM;
import net.badlion.a.C05906_sN;
import net.badlion.a.C05907_sO;
import net.badlion.a.C05908_sP;
import net.badlion.a.C05909_sQ;
import net.badlion.a.C05910_sR;
import net.badlion.a.C05911_sS;
import net.badlion.a.C05912_sT;
import net.badlion.a.C05913_sU;
import net.badlion.a.C05914_sV;
import net.badlion.a.C05915_sW;
import net.badlion.a.C05916_sX;
import net.badlion.a.C05917_sY;
import net.badlion.a.C05936_sr;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C05893_sA
extends C06223_yM {
    private final C01711_Hq Nx;
    private final List<C01699_He> Ny = new ArrayList<C01699_He>();
    private final C06309_zt Nz;
    private final C01713_Hs NA;
    private C01699_He NB;
    private C01699_He NC;
    private boolean ND;
    private float NF = 0.0f;
    private C06309_zt NG;
    private boolean NH = false;
    private boolean NI = false;

    public C05893_sA() {
        C03964_agg c03964_agg = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay();
        this.aK(false);
        this.aG(false);
        this.aH(false);
        this.aP(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("replay-timeline-menu-bar-left-container")).d(new C06310_zu[]{((C06310_zu)((C01300_AC)new C01300_AC(C05272_gP.xg).f(new C05906_sN(this))).i(new C05894_sB(this, c03964_agg))).bT("replay-timeline-menu-button"), ((C01712_Hr)((C01712_Hr)((C01712_Hr)new C01712_Hr(C01883_LC.b("Speed", new Object[0]), new C05911_sS(this)).bT("replay-timeline-menu-speed")).D(0.1f, 10.0f)).aM(0.1f)).aN(C05125_db.getInstance().fC().ayu().ayI())});
        C06310_zu[] c06310_zuArray3 = new C06310_zu[1];
        this.Nx = (C01711_Hq)((C01711_Hq)new C01711_Hq().I(new C05912_sT(this))).bT("replay-timeline-menu-bar");
        c06310_zuArray3[0] = this.Nx;
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("replay-timeline-menu-bar-main-container")).d(c06310_zuArray3);
        c06310_zuArray2[2] = ((C06309_zt)new C06309_zt().bT("replay-timeline-menu-bar-right-container")).d(new C06310_zu[]{((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vx).f(new C05913_sU(this))).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Replay Effects", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT))).bT("replay-timeline-menu-button")});
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("replay-timeline-menu-bar-container")).d(c06310_zuArray2);
        this.Nz = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-timeline-menu-container")).d(c06310_zuArray);
        this.Nz.l(this.ws());
        this.NA = (C01713_Hs)new C01713_Hs().bT("replay-timeline-menu-slide");
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-timeline-menu-slide-container")).y(this.NA);
        this.NA.Et().y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("replay-timeline-menu-slide-content-wrapper")).d(this.d(c03964_agg.azI(), C01883_LC.b("Add Event Marker", new Object[0])), this.d(c03964_agg.azJ(), C01883_LC.b("Capture Thumbnail", new Object[0])), this.d(c03964_agg.azK(), C01883_LC.b("Clear Keyframes", new Object[0])), this.d(c03964_agg.azL(), C01883_LC.b("Open Keyframe Presets", new Object[0])), this.d(c03964_agg.azM(), C01883_LC.b("Play/Pause Replay", new Object[0])), this.d(c03964_agg.azN(), C01883_LC.b("Player Overview", new Object[0])), this.d(c03964_agg.azW(), C01883_LC.b("Toggle Path Preview", new Object[0])), this.d(c03964_agg.azX(), C01883_LC.b("Toggle Path Directions", new Object[0])), this.d(c03964_agg.azR(), C01883_LC.b("Reset Camera Tilt", new Object[0])), this.d(c03964_agg.azS(), C01883_LC.b("Roll Clockwise", new Object[0])), this.d(c03964_agg.azT(), C01883_LC.b("Roll Counterclockwise", new Object[0])), this.d(c03964_agg.azU(), C01883_LC.b("Synchronize Timeline", new Object[0])), this.d(c03964_agg.azV(), C01883_LC.b("Toggle Lighting", new Object[0])), this.d(c03964_agg.azP(), C01883_LC.b("ReplayMod Settings", new Object[0])), this.d(c03964_agg.azQ(), C01883_LC.b("Replay Effects Menu", new Object[0])), this.d(c03964_agg.azY(), C01883_LC.b("Delete Selected Keyframes", new Object[0]))));
        this.c(this.Nz, c06309_zt);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    public static boolean e(long l) {
        return l < 0L || l > 259200000L;
    }

    private Collection<C06310_zu<?>> ws() {
        ArrayList arrayList = new ArrayList();
        C03964_agg c03964_agg = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay();
        C03963_agf c03963_agf = C05125_db.getInstance().fC().ayk();
        String string = "";
        float f2 = 7200.0f;
        this.NB = this.NC = (C01699_He)((C01699_He)new C01699_He("", f2, new C05915_sW(this, c03963_agf)).a(new C05914_sV(this))).bT("replay-timeline-menu-bar");
        this.Ny.add(this.NC);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        this.NG = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-timeline-menu-bar-left-container")).d(new C06310_zu[]{((C06310_zu)((C01300_AC)new C01300_AC(C05272_gP.xg).f(new C05917_sY(this, c03964_agg))).i(new C05916_sX(this))).bT("replay-timeline-menu-button"), ((C01300_AC)new C01300_AC("replay-timeline-save-button", C05272_gP.vJ).f(new C05895_sC(this))).bT("replay-timeline-menu-button"), ((C01300_AC)new C01300_AC(C05272_gP.xf).f(new C05897_sE(this))).bT("replay-timeline-menu-button"), ((C06310_zu)((C01300_AC)new C01300_AC(C05272_gP.xd).f(new C05899_sG(this))).h(new C05898_sF(this))).bT("replay-timeline-menu-button"), ((C06310_zu)((C01300_AC)new C01300_AC(C05272_gP.xe).f(new C05901_sI(this))).h(new C05900_sH(this))).bT("replay-timeline-menu-button"), ((C06310_zu)((C01300_AC)new C01300_AC(C05272_gP.xc).f(new C05903_sK(this))).h(new C05902_sJ(this))).bT("replay-timeline-menu-button")});
        c06310_zuArray[0] = this.NG;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("replay-timeline-menu-bar-main-container")).d(this.NC);
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("replay-timeline-menu-bar-right-container")).d(new C06310_zu[]{((C01300_AC)new C01300_AC(C05272_gP.vt).f(new C05904_sL(this))).bT("replay-timeline-menu-button"), ((C01300_AC)new C01300_AC(C05272_gP.vu).f(new C05905_sM(this))).bT("replay-timeline-menu-button"), ((C01300_AC)new C01300_AC(C05272_gP.xl).f(new C05907_sO(this))).bT("replay-timeline-menu-button")});
        arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("replay-timeline-menu-keyframe-bar-container")).d(c06310_zuArray));
        for (String string2 : c03963_agf.azk().keySet()) {
            if (string2.isEmpty()) continue;
            C01699_He c01699_He = (C01699_He)((C01699_He)new C01699_He(string2, f2, new C05909_sQ(this, c03963_agf)).cs(false).a(new C05908_sP(this))).bT("replay-timeline-menu-bar");
            this.Ny.add(c01699_He);
            arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("replay-timeline-menu-keyframe-bar-container")).d(new C06310_zu[]{new C06309_zt().bT("replay-timeline-menu-bar-left-container"), ((C06309_zt)new C06309_zt().bT("replay-timeline-menu-bar-main-container")).d(c01699_He), new C06309_zt().bT("replay-timeline-menu-bar-right-container")}));
            if (!string2.equals(c03963_agf.azn())) continue;
            this.NB = c01699_He;
        }
        return arrayList;
    }

    @Override
    public void open() {
        super.open();
        this.a(C05125_db.getInstance().fC().ayk());
    }

    @Override
    public void close(boolean bl) {
        if (this.NH || !C05125_db.getInstance().fC().ayw()) {
            super.close(bl);
        }
    }

    @Override
    public void render() {
        boolean bl;
        if (this.NI) {
            return;
        }
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        if (c02508_Ws != null && c02508_Ws.afK() != C02501_Wl.REPLAY_EMPTY_MENU || C05125_db.getInstance().fI().p(C05856_rQ.class)) {
            return;
        }
        super.render();
        C03964_agg c03964_agg = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay();
        C03959_agb c03959_agb = C05125_db.getInstance().fC().ayu();
        C04007_ahW c04007_ahW = C05125_db.getInstance().fC().wr();
        if (c03959_agb.isPaused() && c03959_agb.ayH() != this.Nx.getLongValue()) {
            this.Nx.aN((float)c03959_agb.ayH() / 1000.0f);
        }
        if (c03959_agb.ayW() == C04071_aih.PLAY || c03964_agg.azo().running) {
            this.Nx.aN((float)c03959_agb.ayH() / 1000.0f);
        }
        if (c03964_agg.azo().running) {
            this.NB.aN((float)c03964_agg.azo().getTime() / 1000.0f);
        } else if (c03959_agb.ayW() == C04071_aih.PLAY) {
            this.NB.aN((float)c03959_agb.ayH() / 1000.0f);
        }
        if (c04007_ahW != null && c04007_ahW.aBM() != null && (bl = c04007_ahW.aBM().dK()) != this.ND) {
            this.ND = bl;
            if (this.ND) {
                this.NA.bj(C05125_db.minecraft.getGameSettings().isHideGUI());
                this.Nz.bj(C05125_db.minecraft.getGameSettings().isHideGUI());
            }
        }
        LinkedHashMap<String, List<C03988_ahD>> linkedHashMap = new LinkedHashMap<String, List<C03988_ahD>>();
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        int n = 0;
        for (Map.Entry<String, C03993_ahI> entry : C05125_db.getInstance().fC().ayk().azk().entrySet()) {
            hashMap.put(entry.getKey(), n);
            C03935_agD c03935_agD = (C03935_agD)entry.getValue();
            linkedHashMap.put(entry.getKey(), c03935_agD.aBk());
            ++n;
        }
        for (Map.Entry<String, C03993_ahI> entry : linkedHashMap.entrySet()) {
            for (C03988_ahD c03988_ahD : (List)((Object)entry.getValue())) {
                long l = (long)(this.NC.Gq() * 1000.0f);
                long l2 = (long)(this.NC.Gp() * 1000.0f);
                Integer n2 = (Integer)hashMap.get(entry.getKey());
                Integer n3 = (Integer)hashMap.get(c03988_ahD.getTarget());
                if (c03988_ahD.getTime() < l || c03988_ahD.getTime() > l2 || n2 == null || n3 == null) continue;
                C01699_He c01699_He = this.Ny.get(n2);
                C01699_He c01699_He2 = this.Ny.get(n3);
                float f2 = (float)c03988_ahD.getTime() / (float)(l2 - l);
                float f3 = 5.0f;
                float f4 = 2.0f;
                float f5 = c01699_He2.getY() - c01699_He.getY() + f3;
                float f6 = c01699_He.getX() + c01699_He.getWidth() * f2 - f4 / 2.0f;
                float f7 = c01699_He.getY() + f3;
                if (f5 < 0.0f) {
                    f7 += f5;
                    f5 = -f5;
                }
                C05265_gI.a(f6, f7, f4, f5, new C02797_aCO(-65536));
            }
        }
    }

    @Override
    public boolean a(char c2, int n, boolean bl, boolean bl2) {
        if (bl) {
            C03964_agg c03964_agg = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay();
            if (c03964_agg.azN().aa(n)) {
                C05125_db.getInstance().fI().l(C05936_sr.class);
                return true;
            }
            if (c03964_agg.azL().aa(n)) {
                C05125_db.getInstance().fI().l(C05856_rQ.class);
                return true;
            }
            if (c03964_agg.azK().aa(n)) {
                C06223_yM c06223_yM = C05125_db.getInstance().fI().e(new C05823_qk(C01883_LC.b("Clear Keyframes", new Object[0]), C01883_LC.b("Are you sure you want to clear all keyframes?", new Object[0]), C01883_LC.b("Clear", new Object[0]), C01883_LC.b("Cancel", new Object[0]), new C05910_sR(this)));
                if (c06223_yM != null) {
                    c06223_yM.focus();
                }
            } else if (c03964_agg.azU().aa(n)) {
                this.wv();
            } else if (c03964_agg.azI().aa(n)) {
                this.ww();
            }
            if (n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_F1)) {
                this.NI = !this.NI;
            }
        }
        return super.a(c2, n, bl, bl2);
    }

    @Override
    public boolean aj(int n) {
        int n2;
        int n3 = C06227_yQ.aD(C05125_db.minecraft.kY());
        if (this.NB.H(n3, n2 = C06227_yQ.aE(C05125_db.minecraft.UH() - C05125_db.minecraft.kZ()))) {
            this.NF -= (float)n * (this.NC.Gp() - this.NC.Gq()) * 5.0E-4f;
            this.wu();
        }
        return super.aj(n);
    }

    public void bs(String string) {
        for (C01699_He c01699_He : this.Ny) {
            if (!c01699_He.FK().equals(string)) continue;
            this.NB = c01699_He;
            break;
        }
    }

    public void f(Class<? extends C06223_yM> clazz) {
        this.NH = true;
        this.close();
        C05125_db.getInstance().fI().a(C05893_sA.class, clazz);
    }

    private void a(C03963_agf c03963_agf) {
        float f2 = (float)c03963_agf.azj().ke() / 1000.0f;
        this.Nx.D(0.0f, f2);
        this.Nx.q(c03963_agf.azl());
        this.NB.aJ(f2);
    }

    private C03989_ahE az(int n) {
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().azm();
        C03990_ahF c03990_ahF = c03935_agD.getPaths().get(n);
        C03989_ahE c03989_ahE = null;
        for (C03989_ahE c03989_ahE2 : c03990_ahF.aAY()) {
            float f2;
            float f3 = this.NB.getLongValue();
            if (!(Math.abs(f3 - (f2 = (float)c03989_ahE2.getTime())) < (this.NB.Gp() - this.NB.Gq()) * 1000.0f / 250.0f)) continue;
            c03989_ahE = c03989_ahE2;
            break;
        }
        return c03989_ahE;
    }

    private C03981_agx wt() {
        float f2;
        float f3;
        Vector3dc vector3dc;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null) {
            vector3dc = c02374_UQ.bU(1.0f);
            f3 = c02374_UQ.WK();
            f2 = c02374_UQ.WL();
        } else {
            vector3dc = new Vector3d(0.0, 0.0, 0.0);
            f3 = 0.0f;
            f2 = 0.0f;
        }
        return new C03981_agx(vector3dc.x(), vector3dc.y(), vector3dc.z(), f3, f2, C04006_ahV.aBD());
    }

    private String a(C03935_agD.N05044_a n05044_a) {
        if (n05044_a == C03935_agD.N05044_a.NO_TIMEFRAMES) {
            return C01883_LC.b("There must be at least two time keyframes!", new Object[0]);
        }
        if (n05044_a == C03935_agD.N05044_a.ILLEGAL_BACKWARD) {
            return C01883_LC.b("Time keyframes can't go backward!", new Object[0]);
        }
        if (n05044_a == C03935_agD.N05044_a.NO_CAMERA) {
            return C01883_LC.b("There must be at least two camera keyframes!", new Object[0]);
        }
        return C01883_LC.b("Everything is OK.", new Object[0]);
    }

    private void wu() {
        this.NF = Math.max(0.0f, this.NF);
        float f2 = this.NC.Gp() - this.NC.Gq();
        this.NF = Math.min(this.NF, this.NC.FC() - f2);
        for (C01699_He c01699_He : this.Ny) {
            c01699_He.D(this.NF, this.NF + f2);
        }
    }

    private void wv() {
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().azm();
        C03989_ahE c03989_ahE = c03935_agD.b(c03935_agD.aAo(), this.NB.getLongValue());
        if (c03989_ahE != null) {
            float f2 = C05125_db.getInstance().fC().ayu().ayI();
            long l = c03989_ahE.d(C03936_agE.bdY).get().intValue();
            long l2 = this.Nx.getLongValue() - l;
            if (l2 > 0L) {
                this.NB.aN((float)(c03989_ahE.getTime() + (long)((float)l2 * f2)) / 1000.0f);
            }
        } else {
            this.NB.aN(this.Nx.getValue());
        }
    }

    private void ww() {
        List<C03947_agP> list;
        C04006_ahV c04006_ahV = C05125_db.getInstance().fC().wr().aBP();
        C03981_agx c03981_agx = this.wt();
        C03947_agP c03947_agP = new C03947_agP();
        c03947_agP.eW((int)this.Nx.getLongValue());
        c03947_agP.B(c03981_agx.bdJ.x);
        c03947_agP.C(c03981_agx.bdJ.y);
        c03947_agP.D(c03981_agx.bdJ.z);
        c03947_agP.cQ(c03981_agx.bdK.aAd());
        c03947_agP.setPitch(c03981_agx.bdK.aAe());
        if (c04006_ahV != null) {
            c03947_agP.cR(C04006_ahV.aBD());
        }
        if (!(list = C05125_db.getInstance().fC().ayk().azl()).contains(c03947_agP)) {
            list.add(c03947_agP);
        }
    }

    private C06309_zt d(C05295_gm c05295_gm, String string) {
        return (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-timeline-menu-slide-entry")).d(new C06310_zu[]{new C01593_Fe(c05295_gm, C01883_LC.translate(C03964_agg.bdw, new Object[0])).bT("replay-timeline-menu-slide-keybind"), new C01331_Ah(string).bT("replay-timeline-menu-slide-text")});
    }

    public void wx() {
        C01699_He c01699_He = this.wy();
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().gc(c01699_He.FK());
        Iterator<C03991_ahG> iterator = c01699_He.FF().iterator();
        while (iterator.hasNext()) {
            C03991_ahG c03991_ahG = iterator.next();
            if (!(c03991_ahG instanceof C03989_ahE)) continue;
            C03989_ahE c03989_ahE = (C03989_ahE)c03991_ahG;
            if (c03989_ahE.aAW().contains(C03936_agE.bdY)) {
                c03935_agD.b(c03935_agD.aAo(), c03989_ahE);
            } else {
                c03935_agD.b(c03935_agD.aAp(), c03989_ahE);
            }
            iterator.remove();
        }
    }

    public C01699_He wy() {
        return this.NB;
    }

    public C06309_zt wz() {
        return this.NG;
    }

    public C01711_Hq wA() {
        return this.Nx;
    }

    public List<C01699_He> wB() {
        return this.Ny;
    }

    static /* synthetic */ C01699_He a(C05893_sA c05893_sA) {
        return c05893_sA.NB;
    }

    static /* synthetic */ C01699_He a(C05893_sA c05893_sA, C01699_He c01699_He) {
        c05893_sA.NB = c01699_He;
        return c05893_sA.NB;
    }

    static /* synthetic */ String a(C05893_sA c05893_sA, C03935_agD.N05044_a n05044_a) {
        return c05893_sA.a(n05044_a);
    }

    static /* synthetic */ boolean b(C05893_sA c05893_sA) {
        return c05893_sA.ND;
    }

    static /* synthetic */ C03981_agx c(C05893_sA c05893_sA) {
        return c05893_sA.wt();
    }

    static /* synthetic */ C01711_Hq d(C05893_sA c05893_sA) {
        return c05893_sA.Nx;
    }

    static /* synthetic */ List e(C05893_sA c05893_sA) {
        return c05893_sA.Ny;
    }

    static /* synthetic */ void f(C05893_sA c05893_sA) {
        c05893_sA.wu();
    }
}

