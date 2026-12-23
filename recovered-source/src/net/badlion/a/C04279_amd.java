/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04284_ami;
import net.badlion.a.C04288_amm;
import net.badlion.a.C04297_amv;
import net.badlion.a.C04480_aqS;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05221_fR;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06592_x;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.Pair;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C04279_amd {
    private static final List<N05439_a> bwN = new ArrayList<N05439_a>();
    private static int adj = 0;
    private static C04205_alI bwa = null;

    public static void cZ(float f2) {
        List<int[]> list = C04083_ait.bir.aME();
        C04083_ait.bir.aMA().forEach(c04284_ami -> C04083_ait.bir.aMD().a((C04284_ami)c04284_ami, f2, list));
        C04083_ait.bir.aMJ().ifPresent(c04278_amc -> c04278_amc.aMi().forEach(c04284_ami -> C04083_ait.bir.aMD().a((C04284_ami)c04284_ami, f2, list)));
    }

    public static void KO() {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            C04279_amd.aMr();
            return;
        }
        if (C05125_db.minecraft.UQ() == null) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C04205_alI c04205_alI = C04083_ait.bir.aMG().orElse(null);
        if (c04205_alI != bwa) {
            bwa = c04205_alI;
            C04279_amd.aMr();
        }
        C04083_ait.bir.aMC().KO();
        if (++adj > 100) {
            C04083_ait.bir.aMv();
            adj = 0;
        }
        if (adj % 5 == 0) {
            C04083_ait.bir.aMA().forEach(c04284_ami -> C04083_ait.bir.aMD().i((C04284_ami)c04284_ami));
            C04083_ait.bir.aMJ().ifPresent(c04278_amc -> c04278_amc.aMi().forEach(c04284_ami -> C04083_ait.bir.aMD().i((C04284_ami)c04284_ami)));
            if (!C04083_ait.bir.aMC().aMQ() && c04205_alI != null && c04205_alI.aLT()) {
                C04083_ait.bir.aMA().forEach(c04284_ami -> {
                    boolean bl;
                    if (c04284_ami.aMW().isEmpty()) {
                        return;
                    }
                    Pair<C04288_amm, int[]> pair = c04284_ami.aMW().get(c04284_ami.aMW().size() - 1);
                    C04288_amm c04288_amm = pair.getA();
                    boolean bl2 = bl = c04288_amm == C04288_amm.SKULL;
                    if (c04288_amm != C04288_amm.ITEM_DROP && !bl) {
                        return;
                    }
                    int[] nArray = c04205_alI.h(pair.getB());
                    double d2 = Math.pow(c02374_UQ.lO() - (double)nArray[0], 2.0) + Math.pow(c02374_UQ.lP() - (double)nArray[1], 2.0) + Math.pow(c02374_UQ.lQ() - (double)nArray[2], 2.0);
                    if (d2 < 25.0) {
                        C02541_XY c02541_XY;
                        if (bl && !(c02541_XY = c02599_Yd.k(C05125_db.minecraft.Vs().T(nArray[0], nArray[1], nArray[2]))).akL()) {
                            return;
                        }
                        C04083_ait.bir.a(nArray, bl);
                    }
                });
            }
        }
        Iterator<N05439_a> iterator = bwN.iterator();
        while (iterator.hasNext()) {
            N05439_a n05439_a = iterator.next();
            if (!n05439_a.aMt().isDead()) continue;
            iterator.remove();
            int[] nArray = new int[]{(int)Math.floor(c02374_UQ.lO()), (int)c02374_UQ.lP(), (int)Math.floor(c02374_UQ.lQ())};
            C04279_amd.a(nArray, n05439_a.aMu());
        }
    }

    public static void aMr() {
        if (C04083_ait.bir.aMC().aMQ()) {
            C04083_ait.bir.aMC().aML();
            if (C05125_db.minecraft.UQ() != null) {
                C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("{0}[BLC] {1}\u2715 Cancelled route recording: No longer in room", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}), C02489_WZ.RED);
                C05125_db.minecraft.UQ().f(c02555_Xm);
            }
        }
        C04083_ait.bir.aMF();
        C04083_ait.bir.b(null);
    }

    public static void a(C02554_Xl c02554_Xl, C02540_XX c02540_XX) {
        if (c02540_XX.akL()) {
            return;
        }
        Optional<C02382_UY> optional = c02540_XX.alV();
        if (!optional.isPresent()) {
            return;
        }
        C02382_UY c02382_UY = optional.get();
        C04297_amv c04297_amv = C04297_amv.from(c02382_UY);
        int[] nArray = new int[]{c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ()};
        C04083_ait.bir.aMC().a(nArray, C04288_amm.BREAK_BLOCK);
        C04083_ait.bir.aMC().a(c04297_amv, nArray);
        C04083_ait.bir.m(nArray);
    }

    public static void x(C02554_Xl c02554_Xl) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        String string = C04569_asB.ad(c02374_UQ.YL());
        if (string != null && (string.equals("ASPECT_OF_THE_END") || string.equals("ASPECT_OF_THE_VOID") || string.equals("NECRONS_BLADE") || string.equals("HYPERION") || string.equals("ASTRAEA") || string.equals("VALKYRIE") || string.equals("SCYLLA"))) {
            C04083_ait.bir.aMC().aMN();
        }
        if (c02554_Xl == null) {
            return;
        }
        C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl);
        int[] nArray = new int[]{c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ()};
        if (c02541_XY.amy()) {
            C04083_ait.bir.aMC().a(nArray, C04288_amm.CHEST);
            C04083_ait.bir.a(nArray, true);
            C04480_aqS.aXH().b(nArray, C04288_amm.CHEST);
        }
        if (c02541_XY.alX().aae()) {
            C04083_ait.bir.aMC().a(nArray, C04288_amm.SKULL);
            C04083_ait.bir.a(nArray, true);
            C04480_aqS.aXH().b(nArray, C04288_amm.SKULL);
        }
        if (c02541_XY.alX().all()) {
            C04083_ait.bir.aMC().a(nArray, C04288_amm.LEVER);
            C04083_ait.bir.m(nArray);
            C04480_aqS.aXH().b(nArray, C04288_amm.LEVER);
        }
        if (c02541_XY.alX().alj()) {
            C04083_ait.bir.aMC().a(nArray, C04288_amm.MUSHROOM);
            C04083_ait.bir.m(nArray);
            C04480_aqS.aXH().b(nArray, C04288_amm.MUSHROOM);
        }
    }

    public static void B(C02367_UJ c02367_UJ) {
        if (!c02367_UJ.Xa()) {
            return;
        }
        C02444_Vh c02444_Vh = c02367_UJ.Xc();
        if (c02444_Vh != null) {
            String string = c02444_Vh.getDisplayName();
            for (String string2 : C06592_x.bGY) {
                if (!string.contains(string2)) continue;
                C04279_amd.C(c02367_UJ);
            }
        }
    }

    public static void C(C02367_UJ c02367_UJ) {
        int[] nArray = new int[]{(int)c02367_UJ.lO(), (int)c02367_UJ.lP(), (int)c02367_UJ.lQ()};
        C04083_ait.bir.aMC().a(nArray, C04288_amm.ITEM_DROP);
        C04205_alI c04205_alI = C04083_ait.bir.aMG().orElse(null);
        if (!C04083_ait.bir.aMC().aMQ() && c04205_alI != null && c04205_alI.aLT()) {
            int[][] nArrayArray = new int[][]{null};
            double[] dArray = new double[]{100.0};
            C04083_ait.bir.aMA().forEach(c04284_ami -> {
                if (c04284_ami.aMW().isEmpty()) {
                    return;
                }
                Pair<C04288_amm, int[]> pair = c04284_ami.aMW().get(c04284_ami.aMW().size() - 1);
                if (pair.getA() != C04288_amm.ITEM_DROP) {
                    return;
                }
                int[] nArray3 = c04205_alI.h(pair.getB());
                double d2 = Math.pow(nArray[0] - nArray3[0], 2.0) + Math.pow(nArray[1] - nArray3[1], 2.0) + Math.pow(nArray[2] - nArray3[2], 2.0);
                if (d2 < dArray[0]) {
                    nArray2[0] = nArray3;
                    dArray[0] = d2;
                }
            });
            if (nArrayArray[0] == null) {
                C04083_ait.bir.m(nArray);
                C04480_aqS.aXH().b(nArray, C04288_amm.ITEM_DROP);
            } else {
                C04083_ait.bir.m(nArrayArray[0]);
                C04480_aqS.aXH().b(new int[]{nArrayArray[0][0], nArrayArray[0][1], nArrayArray[0][2]}, C04288_amm.ITEM_DROP);
            }
        }
    }

    public static void b(C05221_fR c05221_fR) {
        int[] nArray;
        if (c05221_fR.lR() == 1.0f && C02524_XH.F(c05221_fR.lS(), 0.53968, 1.0E-4) && (c05221_fR.lM().equals("mob.enderdragon.hit") || c05221_fR.lM().equals("entity.ender_dragon.hurt") || c05221_fR.lM().equals("entity.enderdragon.hurt"))) {
            nArray = new int[]{(int)Math.round(c05221_fR.lO()) - 1, (int)c05221_fR.lP() - 1, (int)Math.round(c05221_fR.lQ()) - 1};
            C04279_amd.j(nArray);
        }
        if (c05221_fR.lR() == 1.0f && c05221_fR.lS() != 1.0f && (double)c05221_fR.lS() > 0.76 && (c05221_fR.lM().equals("random.explode") || c05221_fR.lM().equals("entity.generic.explode"))) {
            nArray = new int[]{(int)Math.round(c05221_fR.lO()) - 1, (int)c05221_fR.lP(), (int)Math.round(c05221_fR.lQ()) - 1};
            C04279_amd.k(nArray);
        }
        if (c05221_fR.lM().equals("mob.bat.death") || c05221_fR.lM().equals("entity.bat.death")) {
            nArray = new int[]{(int)Math.round(c05221_fR.lO()) - 1, (int)c05221_fR.lP(), (int)Math.round(c05221_fR.lQ()) - 1};
            C04279_amd.l(nArray);
            C04480_aqS.aXH().b(nArray, C04288_amm.BAT);
        }
    }

    public static void aMs() {
        C04083_ait.bir.aMs();
    }

    public static void d(C05244_fo c05244_fo) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02367_UJ c02367_UJ = c05244_fo.kw();
        if (!c02367_UJ.XO() || c02374_UQ == null) {
            return;
        }
        Vector3d vector3d = new Vector3d(C04569_asB.bbf());
        if (c02367_UJ.a((Vector3dc)vector3d) > 25.0) {
            return;
        }
        C04083_ait.bir.aMC().aMR().ifPresent(c04284_ami -> bwN.add(new N05439_a(c02367_UJ, (C04284_ami)c04284_ami)));
    }

    private static void j(int[] nArray) {
        C04083_ait.bir.aMC().a(nArray, C04288_amm.ETHERWARP);
        C04083_ait.bir.m(nArray);
    }

    private static void k(int[] nArray) {
        C04083_ait.bir.aMC().a(nArray, C04288_amm.TNT);
        C04083_ait.bir.m(nArray);
    }

    private static void l(int[] nArray) {
        C04083_ait.bir.aMC().a(nArray, C04288_amm.BAT);
        C04083_ait.bir.m(nArray);
    }

    private static void a(int[] nArray, C04284_ami c04284_ami) {
        C04083_ait.bir.aMC().a(nArray, C04288_amm.PEARL, c04284_ami);
        C04083_ait.bir.m(nArray);
        C04083_ait.bir.aMC().aMO();
    }

    private static class N05439_a {
        private final C02367_UJ bwO;
        private final C04284_ami bwP;

        public N05439_a(C02367_UJ c02367_UJ, C04284_ami c04284_ami) {
            this.bwO = c02367_UJ;
            this.bwP = c04284_ami;
        }

        public C02367_UJ aMt() {
            return this.bwO;
        }

        public C04284_ami aMu() {
            return this.bwP;
        }
    }
}

