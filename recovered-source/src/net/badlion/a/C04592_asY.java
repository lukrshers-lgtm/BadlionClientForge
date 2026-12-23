/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02383_UZ;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02451_Vo;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04583_asP;
import net.badlion.a.C04585_asR;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06939_aY;
import net.badlion.clientcommon.util.C06942_ab;

public class C04592_asY {
    private static final C06939_aY<C02541_XY> bYm = C06939_aY.v(() -> C05125_db.minecraft.UX().d(C02382_UY.OAK_PLANKS));
    private static final C06939_aY<C02541_XY> bYn = C06939_aY.v(() -> C05125_db.minecraft.UX().d(C02382_UY.STONE));
    private static final C06939_aY<C02541_XY> bYo = C06939_aY.v(() -> C05125_db.minecraft.UX().d(C02382_UY.DIRT));
    private static final C06939_aY<C02541_XY> bYp = C06939_aY.v(() -> C05125_db.minecraft.UX().d(C02382_UY.HAY_BLOCK));
    private static final C06939_aY<C02541_XY> bYq = C06939_aY.v(() -> C05125_db.minecraft.UX().d(C05125_db.getInstance().fr().is1_14AndUp() ? C02382_UY.SEAGRASS : C02382_UY.LEAVES));
    private static final DecimalFormat bJl = new DecimalFormat("#.##");
    private C04585_asR survival;

    public void c(C04585_asR c04585_asR) {
        this.survival = c04585_asR;
    }

    public void d(C02444_Vh c02444_Vh, List<C02555_Xm> list) {
        float f2;
        int n;
        boolean bl = C05125_db.minecraft.getGameSettings().ahr();
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>();
        if (this.survival.bbJ().isTrue() && c02444_Vh.abg()) {
            n = c02444_Vh.abh();
            arrayList.add(C06942_ab.a(C01883_LC.b("{0} Harvest Level", " " + n), C02489_WZ.DARK_GREEN));
        }
        if (this.survival.bbK().isTrue() && (f2 = this.am(c02444_Vh)) > 0.0f) {
            arrayList.add(C06942_ab.a(C01883_LC.b("{0} Mining Efficiency", " " + f2), C02489_WZ.DARK_GREEN));
        }
        if ((this.survival.bbE().isTrue() || c02508_Ws != null && c02508_Ws.afK() == C02501_Wl.ENCHANTMENT && this.survival.bbI().isTrue()) && !c02444_Vh.aaS() && (n = c02444_Vh.kC().k(c02444_Vh)) > 0) {
            arrayList.add(C06942_ab.a(C01883_LC.b("{0} Enchantability", " " + n), C02489_WZ.DARK_GREEN));
            if (this.survival.bbL().isTrue() && c02508_Ws != null && c02508_Ws.afK() == C02501_Wl.ENCHANTMENT) {
                for (int i = 0; i <= 2; ++i) {
                    arrayList.add(C06942_ab.mp(C01883_LC.b("Enchant Level {0}", "" + (i + 1))));
                    C04583_asP.N05819_b n05819_b = C04583_asP.b(c02444_Vh, i);
                    for (Map.Entry<C04583_asP.N05818_a, Float> entry : n05819_b.bbq().entrySet()) {
                        int n2 = entry.getKey().getLevel();
                        arrayList.add(C06942_ab.mp(entry.getKey().bbp().cL(n2).ajr() + " " + bJl.format(entry.getValue()) + "%"));
                    }
                }
            }
        }
        if ((this.survival.bbF().isTrue() || c02508_Ws != null && c02508_Ws.afK() == C02501_Wl.ANVIL && this.survival.bbM().isTrue()) && (n = c02444_Vh.abj()) > 0) {
            arrayList.add(C06942_ab.a(" " + C01883_LC.b("Repair Cost {0}", n), C02489_WZ.DARK_GREEN));
        }
        if (this.survival.bbH().isTrue() && !bl && c02444_Vh.aaU() && (c02444_Vh.aaT() || this.survival.bbG().isTrue())) {
            arrayList.add(C06942_ab.p("item.durability", new Object[]{c02444_Vh.aaI() - c02444_Vh.aaJ(), c02444_Vh.aaI(), C02489_WZ.WHITE}));
        }
        if (!arrayList.isEmpty()) {
            n = this.a(bl, list.size(), c02444_Vh);
            list.addAll(n, arrayList);
        }
    }

    private float am(C02444_Vh c02444_Vh) {
        int n;
        C02442_Vf c02442_Vf = c02444_Vh.kC();
        C02541_XY c02541_XY = null;
        float f2 = 0.0f;
        if (c02442_Vf.a(C02451_Vo.PICKAXE)) {
            c02541_XY = bYn.get();
        } else if (c02442_Vf.a(C02451_Vo.AXE)) {
            c02541_XY = bYm.get();
        } else if (c02442_Vf.a(C02451_Vo.HOE)) {
            c02541_XY = bYp.get();
        } else if (c02442_Vf.a(C02451_Vo.SHOVEL)) {
            c02541_XY = bYo.get();
        } else if (c02442_Vf.a(C02451_Vo.SHEARS)) {
            c02541_XY = bYq.get();
        } else if (c02442_Vf.a(C02451_Vo.TIERED_ITEM)) {
            f2 = c02444_Vh.abi();
        }
        if (c02541_XY != null) {
            f2 = c02444_Vh.a(c02541_XY);
        }
        if (f2 > 1.0f && (n = c02444_Vh.b(C02383_UZ.EFFICIENCY)) > 0) {
            f2 += (float)(n * n + 1);
        }
        return f2;
    }

    private int a(boolean bl, int n, C02444_Vh c02444_Vh) {
        int n2 = 0;
        if (bl) {
            ++n2;
            if (c02444_Vh.aaN()) {
                ++n2;
            }
            if (c02444_Vh.aaT()) {
                ++n2;
            }
        }
        return Math.max(0, n - n2);
    }
}

