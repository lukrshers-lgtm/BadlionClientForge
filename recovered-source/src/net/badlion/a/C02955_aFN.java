/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02496_Wg;
import net.badlion.a.RenderDirection;

public class C02955_aFN {
    private double x1;
    private double x2;
    private double y1;
    private double y2;
    private double cyU;
    private double cyV;
    private RenderDirection cyW;
    private float cyX;
    private float cyY;
    private float cyZ;
    private float cza;
    private int czb;
    private int czc;

    public C02955_aFN(double d2, double d3, double d4, double d5, double d6, double d7, RenderDirection renderDirection, float f2, float f3, float f4, float f5, int n, int n2) {
        this.x1 = d2;
        this.x2 = d3;
        this.y1 = d4;
        this.y2 = d5;
        this.cyU = d6;
        this.cyV = d7;
        this.cyW = renderDirection;
        this.bwM();
        this.cyX = f2;
        this.cyY = f4;
        this.cyZ = f3;
        this.cza = f5;
        this.czb = n;
        this.czc = n2;
    }

    private void bwM() {
        double d2 = 0.001 + 1.0E-4 * (double)this.czc;
        switch (this.cyW) {
            case UP: {
                this.y1 += d2;
                this.y2 += d2;
                break;
            }
            case DOWN: {
                this.y1 -= d2;
                this.y2 -= d2;
                break;
            }
            case NORTH: {
                this.cyU -= d2;
                this.cyV -= d2;
                break;
            }
            case EAST: {
                this.x1 += d2;
                this.x2 += d2;
                break;
            }
            case SOUTH: {
                this.cyU += d2;
                this.cyV += d2;
                break;
            }
            case WEST: {
                this.x1 -= d2;
                this.x2 -= d2;
            }
        }
    }

    public void a(C02496_Wg c02496_Wg) {
        boolean bl = this.cyW.equals((Object)RenderDirection.UP) || this.cyW.equals((Object)RenderDirection.NORTH) || this.cyW.equals((Object)RenderDirection.EAST);
        int n = 0;
        this.a(this.a(c02496_Wg, n), n++, bl).endVertex();
        this.a(this.a(c02496_Wg, n), n++, bl).endVertex();
        this.a(this.a(c02496_Wg, n), n++, bl).endVertex();
        this.a(this.a(c02496_Wg, n), n++, bl).endVertex();
    }

    private C02496_Wg a(C02496_Wg c02496_Wg, int n) {
        boolean bl;
        boolean bl2 = bl = this.cyW.equals((Object)RenderDirection.UP) || this.cyW.equals((Object)RenderDirection.NORTH) || this.cyW.equals((Object)RenderDirection.EAST);
        if (n == 0) {
            return c02496_Wg.A(this.x1, this.y1, this.cyU);
        }
        switch (this.bwN()) {
            case X: {
                return c02496_Wg.A(this.x1, this.a(n, bl, this.y1, this.y2, false), this.a(n, bl, this.cyU, this.cyV, true));
            }
            case Y: {
                return c02496_Wg.A(this.a(n, bl, this.x1, this.x2, true), this.y1, this.a(n, bl, this.cyU, this.cyV, false));
            }
            case Z: {
                return c02496_Wg.A(this.a(n, bl, this.x1, this.x2, true), this.a(n, bl, this.y1, this.y2, false), this.cyU);
            }
        }
        return c02496_Wg;
    }

    private double a(int n, boolean bl, double d2, double d3, boolean bl2) {
        if (bl2 && bl || !bl2 && !bl) {
            if (n > 1) {
                return d3;
            }
            return d2;
        }
        if (n == 1 || n == 2) {
            return d3;
        }
        return d2;
    }

    private RenderDirection.N03429_a bwN() {
        return this.cyW.getAxis();
    }

    private C02496_Wg a(C02496_Wg c02496_Wg, int n, boolean bl) {
        if (bl) {
            switch (n % 4) {
                case 0: {
                    return c02496_Wg.b(this.cyX, this.cyZ);
                }
                case 1: {
                    return c02496_Wg.b(this.cyX, this.cza);
                }
                case 2: {
                    return c02496_Wg.b(this.cyY, this.cza);
                }
                case 3: {
                    return c02496_Wg.b(this.cyY, this.cyZ);
                }
            }
        } else {
            switch (n % 4) {
                case 0: {
                    return c02496_Wg.b(this.cyX, this.cyZ);
                }
                case 1: {
                    return c02496_Wg.b(this.cyY, this.cyZ);
                }
                case 2: {
                    return c02496_Wg.b(this.cyY, this.cza);
                }
                case 3: {
                    return c02496_Wg.b(this.cyX, this.cza);
                }
            }
        }
        return c02496_Wg;
    }
}

