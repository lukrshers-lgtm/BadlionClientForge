/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04280_ame;
import net.badlion.a.C04284_ami;
import net.badlion.a.C04288_amm;
import net.badlion.a.C04289_amn;
import net.badlion.a.C04291_amp;
import net.badlion.a.C04293_amr;
import net.badlion.a.C04611_asr;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07002_bi;
import net.badlion.clientcommon.util.C07034_ci;
import net.badlion.clientcommon.util.Pair;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C04282_amg {
    private static final double[] bxf = new double[]{0.5, 0.2, 0.5};
    private static final C02797_aCO bxg = new C02797_aCO(-65536);
    private static final double bxh = 2.0;
    private static final double bxi = 1.0;
    private final C04280_ame bxc;
    private C02444_Vh bxj;

    public C04282_amg(C04280_ame c04280_ame) {
        this.bxc = c04280_ame;
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            bxf[1] = bxf[1] + 0.3;
        }
    }

    public void a(C04284_ami c04284_ami, float f2, List<int[]> list) {
        Pair pair;
        Object object2;
        Optional<C04205_alI> optional = this.bxc.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        Object object3 = c04284_ami.aMY().aNe().iterator();
        while (object3.hasNext()) {
            object2 = object3.next();
            double[] object4 = optional.get().J(((C04293_amr.N05454_a)object2).pos.x, ((C04293_amr.N05454_a)object2).pos.y, ((C04293_amr.N05454_a)object2).pos.z);
            C07034_ci.a(object4[0] + 0.5, object4[1] + 1.7, object4[2] + 0.5, ((C04293_amr.N05454_a)object2).text, false, true, false, false, 1.0f, C02797_aCO.afV, f2);
        }
        if (c04284_ami.getIndex() > 0 && !((C04284_ami)(object3 = c04284_ami.aMX().aMi().get(c04284_ami.getIndex() - 1))).aMW().isEmpty() && ((Pair)(object2 = ((C04284_ami)object3).aMW().get(((C04284_ami)object3).aMW().size() - 1))).getA() == C04288_amm.ITEM_DROP) {
            this.a(f2, list, optional.get(), (Pair<C04288_amm, int[]>)object2, false, false);
        }
        if (!c04284_ami.aMV().isEmpty() && (this.bxc.aMB() || c04083_ait.secretRoutesNamesAtStart.isTrue() && c04284_ami.getIndex() == 0)) {
            object3 = c04284_ami.aMV().get(0);
            object2 = optional.get().J((double)object3[0] - 0.5, (double)(object3[1] + 2), (double)object3[2] - 0.5);
            C07034_ci.a((double)object2[0], (double)object2[1], (double)object2[2], c04284_ami.aMX().aMn(), false, true, false, true, 1.0f, c04083_ait.secretRoutesNameColor, f2);
        }
        if (c04083_ait.secretRoutesPathType != C04289_amn.PARTICLES && c04083_ait.secretRoutesPathType != C04289_amn.NONE) {
            C04282_amg.a(c04284_ami.aMV(), optional.get(), c04083_ait.secretRoutesPathType, bxg, f2);
        }
        object3 = new ArrayList();
        for (Pair pair2 : c04284_ami.aMW()) {
            if (pair2.getA() != C04288_amm.PEARL) continue;
            object3.add(pair2);
        }
        for (Pair pair3 : c04284_ami.aMW()) {
            if (pair3.getA() == C04288_amm.PEARL) continue;
            object3.add(pair3);
        }
        object2 = new HashSet();
        HashSet<Pair> hashSet = new HashSet<Pair>();
        HashSet<String> hashSet2 = new HashSet<String>();
        ArrayList<int[]> arrayList = new ArrayList<int[]>();
        ArrayList<int[]> arrayList2 = new ArrayList<int[]>();
        Iterator iterator = object3.iterator();
        while (iterator.hasNext()) {
            pair = (Pair)iterator.next();
            if (this.a(list, optional.get(), pair, arrayList, arrayList2)) {
                object2.add(pair);
            }
            if (hashSet2.add(((int[])pair.getB())[0] + "," + ((int[])pair.getB())[1] + "," + ((int[])pair.getB())[2])) continue;
            hashSet.add(pair);
        }
        for (int i = object3.size() - 1; i >= 0; --i) {
            pair = (Pair)object3.get(i);
            this.a(f2, list, optional.get(), pair, object2.contains(pair), hashSet.contains(pair));
        }
    }

    private boolean a(List<int[]> list, C04205_alI c04205_alI, Pair<C04288_amm, int[]> pair, List<int[]> list2, List<int[]> list3) {
        C04288_amm c04288_amm = pair.getA();
        if (!c04288_amm.shouldRender()) {
            return false;
        }
        int[] nArray = pair.getB();
        int[] nArray3 = c04205_alI.h(nArray);
        boolean bl = list.stream().anyMatch(nArray2 -> nArray2[0] == nArray3[0] && nArray2[1] == nArray3[1] && nArray2[2] == nArray3[2]);
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        boolean bl2 = c04083_ait.secretRoutesDisableHelpText.isFalse();
        if (bl2) {
            for (int[] nArray4 : list3) {
                if (nArray4[0] != nArray3[1] || nArray4[1] != nArray3[1] || nArray4[2] != nArray3[2]) continue;
                bl2 = false;
                break;
            }
        }
        if (bl2 && c04288_amm == C04288_amm.BREAK_BLOCK) {
            for (int[] nArray4 : list2) {
                double d2 = Math.pow(nArray4[0] - nArray3[0], 2.0) + Math.pow(nArray4[1] - nArray3[1], 2.0) + Math.pow(nArray4[2] - nArray3[2], 2.0);
                if (!(d2 < 100.0)) continue;
                bl2 = false;
                break;
            }
            if (bl2) {
                list2.add(nArray3);
            }
        }
        if (!bl && bl2) {
            list3.add(nArray3);
            return true;
        }
        return false;
    }

    private void a(float f2, List<int[]> list, C04205_alI c04205_alI, Pair<C04288_amm, int[]> pair, boolean bl, boolean bl2) {
        double d2;
        C04288_amm c04288_amm = pair.getA();
        if (!c04288_amm.shouldRender()) {
            return;
        }
        int[] nArray = pair.getB();
        int[] nArray3 = c04205_alI.h(nArray);
        boolean bl3 = list.stream().anyMatch(nArray2 -> nArray2[0] == nArray3[0] && nArray2[1] == nArray3[1] && nArray2[2] == nArray3[2]);
        double d3 = (double)nArray3[0] + (bl2 ? 0.1 : 0.0);
        double d4 = (double)nArray3[1] + (bl2 ? 0.1 : 0.0);
        double d5 = (double)nArray3[2] + (bl2 ? 0.1 : 0.0);
        double d6 = d2 = bl2 ? 0.8 : 1.0;
        if (!bl3 && c04288_amm != C04288_amm.BREAK_BLOCK) {
            C07034_ci.a(d3, d4, d5, d2, d2, d2, c04288_amm.getColorAlpha(), true, 1.0f, true, f2);
        }
        C07034_ci.a(d3, d4, d5, d2, d2, d2, bl3 ? c04288_amm.getColorAlpha() : c04288_amm.getColor(), false, 3.0f, false, f2);
        if (bl) {
            C07034_ci.a((double)nArray3[0] + 0.5, (double)nArray3[1] + (bl2 ? 0.3 : 0.5), (double)nArray3[2] + 0.5, c04288_amm.getText(), false, true, false, f2);
        }
        if (c04288_amm == C04288_amm.PEARL) {
            Vector3d vector3d;
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            Vector3d vector3d2 = new Vector3d(c02374_UQ.lO(), c02374_UQ.lP(), c02374_UQ.lQ());
            boolean bl4 = vector3d2.distanceSquared((Vector3dc)(vector3d = new Vector3d((double)nArray3[0] + 0.5, (double)nArray3[1] + 0.5, (double)nArray3[2] + 0.5))) > 25.0;
            C04611_asr.N05861_a n05861_a = null;
            if (bl4 && (n05861_a = C04611_asr.a(new Vector3d((double)nArray3[0] + 0.5, (double)nArray3[1] + 0.5, (double)nArray3[2] + 0.5), true)).baK() != null && vector3d.distanceSquared((Vector3dc)n05861_a.baK()) > 4.0) {
                bl4 = false;
            }
            if (bl4) {
                Vector3d vector3d3 = n05861_a.baI().normalize(2.0);
                double d7 = C05125_db.minecraft.UQ().bV(f2) + vector3d3.x;
                double d8 = C05125_db.minecraft.UQ().bW(f2) + (double)C05125_db.minecraft.UQ().Zu() + vector3d3.y;
                double d9 = C05125_db.minecraft.UQ().bX(f2) + vector3d3.z;
                C07034_ci.a((double)nArray3[0] + 0.5, (double)nArray3[1] + 0.5, (double)nArray3[2] + 0.5, d7, d8, d9, c04288_amm.getColor(), 2.0f, false, f2);
                C05125_db.iW.aet();
                Vector3d vector3d4 = C07002_bi.l(C05125_db.ja.aff());
                C05125_db.iW.b((Vector3dc)vector3d4.negate());
                C05125_db.iW.z(d7, d8, d9);
                C05125_db.iW.adY();
                C05125_db.iW.dM(false);
                C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
                float f3 = -c02460_Vx.getPlayerViewY();
                float f4 = c02460_Vx.getPlayerViewX();
                C05125_db.iW.A(f3, 0.0f, 1.0f, 0.0f);
                C05125_db.iW.A(f4, 1.0f, 0.0f, 0.0f);
                C05125_db.iW.y(0.01, 0.01, 0.01);
                if (this.bxj == null) {
                    this.bxj = C05125_db.minecraft.UX().b(C02449_Vm.ENDER_PEARL);
                }
                C05125_db.minecraft.UW().a(this.bxj, -8, -8, false, true);
                C05125_db.iW.adZ();
                C05125_db.iW.dM(true);
                C05125_db.iW.aeu();
            }
        }
    }

    public void i(C04284_ami c04284_ami) {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.secretRoutesPathType != C04289_amn.PARTICLES) {
            return;
        }
        Optional<C04205_alI> optional = this.bxc.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            return;
        }
        int[] nArray = null;
        for (int[] nArray2 : c04284_ami.aMV()) {
            int[] nArray3 = optional.get().h(nArray2);
            if (nArray != null) {
                C04291_amp.a(nArray, nArray3, bxf, C03456_aOl.FLAME);
            }
            nArray = nArray3;
        }
    }

    public static void a(List<int[]> list, C04205_alI c04205_alI, C04289_amn c04289_amn, C02797_aCO c02797_aCO, float f2) {
        boolean bl = c04289_amn == C04289_amn.ARROW || c04289_amn == C04289_amn.ARROW_DASHED;
        boolean bl2 = c04289_amn == C04289_amn.ARROW_DASHED || c04289_amn == C04289_amn.LINE_DASHED;
        int[] nArray = null;
        double d2 = 3.0;
        double d3 = (double)(-System.currentTimeMillis()) / 1000.0 % d2 + d2;
        boolean bl3 = false;
        for (int[] nArray2 : list) {
            if (nArray != null) {
                d3 -= Math.sqrt(Math.pow(nArray2[0] - nArray[0], 2.0) + Math.pow(nArray2[1] - nArray[1], 2.0) + Math.pow(nArray2[2] - nArray[2], 2.0));
            }
            nArray = nArray2;
        }
        if ((d3 = d3 % d2 + d2) > 2.0 && bl2) {
            bl3 = true;
            d3 -= 2.0;
        }
        nArray = null;
        Iterator<int[]> iterator = list.iterator();
        while (iterator.hasNext()) {
            int[] nArray2;
            int[] nArray3 = nArray2 = iterator.next();
            if (c04205_alI != null) {
                nArray3 = c04205_alI.h(nArray2);
            }
            if (nArray != null) {
                Vector3d vector3d = new Vector3d((double)nArray[0] + bxf[0], (double)nArray[1] + bxf[1], (double)nArray[2] + bxf[2]);
                Vector3d vector3d2 = new Vector3d((double)nArray3[0] + bxf[0], (double)nArray3[1] + bxf[1], (double)nArray3[2] + bxf[2]);
                double d4 = vector3d.distance((Vector3dc)vector3d2);
                d3 += d4;
                while (bl2) {
                    double d5 = bl3 ? 1.0 : 2.0;
                    if (!(d3 > d5)) break;
                    double d6 = bl3 ? 1.0 : 2.0;
                    double d7 = d3 - d6;
                    Vector3d vector3d3 = vector3d2.sub((Vector3dc)vector3d, new Vector3d());
                    Vector3d vector3d4 = vector3d.add((Vector3dc)vector3d3.normalize(d4 - d7, new Vector3d()), new Vector3d());
                    d3 -= d3 - d7;
                    if (!bl3) {
                        C07034_ci.a((Vector3dc)vector3d, (Vector3dc)vector3d4, c02797_aCO, 2.0f, true, bl, f2);
                    }
                    bl3 = !bl3;
                    vector3d = vector3d4;
                    d4 = vector3d.distance((Vector3dc)vector3d2);
                }
                if (!bl3) {
                    C07034_ci.a((Vector3dc)vector3d, (Vector3dc)vector3d2, c02797_aCO, 2.0f, true, bl && !bl2, f2);
                }
            }
            nArray = nArray3;
        }
    }
}

