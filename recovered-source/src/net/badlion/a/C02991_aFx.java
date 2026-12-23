/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.C02379_UV;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02492_Wc;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02677_aAA;
import net.badlion.a.C02761_aBf;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02931_aEq;
import net.badlion.a.C02932_aEr;
import net.badlion.a.C02933_aEs;
import net.badlion.a.C02943_aFB;
import net.badlion.a.C02975_aFh;
import net.badlion.a.C02985_aFr;
import net.badlion.a.C02988_aFu;
import net.badlion.a.C03373_aNH;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03679_abM;
import net.badlion.a.C05125_db;
import net.badlion.a.C06203_xt;
import net.badlion.clientcommon.util.C06936_aV;
import net.badlion.clientcommon.util.C06967_b;
import net.badlion.clientcommon.util.C07027_cb;

public class C02991_aFx {
    public static C02943_aFB cyo = null;
    public static final C02862_aDa cyp = new C02862_aDa(null).bsV();
    private static final Map<C02379_UV, C02491_Wb.N03367_a> akH = new EnumMap<C02379_UV, C02491_Wb.N03367_a>(C02379_UV.class);
    private static final float cxx = 0.0625f;
    private final C02491_Wb Xf = C05125_db.jd.g(0.0f, false);
    private final C02491_Wb akK = C05125_db.jd.g(0.0f, true);
    private final C02761_aBf cyq = new C02761_aBf(this.Xf, this.akK);
    private String cyr;
    private final C02943_aFB cys = new C02943_aFB();
    public C02988_aFu cyn;
    private boolean cyt = false;

    public C02991_aFx() {
        boolean bl = "slim".equals(C05125_db.getInstance().fo().R(C05125_db.minecraft.lT().getPlayerUUID()));
        this.cyn = bl ? new C02988_aFu(C05125_db.getInstance().fk().oQ, C05125_db.getInstance().fk().oS) : new C02988_aFu(C05125_db.getInstance().fk().oP, C05125_db.getInstance().fk().oR);
    }

    public void a(List<C02804_aCV> list, N03944_a n03944_a, boolean bl, boolean bl2, boolean bl3, boolean bl4, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.a(list, n03944_a, null, bl, bl2, bl3, bl4, f2, f3, f4, f5, f6, f7, false);
    }

    public void a(C02804_aCV c02804_aCV, C02444_Vh c02444_Vh, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        int n = C07027_cb.bCU();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        float f8 = f5 * f6;
        f5 += f8;
        C05125_db.iW.aet();
        C05125_db.iW.s(f2, f3 -= f8 / 2.0f, 0.0f);
        C05125_db.iW.adY();
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C05125_db.iW.dd(518);
        C05125_db.iW.aej();
        float f9 = (float)n / 0.0625f;
        float f10 = 32.0f;
        float f11 = f5 / 32.0f;
        f9 *= f11;
        float f12 = f7 = c02804_aCV.brw().equals((Object)C03374_aNI.BOW) ? 14.0f : 16.0f;
        if (c02804_aCV.brw().equals((Object)C03374_aNI.SWORD)) {
            C05125_db.iW.s(-150.0f, 100.0f, 0.0f);
        }
        C05125_db.iW.r(f9, f9, 1.0f);
        C05125_db.iW.s(f4 / 2.0f * (1.0f / f11) * 0.0625f, f7 * 0.0625f, -10.0f);
        C05125_db.iW.aet();
        C05125_db.iW.A(-90.0f, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.A(c02804_aCV.brw().equals((Object)C03374_aNI.BOW) ? 225.0f : 45.0f, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.r(3.0f, 3.0f, 3.0f);
        C05125_db.iW.aex();
        C02933_aEs c02933_aEs = C02932_aEr.cxH.get(new C02806_aCX(c02804_aCV.brv(), c02804_aCV.brw()));
        if (c02933_aEs != null) {
            C05125_db.iW.r(-0.4f, -0.4f, -0.4f);
            C02932_aEr.a(c02933_aEs, null, c02444_Vh, C06936_aV.NONE, c02804_aCV);
        }
        C05125_db.iW.aeu();
        C05125_db.iW.dd(515);
        C05125_db.iW.aer();
        C05125_db.iW.adX();
        C05125_db.iW.aeu();
    }

    public void a(List<C02804_aCV> list, N03944_a n03944_a, C02474_WK c02474_WK, boolean bl, boolean bl2, boolean bl3, boolean bl4, float f2, float f3, float f4, float f5, float f6, float f7, boolean bl5) {
        this.a(list, n03944_a, c02474_WK, bl, bl2, bl3, bl4, f2, f3, f4, f5, f6, f7, 0.0f, true, false, bl5);
    }

    public void a(List<C02804_aCV> list, N03944_a n03944_a, C02474_WK c02474_WK, boolean bl, boolean bl2, boolean bl3, boolean bl4, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean bl5, boolean bl6, boolean bl7) {
        this.a(list, n03944_a, c02474_WK, bl, bl2, bl3, bl4, f2, f3, f4, f5, f6, f7, f8, bl5, bl6, bl7, false);
    }

    public void a(List<C02804_aCV> list, N03944_a n03944_a, C02474_WK c02474_WK, boolean bl, boolean bl2, boolean bl3, boolean bl4, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean bl5, boolean bl6, boolean bl7, boolean bl8) {
        C02839_aDD.cvy = true;
        boolean bl9 = true;
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        float f9 = f5 * f6;
        f3 -= f9 / 2.0f;
        C05125_db.iW.aet();
        float f10 = f4;
        float f11 = f5 += f9;
        if (bl2) {
            C05125_db.iW.color(0.0f, 0.0f, 1.0f, 1.0f);
            this.ac(10000.0f, 10000.0f);
        }
        C05125_db.iW.s(f2, f3, 0.0f);
        if (bl2) {
            C05125_db.iW.color(1.0f, 1.0f, 0.0f, 1.0f);
            this.ac(f4, f5);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        C05125_db.iW.aet();
        float f12 = 0.75f;
        f2 = f10 * ((1.0f - f12) / 2.0f) * (float)bl9;
        f3 = f11 * (float)bl9 * ((1.0f - f12) / 2.0f);
        f4 = f10 * (float)bl9 * f12;
        f5 = f11 * (float)bl9 * f12;
        C05125_db.iW.s(f2, f3, 0.0f);
        if (bl2) {
            C05125_db.iW.color(0.0f, 1.0f, 0.0f, 1.0f);
            this.ac(f4, f5);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        C05125_db.iW.aeu();
        C05125_db.iW.adY();
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C05125_db.iW.dd(518);
        C05125_db.iW.aej();
        if (bl) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 0.15f);
            C05125_db.iW.dM(false);
            C05125_db.iW.aea();
            C05125_db.iW.aW(770, 771);
            C05125_db.iW.i(516, 0.003921569f);
        }
        float f13 = (float)bl9 / 0.0625f;
        float f14 = 32.0f;
        float f15 = f11 / 32.0f;
        float f16 = bl4 ? this.aL(list) : 0.0f;
        float f17 = 8.0f + f16;
        C05125_db.iW.r(f13 *= f15, f13, 1.0f);
        C05125_db.iW.s(f10 / 2.0f * (1.0f / f15) * 0.0625f, f17 * 0.0625f, -10.0f);
        if (bl8) {
            C05125_db.iW.A(-f8 % 360.0f, 1.0f, 0.0f, 0.0f);
            C05125_db.iW.A(-f7 % 360.0f, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.A(180.0f, 0.0f, 0.0f, 1.0f);
            C05125_db.iW.s(0.0f, -1.0f, 0.0f);
        } else {
            C05125_db.iW.A(f8 % 360.0f, 1.0f, 0.0f, 0.0f);
            C05125_db.iW.A(f7 % 360.0f, 0.0f, 1.0f, 0.0f);
        }
        float f18 = 0.0f;
        float f19 = 0.0f;
        if (bl7) {
            f18 = 0.18f;
            f19 = -0.24f;
        }
        C05125_db.iW.s(0.0f, f18, f19);
        float f20 = 0.0f;
        if (bl3 |= list.size() == 1) {
            f20 = this.h(list.get(0).brw());
            C05125_db.iW.A(f20, 0.0f, 1.0f, 0.0f);
        }
        String string = "";
        C06967_b c06967_b = C05125_db.getInstance().fo();
        Set<C02379_UV> set = C05125_db.minecraft.getGameSettings().ahF();
        UUID uUID = C05125_db.minecraft.lT().getPlayerUUID();
        String string2 = this.cyr == null ? c06967_b.R(uUID) : this.cyr;
        boolean bl10 = "slim".equals(string2);
        if (n03944_a == N03944_a.SKIN) {
            C02474_WK c02474_WK2 = c02474_WK == null ? c06967_b.Q(uUID) : c02474_WK;
            if (c02474_WK2 != null) {
                string = c02474_WK2.ait();
                C05125_db.minecraft.UN().q(c02474_WK2);
                this.cyq.w(c02474_WK2);
            } else {
                uUID = new UUID(0L, 0L);
                C02474_WK c02474_WK3 = C05125_db.jl.eN();
                C05125_db.minecraft.UN().q(c02474_WK3);
                this.cyq.w(c02474_WK3);
                set = EnumSet.allOf(C02379_UV.class);
            }
            C05125_db.iW.aea();
            C05125_db.iW.n(770, 771, 1, 0);
            if (!C05125_db.getInstance().fr().is1_17AndUp()) {
                C05125_db.iW.adX();
            }
            C02991_aFx.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f, set, bl5, bl6, bl7, false, 0.0f, 0.0f, 0, false, bl10 ? this.akK : this.Xf, 0.0f);
            C05125_db.getInstance().fc().a(this.cyq, bl10, 655360, 0xF000F0, true);
            if (!C05125_db.getInstance().fr().is1_17AndUp()) {
                C05125_db.iW.adW();
            }
            C05125_db.iW.aeb();
        } else if (n03944_a == N03944_a.HEAD) {
            C02474_WK c02474_WK4 = c02474_WK == null ? c06967_b.Q(uUID) : c02474_WK;
            if (c02474_WK4 != null) {
                string = c02474_WK4.ait();
                C05125_db.minecraft.UN().q(c02474_WK4);
            } else {
                uUID = new UUID(0L, 0L);
                C05125_db.minecraft.UN().q(C05125_db.jl.eN());
                set = EnumSet.allOf(C02379_UV.class);
            }
            this.Xf.a(C02491_Wb.N03367_a.BIPED_HEAD).d(0.0625f, false);
            if (set.contains((Object)C02379_UV.HAT)) {
                this.Xf.a(C02491_Wb.N03367_a.BIPED_HEADWEAR).d(0.0625f, false);
            }
        } else {
            uUID = new UUID(0L, 0L);
            this.Xf.a(C02491_Wb.N03367_a.BIPED_HEADWEAR, 0.0625f);
        }
        if (bl) {
            C05125_db.iW.aeb();
            C05125_db.iW.i(516, 0.1f);
            C05125_db.iW.dM(true);
        }
        C05125_db.iW.s(0.0f, -f18, -f19);
        cyo = this.cys;
        if (C06203_xt.Sb && C06203_xt.Sc) {
            C05125_db.iW.dd(512);
            C05125_db.iW.dM(false);
        }
        this.a(list, uUID, string, bl10, n03944_a, bl7, (f7 + f20) % 360.0f);
        cyo = null;
        C05125_db.iW.adX();
        if (bl3) {
            f7 = this.h(list.get(0).brw());
        }
        C05125_db.iW.dd(518);
        this.cys.dV(f7);
        C05125_db.iW.dd(515);
        C05125_db.iW.aer();
        C05125_db.iW.aeu();
        C02839_aDD.cvy = false;
    }

    public void tick() {
        if (!C06203_xt.Sb) {
            this.cys.tick();
        }
    }

    private void a(List<C02804_aCV> list, UUID uUID, String string, boolean bl, N03944_a n03944_a, boolean bl2, float f2) {
        C02862_aDa c02862_aDa = cyp;
        c02862_aDa.a(this.cyq, uUID);
        c02862_aDa.a(string, bl2, false, false, false, false, bl, false, false, false);
        c02862_aDa.a(0.0, 0.0, 0.0, f2, 0.0f, 0.0, 0.0, 0.0, 0.0, f2, f2, f2, 0.0f);
        c02862_aDa.a(bl ? this.akK : this.Xf, 0.0, 0.0, 0.0, 0.0f);
        if (list != null && !list.isEmpty()) {
            c02862_aDa.hi(n03944_a != N03944_a.SKIN);
            C05125_db.getInstance().eY().a(list, c02862_aDa, bl ? this.akK : this.Xf);
            for (C02804_aCV c02804_aCV : list) {
                Object object;
                Object object2;
                if (!c02804_aCV.brw().getCategory().equals((Object)C03373_aNH.WEAPONS)) continue;
                if (c02804_aCV.brw() == C03374_aNI.PROJECTILE) {
                    if (!this.cyt) continue;
                    object2 = C05125_db.getInstance().eY().bsO();
                    ((C02975_aFh)object2).o(new C02985_aFr.N03935_a(c02804_aCV, c02862_aDa, 0.0f, 1.0f, 0.0f));
                    continue;
                }
                C05125_db.iW.aet();
                if (n03944_a == N03944_a.SKIN) {
                    this.Xf.a(C02491_Wb.N03367_a.BIPED_RIGHT_ARM, 0.0625f);
                    C05125_db.iW.s(bl ? -0.046875f : -0.0625f, 0.5f, 0.0f);
                    C05125_db.iW.A(-90.0f, 1.0f, 0.0f, 0.0f);
                    C05125_db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
                } else {
                    C05125_db.iW.A(c02804_aCV.brw().equals((Object)C03374_aNI.BOW) ? -90.0f : 90.0f, 0.0f, 1.0f, 0.0f);
                    C05125_db.iW.aex();
                }
                if (c02804_aCV.brw() == C03374_aNI.SWORD) {
                    object = "";
                    object = c02804_aCV.brx() != null && c02804_aCV.brx().has("swordType") ? c02804_aCV.brx().get("swordType").getAsString() : "wood";
                    switch (object) {
                        case "netherite": {
                            object2 = C02931_aEq.cxF;
                            break;
                        }
                        default: {
                            object2 = C02931_aEq.cxE;
                            break;
                        }
                        case "gold": {
                            object2 = C02931_aEq.cxD;
                            break;
                        }
                        case "iron": {
                            object2 = C02931_aEq.bGu;
                            break;
                        }
                        case "stone": {
                            object2 = C02931_aEq.cxC;
                            break;
                        }
                        case "wood": {
                            object2 = C02931_aEq.cxB;
                            break;
                        }
                    }
                } else {
                    object2 = C02931_aEq.cxz;
                }
                if ((object = C02932_aEr.cxH.get(new C02806_aCX(c02804_aCV.brv(), c02804_aCV.brw()))) != null) {
                    C02932_aEr.a((C02933_aEs)object, null, (C02444_Vh)object2, n03944_a == N03944_a.SKIN ? C06936_aV.NONE : C06936_aV.PREVIEW, c02804_aCV);
                }
                C05125_db.iW.aeu();
            }
        }
    }

    private void ac(float f2, float f3) {
        C05125_db.iW.aeo();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(0.0, 0.0, 0.0).endVertex();
        C05125_db.ja.A(0.0, f3, 0.0).endVertex();
        C05125_db.ja.A(f2, f3, 0.0).endVertex();
        C05125_db.ja.A(f2, 0.0, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.aen();
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, Set<C02379_UV> set, boolean bl, boolean bl2, boolean bl3, boolean bl4, float f8, float f9, int n, boolean bl5, C02491_Wb c02491_Wb, float f10) {
        if (bl) {
            C02991_aFx.a(c02491_Wb, f2, f3, f4, f5, f6, bl2, bl3, f8, f9, n, bl5, f10);
        }
        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_HEAD).d(f7, bl4);
        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY).d(f7, bl4);
        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_RIGHT_ARM).d(f7, bl4);
        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_LEFT_ARM).d(f7, bl4);
        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_RIGHT_LEG).d(f7, bl4);
        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_LEFT_LEG).d(f7, bl4);
        C03679_abM c03679_abM = C05125_db.getInstance().getActiveModProfile().getSkinsMod();
        if (!c03679_abM.isEnabled() || !c03679_abM.asc().equals((Object)C02677_aAA.FANCY)) {
            for (C02379_UV c02379_UV : set) {
                C02492_Wc c02492_Wc = c02491_Wb.a(akH.get((Object)c02379_UV));
                if (c02492_Wc == null) continue;
                c02492_Wc.d(f7, bl4);
            }
        }
    }

    private static void a(C02491_Wb c02491_Wb, float f2, float f3, float f4, float f5, float f6, boolean bl, boolean bl2, float f7, float f8, int n, boolean bl3, float f9) {
        float f10;
        float f11;
        C02492_Wc c02492_Wc = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_HEAD);
        C02492_Wc c02492_Wc2 = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_RIGHT_ARM);
        C02492_Wc c02492_Wc3 = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_LEFT_ARM);
        C02492_Wc c02492_Wc4 = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_RIGHT_LEG);
        C02492_Wc c02492_Wc5 = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_LEFT_LEG);
        C02492_Wc c02492_Wc6 = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY);
        c02492_Wc.ck(f5 * ((float)Math.PI / 180));
        if (n > 4) {
            c02492_Wc.cj(-0.7853982f);
        } else if ((double)f7 > 0.0) {
            if (bl3) {
                c02492_Wc.cj(C02524_XH.x(c02492_Wc.aeX(), -0.7853982f, f7));
            } else {
                c02492_Wc.cj(C02524_XH.x(c02492_Wc.aeX(), f6 * ((float)Math.PI / 180), f7));
            }
        } else {
            c02492_Wc.cj(f6 * ((float)Math.PI / 180));
        }
        float f12 = 1.0f;
        if (n > 4) {
            f12 = f8;
            f12 = (float)((double)f12 / 0.2);
            f12 *= f12 * f12;
        }
        f12 = Math.max(1.0f, f12);
        c02492_Wc2.cj((float)(C02524_XH.cos(f2 * 0.6662f + (float)Math.PI) * 2.0 * (double)f3 * 0.5) / f12);
        c02492_Wc3.cj((float)(C02524_XH.cos(f2 * 0.6662f) * 2.0 * (double)f3 * 0.5) / f12);
        c02492_Wc2.cl(0.0f);
        c02492_Wc3.cl(0.0f);
        c02492_Wc4.cj((float)(C02524_XH.cos(f2 * 0.6662f) * (double)1.4f * (double)f3) / f12);
        c02492_Wc5.cj((float)(C02524_XH.cos(f2 * 0.6662f + (float)Math.PI) * (double)1.4f * (double)f3) / f12);
        c02492_Wc4.ck(0.0f);
        c02492_Wc5.ck(0.0f);
        c02492_Wc2.ck(0.0f);
        c02492_Wc3.ck(0.0f);
        if (!(f9 <= 0.0f)) {
            f11 = f9;
            c02492_Wc6.ck((float)(C02524_XH.sin(Math.sqrt(f11) * 6.2831854820251465) * (double)0.2f));
            c02492_Wc2.t((float)(-C02524_XH.cos(c02492_Wc6.aeY()) * 5.0), c02492_Wc2.afb(), (float)(C02524_XH.sin(c02492_Wc6.aeY()) * 5.0));
            c02492_Wc3.t((float)(C02524_XH.cos(c02492_Wc6.aeY()) * 5.0), c02492_Wc3.afb(), (float)(-C02524_XH.sin(c02492_Wc6.aeY()) * 5.0));
            c02492_Wc2.ck(c02492_Wc2.aeY() + c02492_Wc6.aeY());
            c02492_Wc3.ck(c02492_Wc3.aeY() + c02492_Wc6.aeY());
            c02492_Wc3.cj(c02492_Wc3.aeX() + c02492_Wc6.aeY());
            f11 = 1.0f - f9;
            f11 *= f11;
            f11 *= f11;
            f11 = 1.0f - f11;
            f10 = (float)C02524_XH.sin(f11 * (float)Math.PI);
            float f13 = (float)(C02524_XH.sin(f9 * (float)Math.PI) * (double)(-(c02492_Wc.aeX() - 0.7f)) * 0.75);
            c02492_Wc2.cj(c02492_Wc2.aeX() - (f10 * 1.2f + f13));
            c02492_Wc2.ck(c02492_Wc2.aeY() + c02492_Wc6.aeY() * 2.0f);
            c02492_Wc2.cl(c02492_Wc2.aeZ() + (float)(C02524_XH.sin(f9 * (float)Math.PI) * (double)-0.4f));
        }
        if (bl2) {
            c02492_Wc6.cj(0.5f);
            c02492_Wc2.cj(c02492_Wc2.aeX() + 0.4f);
            c02492_Wc3.cj(c02492_Wc3.aeX() + 0.4f);
            c02492_Wc4.t(c02492_Wc4.afa(), 9.0f, 4.0f);
            c02492_Wc5.t(c02492_Wc5.afa(), 9.0f, 4.0f);
        } else {
            c02492_Wc6.cj(0.0f);
            c02492_Wc4.t(c02492_Wc4.afa(), 12.0f, 0.1f);
            c02492_Wc5.t(c02492_Wc5.afa(), 12.0f, 0.1f);
        }
        if (bl) {
            c02492_Wc2.cl((float)((double)c02492_Wc2.aeZ() + C02524_XH.cos(f4 * 0.09f) * (double)0.05f + (double)0.05f));
            c02492_Wc3.cl((float)((double)c02492_Wc3.aeZ() - C02524_XH.cos(f4 * 0.09f) * (double)0.05f + (double)0.05f));
            c02492_Wc2.cj((float)((double)c02492_Wc2.aeX() + C02524_XH.sin(f4 * 0.067f) * (double)0.05f));
            c02492_Wc3.cj((float)((double)c02492_Wc3.aeX() - C02524_XH.sin(f4 * 0.067f) * (double)0.05f));
        }
        if (f7 > 0.0f) {
            f11 = f2 % 26.0f;
            if (f11 < 14.0f) {
                c02492_Wc3.cj(C02524_XH.x(c02492_Wc3.aeX(), 0.0f, f7));
                c02492_Wc2.cj(C02524_XH.e(f7, c02492_Wc2.aeX(), 0.0f));
                c02492_Wc3.ck(C02524_XH.x(c02492_Wc3.aeY(), (float)Math.PI, f7));
                c02492_Wc2.ck(C02524_XH.e(f7, c02492_Wc2.aeY(), (float)Math.PI));
                c02492_Wc3.cl(C02524_XH.x(c02492_Wc3.aeZ(), (float)Math.PI + 1.8707964f * C02524_XH.cA(f11) / C02524_XH.cA(14.0f), f7));
                c02492_Wc2.cl(C02524_XH.e(f7, c02492_Wc2.aeZ(), (float)Math.PI - 1.8707964f * C02524_XH.cA(f11) / C02524_XH.cA(14.0f)));
            } else if (f11 >= 14.0f && f11 < 22.0f) {
                f10 = (f11 - 14.0f) / 8.0f;
                c02492_Wc3.cj(C02524_XH.x(c02492_Wc3.aeX(), 1.5707964f * f10, f7));
                c02492_Wc2.cj(C02524_XH.e(f7, c02492_Wc2.aeX(), 1.5707964f * f10));
                c02492_Wc3.ck(C02524_XH.x(c02492_Wc3.aeY(), (float)Math.PI, f7));
                c02492_Wc2.ck(C02524_XH.e(f7, c02492_Wc2.aeY(), (float)Math.PI));
                c02492_Wc3.cl(C02524_XH.x(c02492_Wc3.aeZ(), 5.012389f - 1.8707964f * f10, f7));
                c02492_Wc2.cl(C02524_XH.e(f7, c02492_Wc2.aeZ(), 1.2707963f + 1.8707964f * f10));
            } else if (f11 >= 22.0f) {
                f10 = (f11 - 22.0f) / 4.0f;
                c02492_Wc3.cj(C02524_XH.x(c02492_Wc3.aeX(), 1.5707964f - 1.5707964f * f10, f7));
                c02492_Wc2.cj(C02524_XH.e(f7, c02492_Wc2.aeX(), 1.5707964f - 1.5707964f * f10));
                c02492_Wc3.ck(C02524_XH.x(c02492_Wc3.aeY(), (float)Math.PI, f7));
                c02492_Wc2.ck(C02524_XH.e(f7, c02492_Wc2.aeY(), (float)Math.PI));
                c02492_Wc3.cl(C02524_XH.x(c02492_Wc3.aeZ(), (float)Math.PI, f7));
                c02492_Wc2.cl(C02524_XH.e(f7, c02492_Wc2.aeZ(), (float)Math.PI));
            }
            c02492_Wc5.cj(C02524_XH.e(f7, c02492_Wc5.aeX(), (float)(0.3 * Math.cos((double)f2 * 0.33333334 + Math.PI))));
            c02492_Wc4.cj(C02524_XH.e(f7, c02492_Wc4.aeX(), (float)(0.3 * Math.cos((double)f2 * 0.33333334))));
        }
        C02492_Wc c02492_Wc7 = c02491_Wb.a(C02491_Wb.N03367_a.BIPED_HEADWEAR);
        C02492_Wc c02492_Wc8 = c02491_Wb.a(C02491_Wb.N03367_a.PLAYER_RIGHT_ARMWEAR);
        C02492_Wc c02492_Wc9 = c02491_Wb.a(C02491_Wb.N03367_a.PLAYER_LEFT_ARMWEAR);
        C02492_Wc c02492_Wc10 = c02491_Wb.a(C02491_Wb.N03367_a.PLAYER_RIGHT_LEGWEAR);
        C02492_Wc c02492_Wc11 = c02491_Wb.a(C02491_Wb.N03367_a.PLAYER_LEFT_LEGWEAR);
        C02492_Wc c02492_Wc12 = c02491_Wb.a(C02491_Wb.N03367_a.PLAYER_BODY_WEAR);
        C02991_aFx.a(c02492_Wc, c02492_Wc7);
        C02991_aFx.a(c02492_Wc2, c02492_Wc8);
        C02991_aFx.a(c02492_Wc3, c02492_Wc9);
        C02991_aFx.a(c02492_Wc4, c02492_Wc10);
        C02991_aFx.a(c02492_Wc5, c02492_Wc11);
        C02991_aFx.a(c02492_Wc6, c02492_Wc12);
    }

    private static void a(C02492_Wc c02492_Wc, C02492_Wc c02492_Wc2) {
        c02492_Wc2.cj(c02492_Wc.aeX());
        c02492_Wc2.ck(c02492_Wc.aeY());
        c02492_Wc2.cl(c02492_Wc.aeZ());
        c02492_Wc2.t(c02492_Wc.afa(), c02492_Wc.afb(), c02492_Wc.afc());
    }

    private float h(C03374_aNI c03374_aNI) {
        switch (c03374_aNI) {
            case CAPE: 
            case WINGS: 
            case BOW: 
            case SHIELD: 
            case SWORD: {
                return 210.0f;
            }
            case HAT: 
            case BANDANA: 
            case EYES: 
            case EARS: 
            case NECK: 
            case NOSE: 
            case MOUTH: 
            case MASK: 
            case BELT: {
                return 15.0f;
            }
        }
        return 0.0f;
    }

    private float aL(List<C02804_aCV> list) {
        float f2 = 0.0f;
        int n = 0;
        float f3 = 12.0f;
        float f4 = 16.0f;
        float f5 = 8.0f;
        float f6 = 0.0f;
        for (C02804_aCV c02804_aCV : list) {
            switch (c02804_aCV.brw()) {
                case WINGS: {
                    f2 += f5;
                    break;
                }
                case CAPE: 
                case BOW: 
                case SHIELD: {
                    f2 += f6;
                    break;
                }
                case HAT: 
                case BANDANA: {
                    switch (c02804_aCV.brv()) {
                        case 9: 
                        case 12: 
                        case 17: 
                        case 21: 
                        case 24: 
                        case 25: 
                        case 43: 
                        case 45: 
                        case 52: 
                        case 55: 
                        case 68: {
                            f2 += 3.0f;
                            break;
                        }
                        case 54: 
                        case 64: 
                        case 65: {
                            f2 -= 2.0f;
                        }
                    }
                    f2 += f4;
                    break;
                }
                case EYES: 
                case EARS: 
                case NECK: 
                case NOSE: 
                case MOUTH: 
                case MASK: 
                case BELT: {
                    switch (c02804_aCV.brv()) {
                        case 34: {
                            f2 += 3.0f;
                            break;
                        }
                        case 46: {
                            f2 -= 5.0f;
                        }
                    }
                    if (c02804_aCV.brv() == 4) {
                        f2 += f4;
                        break;
                    }
                    if (c02804_aCV.brv() == 5) {
                        f2 += f5;
                        break;
                    }
                    f2 += f3;
                }
            }
            ++n;
        }
        return f2 / (float)n;
    }

    public void lF(String string) {
        this.cyr = string;
    }

    public C02943_aFB bwe() {
        return this.cys;
    }

    public void ho(boolean bl) {
        this.cyt = bl;
    }

    static {
        akH.put(C02379_UV.HAT, C02491_Wb.N03367_a.BIPED_HEADWEAR);
        akH.put(C02379_UV.JACKET, C02491_Wb.N03367_a.PLAYER_BODY_WEAR);
        akH.put(C02379_UV.LEFT_SLEEVE, C02491_Wb.N03367_a.PLAYER_LEFT_ARMWEAR);
        akH.put(C02379_UV.RIGHT_SLEEVE, C02491_Wb.N03367_a.PLAYER_RIGHT_ARMWEAR);
        akH.put(C02379_UV.LEFT_PANTS_LEG, C02491_Wb.N03367_a.PLAYER_LEFT_LEGWEAR);
        akH.put(C02379_UV.RIGHT_PANTS_LEG, C02491_Wb.N03367_a.PLAYER_RIGHT_LEGWEAR);
        akH.put(C02379_UV.CAPE, C02491_Wb.N03367_a.PLAYER_CLOAK);
    }

    public static enum N03944_a {
        NONE,
        HEAD,
        SKIN;

    }
}

