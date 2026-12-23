/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03996_ahL;
import net.badlion.a.C03997_ahM;
import net.badlion.clientcommon.util.C07047_cv;

public class C04000_ahP {
    private C04000_ahP() {
    }

    public static enum N05118_d {
        LEFT,
        MIDDLE,
        RIGHT;

    }

    public static class N05116_b
    extends C03996_ahL<C07047_cv<Float, Float, Float>> {
        private final N05118_d bfR;

        public N05116_b(C03997_ahM<C07047_cv<Float, Float, Float>> c03997_ahM, boolean bl, N05118_d n05118_d) {
            super(c03997_ahM, bl);
            this.bfR = n05118_d;
        }

        public N05116_b(C03997_ahM<C07047_cv<Float, Float, Float>> c03997_ahM, boolean bl, float f2, N05118_d n05118_d) {
            super(c03997_ahM, bl, f2);
            this.bfR = n05118_d;
        }

        public double a(C07047_cv<Float, Float, Float> c07047_cv) {
            switch (this.bfR) {
                case LEFT: {
                    return c07047_cv.getLeft().floatValue();
                }
                case MIDDLE: {
                    return c07047_cv.getMiddle().floatValue();
                }
                case RIGHT: {
                    return c07047_cv.getRight().floatValue();
                }
            }
            throw new AssertionError((Object)this.bfR);
        }

        @Override
        public C07047_cv<Float, Float, Float> a(C07047_cv<Float, Float, Float> c07047_cv, double d2) {
            switch (this.bfR) {
                case LEFT: {
                    return C07047_cv.b(Float.valueOf((float)d2), c07047_cv.getMiddle(), c07047_cv.getRight());
                }
                case MIDDLE: {
                    return C07047_cv.b(c07047_cv.getLeft(), Float.valueOf((float)d2), c07047_cv.getRight());
                }
                case RIGHT: {
                    return C07047_cv.b(c07047_cv.getLeft(), c07047_cv.getMiddle(), Float.valueOf((float)d2));
                }
            }
            throw new AssertionError((Object)this.bfR);
        }

        @Override
        public /* synthetic */ double E(Object object) {
            return this.a((C07047_cv)object);
        }
    }

    public static class N05115_a
    extends C03996_ahL<C07047_cv<Double, Double, Double>> {
        private final N05118_d bfR;

        public N05115_a(C03997_ahM<C07047_cv<Double, Double, Double>> c03997_ahM, boolean bl, N05118_d n05118_d) {
            super(c03997_ahM, bl);
            this.bfR = n05118_d;
        }

        public N05115_a(C03997_ahM<C07047_cv<Double, Double, Double>> c03997_ahM, boolean bl, double d2, N05118_d n05118_d) {
            super(c03997_ahM, bl, d2);
            this.bfR = n05118_d;
        }

        public double a(C07047_cv<Double, Double, Double> c07047_cv) {
            switch (this.bfR) {
                case LEFT: {
                    return c07047_cv.getLeft();
                }
                case MIDDLE: {
                    return c07047_cv.getMiddle();
                }
                case RIGHT: {
                    return c07047_cv.getRight();
                }
            }
            throw new AssertionError((Object)this.bfR);
        }

        @Override
        public C07047_cv<Double, Double, Double> a(C07047_cv<Double, Double, Double> c07047_cv, double d2) {
            switch (this.bfR) {
                case LEFT: {
                    return C07047_cv.b(d2, c07047_cv.getMiddle(), c07047_cv.getRight());
                }
                case MIDDLE: {
                    return C07047_cv.b(c07047_cv.getLeft(), d2, c07047_cv.getRight());
                }
                case RIGHT: {
                    return C07047_cv.b(c07047_cv.getLeft(), c07047_cv.getMiddle(), d2);
                }
            }
            throw new AssertionError((Object)this.bfR);
        }

        @Override
        public /* synthetic */ double E(Object object) {
            return this.a((C07047_cv)object);
        }
    }

    public static class N05117_c
    extends C03996_ahL<Integer> {
        public N05117_c(C03997_ahM<Integer> c03997_ahM, boolean bl) {
            super(c03997_ahM, bl);
        }

        public N05117_c(C03997_ahM<Integer> c03997_ahM, boolean bl, int n) {
            super(c03997_ahM, bl, n);
        }

        public double n(Integer n) {
            return n.intValue();
        }

        @Override
        public Integer a(Integer n, double d2) {
            return (int)Math.round(d2);
        }

        @Override
        public /* synthetic */ double E(Object object) {
            return this.n((Integer)object);
        }
    }
}

