/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C02379_UV;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02478_WO;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02492_Wc;
import net.badlion.a.C02761_aBf;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06967_b;

public class C01761_In
extends C06310_zu<C01761_In> {
    private static final Map<C02379_UV, C02491_Wb.N03367_a> akH = new EnumMap<C02379_UV, C02491_Wb.N03367_a>(C02379_UV.class);
    private static final List<Integer> akI = Arrays.asList(2, 3, 1, 0);
    public static boolean akJ = false;
    private final C02491_Wb Xf;
    private final C02491_Wb akK;
    private final C02491_Wb akL;
    private final C02491_Wb akM;
    private final C02761_aBf akN;
    private C02444_Vh[] akO;
    private UUID uuid;
    private long akP;
    private float afx;
    private boolean cx;
    private boolean afy;
    private int afz;
    private long akQ;
    private boolean akR;
    private int adj;

    public C01761_In(C02444_Vh[] c02444_VhArray, UUID uUID, String string) {
        if (c02444_VhArray.length != 4) {
            throw new IllegalArgumentException("Invalid armor size: " + c02444_VhArray.length);
        }
        this.akO = c02444_VhArray;
        this.uuid = uUID;
        this.Xf = C05125_db.jd.g(0.0f, false);
        this.akK = C05125_db.jd.g(0.0f, true);
        this.akL = C05125_db.jd.cg(0.5f);
        this.akM = C05125_db.jd.cg(1.0f);
        this.akN = new C02761_aBf(this.Xf, this.akK);
        this.akP = System.currentTimeMillis();
        this.afx = 0.0f;
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_ACTION, C01856_Kc.MOUSE_MOVE, C01856_Kc.TICK);
        C05125_db.getInstance().fo().l(uUID, string);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        this.Ev();
        C02474_WK c02474_WK = C05125_db.getInstance().fa().G(this.uuid);
        if (c02474_WK == null) {
            c02474_WK = C05125_db.getInstance().fo().Q(this.uuid);
        }
        this.a(c02474_WK, this.x, this.y, this.width, this.height);
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        if (n02652_a != C01857_Kd.N02652_a.PRESS) {
            return false;
        }
        if ((float)n >= this.x && (float)n < this.x + this.width && (float)n2 >= this.y && (float)n2 < this.y + this.height) {
            this.afy = true;
            this.afz = n;
            this.akR = !this.cx;
            this.cx = true;
            this.akQ = System.currentTimeMillis();
            return true;
        }
        return false;
    }

    @Override
    public void G(int n, int n2) {
        if (this.afy) {
            if (C05125_db.minecraft.cG(0)) {
                int n3 = this.afz - n;
                if (n3 != 0) {
                    this.akR = true;
                }
                this.afz = n;
                this.afx += (float)n3;
                this.afx %= 360.0f;
                if (this.afx < 0.0f) {
                    this.afx = 360.0f + this.afx;
                }
            } else {
                if (!this.akR && System.currentTimeMillis() - this.akQ < 500L) {
                    this.cx = false;
                }
                this.afy = false;
            }
        }
    }

    @Override
    public void tick() {
        ++this.adj;
    }

    private void Ev() {
        if (!this.cx) {
            float f2 = 10000.0f;
            long l = System.currentTimeMillis();
            float f3 = (float)(l - this.akP) / f2;
            this.afx += f3 * 360.0f;
            if (this.afx >= 360.0f) {
                this.afx %= 360.0f;
            }
            this.akP = l;
        } else {
            this.akP = System.currentTimeMillis();
        }
    }

    private void a(C02474_WK c02474_WK, float f2, float f3, float f4, float f5) {
        Object object;
        C02839_aDD.cvy = true;
        akJ = true;
        boolean bl = true;
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aet();
        C05125_db.iW.s(f2, f3, 0.0f);
        C05125_db.iW.adY();
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C05125_db.iW.dd(518);
        C05125_db.iW.aej();
        float f6 = (float)bl / 0.0625f;
        float f7 = 32.0f;
        float f8 = f5 / 32.0f;
        float f9 = 8.0f;
        C05125_db.iW.r(f6 *= f8, f6, 1.0f);
        C05125_db.iW.s(f4 / 2.0f * (1.0f / f8) * 0.0625f, f9 * 0.0625f, -10.0f);
        C05125_db.iW.A(this.afx % 360.0f, 0.0f, 1.0f, 0.0f);
        C06967_b c06967_b = C05125_db.getInstance().fo();
        Set<C02379_UV> set = C05125_db.minecraft.getGameSettings().ahF();
        String string = c06967_b.R(this.uuid);
        boolean bl2 = "slim".equals(string);
        C02474_WK c02474_WK2 = c02474_WK == null ? c06967_b.Q(this.uuid) : c02474_WK;
        if (c02474_WK2 != null) {
            C05125_db.minecraft.UN().q(c02474_WK2);
            this.akN.w(c02474_WK2);
        } else {
            object = C05125_db.jl.eN();
            C05125_db.minecraft.UN().q((C02474_WK)object);
            this.akN.w((C02474_WK)object);
            set = EnumSet.allOf(C02379_UV.class);
        }
        this.a(bl2 ? this.akK : this.Xf, 0.0625f, set);
        C05125_db.getInstance().fc().a(this.akN, bl2, 655360, 0xF000F0, true);
        C05125_db.iW.dd(518);
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        object = akI.iterator();
        while (object.hasNext()) {
            int n = (Integer)object.next();
            C02444_Vh c02444_Vh = this.akO[n];
            if (c02444_Vh.isEmpty()) continue;
            boolean bl3 = n == 2;
            C02491_Wb c02491_Wb = bl3 ? this.akL : this.akM;
            String string2 = c02444_Vh.kC().i(c02444_Vh);
            if (string2 == null) {
                if (n != 0) continue;
                C05125_db.minecraft.UW().a(c02444_Vh, c02491_Wb.a(C02491_Wb.N03367_a.BIPED_HEAD));
                continue;
            }
            C05125_db.minecraft.UN().q(C05125_db.minecraft.UW().a(c02444_Vh, n, null));
            if (string2.contains("leather")) {
                int n2 = c02444_Vh.kC().j(c02444_Vh);
                float f10 = (float)(n2 >> 16 & 0xFF) / 255.0f;
                float f11 = (float)(n2 >> 8 & 0xFF) / 255.0f;
                float f12 = (float)(n2 & 0xFF) / 255.0f;
                C05125_db.iW.color(f10, f11, f12, 1.0f);
                this.a(c02491_Wb, n);
                C05125_db.minecraft.UN().q(C05125_db.minecraft.UW().a(c02444_Vh, n, "overlay"));
            }
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.a(c02491_Wb, n);
            if (c02444_Vh.aaS() && C05125_db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().isDisableAllGlints()) continue;
        }
        C05125_db.iW.adX();
        C05125_db.iW.dd(515);
        C05125_db.iW.aer();
        C05125_db.iW.aeu();
        C02839_aDD.cvy = false;
        akJ = false;
    }

    private void a(C02491_Wb c02491_Wb, float f2, Set<C02379_UV> set) {
        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_HEAD).d(f2, false);
        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY).d(f2, false);
        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_RIGHT_ARM).d(f2, false);
        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_LEFT_ARM).d(f2, false);
        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_RIGHT_LEG).d(f2, false);
        c02491_Wb.a(C02491_Wb.N03367_a.BIPED_LEFT_LEG).d(f2, false);
        for (C02379_UV c02379_UV : set) {
            C02492_Wc c02492_Wc = c02491_Wb.a(akH.get((Object)c02379_UV));
            if (c02492_Wc == null) continue;
            c02492_Wc.d(f2, false);
        }
    }

    private void a(C02491_Wb c02491_Wb, int n) {
        switch (n) {
            case 0: {
                c02491_Wb.a(C02491_Wb.N03367_a.BIPED_HEAD).d(0.0625f, false);
                c02491_Wb.a(C02491_Wb.N03367_a.BIPED_HEADWEAR).d(0.0625f, false);
                break;
            }
            case 1: {
                c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY).d(0.0625f, false);
                c02491_Wb.a(C02491_Wb.N03367_a.BIPED_RIGHT_ARM).d(0.0625f, false);
                c02491_Wb.a(C02491_Wb.N03367_a.BIPED_LEFT_ARM).d(0.0625f, false);
                break;
            }
            case 2: {
                c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY).d(0.0625f, false);
                c02491_Wb.a(C02491_Wb.N03367_a.BIPED_RIGHT_LEG).d(0.0625f, false);
                c02491_Wb.a(C02491_Wb.N03367_a.BIPED_LEFT_LEG).d(0.0625f, false);
                break;
            }
            case 3: {
                c02491_Wb.a(C02491_Wb.N03367_a.BIPED_RIGHT_LEG).d(0.0625f, false);
                c02491_Wb.a(C02491_Wb.N03367_a.BIPED_LEFT_LEG).d(0.0625f, false);
                break;
            }
        }
    }

    private void a(C02491_Wb c02491_Wb, int n, float f2) {
        float f3 = (float)this.adj + f2;
        C05125_db.minecraft.UN().q(C02478_WO.aMA);
        C06920_aF.glPushMatrix();
        C05125_db.iW.aea();
        C05125_db.iW.dd(514);
        C05125_db.iW.dM(false);
        float f4 = 0.5f;
        C05125_db.iW.color(f4, f4, f4, 1.0f);
        for (int i = 0; i < 2; ++i) {
            C05125_db.iW.adX();
            C05125_db.iW.aW(768, 1);
            int n2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().getGlintColor(null).brd();
            float f5 = (float)(n2 >> 16 & 0xFF) / 255.0f;
            float f6 = (float)(n2 >> 8 & 0xFF) / 255.0f;
            float f7 = (float)(n2 & 0xFF) / 255.0f;
            C05125_db.iW.color(f5, f6, f7, 1.0f);
            C05125_db.iW.matrixMode(5890);
            C06920_aF.identity();
            float f8 = 0.33333334f;
            C05125_db.iW.r(f8, f8, f8);
            C05125_db.iW.A(30.0f - (float)i * 60.0f, 0.0f, 0.0f, 1.0f);
            C05125_db.iW.s(0.0f, f3 * (0.001f + (float)i * 0.003f) * 20.0f, 0.0f);
            C05125_db.iW.matrixMode(5888);
            this.a(c02491_Wb, n);
        }
        C05125_db.iW.matrixMode(5890);
        C06920_aF.identity();
        C05125_db.iW.matrixMode(5888);
        C05125_db.iW.dM(true);
        C05125_db.iW.dd(518);
        C05125_db.iW.aeb();
        C06920_aF.glPopMatrix();
    }

    public void f(UUID uUID, String string) {
        this.uuid = uUID;
        C05125_db.getInstance().fo().l(this.uuid, string);
    }

    public void a(C02444_Vh[] c02444_VhArray) {
        this.akO = c02444_VhArray;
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
}

