/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04167_akX;
import net.badlion.a.C04168_akY;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04223_ala;
import net.badlion.a.C04224_alb;
import net.badlion.a.C04227_ale;
import net.badlion.a.C04228_alf;
import net.badlion.a.C04229_alg;
import net.badlion.a.C04230_alh;
import net.badlion.a.C04231_ali;
import net.badlion.a.C04233_alk;
import net.badlion.a.C04241_als;
import net.badlion.a.C04242_alt;
import net.badlion.a.C04246_alx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.C07064_p;
import org.lwjgl.opengl.GL11;

public class C04166_akW {
    private static final C02797_aCO brq = new C02797_aCO(-16711936);
    private static final C02797_aCO btT = new C02797_aCO(-12770018);
    private final ArrayList<C04168_akY> btU;
    private final C04223_ala btV;
    private final C04167_akX btW;
    private final C07064_p btX = new C07064_p(0.0, C07064_p.N08660_a.SIN_OUT);
    private int btY = 0;
    public double btZ = 1.0;
    private long bua = 0L;
    private List<String> lore = null;
    private long bub = 0L;
    private long buc = 0L;
    private C04233_alk bud = null;
    private C04199_alC bue = null;

    public C04166_akW() {
        this.btU = new ArrayList();
        this.btU.add(new C04224_alb(this));
        this.btV = new C04223_ala(this);
        this.btU.add(this.btV);
        this.btU.add(new C04227_ale(this));
        this.btW = new C04167_akX(this);
    }

    public void a(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5, double d6) {
        this.a(c04233_alk, c04246_alx);
        if (c04233_alk.showInBoss.isFalse() && this.aKr()) {
            return;
        }
        C05125_db.iW.adZ();
        this.btZ = d4;
        d2 /= d4;
        d3 /= d4;
        d5 /= d4;
        d6 /= d4;
        this.lore = null;
        if (C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afV()) {
            this.btX.d(15.0, 250L);
        } else {
            this.btX.d(0.0, 250L);
            if (!this.btX.zE() && this.bub != 0L) {
                this.bub = 0L;
                this.buc = 0L;
                c04246_alx.M(0L);
            }
        }
        C04228_alf.aKv();
        this.c(c04233_alk, c04246_alx, d2, d3, d5, d6);
        C04228_alf.aKw();
        this.e(c04233_alk, c04246_alx, d2, d3, d5, d6);
        this.f(d2 + c04233_alk.aKA(), d3 + c04233_alk.aKA(), 100.0 - c04233_alk.aKA() * 2.0, 100.0 - c04233_alk.aKA() * 2.0);
        this.btU.get(this.btY).h(c04233_alk, c04246_alx, d2, d3, d5, d6);
        this.aKn();
        this.b(c04233_alk, c04246_alx, d2, d3, d5, d6);
        this.a(c04233_alk, c04246_alx, d2, d3, d5, d6);
        if (c04233_alk.currentRoomInfo.getValue() != C04241_als.OFF && c04246_alx.aKW() != null && c04246_alx.aKW().aLl() != null) {
            List<String> list = c04246_alx.aKW().aLl().aKm();
            if (c04233_alk.currentRoomInfo.getValue() == C04241_als.RIGHT) {
                C04230_alh.a((d2 + 100.0) * this.btZ - 8.0, d3 * this.btZ + 16.0, list);
            } else {
                int n = 0;
                for (String string : list) {
                    int n2 = C05125_db.minecraft.UP().cq(string);
                    if (n2 <= n) continue;
                    n = n2;
                }
                C04230_alh.a(d2 * this.btZ - 15.0 - (double)n, d3 * this.btZ + 16.0, list);
            }
        }
        if (this.lore != null && !c04233_alk.aKF()) {
            int n = 0;
            for (String string : this.lore) {
                int n3 = C05125_db.minecraft.UP().cq(string);
                if (n3 <= n) continue;
                n = n3;
            }
            if (d5 * this.btZ + (double)n + 12.0 > (double)C05125_db.minecraft.UK()) {
                C04230_alh.a(d5 * this.btZ - (double)n - 24.0, d6 * this.btZ, this.lore);
            } else {
                C04230_alh.a(d5 * this.btZ, d6 * this.btZ, this.lore);
            }
        }
        C05125_db.iW.adY();
    }

    private void a(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
        double d6;
        double d7 = this.btX.getValue();
        if (d7 == 0.0) {
            return;
        }
        int n = 100;
        if (c04233_alk.scoreInfo.getValue() != C04242_alt.NONE) {
            n += 15;
        }
        long l = System.currentTimeMillis();
        if (this.bud == c04233_alk) {
            if (C05125_db.minecraft.cG(0)) {
                d6 = C02524_XH.E((d4 - 11.5 - d2) / 77.0, 0.0, 1.0);
                if (d6 == 1.0) {
                    this.bub = 0L;
                    this.buc = 0L;
                } else {
                    this.bub = (long)(c04246_alx.aLc() - d6 * (c04246_alx.aLc() - (double)System.currentTimeMillis()));
                    this.buc = l;
                }
                c04246_alx.M(this.bub);
            } else {
                this.bud = null;
            }
        }
        if (this.buc != 0L) {
            c04246_alx.M(this.bub + l - this.buc);
        }
        d6 = (c04246_alx.aLc() - (double)(this.bub + l - this.buc)) / (c04246_alx.aLc() - (double)System.currentTimeMillis());
        if (this.bub == 0L) {
            d6 = 1.0;
        }
        if (d7 - c04233_alk.aKA() < 0.0) {
            return;
        }
        this.f(d2, d3 + (double)n, 100.0, d7 - c04233_alk.aKA());
        C04228_alf.aKv();
        this.b(d2 + 10.0, d3 + 4.0 + (double)n, 80.0, 3.0, btT);
        this.b(d2 + 10.0 + 77.0 * d6, d3 + (double)n, 3.0, 10.0, brq);
        C04228_alf.aKw();
        this.aKn();
    }

    private void a(C04233_alk c04233_alk, double d2, double d3, double d4, double d5) {
        double d6 = this.btX.getValue();
        if (d6 == 0.0) {
            return;
        }
        int n = 100;
        if (c04233_alk.scoreInfo.getValue() != C04242_alt.NONE) {
            n += 15;
        }
        if (d4 >= d2 && d4 <= d2 + 100.0 && d5 >= d3 + (double)n && d5 <= d3 + (double)n + 10.0 && d5 <= d3 + (double)n + d6 - c04233_alk.aKA()) {
            this.bud = c04233_alk;
        }
    }

    private void b(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
        if (c04233_alk.scoreInfo.getValue() == C04242_alt.SIMPLIFIED) {
            this.btW.f(c04233_alk, c04246_alx, d2, d3 + 100.0, d4, d5);
        }
        if (c04233_alk.scoreInfo.getValue() == C04242_alt.LEGAL_MAP) {
            this.btW.g(c04233_alk, c04246_alx, d2, d3 + 100.0, d4, d5);
        }
    }

    private void a(C04233_alk c04233_alk, C04246_alx c04246_alx) {
        long l = System.currentTimeMillis();
        if (l - this.bua > 1000L) {
            for (C04168_akY c04168_akY : this.btU) {
                c04168_akY.c(c04233_alk, c04246_alx);
            }
            this.bua = l;
        }
    }

    private void c(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
        int n = 100 + (int)this.btX.getValue();
        if (c04233_alk.scoreInfo.getValue() != C04242_alt.NONE) {
            n += 15;
        }
        this.b(d2 + c04233_alk.aKA(), d3 + c04233_alk.aKA(), 100.0 - c04233_alk.aKA() * 2.0, (double)n - c04233_alk.aKA() * 2.0, c04233_alk.backgroundColor);
        this.btU.get(this.btY).c(c04233_alk, c04246_alx, d2, d3, d4, d5);
        this.b(d2, d3 + c04233_alk.aKA(), c04233_alk.aKA(), (double)n - c04233_alk.aKA(), c04233_alk.borderColor);
        this.b(d2 + 100.0 - c04233_alk.aKA(), d3 + c04233_alk.aKA(), c04233_alk.aKA(), (double)n - c04233_alk.aKA(), c04233_alk.borderColor);
        this.d(c04233_alk, c04246_alx, d2, d3, d4, d5);
        this.b(d2 + c04233_alk.aKA(), d3 + (double)n - c04233_alk.aKA(), 100.0 - c04233_alk.aKA() * 2.0, c04233_alk.aKA(), c04233_alk.borderColor);
    }

    private void d(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
        if (c04233_alk.showTabs.isFalse()) {
            this.b(d2, d3, 100.0, c04233_alk.aKA(), c04233_alk.borderColor);
            return;
        }
        double d6 = 0.0;
        for (C04168_akY c04168_akY : this.btU) {
            d6 += c04168_akY.aKu();
        }
        double d7 = (100.0 - d6) / (double)(this.btU.size() - 1);
        double d8 = 0.0;
        int n = 0;
        for (C04168_akY c04168_akY : this.btU) {
            boolean bl;
            boolean bl2 = bl = this.btY == n;
            if (d8 > 0.0) {
                this.b(d2 + d8, d3, d7, c04233_alk.aKA(), c04233_alk.borderColor);
                d8 += d7;
            }
            double d9 = c04168_akY.aKu();
            double d10 = c04168_akY.aKt();
            this.b(d2 + d8 + c04233_alk.aKA(), d3 - d10 + c04233_alk.aKA(), d9 - c04233_alk.aKA() * 2.0, d10 - (bl ? 0.0 : c04233_alk.aKA()), c04233_alk.backgroundColor);
            this.b(d2 + d8, d3 - d10 + c04233_alk.aKA(), c04233_alk.aKA(), d10, c04233_alk.borderColor);
            this.b(d2 + d8, d3 - d10, d9, c04233_alk.aKA(), c04233_alk.borderColor);
            if (!bl) {
                this.b(d2 + d8 + c04233_alk.aKA(), d3, d9 - c04233_alk.aKA() * 2.0, c04233_alk.aKA(), c04233_alk.borderColor);
            }
            this.b(d2 + (d8 += d9) - c04233_alk.aKA(), d3 - d10 + c04233_alk.aKA(), c04233_alk.aKA(), d10, c04233_alk.borderColor);
            ++n;
        }
        this.b(d2 + d8, d3, 100.0 - d8, c04233_alk.aKA(), c04233_alk.borderColor);
    }

    private void e(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
        if (c04233_alk.showTabs.isFalse()) {
            return;
        }
        double d6 = 0.0;
        for (C04168_akY c04168_akY : this.btU) {
            d6 += c04168_akY.aKu();
        }
        double d7 = (100.0 - d6) / (double)(this.btU.size() - 1);
        double d8 = 0.0;
        int n = 0;
        for (C04168_akY c04168_akY : this.btU) {
            boolean bl;
            boolean bl2 = bl = this.btY == n;
            if (d8 > 0.0) {
                d8 += d7;
            }
            double d9 = c04168_akY.aKu();
            double d10 = c04168_akY.aKt();
            boolean bl3 = d4 > d2 + d8 && d4 < d2 + d8 + d9 && d5 > d3 - d10 && d5 < d3;
            this.f(d2 + d8 + c04233_alk.aKA(), d3 - d10 + c04233_alk.aKA(), d9 - c04233_alk.aKA() * 2.0, d10);
            this.a((bl || bl3 ? "" : C02489_WZ.GRAY) + c04168_akY.getName(), d2 + d8 + d9 / 2.0, d3 + c04233_alk.aKA() - 5.0, 0.65, C04229_alg.N05380_a.BORDER);
            this.aKn();
            d8 += d9;
            ++n;
        }
    }

    public void a(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5, double d6, int n) {
        if (n != 0) {
            return;
        }
        this.e(d2 /= d4, d3 /= d4, d5 /= d4, d6 /= d4);
        this.a(c04233_alk, d2, d3, d5, d6);
    }

    private void e(double d2, double d3, double d4, double d5) {
        double d6 = 0.0;
        for (C04168_akY c04168_akY : this.btU) {
            d6 += c04168_akY.aKu();
        }
        double d7 = (100.0 - d6) / (double)(this.btU.size() - 1);
        double d8 = 0.0;
        int n = 0;
        for (C04168_akY c04168_akY : this.btU) {
            boolean bl;
            if (d8 > 0.0) {
                d8 += d7;
            }
            double d9 = c04168_akY.aKu();
            double d10 = c04168_akY.aKt();
            boolean bl2 = bl = d4 > d2 + d8 && d4 < d2 + d8 + d9 && d5 > d3 - d10 && d5 < d3;
            if (bl) {
                this.btY = n;
            }
            d8 += d9;
            ++n;
        }
    }

    public void a(String string, double d2, double d3, double d4, C04229_alg.N05380_a n05380_a) {
        double d5 = (double)C05125_db.minecraft.UP().cq(string) * d4;
        this.b(string, d2 - d5 / 2.0, d3 - 5.0 * d4, d4, n05380_a);
    }

    public void f(double d2, double d3, double d4, double d5) {
        GL11.glEnable((int)3089);
        GL11.glScissor((int)((int)(d2 * (double)C07027_cb.bCU() * this.btZ)), (int)((int)(((double)C05125_db.minecraft.UL() - d3 * this.btZ - d5 * this.btZ) * (double)C07027_cb.bCU())), (int)((int)(d4 * (double)C07027_cb.bCU() * this.btZ)), (int)((int)(d5 * (double)C07027_cb.bCU() * this.btZ)));
    }

    public void aKn() {
        GL11.glDisable((int)3089);
    }

    public void b(String string, double d2, double d3, double d4, C04229_alg.N05380_a n05380_a) {
        C04229_alg.c(string, d2 * this.btZ, d3 * this.btZ, d4 * this.btZ, n05380_a);
    }

    public void b(double d2, double d3, double d4, double d5, C02797_aCO c02797_aCO) {
        if (c02797_aCO.brk()) {
            while (d4 > 5.0) {
                this.b(d2, d3, 5.0, d5, c02797_aCO);
                d4 -= 5.0;
                d2 += 5.0;
            }
            while (d5 > 5.0) {
                this.b(d2, d3, d4, 5.0, c02797_aCO);
                d5 -= 5.0;
                d3 += 5.0;
            }
        }
        C04228_alf.b(d2 * this.btZ, d3 * this.btZ, (d2 + d4) * this.btZ, (d3 + d5) * this.btZ, c02797_aCO);
    }

    public void a(double d2, double d3, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        d2 *= this.btZ;
        d3 *= this.btZ;
        f2 = (float)((double)f2 * this.btZ);
        f3 = (float)((double)f3 * this.btZ);
        float f10 = 1.0f / f8;
        float f11 = 1.0f / f9;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        c02496_Wg.A(d2, d3 + (double)f3, 0.0).b(f4 * f10, (f5 + f7) * f11).endVertex();
        c02496_Wg.A(d2 + (double)f2, d3 + (double)f3, 0.0).b((f4 + f6) * f10, (f5 + f7) * f11).endVertex();
        c02496_Wg.A(d2 + (double)f2, d3, 0.0).b((f4 + f6) * f10, f5 * f11).endVertex();
        c02496_Wg.A(d2, d3, 0.0).b(f4 * f10, f5 * f11).endVertex();
        c02496_Wg.RI();
    }

    public void a(double d2, double d3, float f2, float f3, int n, int n2, double d4, double d5, float f4, float f5) {
        C05125_db.iY.drawScaledCustomSizeModalRect(d2 * this.btZ, d3 * this.btZ, f2, f3, n, n2, d4 * this.btZ, d5 * this.btZ, f4, f5);
    }

    public void a(C04231_ali c04231_ali, double d2, double d3, double d4, double d5, double d6) {
        C05125_db.iW.aet();
        C05125_db.iW.z(d2 * this.btZ, d3 * this.btZ, 0.0);
        C05125_db.iW.A((float)d6, 0.0f, 0.0f, 1.0f);
        C05125_db.iW.adU();
        C05125_db.minecraft.UN().q(c04231_ali.getImage());
        this.a(-d4 / 2.0, -d5 / 2.0, (float)d4, (float)d5, 0.0f, 0.0f, c04231_ali.getTextureWidth(), c04231_ali.getTextureHeight(), (float)c04231_ali.getTextureWidth(), (float)c04231_ali.getTextureHeight());
        C05125_db.iW.adT();
        C05125_db.iW.aeu();
    }

    public void ad(List<String> list) {
        this.lore = list;
    }

    public void a(C04168_akY c04168_akY) {
        this.btY = this.btU.indexOf(c04168_akY);
    }

    public void aKo() {
        if (this.btU.get(this.btY).aKs()) {
            return;
        }
        int n = 0;
        int n2 = 0;
        for (C04168_akY c04168_akY : this.btU) {
            if (c04168_akY.aKs()) {
                n2 = n;
            }
            ++n;
        }
        this.btY = n2;
    }

    public void a(C04199_alC c04199_alC) {
        this.bue = c04199_alC;
    }

    public C04199_alC aKp() {
        return this.bue;
    }

    public boolean aKq() {
        return this.bub != 0L;
    }

    public boolean aKr() {
        return this.btV.aKs();
    }
}

