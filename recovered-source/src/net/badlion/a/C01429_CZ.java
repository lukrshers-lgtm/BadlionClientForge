/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.util.C06956_ap;

public class C01429_CZ {
    private final C06223_yM Hv;
    private final int abZ;
    private C01483_Da aca;
    private int acb;
    private int acc;
    private int acd;
    private int ace;
    private long acf = -1L;
    private C01483_Da acg;
    private final List<C01428_CY> ach = new ArrayList<C01428_CY>();

    public C01429_CZ(C06223_yM c06223_yM, int n) {
        this.Hv = c06223_yM;
        this.abZ = n;
    }

    public void a(C01428_CY c01428_CY) {
        if (!this.ach.contains(c01428_CY)) {
            this.ach.add(c01428_CY);
        }
    }

    public void b(C01428_CY c01428_CY) {
        this.ach.remove(c01428_CY);
    }

    public void update() {
        if (this.aca != null && this.aca.BP() != null) {
            C06310_zu c06310_zu;
            Object object;
            int n = C06227_yQ.aD(C05125_db.minecraft.kY());
            int n2 = C06227_yQ.aE(C05125_db.minecraft.UH() - C05125_db.minecraft.kZ());
            float f2 = n - this.acb;
            float f3 = n2 - this.acc;
            float f4 = f2 - this.aca.BP().nt();
            float f5 = f3 - this.aca.BP().nu();
            this.aca.BP().w(f4, f5);
            this.aca.BP().nL();
            C06310_zu c06310_zu2 = null;
            if (this.acd != n && this.ace != n2) {
                this.acg = null;
                object = this.ach.iterator();
                while (object.hasNext()) {
                    c06310_zu = object.next();
                    if (c06310_zu.H(n, n2) && (c06310_zu.equals(this.aca.Ds()) || ((C01428_CY)c06310_zu).Dk())) {
                        C01483_Da c01483_Da = this.a((C01428_CY)c06310_zu, n, n2);
                        C01428_CY.N02183_a n02183_a = ((C01428_CY)c06310_zu).Dj();
                        if (n02183_a != null) {
                            n02183_a.onMove(this.aca, c01483_Da, c01483_Da == null ? null : c01483_Da.Ds());
                        }
                        if (c01483_Da != null) {
                            ((C01428_CY)c06310_zu).c(this.aca, c01483_Da);
                        } else if (!this.a(n, n2, this.aca.BP()) && !c06310_zu.equals(this.aca.Ds())) {
                            ((C01428_CY)c06310_zu).a(this.aca);
                        }
                        this.acg = c01483_Da;
                        c06310_zu2 = c06310_zu;
                        break;
                    }
                    if (c06310_zu == this.aca.Ds() || !((C01428_CY)c06310_zu).Df().contains(this.aca)) continue;
                    ((C01428_CY)c06310_zu).Df().remove(this.aca);
                    ((C01428_CY)c06310_zu).refresh();
                    c06310_zu.bm(true);
                }
                if (c06310_zu2 == null && (object = this.aca.Ds().Dj()) != null) {
                    object.onMove(this.aca, null, null);
                }
                this.aca.f((C01428_CY)c06310_zu2);
            }
            this.acd = n;
            this.ace = n2;
            object = null;
            if (c06310_zu2 != null && this.acf < System.currentTimeMillis() - 500L) {
                if (c06310_zu2.Bj() != null && (((C06312_zw)(c06310_zu = c06310_zu2.Bj())).Bw() == C06312_zw.N07718_d.SCROLL || ((C06312_zw)c06310_zu).Bx() == C06312_zw.N07718_d.SCROLL)) {
                    object = c06310_zu;
                }
                if (object == null && c06310_zu2.Bd() instanceof C06312_zw && (((C06312_zw)(c06310_zu = (C06312_zw)c06310_zu2.Bd())).Bw() == C06312_zw.N07718_d.SCROLL || ((C06312_zw)c06310_zu).Bx() == C06312_zw.N07718_d.SCROLL)) {
                    object = c06310_zu;
                }
            }
            if (object != null) {
                if (((C06312_zw)object).Bx() == C06312_zw.N07718_d.SCROLL && f2 >= ((C06312_zw)object).x && f2 < ((C06312_zw)object).x + ((C06312_zw)object).width) {
                    if (f3 >= ((C06312_zw)object).y && f3 < ((C06312_zw)object).y + 100.0f) {
                        ((C06312_zw)object).Bz().z(-(100.0f + ((C06312_zw)object).y - f3) / 2.0f);
                    } else if (f3 >= ((C06312_zw)object).y + ((C06312_zw)object).height - 100.0f && f3 < ((C06312_zw)object).y + ((C06312_zw)object).height) {
                        ((C06312_zw)object).Bz().z((100.0f + f3 - ((C06312_zw)object).y - ((C06312_zw)object).height) / 2.0f);
                    }
                }
                if (((C06312_zw)object).Bw() == C06312_zw.N07718_d.SCROLL && f3 >= ((C06312_zw)object).y && f3 < ((C06312_zw)object).y + ((C06312_zw)object).height) {
                    if (f2 >= ((C06312_zw)object).x && f2 < ((C06312_zw)object).x + 50.0f) {
                        ((C06312_zw)object).By().z(-(100.0f + ((C06312_zw)object).x - f2) / 2.0f);
                    } else if (f2 >= ((C06312_zw)object).x + ((C06312_zw)object).width - 50.0f && f2 < ((C06312_zw)object).x + ((C06312_zw)object).height) {
                        ((C06312_zw)object).By().z((100.0f + f2 - ((C06312_zw)object).x - ((C06312_zw)object).width) / 2.0f);
                    }
                }
            }
            if (!C05125_db.minecraft.cG(0)) {
                this.c(this.aca.Dt());
            }
        }
    }

    private C01483_Da a(C01428_CY c01428_CY, int n, int n2) {
        C01483_Da c01483_Da = null;
        for (C01483_Da c01483_Da2 : c01428_CY.Df()) {
            if (this.aca.equals(c01483_Da2) || !c01483_Da2.H(n, n2)) continue;
            c01483_Da = c01483_Da2;
            break;
        }
        return c01483_Da;
    }

    private boolean a(int n, int n2, C06310_zu<?> c06310_zu) {
        return C06956_ap.b(n, n2, (double)c06310_zu.nt(), c06310_zu.nu(), (double)c06310_zu.width, c06310_zu.height);
    }

    private void c(C01428_CY c01428_CY) {
        C01428_CY.N02183_a n02183_a;
        if (c01428_CY == null) {
            c01428_CY = this.aca.Ds();
        }
        if ((n02183_a = this.aca.Ds().Di()) != null) {
            n02183_a.onMove(this.aca, this.acg, this.acg == null ? null : this.acg.Ds());
        }
        this.aca.f(null);
        if (!c01428_CY.Df().contains(this.aca)) {
            this.d(this.aca.Ds());
        } else {
            C01428_CY.N02183_a n02183_a2 = this.aca.Ds().Dh();
            int n = c01428_CY.Df().indexOf(this.aca);
            C01483_Da c01483_Da = null;
            if (n > 0) {
                c01483_Da = c01428_CY.Df().get(n - 1);
            }
            if (n02183_a2 != null && !n02183_a2.onMove(this.aca, c01483_Da, c01428_CY)) {
                this.d(this.aca.Ds());
            } else if (!c01428_CY.equals(this.aca.Ds())) {
                this.aca.Ds().Df().remove(this.aca);
                this.aca.Ds().refresh();
                this.aca.Ds().Bl();
                this.aca.e(c01428_CY);
            }
        }
        c01428_CY.refresh();
        c01428_CY.Bl();
        this.F(this.aca.BP());
        if (this.aca.Ds().isRegistered()) {
            this.aca.BP().k(this.Hv);
        }
        this.aca.BP().x = this.aca.BP().nt();
        this.aca.BP().y = this.aca.BP().nu();
        this.aca = null;
    }

    private void d(C01428_CY c01428_CY) {
        for (C01428_CY c01428_CY2 : this.ach) {
            if (c01428_CY2 != c01428_CY) {
                c01428_CY2.Df().remove(this.aca);
            } else if (!c01428_CY2.Df().contains(this.aca)) {
                c01428_CY2.d(this.aca);
            }
            c01428_CY2.refresh();
            c01428_CY2.Bl();
        }
        this.aca.e(c01428_CY);
    }

    private void E(C06310_zu<?> c06310_zu) {
        if (c06310_zu.AW().contains((Object)C01856_Kc.RENDER)) {
            this.Hv.a(this.abZ, C01856_Kc.RENDER, c06310_zu);
        }
        for (C06310_zu<?> c06310_zu2 : c06310_zu.getChildren()) {
            if (c06310_zu2 instanceof C01731_IJ || c06310_zu2.isHidden()) continue;
            this.E(c06310_zu2);
        }
    }

    private void F(C06310_zu<?> c06310_zu) {
        if (c06310_zu.AW().contains((Object)C01856_Kc.RENDER)) {
            this.Hv.b(this.abZ, C01856_Kc.RENDER, c06310_zu);
        }
        for (C06310_zu<?> c06310_zu2 : c06310_zu.getChildren()) {
            this.F(c06310_zu2);
        }
    }

    public void e(C01483_Da c01483_Da) {
        this.aca = c01483_Da;
        this.E(c01483_Da.BP());
        c01483_Da.BP().rE();
    }

    public void aU(int n) {
        this.acb = n;
    }

    public void aV(int n) {
        this.acc = n;
    }

    public C01483_Da Dl() {
        return this.aca;
    }

    public int Dm() {
        return this.abZ;
    }

    public boolean isDragging() {
        return this.aca != null;
    }

    public void Dn() {
        this.acf = System.currentTimeMillis();
    }
}

