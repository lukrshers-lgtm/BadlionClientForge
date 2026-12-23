/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02842_aDG;
import net.badlion.a.C02991_aFx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.util.C07028_cc;
import org.jetbrains.annotations.Nullable;

public class C02942_aFA {
    private static final C02474_WK cyu = C05125_db.jd.dY("blc/textures/slideout/cosmetics/pause_button.png");
    private static final C02474_WK cyv = C05125_db.jd.dY("blc/textures/slideout/cosmetics/play_button.png");
    private static final C02474_WK cyw = C05125_db.jd.dY("blc/textures/slideout/cosmetics/reset_button.png");
    private static final C02474_WK cyx = C05125_db.jd.dY("blc/textures/slideout/cosmetics/sneak_button.png");
    private final boolean ZU;
    private int width = 528;
    private int height = 580;
    private final C02991_aFx ZQ;
    private boolean cx;
    private boolean cyy;
    private boolean cyz = false;
    private long akP = System.currentTimeMillis();
    private float afx = 0.0f;
    @Nullable
    private C02842_aDG cyA;
    private int cyB;
    private int cyC;
    private boolean afy;
    private int afz;
    private float cyD;
    private boolean cyE;

    public C02942_aFA(boolean bl) {
        this.ZQ = new C02991_aFx();
        this.ZU = bl;
    }

    private void Ev() {
        if (!this.cx) {
            float f2 = 10000.0f;
            long l = System.currentTimeMillis();
            float f3 = (float)(l - this.akP) / f2;
            this.afx += f3 * 360.0f;
            this.akP = l;
            if (this.cyA != null) {
                this.cyA.dQ(this.afx);
                float f4 = (float)C02524_XH.dU((int)(System.currentTimeMillis() / 100L % 360L)) * 20.0f;
                this.cyA.dR(f4);
            }
        } else {
            this.akP = System.currentTimeMillis();
        }
        if (this.cyA != null) {
            this.cyA.buW();
        }
    }

    public void a(int n, int n2, C02991_aFx.N03944_a n03944_a, List<C02804_aCV> list) {
        this.a(n, n2, 0.0f, n03944_a, null, list, false);
    }

    public void a(int n, int n2, float f2, C02991_aFx.N03944_a n03944_a, C02474_WK c02474_WK, List<C02804_aCV> list, boolean bl) {
        this.a(n, n2, f2, n03944_a, c02474_WK, list, bl, false);
    }

    public void a(int n, int n2, float f2, C02991_aFx.N03944_a n03944_a, C02474_WK c02474_WK, List<C02804_aCV> list, boolean bl, boolean bl2) {
        float f3;
        float f4;
        this.Ev();
        if (this.cyA != null) {
            f4 = this.cyA.WK();
            f3 = this.cyA.WL();
        } else {
            f4 = this.afx;
            f3 = 0.0f;
        }
        this.cyB = n;
        this.cyC = n2;
        float f5 = 75.0f;
        float f6 = 75.0f;
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.ZU) {
            C07028_cc.V(n, n2, this.width, this.height);
        }
        C05125_db.iW.aew();
        this.ZQ.a(list, n03944_a, c02474_WK, false, false, false, false, (float)n + f6, (float)n2 + f5, (float)this.width - f6 * 2.0f, (float)this.height - f5 * 2.0f, f2, f4, f3, true, bl, this.cyy, bl2);
        C05125_db.iW.aex();
        if (this.ZU) {
            C07028_cc.bCZ();
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aea();
        C05125_db.iW.dM(false);
        if (this.cyE) {
            C05265_gI.a((float)(n + 30), (float)(n2 + 30), 40.0f, 40.0f, this.cx ? cyv : cyu);
            C05265_gI.a((float)(n + 80), (float)(n2 + 30), 40.0f, 40.0f, cyw);
        }
        if (this.cyz) {
            C05265_gI.a((float)(n + 170), (float)(n2 + 30), 40.0f, 40.0f, cyx);
        }
        C05125_db.iW.dM(true);
    }

    public void tick() {
        this.ZQ.tick();
    }

    public boolean bR(int n, int n2) {
        if (this.cyE) {
            if (n >= this.cyB + 30 && n < this.cyB + 70 && n2 >= this.cyC + 30 && n2 < this.cyC + 70) {
                this.bwf();
                return true;
            }
            if (n >= this.cyB + 80 && n < this.cyB + 120 && n2 >= this.cyC + 30 && n2 < this.cyC + 70) {
                this.bwg();
                return true;
            }
            if (this.cyz && n >= this.cyB + 170 && n < this.cyB + 210 && n2 >= this.cyC + 30 && n2 < this.cyC + 70) {
                this.cyy = !this.cyy;
                return true;
            }
        }
        if (n >= this.cyB && n < this.cyB + this.width && n2 >= this.cyC && n2 < this.cyC + this.height) {
            this.afy = true;
            this.afz = n;
            this.cx = true;
            if (this.cyA != null) {
                this.cyA.bQ(n, n2);
            }
            return true;
        }
        return false;
    }

    public void bS(int n, int n2) {
        if (this.cyA != null) {
            this.cyA.i(n, n2, this.afy && C05125_db.minecraft.cG(0));
        }
        if (this.afy) {
            if (C05125_db.minecraft.cG(0)) {
                int n3 = this.afz - n;
                this.afz = n;
                this.afx += (float)n3;
                this.afx %= 360.0f;
                if (this.afx < 0.0f) {
                    this.afx = 360.0f + this.afx;
                }
            } else {
                this.afy = false;
            }
        }
    }

    public void setWidth(int n) {
        this.width = n;
    }

    public void setHeight(int n) {
        this.height = n;
    }

    public void hp(boolean bl) {
        this.cyz = bl;
        if (!this.cyz && this.cyy) {
            this.cyy = false;
        }
    }

    public void hq(boolean bl) {
        this.cyA = bl ? new C02842_aDG(15.0f) : null;
    }

    public void bwf() {
        boolean bl = this.cx = !this.cx;
        if (!this.cx && this.cyA != null) {
            this.afx = this.cyA.buX();
            this.akP = System.currentTimeMillis();
        }
    }

    public void bwg() {
        if (this.cyA != null) {
            int n = Math.round(this.cyA.buZ().bHp().floatValue() / 360.0f);
            float f2 = (float)n * 360.0f;
            this.cyA.dQ(f2);
            this.cyA.dR(0.0f);
        } else {
            this.afx = 0.0f;
        }
    }

    public void cT(boolean bl) {
        this.cx = bl;
    }

    public boolean isPaused() {
        return this.cx;
    }

    public void ai(float f2) {
        if (this.cyA != null) {
            this.cyA.buZ().h(Float.valueOf(f2));
            this.cyA.buZ().g(Float.valueOf(f2));
        } else {
            this.afx = f2;
        }
    }

    public void hr(boolean bl) {
        this.cyE = bl;
    }

    public void lG(String string) {
        this.ZQ.lF(string);
    }
}

