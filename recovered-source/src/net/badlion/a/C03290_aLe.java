/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02553_Xk;
import net.badlion.a.C03209_aKC;
import net.badlion.a.C03228_aKV;
import net.badlion.a.C03231_aKY;
import net.badlion.a.C03260_aLA;
import net.badlion.a.C03287_aLb;
import net.badlion.a.C03288_aLc;
import net.badlion.a.RenderDirection;

public class C03290_aLe
implements C03287_aLb {
    private static final N04332_a[] cNr = new N04332_a[RenderDirection.VALUES.length];

    @Override
    public void d(C03228_aKV c03228_aKV) {
        Object object;
        int n = ((C03288_aLc)C03260_aLA.CTM.strategyInstance).e(c03228_aKV);
        C03231_aKY c03231_aKY = c03228_aKV.cMl;
        Map<Integer, Integer> map = c03228_aKV.bFd();
        List<C02474_WK> list = c03228_aKV.bFb();
        c03231_aKY.iT(n);
        if (c03228_aKV.iS(n)) {
            return;
        }
        if (map != null && (object = map.get(n)) != null && (Integer)object < list.size()) {
            c03231_aKY.a(null, list.get((Integer)object));
            return;
        }
        object = list.get(0);
        C02474_WK c02474_WK = list.get(1);
        C02474_WK c02474_WK2 = list.get(2);
        C02474_WK c02474_WK3 = list.get(3);
        C02474_WK c02474_WK4 = list.get(4);
        switch (n) {
            default: {
                c03231_aKY.a(null, (C02474_WK)object);
                break;
            }
            case 1: {
                this.a(c03228_aKV, (C02474_WK)object, c02474_WK3);
                break;
            }
            case 2: {
                c03231_aKY.a(null, c02474_WK3);
                break;
            }
            case 3: {
                this.a(c03228_aKV, c02474_WK3, (C02474_WK)object);
                break;
            }
            case 4: {
                this.a(c03228_aKV, (C02474_WK)object, c02474_WK3, c02474_WK2, c02474_WK4);
                break;
            }
            case 5: {
                this.a(c03228_aKV, c02474_WK3, (C02474_WK)object, c02474_WK4, c02474_WK2);
                break;
            }
            case 6: {
                this.a(c03228_aKV, c02474_WK2, c02474_WK4, c02474_WK2, c02474_WK4);
                break;
            }
            case 7: {
                this.a(c03228_aKV, c02474_WK3, c02474_WK3, c02474_WK4, c02474_WK4);
                break;
            }
            case 8: {
                this.a(c03228_aKV, c02474_WK4, c02474_WK, c02474_WK4, c02474_WK4);
                break;
            }
            case 9: {
                this.a(c03228_aKV, c02474_WK4, c02474_WK4, c02474_WK4, c02474_WK);
                break;
            }
            case 10: {
                this.a(c03228_aKV, c02474_WK, c02474_WK4, c02474_WK, c02474_WK4);
                break;
            }
            case 11: {
                this.a(c03228_aKV, c02474_WK, c02474_WK, c02474_WK4, c02474_WK4);
                break;
            }
            case 12: {
                this.b(c03228_aKV, (C02474_WK)object, c02474_WK2);
                break;
            }
            case 13: {
                this.a(c03228_aKV, (C02474_WK)object, c02474_WK3, c02474_WK2, c02474_WK);
                break;
            }
            case 14: {
                this.b(c03228_aKV, c02474_WK3, c02474_WK);
                break;
            }
            case 15: {
                this.a(c03228_aKV, c02474_WK3, (C02474_WK)object, c02474_WK, c02474_WK2);
                break;
            }
            case 16: {
                this.a(c03228_aKV, c02474_WK2, c02474_WK4, (C02474_WK)object, c02474_WK3);
                break;
            }
            case 17: {
                this.a(c03228_aKV, c02474_WK4, c02474_WK2, c02474_WK3, (C02474_WK)object);
                break;
            }
            case 18: {
                this.a(c03228_aKV, c02474_WK4, c02474_WK4, c02474_WK3, c02474_WK3);
                break;
            }
            case 19: {
                this.a(c03228_aKV, c02474_WK4, c02474_WK2, c02474_WK4, c02474_WK2);
                break;
            }
            case 20: {
                this.a(c03228_aKV, c02474_WK, c02474_WK4, c02474_WK4, c02474_WK4);
                break;
            }
            case 21: {
                this.a(c03228_aKV, c02474_WK4, c02474_WK4, c02474_WK, c02474_WK4);
                break;
            }
            case 22: {
                this.a(c03228_aKV, c02474_WK4, c02474_WK4, c02474_WK, c02474_WK);
                break;
            }
            case 23: {
                this.a(c03228_aKV, c02474_WK4, c02474_WK, c02474_WK4, c02474_WK);
                break;
            }
            case 24: {
                c03231_aKY.a(null, c02474_WK2);
                break;
            }
            case 25: {
                this.a(c03228_aKV, c02474_WK2, c02474_WK);
                break;
            }
            case 26: {
                c03231_aKY.a(null, c02474_WK);
                break;
            }
            case 27: {
                this.a(c03228_aKV, c02474_WK, c02474_WK2);
                break;
            }
            case 28: {
                this.a(c03228_aKV, c02474_WK2, c02474_WK4, c02474_WK2, c02474_WK);
                break;
            }
            case 29: {
                this.a(c03228_aKV, c02474_WK3, c02474_WK3, c02474_WK, c02474_WK4);
                break;
            }
            case 30: {
                this.a(c03228_aKV, c02474_WK2, c02474_WK, c02474_WK2, c02474_WK4);
                break;
            }
            case 31: {
                this.a(c03228_aKV, c02474_WK3, c02474_WK3, c02474_WK4, c02474_WK);
                break;
            }
            case 32: {
                this.a(c03228_aKV, c02474_WK, c02474_WK, c02474_WK, c02474_WK4);
                break;
            }
            case 33: {
                this.a(c03228_aKV, c02474_WK, c02474_WK, c02474_WK4, c02474_WK);
                break;
            }
            case 34: {
                this.a(c03228_aKV, c02474_WK4, c02474_WK, c02474_WK, c02474_WK4);
                break;
            }
            case 35: {
                this.a(c03228_aKV, c02474_WK, c02474_WK4, c02474_WK4, c02474_WK);
                break;
            }
            case 36: {
                this.b(c03228_aKV, c02474_WK2, (C02474_WK)object);
                break;
            }
            case 37: {
                this.a(c03228_aKV, c02474_WK2, c02474_WK, (C02474_WK)object, c02474_WK3);
                break;
            }
            case 38: {
                this.b(c03228_aKV, c02474_WK, c02474_WK3);
                break;
            }
            case 39: {
                this.a(c03228_aKV, c02474_WK, c02474_WK2, c02474_WK3, (C02474_WK)object);
                break;
            }
            case 40: {
                this.a(c03228_aKV, c02474_WK4, c02474_WK, c02474_WK3, c02474_WK3);
                break;
            }
            case 41: {
                this.a(c03228_aKV, c02474_WK, c02474_WK2, c02474_WK4, c02474_WK2);
                break;
            }
            case 42: {
                this.a(c03228_aKV, c02474_WK, c02474_WK4, c02474_WK3, c02474_WK3);
                break;
            }
            case 43: {
                this.a(c03228_aKV, c02474_WK4, c02474_WK2, c02474_WK, c02474_WK2);
                break;
            }
            case 44: {
                this.a(c03228_aKV, c02474_WK, c02474_WK4, c02474_WK, c02474_WK);
                break;
            }
            case 45: {
                this.a(c03228_aKV, c02474_WK4, c02474_WK, c02474_WK, c02474_WK);
                break;
            }
            case 46: {
                c03231_aKY.a(null, c02474_WK4);
            }
        }
    }

    @Override
    public boolean isOverlay() {
        return false;
    }

    private void a(C03228_aKV c03228_aKV, C02474_WK c02474_WK, C02474_WK c02474_WK2) {
        C02553_Xk.N03437_a n03437_a = C03209_aKC.a(c03228_aKV.cLZ, c03228_aKV.cLV);
        C02553_Xk.N03437_a n03437_a2 = C03209_aKC.a(c02474_WK, c03228_aKV.cLV);
        C02553_Xk.N03437_a n03437_a3 = C03209_aKC.a(c02474_WK2, c03228_aKV.cLV);
        if (n03437_a == null || n03437_a2 == null || n03437_a3 == null) {
            return;
        }
        N04332_a n04332_a = cNr[c03228_aKV.cMa.ordinal()];
        int n = n04332_a.cNs;
        float f2 = n04332_a.cNu;
        int[] nArray = c03228_aKV.cMb;
        float f3 = (this.i(nArray, 3, n) - this.i(nArray, 0, n)) * f2 / 2.0f;
        float f4 = (this.i(nArray, 2, n) - this.i(nArray, 1, n)) * f2 / 2.0f;
        int[] nArray2 = this.f(c03228_aKV);
        int[] nArray3 = this.f(c03228_aKV);
        this.a(nArray3, 1, n, f4);
        this.a(nArray2, 2, n, f4);
        this.a(nArray3, 0, n, f3);
        this.a(nArray2, 3, n, f3);
        for (int i = 0; i < 4; ++i) {
            float f5 = this.i(nArray2, i, 4);
            float f6 = this.i(nArray2, i, 5);
            float f7 = n03437_a.cu(f5);
            float f8 = n03437_a.cv(f6);
            if (i >= 2) {
                f7 -= 8.0f;
            }
            this.a(nArray2, i, 4, n03437_a2.u(f7));
            this.a(nArray2, i, 5, n03437_a2.v(f8));
            f5 = this.i(nArray3, i, 4);
            f6 = this.i(nArray3, i, 5);
            f7 = n03437_a.cu(f5);
            f8 = n03437_a.cv(f6);
            if (i < 2) {
                f7 += 8.0f;
            }
            this.a(nArray3, i, 4, n03437_a3.u(f7));
            this.a(nArray3, i, 5, n03437_a3.v(f8));
        }
        c03228_aKV.cMl.a(nArray2, c02474_WK);
        c03228_aKV.cMl.a(nArray3, c02474_WK2);
    }

    private void b(C03228_aKV c03228_aKV, C02474_WK c02474_WK, C02474_WK c02474_WK2) {
        C02553_Xk.N03437_a n03437_a = C03209_aKC.a(c03228_aKV.cLZ, c03228_aKV.cLV);
        C02553_Xk.N03437_a n03437_a2 = C03209_aKC.a(c02474_WK, c03228_aKV.cLV);
        C02553_Xk.N03437_a n03437_a3 = C03209_aKC.a(c02474_WK2, c03228_aKV.cLV);
        if (n03437_a == null || n03437_a2 == null || n03437_a3 == null) {
            return;
        }
        N04332_a n04332_a = cNr[c03228_aKV.cMa.ordinal()];
        int n = n04332_a.cNt;
        float f2 = n04332_a.cNv;
        int[] nArray = c03228_aKV.cMb;
        float f3 = (this.i(nArray, 0, n) - this.i(nArray, 1, n)) * f2 / 2.0f;
        float f4 = (this.i(nArray, 3, n) - this.i(nArray, 2, n)) * f2 / 2.0f;
        int[] nArray2 = this.f(c03228_aKV);
        int[] nArray3 = this.f(c03228_aKV);
        this.a(nArray2, 0, n, f3);
        this.a(nArray3, 1, n, f3);
        this.a(nArray3, 2, n, f4);
        this.a(nArray2, 3, n, f4);
        for (int i = 0; i < 4; ++i) {
            float f5 = this.i(nArray2, i, 4);
            float f6 = this.i(nArray2, i, 5);
            float f7 = n03437_a.cu(f5);
            float f8 = n03437_a.cv(f6);
            if (i == 0 || i == 3) {
                f8 += 8.0f;
            }
            this.a(nArray2, i, 4, n03437_a3.u(f7));
            this.a(nArray2, i, 5, n03437_a3.v(f8));
            f5 = this.i(nArray3, i, 4);
            f6 = this.i(nArray3, i, 5);
            f7 = n03437_a.cu(f5);
            f8 = n03437_a.cv(f6);
            if (i == 1 || i == 2) {
                f8 -= 8.0f;
            }
            this.a(nArray3, i, 4, n03437_a2.u(f7));
            this.a(nArray3, i, 5, n03437_a2.v(f8));
        }
        c03228_aKV.cMl.a(nArray2, c02474_WK2);
        c03228_aKV.cMl.a(nArray3, c02474_WK);
    }

    private void a(C03228_aKV c03228_aKV, C02474_WK c02474_WK, C02474_WK c02474_WK2, C02474_WK c02474_WK3, C02474_WK c02474_WK4) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        C02553_Xk.N03437_a n03437_a = C03209_aKC.a(c03228_aKV.cLZ, c03228_aKV.cLV);
        C02553_Xk.N03437_a n03437_a2 = C03209_aKC.a(c02474_WK, c03228_aKV.cLV);
        C02553_Xk.N03437_a n03437_a3 = C03209_aKC.a(c02474_WK2, c03228_aKV.cLV);
        C02553_Xk.N03437_a n03437_a4 = C03209_aKC.a(c02474_WK3, c03228_aKV.cLV);
        C02553_Xk.N03437_a n03437_a5 = C03209_aKC.a(c02474_WK4, c03228_aKV.cLV);
        if (n03437_a == null || n03437_a2 == null || n03437_a3 == null || n03437_a4 == null || n03437_a5 == null) {
            return;
        }
        N04332_a n04332_a = cNr[c03228_aKV.cMa.ordinal()];
        int n = n04332_a.cNs;
        float f7 = n04332_a.cNu;
        int n2 = n04332_a.cNt;
        float f8 = n04332_a.cNv;
        int[] nArray = c03228_aKV.cMb;
        float f9 = (this.i(nArray, 3, n) - this.i(nArray, 0, n)) * f7 / 2.0f;
        float f10 = (this.i(nArray, 2, n) - this.i(nArray, 1, n)) * f7 / 2.0f;
        float f11 = (this.i(nArray, 0, n2) - this.i(nArray, 1, n2)) * f8 / 2.0f;
        float f12 = (this.i(nArray, 3, n2) - this.i(nArray, 2, n2)) * f8 / 2.0f;
        int[] nArray2 = this.f(c03228_aKV);
        this.a(nArray2, 2, n, f10);
        this.a(nArray2, 3, n, f9);
        this.a(nArray2, 1, n2, f11);
        this.a(nArray2, 2, n2, f12);
        for (int i = 0; i < 4; ++i) {
            float f13 = this.i(nArray2, i, 4);
            f6 = this.i(nArray2, i, 5);
            f5 = n03437_a.cu(f13);
            f4 = n03437_a.cv(f6);
            if (i >= 2) {
                f5 -= 8.0f;
            }
            if (i == 1 || i == 2) {
                f4 -= 8.0f;
            }
            this.a(nArray2, i, 4, n03437_a2.u(f5));
            this.a(nArray2, i, 5, n03437_a2.v(f4));
        }
        int[] nArray3 = this.f(c03228_aKV);
        this.a(nArray3, 0, n, f9);
        this.a(nArray3, 1, n, f10);
        this.a(nArray3, 1, n2, f11);
        this.a(nArray3, 2, n2, f12);
        for (int i = 0; i < 4; ++i) {
            f6 = this.i(nArray3, i, 4);
            f5 = this.i(nArray3, i, 5);
            f4 = n03437_a.cu(f6);
            f3 = n03437_a.cv(f5);
            if (i < 2) {
                f4 += 8.0f;
            }
            if (i == 1 || i == 2) {
                f3 -= 8.0f;
            }
            this.a(nArray3, i, 4, n03437_a3.u(f4));
            this.a(nArray3, i, 5, n03437_a3.v(f3));
        }
        int[] nArray4 = this.f(c03228_aKV);
        this.a(nArray4, 2, n, f10);
        this.a(nArray4, 3, n, f9);
        this.a(nArray4, 0, n2, f11);
        this.a(nArray4, 3, n2, f12);
        for (int i = 0; i < 4; ++i) {
            f5 = this.i(nArray4, i, 4);
            f4 = this.i(nArray4, i, 5);
            f3 = n03437_a.cu(f5);
            f2 = n03437_a.cv(f4);
            if (i >= 2) {
                f3 -= 8.0f;
            }
            if (i == 0 || i == 3) {
                f2 += 8.0f;
            }
            this.a(nArray4, i, 4, n03437_a4.u(f3));
            this.a(nArray4, i, 5, n03437_a4.v(f2));
        }
        int[] nArray5 = this.f(c03228_aKV);
        this.a(nArray5, 0, n, f9);
        this.a(nArray5, 1, n, f10);
        this.a(nArray5, 0, n2, f11);
        this.a(nArray5, 3, n2, f12);
        for (int i = 0; i < 4; ++i) {
            f4 = this.i(nArray5, i, 4);
            f3 = this.i(nArray5, i, 5);
            f2 = n03437_a.cu(f4);
            float f14 = n03437_a.cv(f3);
            if (i < 2) {
                f2 += 8.0f;
            }
            if (i == 0 || i == 3) {
                f14 += 8.0f;
            }
            this.a(nArray5, i, 4, n03437_a5.u(f2));
            this.a(nArray5, i, 5, n03437_a5.v(f14));
        }
        c03228_aKV.cMl.a(nArray2, c02474_WK);
        c03228_aKV.cMl.a(nArray3, c02474_WK2);
        c03228_aKV.cMl.a(nArray4, c02474_WK3);
        c03228_aKV.cMl.a(nArray5, c02474_WK4);
    }

    private void a(int[] nArray, int n, int n2, float f2) {
        nArray[n * 8 + n2] = Float.floatToRawIntBits(f2);
    }

    private float i(int[] nArray, int n, int n2) {
        return Float.intBitsToFloat(nArray[n * 8 + n2]);
    }

    private int[] f(C03228_aKV c03228_aKV) {
        int[] nArray = c03228_aKV.cMb;
        int n = nArray.length;
        int[] nArray2 = new int[n];
        for (int i = 0; i < n; ++i) {
            nArray2[i] = nArray[i];
        }
        return nArray2;
    }

    static {
        block8: for (RenderDirection renderDirection : RenderDirection.VALUES) {
            float f2;
            float f3;
            int n;
            int n2;
            switch (renderDirection) {
                default: {
                    continue block8;
                }
                case DOWN: {
                    n2 = 0;
                    n = 2;
                    f3 = 1.0f;
                    f2 = 1.0f;
                    break;
                }
                case UP: {
                    n2 = 0;
                    n = 2;
                    f3 = 1.0f;
                    f2 = -1.0f;
                    break;
                }
                case NORTH: {
                    n2 = 0;
                    n = 1;
                    f3 = -1.0f;
                    f2 = 1.0f;
                    break;
                }
                case SOUTH: {
                    n2 = 0;
                    n = 1;
                    f3 = 1.0f;
                    f2 = 1.0f;
                    break;
                }
                case WEST: {
                    n2 = 2;
                    n = 1;
                    f3 = 1.0f;
                    f2 = 1.0f;
                    break;
                }
                case EAST: {
                    n2 = 2;
                    n = 1;
                    f3 = -1.0f;
                    f2 = 1.0f;
                }
            }
            C03290_aLe.cNr[renderDirection.ordinal()] = new N04332_a(n2, n, f3, f2);
        }
    }

    private static class N04332_a {
        public final int cNs;
        public final int cNt;
        public final float cNu;
        public final float cNv;

        public N04332_a(int n, int n2, float f2, float f3) {
            this.cNs = n;
            this.cNt = n2;
            this.cNu = f2;
            this.cNv = f3;
        }
    }
}

