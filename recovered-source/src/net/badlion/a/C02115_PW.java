/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import java.util.Set;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C05125_db;

public abstract class C02115_PW {
    private static final int SCROLLBAR_WIDTH = 6;
    private final C02117_PY[] aGP;
    private final Set<Integer> aGQ = new HashSet<Integer>();
    private int index = 0;
    protected int left;
    protected int right;
    protected int top;
    protected int bottom;
    protected float aGR;
    protected float aGS;
    protected int aGT;
    protected int aGU;
    protected int aGV;
    protected int aGW;
    protected int aGX;
    protected int aGY;
    private int aGZ;
    private int scrollDirection;
    private boolean aHa;
    private boolean eP;
    private int ace;

    public C02115_PW(int n) {
        this.aGP = new C02117_PY[n];
    }

    public void a(C02117_PY c02117_PY) {
        this.aGP[this.index++] = c02117_PY;
        this.aGQ.add(c02117_PY.getId());
    }

    public boolean isFull() {
        return this.index == this.aGP.length;
    }

    public void aI(int n, int n2) {
        this.reset();
        int[] nArray = this.aJ(n, n2);
        nArray[1] = nArray[1] + 6;
        this.left = nArray[0];
        this.right = nArray[1];
        this.top = nArray[2];
        this.bottom = nArray[3];
        this.a(n, n2, nArray);
    }

    private int[] aJ(int n, int n2) {
        int n3 = Integer.MAX_VALUE;
        int n4 = Integer.MAX_VALUE;
        int n5 = 0;
        int n6 = 0;
        for (int i = 0; i < this.index; ++i) {
            C02117_PY c02117_PY = this.aGP[i];
            C02172_Qa c02172_Qa = c02117_PY.Tv();
            int n7 = c02117_PY.getWidth();
            int n8 = c02117_PY.getHeight();
            int n9 = c02172_Qa.aL(n7, n);
            int n10 = c02172_Qa.aM(n8, n2) - c02172_Qa.TJ().TK();
            n3 = Math.min(n3, n9);
            n4 = Math.min(n4, n10);
            n5 = Math.max(n5, n9 + n7);
            n6 = Math.max(n6, n10 + n8);
        }
        return new int[]{n3, n5, n4, n6};
    }

    private void a(int n, int n2, int[] nArray) {
        int n3 = nArray[0];
        int n4 = nArray[1];
        int n5 = nArray[2];
        int n6 = nArray[3];
        int n7 = n6 > n2 ? n6 - n2 : (n5 < 0 ? -n5 : n6 - n5 - n2);
        this.aGZ = n7;
        if (n7 != 0 && (n5 < 0 || n6 > n2)) {
            this.scrollDirection = n5 < 0 ? -1 : 1;
            this.aHa = true;
            float f2 = (float)n7 / ((float)n2 * 2.0f);
            this.aGS = 1.0f - f2;
            this.aGS = Math.min(1.0f, Math.max(0.1f, this.aGS));
            this.aGT = Math.min(n, n4) - 6;
            this.aGU = this.aGT + 6;
            this.aGV = 0;
            this.aGW = n2;
            if (n5 < 0) {
                this.a(this.aGQ, -n5 + 1);
            }
            this.Ts();
        }
    }

    private void reset() {
        this.aHa = false;
        this.bottom = 0;
        this.top = 0;
        this.right = 0;
        this.left = 0;
        this.aGW = 0;
        this.aGV = 0;
        this.aGU = 0;
        this.aGT = 0;
        this.aGS = 0.0f;
        this.aGR = 0.0f;
        this.scrollDirection = 0;
    }

    private void Ts() {
        float f2 = this.aGW - this.aGV;
        float f3 = this.aGS * f2;
        this.aGX = (int)Math.ceil((float)this.aGV + this.aGR * ((float)this.aGW - f3));
        this.aGY = (int)Math.ceil((float)this.aGX + f3);
    }

    public void a(int n, int n2, int n3, int n4, int n5, boolean bl) {
        if (!this.aHa) {
            return;
        }
        if (this.left < 0 || this.left >= n - 6 || this.right <= 0 || this.right >= n + (this.right - this.left)) {
            return;
        }
        if (bl && n3 >= this.aGT - 1 && n3 <= this.aGU + 1 && n4 >= this.aGV && n4 <= this.aGW) {
            this.eP = true;
        }
        if (!bl) {
            this.eP = false;
            this.ace = -1;
        }
        float f2 = this.aGR;
        if (this.eP) {
            float f3;
            if (this.ace != -1 && (f3 = (float)(n4 - this.ace)) != 0.0f) {
                float f4 = this.aGW - this.aGV;
                float f5 = this.aGS * f4;
                float f6 = (float)this.aGW - f5;
                this.aGR = (this.aGR * f6 + f3) / f6;
            }
            this.ace = n4;
        }
        if (n5 != 0) {
            this.aGR += -Math.signum(n5) * (10.0f / (float)this.aGZ);
        }
        this.aGR = Math.min(1.0f, Math.max(0.0f, this.aGR));
        if (this.aGR != f2) {
            this.Ts();
            int n6 = 0;
            if (this.scrollDirection == 1 && this.bottom - this.top > n2) {
                n6 = -Math.max(0, this.top - this.aGZ) - 2;
            } else if (this.scrollDirection == -1 && this.top < 0) {
                n6 = this.aGZ;
            }
            this.a(this.aGQ, Math.round(this.aGR * (float)(-this.aGZ)) + n6);
        }
        this.Tt();
    }

    public boolean aK(int n, int n2) {
        return n >= this.left && n <= this.right;
    }

    private void Tt() {
        C05125_db.iW.adX();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 0, 1);
        C05125_db.iW.adT();
        C05125_db.iW.aeo();
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(this.aGT, this.aGW, 0.0).p(0, 0, 0, 255).endVertex();
        c02496_Wg.A(this.aGU, this.aGW, 0.0).p(0, 0, 0, 255).endVertex();
        c02496_Wg.A(this.aGU, this.aGV, 0.0).p(0, 0, 0, 255).endVertex();
        c02496_Wg.A(this.aGT, this.aGV, 0.0).p(0, 0, 0, 255).endVertex();
        c02496_Wg.RI();
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(this.aGT, this.aGY, 0.0).p(128, 128, 128, 255).endVertex();
        c02496_Wg.A(this.aGU, this.aGY, 0.0).p(128, 128, 128, 255).endVertex();
        c02496_Wg.A(this.aGU, this.aGX, 0.0).p(128, 128, 128, 255).endVertex();
        c02496_Wg.A(this.aGT, this.aGX, 0.0).p(128, 128, 128, 255).endVertex();
        c02496_Wg.RI();
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(this.aGT, this.aGY - 1, 0.0).p(192, 192, 192, 255).endVertex();
        c02496_Wg.A(this.aGU - 1, this.aGY - 1, 0.0).p(192, 192, 192, 255).endVertex();
        c02496_Wg.A(this.aGU - 1, this.aGX, 0.0).p(192, 192, 192, 255).endVertex();
        c02496_Wg.A(this.aGT, this.aGX, 0.0).p(192, 192, 192, 255).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.adU();
        C05125_db.iW.aeb();
    }

    protected abstract void a(Set<Integer> var1, int var2);
}

