/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02368_UK;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03843_aeR;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04115_ajY;
import net.badlion.a.C04301_amz;
import net.badlion.a.C04318_anP;
import net.badlion.a.C04356_aoA;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04600_asg;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04619_asz;
import net.badlion.a.C05125_db;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05176_eZ;
import net.badlion.a.C05218_fO;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05249_ft;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.C06451_b;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.FishingData;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07002_bi;
import net.badlion.clientcommon.util.C07022_cB;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C06452_c
extends C04054_aiQ {
    private static final int byy = 3;
    private static final int byz = 200;
    private N07904_a byA = null;
    private long byB = 0L;
    private boolean byC = false;
    private double byD = -1.0;
    private long byE = -1L;
    private double byF;
    private double byG;
    private double byH;
    private boolean byI;
    private final Map<Integer, C02367_UJ> byJ = new HashMap<Integer, C02367_UJ>();
    private final List<N07907_d> byK = new ArrayList<N07907_d>();
    private C02367_UJ byL;

    private boolean L(double d2, double d3, double d4) {
        double d5 = Math.abs(d2 - d3);
        if (d5 > 180.0) {
            d5 = 360.0 - d5;
        }
        return d5 <= d4;
    }

    private double f(double d2, double d3) {
        double d4;
        double d5 = Math.toDegrees(Math.acos(d2 / (double)0.04f));
        double d6 = Math.toDegrees(Math.asin(d3 / (double)0.04f));
        if (d2 < 0.0) {
            d6 = 180.0 - d6;
        }
        if (d3 < 0.0) {
            d5 = 360.0 - d5;
        }
        d5 %= 360.0;
        d6 %= 360.0;
        if (d5 < 0.0) {
            d5 += 360.0;
        }
        if (d6 < 0.0) {
            d6 += 360.0;
        }
        if ((d4 = d5 - d6) < -180.0) {
            d4 += 360.0;
        }
        if (d4 > 180.0) {
            d4 -= 360.0;
        }
        return d6 + d4 / 2.0;
    }

    public void aOd() {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().enableBaitList.isTrue()) {
            C04083_ait.bhx.aEt();
        }
        if (!this.aOf()) {
            this.aOe();
        }
    }

    @C04045_aiH
    private void c(C05172_eV c05172_eV) {
        C02367_UJ c02367_UJ = c05172_eV.kw();
        if (c02367_UJ.XN()) {
            this.byJ.put(c02367_UJ.WC(), c02367_UJ);
        }
    }

    @C04045_aiH
    private void a(C05176_eZ c05176_eZ) {
        C02367_UJ c02367_UJ = c05176_eZ.kw();
        if (c02367_UJ.XN()) {
            this.byJ.remove(c02367_UJ.WC());
        }
    }

    private void aOe() {
        if (C04083_ait.bhx.aEn() && this.byA == null && C04617_asx.isOnSkyblock() && !C04617_asx.isInDungeon()) {
            this.byA = new N07904_a(C04617_asx.getCurrentIsland());
        }
    }

    public boolean aOf() {
        return this.byA != null;
    }

    @C04049_aiL(aDU=20)
    private boolean aOg() {
        if (this.byA == null) {
            return true;
        }
        if (!C04617_asx.isOnSkyblock()) {
            C04600_asg.aRU().aRQ().P(this.byA.aOq());
            C04083_ait.bhr.save();
            this.byA = null;
            return true;
        }
        C04617_asx.N05870_b n05870_b = C04617_asx.getCurrentIsland();
        boolean bl = n05870_b != null && (this.byA.aOn() == null || this.byA.aOn() != n05870_b);
        int n = 120000;
        if (bl || !this.byC && this.byB + (long)n < System.currentTimeMillis()) {
            C04600_asg.aRU().aRQ().P(this.byA.aOq());
            C04083_ait.bhr.save();
            this.byA = null;
            this.byJ.clear();
            return true;
        }
        return false;
    }

    @C04049_aiL(aDU=20)
    private void tick() {
        long l = System.currentTimeMillis();
        ArrayList<N07907_d> arrayList = new ArrayList<N07907_d>();
        for (N07907_d n07907_d : this.byK) {
            if (l - n07907_d.aOr().tL <= 700L) continue;
            arrayList.add(n07907_d);
        }
        this.byK.retainAll(arrayList);
    }

    private N07905_b a(C02367_UJ c02367_UJ, double d2, double d3, double d4, double d5, double d6) {
        double d7;
        float f2;
        double d8 = d3 - c02367_UJ.lP();
        float f3 = f2 = this.byI ? 1.5f : 0.5f;
        if (Math.abs(d8) > (double)f2) {
            return N07905_b.NONE;
        }
        double d9 = d2 - c02367_UJ.lO();
        double d10 = Math.sqrt(d9 * d9 + (d7 = d4 - c02367_UJ.lQ()) * d7);
        if (d10 < 0.2) {
            return N07905_b.EITHER;
        }
        float f4 = (float)Math.toDegrees(Math.atan2(0.03125, d10)) * 1.5f;
        float f5 = (float)Math.toDegrees(Math.atan2(d9, d7));
        if ((f5 %= 360.0f) < 0.0f) {
            f5 += 360.0f;
        }
        if (this.L(d5, f5, f4)) {
            return N07905_b.ANGLE1;
        }
        if (this.L(d6, f5, f4)) {
            return N07905_b.ANGLE2;
        }
        return N07905_b.NONE;
    }

    @C04045_aiH
    private void c(C05249_ft c05249_ft) {
        boolean bl;
        if (!C04054_aiQ.getSkyblockAddons().enableFishTracker.isTrue() && !C04054_aiQ.getSkyblockAddons().aCV()) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || this.byJ.isEmpty()) {
            return;
        }
        C02368_UK c02368_UK = c05249_ft.lq();
        if (c02368_UK == null) {
            return;
        }
        double d2 = C02524_XH.d(c02374_UQ.lO(), c02374_UQ.lP(), c02374_UQ.lQ(), c02368_UK.lO(), c02368_UK.lP(), c02368_UK.lQ());
        boolean bl2 = bl = this.aOm() ? c02368_UK.Ya() : c02368_UK.XZ();
        if (d2 <= 250.0 && this.aOj() && bl && Math.abs(c05249_ft.lo() - (double)0.01f) < (double)0.001f) {
            double d3 = this.f(c05249_ft.ln(), -c05249_ft.lp());
            double d4 = this.f(-c05249_ft.ln(), c05249_ft.lp());
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
            for (C02367_UJ c02367_UJ : this.byJ.values()) {
                if (c02367_UJ.isDead() || arrayList.contains(c02367_UJ.WC()) || arrayList2.contains(c02367_UJ.WC())) continue;
                N07905_b n07905_b = this.a(c02367_UJ, c05249_ft.lk(), c05249_ft.ll(), c05249_ft.lm(), d3, d4);
                if (n07905_b == N07905_b.ANGLE1) {
                    arrayList.add(c02367_UJ.WC());
                    continue;
                }
                if (n07905_b == N07905_b.ANGLE2) {
                    arrayList2.add(c02367_UJ.WC());
                    continue;
                }
                if (n07905_b != N07905_b.EITHER) continue;
                arrayList.add(c02367_UJ.WC());
                arrayList2.add(c02367_UJ.WC());
            }
            if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
                boolean bl3 = false;
                long l = System.currentTimeMillis();
                for (N07907_d iterator : this.byK) {
                    double d5;
                    ArrayList<Integer> arrayList3;
                    N07906_c n07906_c = iterator.aOr();
                    if (l - n07906_c.tL > 200L) continue;
                    if (this.L(n07906_c.byN, d3, 16.0)) {
                        arrayList3 = arrayList;
                        d5 = d3;
                    } else {
                        if (!this.L(n07906_c.byN, d4, 16.0)) continue;
                        arrayList3 = arrayList2;
                        d5 = d4;
                    }
                    if (Collections.disjoint(iterator.aOs(), arrayList3)) continue;
                    HashSet<Integer> hashSet = new HashSet<Integer>();
                    Iterator iterator2 = arrayList3.iterator();
                    while (iterator2.hasNext()) {
                        C02367_UJ c02367_UJ;
                        int n = (Integer)iterator2.next();
                        if (!iterator.aOs().contains(n) || !n07906_c.byQ.containsKey(n) || (c02367_UJ = this.byJ.get(n)) == null || c02367_UJ.isDead()) continue;
                        double d6 = n07906_c.byQ.get(n);
                        double d7 = c02367_UJ.lO() - c05249_ft.lk();
                        double d8 = c02367_UJ.lQ() - c05249_ft.lm();
                        double d9 = Math.sqrt(d7 * d7 + d8 * d8);
                        double d10 = d6 - d9;
                        if (!(d9 < 0.2) && (!(d10 > -0.1) || !(d10 < 0.3))) continue;
                        if (c02374_UQ.Zk() != null && c02374_UQ.Zk().WC() == n && n07906_c.byM > 3) {
                            double d11 = C02524_XH.d(c02367_UJ.lO(), c02367_UJ.lP(), c02367_UJ.lQ(), c02368_UK.lO(), c02368_UK.lP(), c02368_UK.lQ());
                            if (this.byD <= -1.0 || this.byE <= -1L) {
                                this.byD = d11;
                                this.byE = System.currentTimeMillis();
                                continue;
                            }
                            if (d11 > this.byD && System.currentTimeMillis() - this.byE >= 200L) {
                                this.byD = -1.0;
                                this.byE = -1L;
                                continue;
                            }
                            if (d11 < this.byD) {
                                this.byD = d11;
                                this.byE = System.currentTimeMillis();
                                this.byF = c02368_UK.lO();
                                this.byG = c02368_UK.lP();
                                this.byH = c02368_UK.lQ();
                                C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                                if (d11 <= 0.15 && (c04083_ait.playFishNotificationSound.isTrue() || c04083_ait.aCV())) {
                                    c02374_UQ.b("note.pling", 1.0f, 1.0f);
                                }
                            }
                        }
                        n07906_c.byQ.put(n, d9);
                        hashSet.add(n);
                    }
                    if (hashSet.isEmpty()) continue;
                    iterator.aOs().retainAll(hashSet);
                    n07906_c.byQ.keySet().retainAll(hashSet);
                    n07906_c.tL = l;
                    ++n07906_c.byM;
                    n07906_c.byN = d5;
                    bl3 = true;
                }
                if (!bl3) {
                    Object object;
                    arrayList.removeAll(arrayList2);
                    if (!arrayList.isEmpty()) {
                        object = new N07906_c(l, d3, c05249_ft.lk(), c05249_ft.lm());
                        for (Integer n : arrayList) {
                            C02367_UJ c02367_UJ = this.byJ.get(n);
                            if (n == null || c02367_UJ.isDead()) continue;
                            double d12 = c02367_UJ.lO() - c05249_ft.lk();
                            double d13 = c02367_UJ.lQ() - c05249_ft.lm();
                            double d14 = Math.sqrt(d12 * d12 + d13 * d13);
                            ((N07906_c)object).byQ.put(n, d14);
                        }
                        this.byK.add(new N07907_d((N07906_c)object, arrayList));
                    } else if (!arrayList2.isEmpty()) {
                        object = new N07906_c(l, d4, c05249_ft.lk(), c05249_ft.lm());
                        for (Integer n : arrayList2) {
                            C02367_UJ c02367_UJ = this.byJ.get(n);
                            if (n == null || c02367_UJ.isDead()) continue;
                            double d15 = c02367_UJ.lO() - c05249_ft.lk();
                            double d16 = c02367_UJ.lQ() - c05249_ft.lm();
                            double d17 = Math.sqrt(d15 * d15 + d16 * d16);
                            ((N07906_c)object).byQ.put(n, d17);
                        }
                        this.byK.add(new N07907_d((N07906_c)object, arrayList2));
                    }
                }
            }
        }
    }

    @C04045_aiH
    private void a(C05228_fY c05228_fY) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.enableFishTracker.isTrue()) {
            return;
        }
        if (!(C04083_ait.bhx.aEn() && this.aOj() || !(this.byD > 0.0) && this.byE <= 0L)) {
            this.byD = -1.0;
            this.byE = -1L;
            return;
        }
        if (this.byD > 0.0 && this.byD < 8.5 && this.byE > 0L && this.aOj()) {
            C06451_b c06451_b = c04083_ait.fishTrackerMarker;
            C02797_aCO c02797_aCO = this.byD <= 0.15 ? C02489_WZ.DARK_RED.getModColor() : (this.byD <= 2.0 ? C02489_WZ.RED.getModColor() : (this.byD <= 5.0 ? C02489_WZ.GOLD.getModColor() : C02489_WZ.GRAY.getModColor()));
            if (c06451_b == C06451_b.NUMBERS) {
                C07022_cB.a(new C07022_cB.N08611_a((int)this.byD + "m", c02797_aCO), false, true, this.byF, this.byG, this.byH);
            } else {
                try (C06920_aF.N08490_b n08490_b = C06920_aF.push(true);){
                    C05125_db.iW.aet();
                    C05125_db.iW.aea();
                    C05125_db.iW.n(770, 771, 1, 0);
                    C05125_db.iW.dg(7425);
                    C05125_db.iW.i(516, 0.0f);
                    C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
                    C05125_db.iW.dM(false);
                    C05125_db.iW.adY();
                    C05125_db.jl.lZ(C03843_aeR.DANGER.getTextureKey());
                    float f2 = C02524_XH.v((float)(1.0 / this.byD), 0.45f, 1.0f);
                    Vector3f vector3f = C07002_bi.N(f2 / 2.0f, f2 / 2.0f, 0.0f);
                    Vector3f vector3f2 = C07002_bi.N(f2 / 2.0f, -f2 / 2.0f, 0.0f);
                    Vector3f vector3f3 = C07002_bi.N(-f2 / 2.0f, -f2 / 2.0f, 0.0f);
                    Vector3f vector3f4 = C07002_bi.N(-f2 / 2.0f, f2 / 2.0f, 0.0f);
                    float f3 = 0.0f;
                    float f4 = (float)Math.toRadians(-90.0);
                    if (C05125_db.minecraft.kA() != null) {
                        f3 = (float)Math.toRadians(-C05125_db.minecraft.getRenderManager().getPlayerViewY());
                        f4 = (float)Math.toRadians(C05125_db.minecraft.getRenderManager().getPlayerViewX());
                    }
                    Quaternionf quaternionf = C07002_bi.a(C07002_bi.H(f3, 0.0f, 1.0f, 0.0f));
                    Quaternionf quaternionf2 = C07002_bi.a(C07002_bi.H(f4, 1.0f, 0.0f, 0.0f));
                    float f5 = (float)C05125_db.minecraft.getRenderManager().act();
                    float f6 = (float)C05125_db.minecraft.getRenderManager().acu();
                    float f7 = (float)C05125_db.minecraft.getRenderManager().acv();
                    Vector3f vector3f5 = C07002_bi.N(f5, f6, f7);
                    Vector3f vector3f6 = C07002_bi.N((float)this.byF, (float)this.byG, (float)this.byH);
                    vector3f.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f6).sub((Vector3fc)vector3f5);
                    vector3f2.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f6).sub((Vector3fc)vector3f5);
                    vector3f3.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f6).sub((Vector3fc)vector3f5);
                    vector3f4.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f6).sub((Vector3fc)vector3f5);
                    C05125_db.ja.A(vector3f.x, vector3f.y, vector3f.z).b(0.0, 0.0).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
                    C05125_db.ja.A(vector3f2.x, vector3f2.y, vector3f2.z).b(0.0, 1.0).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
                    C05125_db.ja.A(vector3f3.x, vector3f3.y, vector3f3.z).b(1.0, 1.0).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
                    C05125_db.ja.A(vector3f4.x, vector3f4.y, vector3f4.z).b(1.0, 0.0).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
                    C05125_db.ja.RI();
                    C05125_db.iW.adZ();
                    C05125_db.iW.dM(true);
                    C05125_db.iW.aeu();
                }
            }
        }
    }

    public void c(C04356_aoA c04356_aoA) {
        FishingData.Event event = C04083_ait.bhL.aOh();
        FishingData.a a2 = C04600_asg.aRU().aRQ().a(event);
        FishingData.a a3 = C04600_asg.aRU().fK(true).a(event);
        if (c04356_aoA.getId().equals("YETI") || c04356_aoA.getId().equals("SEA_EMPEROR") || c04356_aoA.getId().equals("LORD_JAWBUS")) {
            a2.Q(System.currentTimeMillis());
            a2.fH(0);
            a3.Q(System.currentTimeMillis());
            a3.fH(0);
        }
        a2.b(c04356_aoA);
        a3.b(c04356_aoA);
        a2.fD(a2.aNX() + 1);
        if (C04600_asg.bat()) {
            a3.fD(a3.aNX() + 1);
        }
        C04083_ait.bhr.save();
    }

    @C04045_aiH
    private void a(C05218_fO c05218_fO) {
        if (c05218_fO.lH() && c05218_fO.lI().bav() == C04115_ajY.FISHING && this.byA != null) {
            this.byA.Q(this.byA.aOq() + c05218_fO.lJ());
        }
    }

    public boolean a(C04318_anP c04318_anP) {
        return c04318_anP.aQC().e(C04115_ajY.FISHING);
    }

    public FishingData.Event aOh() {
        int n;
        long l = C04569_asB.baV();
        if (l >= 243L && l <= 251L) {
            return FishingData.Event.SPOOKY;
        }
        if (C04083_ait.bhM.a(C04301_amz.N05468_c.FISHING_FESTIVAL) ? (n = C04569_asB.baX()) <= 3 : C04083_ait.bhM.a(C04301_amz.N05468_c.EXTRA_EVENT) && l >= 177L && l <= 179L) {
            return FishingData.Event.FESTIVAL;
        }
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        if (c04617_asx == C04617_asx.JERRY_POND || c04617_asx == C04617_asx.JERRYS_WORKSHOP) {
            return FishingData.Event.WINTER;
        }
        if (c04617_asx != null && c04617_asx.isInNether()) {
            return FishingData.Event.CRIMSON_ISLE;
        }
        if (c04617_asx != null && c04617_asx.isCrystalHollows()) {
            return FishingData.Event.CRYSTAL_HOLLOWS;
        }
        if (c04617_asx == C04617_asx.OASIS) {
            return FishingData.Event.OASIS;
        }
        return FishingData.Event.NORMAL;
    }

    public boolean D(C02367_UJ c02367_UJ) {
        if (this.byL == null || !c02367_UJ.WD() || c02367_UJ.lb()) {
            return false;
        }
        boolean bl = C04619_asz.aa(c02367_UJ);
        if (!bl) {
            return false;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.hidePlayersNearFishingBob.isFalse()) {
            return false;
        }
        int n = c04083_ait.hidePlayersNearFishingBobRadius.intValue();
        return c02367_UJ.f(this.byL) < (double)(n * n);
    }

    public void E(C02367_UJ c02367_UJ) {
        this.byL = c02367_UJ;
    }

    public N07904_a aOi() {
        return this.byA;
    }

    public void R(long l) {
        this.byB = l;
    }

    public void fB(boolean bl) {
        this.byC = bl;
    }

    public boolean aOj() {
        if (this.byC && !C04083_ait.bhx.aEn()) {
            this.byC = false;
            return false;
        }
        return this.byC;
    }

    public long aOk() {
        return this.byB;
    }

    public double aOl() {
        return C04600_asg.aRU().aRQ().aNW();
    }

    public void fC(boolean bl) {
        this.byI = bl;
    }

    public boolean aOm() {
        return this.byI;
    }

    private static enum N07905_b {
        NONE,
        EITHER,
        ANGLE1,
        ANGLE2;

    }

    public static class N07906_c {
        public int byM = 0;
        public long tL;
        public double byN;
        public double byO;
        public double byP;
        public final Map<Integer, Double> byQ = new HashMap<Integer, Double>();

        public N07906_c(long l, double d2, double d3, double d4) {
            this.tL = l;
            this.byN = d2;
            this.byO = d3;
            this.byP = d4;
        }
    }

    public static class N07907_d {
        private final N07906_c byR;
        private final List<Integer> byS;

        public N07907_d(N07906_c n07906_c, List<Integer> list) {
            this.byR = n07906_c;
            this.byS = list;
        }

        public N07906_c aOr() {
            return this.byR;
        }

        public List<Integer> aOs() {
            return this.byS;
        }
    }

    @C02744_aBO
    public static class N07904_a {
        private final C04617_asx.N05870_b locationStartedAt;
        private final long timeStarted;
        private double xpGained;
        private int seaCreaturesCaught;

        public N07904_a(C04617_asx.N05870_b n05870_b) {
            this.locationStartedAt = n05870_b;
            this.timeStarted = System.currentTimeMillis();
        }

        public C04617_asx.N05870_b aOn() {
            return this.locationStartedAt;
        }

        public int aOo() {
            return this.seaCreaturesCaught;
        }

        public void fI(int n) {
            this.seaCreaturesCaught = n;
        }

        public long aOp() {
            return this.timeStarted;
        }

        public double aOq() {
            return this.xpGained;
        }

        public void Q(double d2) {
            this.xpGained = d2;
        }
    }
}

