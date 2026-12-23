/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06920_aF;

public class C04708_aui {
    public static final int cgX = 1;
    public static final int cgY = 2;
    public static final int cgZ = 4;
    public static final int cha = 8;
    public static final int chb = 15;
    public static final int chc = 16;
    private final float[] azF;
    private final C06681_bF FQ;
    private float x;
    private float y;
    private float width;
    private float height;
    private int color;
    private int chd;
    private int che;
    private C02797_aCO backgroundColor;
    private int chf = 15;
    private boolean chg = false;

    public C04708_aui(C06681_bF c06681_bF) {
        this.FQ = c06681_bF;
        this.azF = new float[78];
    }

    public boolean b(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO) {
        return this.a(f2, f3, f4, f5, c02797_aCO, 16);
    }

    public boolean a(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO, int n) {
        this.chf = n & 0xF;
        this.chg = n == 16;
        this.backgroundColor = c02797_aCO;
        int n2 = c02797_aCO.brd();
        C02797_aCO c02797_aCO2 = this.FQ.bfB();
        int n3 = c02797_aCO2.brd();
        boolean bl = false;
        float f6 = this.bim();
        float f7 = this.bin();
        float f8 = this.FQ.du(f4 * f6) + f6 * f2;
        float f9 = this.FQ.dv(f5 * f7) + f7 * f3;
        float f10 = f6 * f4;
        float f11 = f7 * f5;
        int n4 = this.jt();
        if (this.bil()) {
            f8 -= (float)n4;
            f9 -= (float)n4;
            f10 += (float)(n4 * 2);
            f11 += (float)(n4 * 2);
        }
        if (f8 != this.x || f9 != this.y || f10 != this.width || f11 != this.height || c02797_aCO.bqW() || n2 != this.color || c02797_aCO2.bqW() || n3 != this.chd || n4 != this.che) {
            bl = true;
            this.x = f8;
            this.y = f9;
            this.width = f10;
            this.height = f11;
            this.color = n2;
            this.chd = n3;
            this.che = n4;
        }
        if (bl) {
            int n5 = -2000;
            if (C05125_db.getInstance().fr().is1_20AndUp()) {
                n5 = -11000;
            }
            float f12 = (float)n5 + C06920_aF.cFX.bzz().bBz().m32();
            if (C05125_db.getInstance().fr().is1_17AndUp()) {
                f12 -= 410.0f;
            }
            int n6 = 0;
            this.azF[n6++] = this.x;
            this.azF[n6++] = this.y;
            this.azF[n6++] = f12;
            this.azF[n6++] = 0.0f;
            this.azF[n6++] = 0.0f;
            this.a(c02797_aCO, n2, this.azF, (int)this.x, (int)this.y, n6, C02797_aCO.N03727_b.TOP_LEFT);
            this.a(c02797_aCO2, n3, this.azF, (int)this.x, (int)this.y, n6 += 4, C02797_aCO.N03727_b.TOP_LEFT);
            n6 += 4;
            this.azF[n6++] = this.x;
            this.azF[n6++] = this.y + this.height;
            this.azF[n6++] = f12;
            this.azF[n6++] = 0.0f;
            this.azF[n6++] = 1.0f;
            this.a(c02797_aCO, n2, this.azF, (int)this.x, (int)this.y + (int)this.height, n6, C02797_aCO.N03727_b.BOTTOM_LEFT);
            this.a(c02797_aCO2, n3, this.azF, (int)this.x, (int)this.y + (int)this.height, n6 += 4, C02797_aCO.N03727_b.BOTTOM_LEFT);
            n6 += 4;
            this.azF[n6++] = this.x + this.width;
            this.azF[n6++] = this.y + this.height;
            this.azF[n6++] = f12;
            this.azF[n6++] = 1.0f;
            this.azF[n6++] = 1.0f;
            this.a(c02797_aCO, n2, this.azF, (int)this.x + (int)this.width, (int)this.y + (int)this.height, n6, C02797_aCO.N03727_b.BOTTOM_RIGHT);
            this.a(c02797_aCO2, n3, this.azF, (int)this.x + (int)this.width, (int)this.y + (int)this.height, n6 += 4, C02797_aCO.N03727_b.BOTTOM_RIGHT);
            n6 += 4;
            this.azF[n6++] = this.x + this.width;
            this.azF[n6++] = this.y + this.height;
            this.azF[n6++] = f12;
            this.azF[n6++] = 1.0f;
            this.azF[n6++] = 1.0f;
            this.a(c02797_aCO, n2, this.azF, (int)this.x + (int)this.width, (int)this.y + (int)this.height, n6, C02797_aCO.N03727_b.BOTTOM_RIGHT);
            this.a(c02797_aCO2, n3, this.azF, (int)this.x + (int)this.width, (int)this.y + (int)this.height, n6 += 4, C02797_aCO.N03727_b.BOTTOM_RIGHT);
            n6 += 4;
            this.azF[n6++] = this.x + this.width;
            this.azF[n6++] = this.y;
            this.azF[n6++] = f12;
            this.azF[n6++] = 1.0f;
            this.azF[n6++] = 0.0f;
            this.a(c02797_aCO, n2, this.azF, (int)this.x + (int)this.width, (int)this.y, n6, C02797_aCO.N03727_b.TOP_RIGHT);
            this.a(c02797_aCO2, n3, this.azF, (int)this.x + (int)this.width, (int)this.y, n6 += 4, C02797_aCO.N03727_b.TOP_RIGHT);
            n6 += 4;
            this.azF[n6++] = this.x;
            this.azF[n6++] = this.y;
            this.azF[n6++] = f12;
            this.azF[n6++] = 0.0f;
            this.azF[n6++] = 0.0f;
            this.a(c02797_aCO, n2, this.azF, (int)this.x, (int)this.y, n6, C02797_aCO.N03727_b.TOP_LEFT);
            this.a(c02797_aCO2, n3, this.azF, (int)this.x, (int)this.y, n6 += 4, C02797_aCO.N03727_b.TOP_LEFT);
        }
        return bl;
    }

    public void aF(List<C04708_aui> list) {
        if (!this.bio()) {
            return;
        }
        if (!this.chg) {
            return;
        }
        int n = 15;
        int n2 = (int)this.x;
        int n3 = (int)this.width;
        int n4 = (int)this.y;
        int n5 = (int)(this.y + this.height);
        int n6 = (int)this.height;
        int n7 = n2 + n3;
        for (C04708_aui c04708_aui : list) {
            if (c04708_aui == this) continue;
            int n8 = (int)c04708_aui.getX();
            int n9 = (int)c04708_aui.getY();
            int n10 = (int)c04708_aui.getWidth();
            int n11 = (int)(c04708_aui.getY() + c04708_aui.getHeight());
            int n12 = (int)c04708_aui.getHeight();
            int n13 = n8 + n10;
            if (n8 == n2 && n3 == n10) {
                if (n11 == n4) {
                    n &= 0xFFFFFFFE;
                    n &= 0xFFFFFFFD;
                } else if (n5 == n9) {
                    n &= 0xFFFFFFF7;
                    n &= 0xFFFFFFFB;
                }
            }
            if (n9 != n4 || n6 != n12) continue;
            if (n8 == n7) {
                n &= 0xFFFFFFFD;
                n &= 0xFFFFFFFB;
                continue;
            }
            if (n13 != n2) continue;
            n &= 0xFFFFFFFE;
            n &= 0xFFFFFFF7;
        }
        this.chf = n;
    }

    private void a(C02797_aCO c02797_aCO, int n, float[] fArray, int n2, int n3, int n4, C02797_aCO.N03727_b n03727_b) {
        if (!c02797_aCO.isEnabled()) {
            n = 0;
        } else if (c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA) {
            n = c02797_aCO.Z((float)n2 - this.x, (float)n3 - this.y);
        } else if (c02797_aCO.bqV() == C02797_aCO.N03726_a.GRADIENT) {
            n = c02797_aCO.a(n03727_b, 0.0f, 0.0f, 150.0f, 150.0f);
        }
        fArray[n4] = (float)(n >> 16 & 0xFF) / 255.0f;
        fArray[n4 + 1] = (float)(n >> 8 & 0xFF) / 255.0f;
        fArray[n4 + 2] = (float)(n & 0xFF) / 255.0f;
        fArray[n4 + 3] = (float)(n >> 24 & 0xFF) / 255.0f;
    }

    public boolean bik() {
        return this.backgroundColor.isEnabled();
    }

    public boolean bil() {
        return this.FQ.bfB().isEnabled();
    }

    private int jt() {
        return this.FQ.jt();
    }

    public float[] PF() {
        return this.azF;
    }

    public void c(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO) {
        C05125_db.iY.aft().a(this, f2, f3, f4, f5, c02797_aCO);
    }

    private float bim() {
        return (float)this.FQ.getScaleX();
    }

    private float bin() {
        return (float)this.FQ.getScaleY();
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public boolean bio() {
        return this.FQ.getGraphicModeSettings().jo().booleanValue();
    }

    public int bip() {
        return this.chf;
    }

    public float biq() {
        return this.che;
    }
}

