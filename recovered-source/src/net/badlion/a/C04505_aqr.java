/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.badlion.a;

import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02606_Yk;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04495_aqh;
import net.badlion.a.C04496_aqi;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06476_r;

public class C04505_aqr
extends C04496_aqi {
    private final Set<C02448_Vl> bOp = Sets.newHashSet();
    private boolean bOq = false;
    private int bOr = 0;
    private int bOs = 0;
    private boolean bOt = false;
    private C02444_Vh bOu = null;
    private C02448_Vl bOv = null;
    private long hu = 0L;

    public C04505_aqr(C04495_aqh c04495_aqh) {
        super(c04495_aqh);
    }

    @Override
    public void end() {
        if (this.bOt) {
            if (this.bOq && this.bOp.size() > 1) {
                this.bNT.aWg().L(-999, (this.bOs & 3) << 2, 5);
                C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
                for (C02448_Vl c02448_Vl : this.bOp) {
                    int n = c02448_Vl.kX();
                    if (C05125_db.getInstance().fr().is1_16AndUp() && c02448_Vl != c02437_Va.cK(c02448_Vl.abt())) {
                        n = c02448_Vl.abt() + c02437_Va.ZS() - 9;
                        if (c02448_Vl.abt() < 9) {
                            n = c02448_Vl.abt() + c02437_Va.ZS() + 27;
                        }
                    }
                    this.bNT.aWg().L(n, 1 | (this.bOs & 3) << 2, 5);
                }
                this.bNT.aWg().L(-999, 2 | (this.bOs & 3) << 2, 5);
            }
            if (!this.aWs().mT()) {
                this.bOt = false;
            }
            this.bOq = false;
            this.bOp.clear();
        }
    }

    public int a(String string, int n, int n2, List<C02444_Vh> list) {
        return this.a(string, n, n2, list, false);
    }

    public int a(String string, int n, int n2, List<C02444_Vh> list, boolean bl) {
        int n3 = 164;
        int n4 = 18 * list.size() / 9 + 2;
        int n5 = 0;
        if (string != null) {
            n4 += 10;
            n5 = 10;
        }
        if (this.aWk().G(n, n2, n3, n4)) {
            return -1;
        }
        int n6 = !bl ? this.bNT.C(n, n2, n3, n4) : -1;
        this.bNT.z(n, n2, n3, n4);
        if (string != null) {
            this.bNT.b((Object)((Object)C02489_WZ.DARK_GRAY) + string, n + 2, n2 + 2, false);
        }
        for (int i = 0; i < (int)Math.ceil((double)list.size() / 9.0); ++i) {
            for (int j = 0; j < 9; ++j) {
                int n7 = j + i * 9;
                if (n7 >= list.size()) continue;
                C02444_Vh c02444_Vh = list.get(n7);
                int n8 = n + 2 + j * 18;
                int n9 = n2 + 2 + i * 18 + n5;
                if (this.aWe().bNZ) {
                    this.bNT.A(n8, n9, 16, 16);
                }
                this.bNT.a(c02444_Vh, n8, n9, true);
            }
        }
        return n6;
    }

    public void a(String string, int n, int n2, List<C02448_Vl> list, boolean bl, boolean bl2) {
        int n3 = 164;
        int n4 = 18 * list.size() / 9 + 2;
        int n5 = 0;
        if (string != null) {
            n4 += 10;
            n5 = 10;
        }
        if (this.aWk().G(n, n2, n3, n4)) {
            return;
        }
        if (this.aWe().bNZ) {
            this.bNT.z(n, n2, n3, n4);
            if (string != null) {
                this.bNT.b((Object)((Object)C02489_WZ.DARK_GRAY) + string, n + 2, n2 + 2, false);
            }
        }
        if (bl && bl2) {
            C04083_ait.bhl.fn(-1);
            if (!C04083_ait.bhl.aFa()) {
                C04083_ait.bhl.a((C02448_Vl)null);
            }
        }
        for (int i = 0; i < (int)Math.ceil((double)list.size() / 9.0); ++i) {
            for (int j = 0; j < 9; ++j) {
                C02444_Vh c02444_Vh;
                int n6;
                int n7;
                int n8 = j + i * 9;
                if (n8 >= list.size()) continue;
                C02448_Vl c02448_Vl = list.get(n8);
                C02444_Vh c02444_Vh2 = c02448_Vl.la();
                int n9 = n + 2 + j * 18;
                int n10 = n2 + 2 + i * 18 + n5;
                if (this.aWe().bNZ) {
                    this.bNT.A(n9, n10, 16, 16);
                }
                String string2 = null;
                if (bl) {
                    C02444_Vh c02444_Vh3 = C05125_db.minecraft.UQ().YN().abk();
                    if (this.bOq && this.bOp.size() > 1 && this.bOp.contains(c02448_Vl) && !c02444_Vh3.isEmpty()) {
                        if (this.bOp.size() == 1) {
                            return;
                        }
                        if (this.a(c02448_Vl, c02444_Vh3, false)) {
                            c02444_Vh2 = c02444_Vh3.aaM();
                            this.a(this.bOs, c02444_Vh2, c02448_Vl.la().getStackSize());
                            if (c02444_Vh2.getStackSize() > c02444_Vh2.getMaxStackSize()) {
                                string2 = (Object)((Object)C02489_WZ.YELLOW) + "" + c02444_Vh2.getMaxStackSize();
                                c02444_Vh2.cQ(c02444_Vh2.getMaxStackSize());
                            }
                            if (c02444_Vh2.getStackSize() > c02448_Vl.n(c02444_Vh2)) {
                                string2 = (Object)((Object)C02489_WZ.YELLOW) + "" + c02448_Vl.n(c02444_Vh2);
                                c02444_Vh2.cQ(c02448_Vl.n(c02444_Vh2));
                            }
                        } else {
                            this.bOp.remove(c02448_Vl);
                            this.aWy();
                        }
                    }
                }
                int n11 = this.bNT.a(c02444_Vh2, n9, n10, true);
                if (string2 != null) {
                    n7 = n + 17 - this.bNT.cq(string2);
                    n6 = n2 + 9;
                    C05125_db.iW.s(0.0f, 0.0f, 60.0f);
                    this.bNT.b(string2, n7, n6, true);
                    C05125_db.iW.s(0.0f, 0.0f, -60.0f);
                }
                if (bl) {
                    if (this.bNT.D(n9, n10, 16, 16) && this.aWs().mT()) {
                        C02444_Vh c02444_Vh4 = C05125_db.minecraft.UQ().YN().abk();
                        if (!this.bOq && !c02444_Vh4.isEmpty()) {
                            this.bOq = true;
                            this.bOp.clear();
                            if (C05125_db.minecraft.cG(0)) {
                                this.bOs = 0;
                            } else if (C05125_db.minecraft.cG(1)) {
                                this.bOs = 1;
                            }
                        }
                        if (this.bOq && c02444_Vh4.getStackSize() > this.bOp.size() && this.a(c02448_Vl, c02444_Vh4, false)) {
                            this.bOp.add(c02448_Vl);
                            this.aWy();
                        }
                    }
                    if (this.bOq && this.bOp.contains(c02448_Vl)) {
                        this.bNT.f(n9, n10, 16, 16, -2130706434);
                    }
                }
                if (bl && bl2) {
                    C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                    n6 = c02448_Vl.abt();
                    if (n6 <= 8) {
                        n6 += 36;
                    }
                    if (c04083_ait.aDB().contains(n6) && c04083_ait.aCF()) {
                        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 0.5f);
                        C05125_db.iW.aea();
                        C05125_db.minecraft.UN().q(C06476_r.bln);
                        C05125_db.iY.c(n9, n10, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
                        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                        C05125_db.iW.aeb();
                    }
                    if (this.bNT.D(n9, n10, 16, 16)) {
                        C04083_ait.bhl.fn(n6);
                    }
                }
                if (bl && this.bNT.aWg().afO() && this.bNT.D(n9, n10, 16, 16)) {
                    this.bNT.aWg().setHoveredSlot(c02448_Vl.kX());
                }
                if (!bl || n11 == -1 || !this.bNT.aWg().afO() || this.bOq && this.bOp.size() > 1) continue;
                n7 = c02448_Vl.kX();
                if (C05125_db.getInstance().fr().is1_16AndUp() && bl2) {
                    C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
                    n7 = n8;
                    n7 += c02437_Va.ZS();
                }
                if (this.bOv == c02448_Vl && System.currentTimeMillis() - this.hu < 250L) {
                    if (this.aWt().isShiftDown()) {
                        if (c02448_Vl.abu() != null && this.bOu != null && !this.bOu.isEmpty()) {
                            for (int k = 0; k < (int)Math.ceil((double)list.size() / 9.0); ++k) {
                                for (int i2 = 0; i2 < 9; ++i2) {
                                    int n12 = i2 + k * 9;
                                    if (n12 >= list.size()) continue;
                                    C02448_Vl c02448_Vl2 = list.get(n12);
                                    int n13 = c02448_Vl2.kX();
                                    if (C05125_db.getInstance().fr().is1_16AndUp() && bl2) {
                                        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
                                        n13 = n12;
                                        n13 += c02437_Va.ZS();
                                    }
                                    if (!c02448_Vl2.abv() || !this.a(c02448_Vl2, this.bOu, true)) continue;
                                    this.bNT.aWg().L(n13, n11, C02606_Yk.QUICK_MOVE.ordinal());
                                }
                            }
                        }
                    } else {
                        this.bNT.aWg().L(n7, n11, C02606_Yk.PICKUP_ALL.ordinal());
                    }
                    this.hu = 0L;
                    continue;
                }
                int n14 = C02606_Yk.PICKUP.ordinal();
                if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LSHIFT) || C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RSHIFT)) {
                    n14 = C02606_Yk.QUICK_MOVE.ordinal();
                }
                if (!(c02444_Vh = C05125_db.minecraft.UQ().YN().abk()).isEmpty()) {
                    this.bOu = c02448_Vl.la().aaM();
                    this.bOv = c02448_Vl;
                }
                this.bNT.aWg().L(n7, n11, n14);
                this.hu = System.currentTimeMillis();
            }
        }
    }

    private boolean a(C02448_Vl c02448_Vl, C02444_Vh c02444_Vh, boolean bl) {
        boolean bl2;
        boolean bl3 = bl2 = c02448_Vl == null || !c02448_Vl.abv();
        if (c02448_Vl != null && c02448_Vl.abv() && c02444_Vh != null && c02444_Vh.l(c02448_Vl.la()) && this.a(c02448_Vl.la(), c02444_Vh)) {
            bl2 |= c02448_Vl.la().getStackSize() + (bl ? 0 : c02444_Vh.getStackSize()) <= c02444_Vh.getMaxStackSize();
        }
        return bl2;
    }

    private boolean a(C02444_Vh c02444_Vh, C02444_Vh c02444_Vh2) {
        return c02444_Vh == null && c02444_Vh2 == null || c02444_Vh != null && c02444_Vh2 != null && (c02444_Vh.aaO() != null || c02444_Vh2.aaO() == null) && (c02444_Vh.aaO() == null || c02444_Vh.aaO().equals(c02444_Vh2.aaO()));
    }

    private void aWy() {
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YN().abk();
        if (!c02444_Vh.isEmpty() && this.bOq) {
            this.bOr = c02444_Vh.getStackSize();
            for (C02448_Vl c02448_Vl : this.bOp) {
                C02444_Vh c02444_Vh2 = c02444_Vh.aaM();
                int n = c02448_Vl.la().getStackSize();
                this.a(this.bOs, c02444_Vh2, n);
                if (c02444_Vh2.getStackSize() > c02444_Vh2.getMaxStackSize()) {
                    c02444_Vh2.cQ(c02444_Vh2.getMaxStackSize());
                }
                if (c02444_Vh2.getStackSize() > c02448_Vl.n(c02444_Vh2)) {
                    c02444_Vh2.cQ(c02448_Vl.n(c02444_Vh2));
                }
                this.bOr -= c02444_Vh2.getStackSize() - n;
            }
        }
    }

    private void a(int n, C02444_Vh c02444_Vh, int n2) {
        switch (n) {
            case 0: {
                c02444_Vh.cQ(C02524_XH.cx((float)c02444_Vh.getStackSize() / (float)this.bOp.size()));
                break;
            }
            case 1: {
                c02444_Vh.cQ(1);
            }
        }
        c02444_Vh.cQ(c02444_Vh.getStackSize() + n2);
    }

    public int aWz() {
        if (this.bOq && this.bOp.size() > 1) {
            return this.bOr;
        }
        return -1;
    }

    public boolean aWA() {
        return this.bOq;
    }

    public void ga(boolean bl) {
        this.bOt = bl;
    }
}

