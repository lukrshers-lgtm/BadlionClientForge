/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.Map;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01644_Gc;
import net.badlion.a.C01855_Kb;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C04453_aps;
import net.badlion.a.C04454_apt;
import net.badlion.a.C04455_apu;
import net.badlion.a.C04456_apv;
import net.badlion.a.C05125_db;
import net.badlion.a.C05686_oF;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C05685_oE
extends C06223_yM {
    private static C04455_apu Ia;
    private boolean Ib = false;
    private final MutableBoolean Ic = new MutableBoolean(false);
    private final C01346_Aw Id;
    private Long Ie = 0L;
    public boolean If = false;

    public C05685_oE(Map<C04455_apu, C04456_apv> map) {
        this.aH(false);
        this.aI(false);
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("sba-fw");
        C06310_zu[] c06310_zuArray = new C06310_zu[4];
        c06310_zuArray[0] = new C01331_Ah(C01883_LC.b("Click a warp point to travel there!", new Object[0])).bT("sba-fw-top-line");
        c06310_zuArray[1] = new C01331_Ah(C01883_LC.b("Must have the specific scroll unlocked.", new Object[0])).bT("sba-fw-second-line");
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = new C01331_Ah(C01883_LC.b("Advanced Mode", new Object[0])).bT("sba-fw-toggle-text");
        this.Id = (C01346_Aw)new C01346_Aw(this.Ic, new C05686_oF(this)).bT("sba-fw-toggle");
        c06310_zuArray2[1] = this.Id;
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("sba-fw-first-anchor")).d(c06310_zuArray2);
        c06310_zuArray[3] = ((C06309_zt)new C06309_zt().bT("sba-fw-second-anchor")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Double Warp", new Object[0])).bT("sba-fw-toggle-text"), new C01346_Aw(C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyWarpMenuDoubleWarp).bT("sba-fw-toggle")});
        c06309_zt.d(c06310_zuArray);
        float f2 = C05125_db.minecraft.UJ() - 200;
        f2 -= f2 % 100.0f;
        float f3 = f2 / 8.0f * 12.0f;
        float f4 = C05125_db.minecraft.UI();
        if (f3 > f4) {
            f3 = f4;
            f3 -= f3 % 100.0f;
            f2 = f3 / 12.0f * 8.0f;
        }
        C01855_Kb c01855_Kb = C05125_db.getInstance().fu().hy();
        C06309_zt c06309_zt2 = (C06309_zt)((C06309_zt)new C06309_zt().p(f3 /= c01855_Kb.getScaleFactor(), f2 /= c01855_Kb.getScaleFactor())).bT("sba-fw-island-anchor");
        EnumMap<C04454_apt, C04456_apv> enumMap = new EnumMap<C04454_apt, C04456_apv>(C04454_apt.class);
        for (Map.Entry<C04455_apu, C04456_apv> entry : map.entrySet()) {
            C04454_apt c04454_apt = entry.getKey().getIsland();
            C04456_apv c04456_apv = (C04456_apv)((Object)enumMap.get((Object)c04454_apt));
            C04456_apv c04456_apv2 = entry.getValue();
            if (c04456_apv != null && c04456_apv2.ordinal() <= c04456_apv.ordinal()) continue;
            enumMap.put(c04454_apt, c04456_apv2);
        }
        for (Map.Entry<C04455_apu, C04456_apv> entry : enumMap.entrySet()) {
            float f5 = ((C04454_apt)((Object)entry.getKey())).getX();
            float f6 = ((C04454_apt)((Object)entry.getKey())).getY();
            float f7 = ((C04454_apt)((Object)entry.getKey())).getW();
            float f8 = ((C04454_apt)((Object)entry.getKey())).getH();
            c06309_zt2.y((C06310_zu)((C01644_Gc)new C01644_Gc((C04454_apt)((Object)entry.getKey()), entry.getValue(), map).n(f5, f6)).p(f7, f8 *= (f7 *= f3)));
        }
        this.c(c06309_zt2, c06309_zt);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void render() {
        C05125_db.iY.i(0, 0, C05125_db.minecraft.UI(), C05125_db.minecraft.UJ(), -1072689136, -804253680);
        super.render();
    }

    @Override
    public void tick() {
        super.tick();
        if (C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afO() && !this.Ib) {
            C02444_Vh c02444_Vh = C05125_db.minecraft.UT().afQ().cJ(50);
            if (!c02444_Vh.isEmpty() && C04453_aps.bFH) {
                this.If = true;
                if (c02444_Vh.aaX()) {
                    this.Ib = true;
                    this.Ic.setValue(true);
                } else if (c02444_Vh.aaY()) {
                    this.Ib = true;
                    this.Ic.setValue(false);
                }
                this.Id.L(this.Ic);
            } else {
                this.If = false;
            }
        }
    }

    public boolean tw() {
        return this.Ie + 350L > System.currentTimeMillis();
    }

    public static C04455_apu tx() {
        return Ia;
    }

    public static void a(C04455_apu c04455_apu) {
        Ia = c04455_apu;
    }

    public MutableBoolean ty() {
        return this.Ic;
    }

    @Override
    public boolean a(char c2, int n, boolean bl, boolean bl2) {
        if (n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_ESCAPE)) {
            C05125_db.minecraft.UQ().Zp();
            if (this.isOpen()) {
                this.close(false);
            }
            return true;
        }
        return false;
    }

    static /* synthetic */ boolean a(C05685_oE c05685_oE) {
        return c05685_oE.Ib;
    }

    static /* synthetic */ Long a(C05685_oE c05685_oE, Long l) {
        c05685_oE.Ie = l;
        return c05685_oE.Ie;
    }
}

