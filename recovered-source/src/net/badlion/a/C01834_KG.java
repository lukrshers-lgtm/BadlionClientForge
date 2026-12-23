/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.badlion.a.C01828_KA;
import net.badlion.a.C01830_KC;
import net.badlion.a.C01838_KK;
import net.badlion.a.C01877_Kx;
import net.badlion.a.C01878_Ky;

public class C01834_KG
implements C01878_Ky {
    public static N02625_a START = N02625_a.START;
    public static N02625_a CENTER = N02625_a.CENTER;
    public static N02625_a END = N02625_a.END;
    public static N02627_c apD = new N02627_c();
    private final List<C01878_Ky> components = new ArrayList<C01878_Ky>();
    private final C01828_KA<Float> apE = new C01828_KA<Float>(Float.valueOf(0.0f), false, true);
    private final C01828_KA<Float> apF = new C01828_KA<Float>(Float.valueOf(0.0f), false, true);
    private volatile boolean apG = false;
    private N02625_a apH = N02625_a.START;
    private Float apI = null;
    private Float apJ = null;

    public C01834_KG() {
    }

    public C01834_KG(boolean bl) {
        this.apG = bl;
    }

    public C01834_KG(N02625_a n02625_a) {
        if (n02625_a == null) {
            throw new NullPointerException("Alignment cant be null!");
        }
        this.apH = n02625_a;
    }

    public C01834_KG(boolean bl, N02625_a n02625_a) {
        this.apG = bl;
        if (n02625_a == null) {
            throw new NullPointerException("Alignment cant be null!");
        }
        this.apH = n02625_a;
    }

    public C01834_KG bv(float f2) {
        this.apE.l(Float.valueOf(f2));
        return this;
    }

    public C01834_KG l(Supplier<Float> supplier) {
        this.apE.a(supplier);
        return this;
    }

    public C01834_KG bw(float f2) {
        this.apF.l(Float.valueOf(f2));
        return this;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C01834_KG a(int n, C01878_Ky c01878_Ky) {
        if (c01878_Ky == null) {
            throw new NullPointerException("Component cant be null!");
        }
        C01834_KG c01834_KG = this;
        synchronized (c01834_KG) {
            this.ensureSize(n + 1);
            this.components.set(n, c01878_Ky);
        }
        return this;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C01834_KG b(C01878_Ky c01878_Ky) {
        if (c01878_Ky == null) {
            throw new NullPointerException("Component cant be null!");
        }
        C01834_KG c01834_KG = this;
        synchronized (c01834_KG) {
            this.components.add(c01878_Ky);
        }
        return this;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C01834_KG Lh() {
        C01834_KG c01834_KG = this;
        synchronized (c01834_KG) {
            this.components.clear();
        }
        return this;
    }

    private void ensureSize(int n) {
        while (this.components.size() < n) {
            this.components.add(new C01830_KC());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void clearCache() {
        this.apI = null;
        this.apJ = null;
        C01834_KG c01834_KG = this;
        synchronized (c01834_KG) {
            for (C01878_Ky c01878_Ky : this.components) {
                c01878_Ky.clearCache();
            }
        }
        this.apF.clearCache();
        this.apE.clearCache();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public float getWidth() {
        if (this.apI != null) {
            return this.apI.floatValue();
        }
        if (!this.apG) {
            float f2 = 0.0f;
            boolean bl = true;
            C01834_KG c01834_KG = this;
            synchronized (c01834_KG) {
                for (C01878_Ky c01878_Ky : this.components) {
                    f2 += c01878_Ky.getWidth();
                    if (this.c(c01878_Ky)) continue;
                    if (!bl) {
                        f2 += this.apF.get().floatValue();
                    }
                    bl = false;
                }
            }
            this.apI = Float.valueOf(Math.max(f2, this.apE.get().floatValue()));
            return this.apI.floatValue();
        }
        float f3 = 0.0f;
        C01834_KG c01834_KG = this;
        synchronized (c01834_KG) {
            for (C01878_Ky c01878_Ky : this.components) {
                float f4 = c01878_Ky.getWidth();
                if (!(f4 > f3)) continue;
                f3 = f4;
            }
        }
        this.apI = Float.valueOf(f3);
        return f3;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public float getHeight() {
        if (this.apJ != null) {
            return this.apJ.floatValue();
        }
        if (this.apG) {
            float f2 = 0.0f;
            boolean bl = true;
            C01834_KG c01834_KG = this;
            synchronized (c01834_KG) {
                for (C01878_Ky c01878_Ky : this.components) {
                    f2 += c01878_Ky.getHeight();
                    if (this.c(c01878_Ky)) continue;
                    if (!bl) {
                        f2 += this.apF.get().floatValue();
                    }
                    bl = false;
                }
            }
            this.apJ = Float.valueOf(Math.max(f2, this.apE.get().floatValue()));
            return this.apJ.floatValue();
        }
        float f3 = 0.0f;
        C01834_KG c01834_KG = this;
        synchronized (c01834_KG) {
            for (C01878_Ky c01878_Ky : this.components) {
                float f4 = c01878_Ky.getHeight();
                if (!(f4 > f3)) continue;
                f3 = f4;
            }
        }
        this.apJ = Float.valueOf(f3);
        return f3;
    }

    @Override
    public void r(float f2, float f3, float f4, float f5) {
        if (this.apG) {
            this.t(f2, f3, f4, f5);
        } else {
            this.s(f2, f3, f4, f5);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void s(float f2, float f3, float f4, float f5) {
        C01834_KG c01834_KG = this;
        synchronized (c01834_KG) {
            float f6 = this.getHeight();
            float f7 = 0.0f;
            int n = 0;
            for (C01878_Ky c01878_Ky : this.components) {
                f7 += c01878_Ky.getWidth();
                if (!(c01878_Ky instanceof N02627_c)) continue;
                ++n;
            }
            float f8 = Math.max(0.0f, this.apE.get().floatValue() - f7);
            boolean bl = true;
            for (C01878_Ky c01878_Ky : this.components) {
                if (!this.c(c01878_Ky)) {
                    if (!bl) {
                        f2 += this.apF.get().floatValue();
                    }
                    bl = false;
                }
                switch (this.apH) {
                    case START: {
                        c01878_Ky.r(f2, f3, f4, f5);
                        break;
                    }
                    case CENTER: {
                        c01878_Ky.r(f2, f3 + (f6 - c01878_Ky.getHeight()) / 2.0f, f4, f5);
                        break;
                    }
                    case END: {
                        c01878_Ky.r(f2, f3 + f6 - c01878_Ky.getHeight(), f4, f5);
                    }
                }
                f2 += c01878_Ky.getWidth();
                if (!(c01878_Ky instanceof N02627_c)) continue;
                f2 += f8 / (float)n;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void t(float f2, float f3, float f4, float f5) {
        C01834_KG c01834_KG = this;
        synchronized (c01834_KG) {
            float f6 = this.getWidth();
            float f7 = 0.0f;
            int n = 0;
            for (C01878_Ky c01878_Ky : this.components) {
                f7 += c01878_Ky.getHeight();
                if (!(c01878_Ky instanceof N02627_c)) continue;
                ++n;
            }
            float f8 = Math.max(0.0f, this.apE.get().floatValue() - f7);
            boolean bl = true;
            for (C01878_Ky c01878_Ky : this.components) {
                if (!(c01878_Ky instanceof N02627_c)) {
                    if (!bl) {
                        f3 += this.apF.get().floatValue();
                    }
                    bl = false;
                }
                N02625_a n02625_a = this.apH;
                if (c01878_Ky instanceof N02626_b) {
                    n02625_a = ((N02626_b)c01878_Ky).Li();
                }
                switch (n02625_a) {
                    case START: {
                        c01878_Ky.r(f2, f3, f4, f5);
                        break;
                    }
                    case CENTER: {
                        c01878_Ky.r(f2 + (f6 - c01878_Ky.getWidth()) / 2.0f, f3, f4, f5);
                        break;
                    }
                    case END: {
                        c01878_Ky.r(f2 + f6 - c01878_Ky.getWidth(), f3, f4, f5);
                    }
                }
                f3 += c01878_Ky.getHeight();
                if (!(c01878_Ky instanceof N02627_c)) continue;
                f3 += f8 / (float)n;
            }
        }
    }

    private boolean c(C01878_Ky c01878_Ky) {
        return c01878_Ky instanceof N02627_c || c01878_Ky instanceof C01838_KK && ((C01838_KK)c01878_Ky).isHidden();
    }

    public static class N02626_b
    extends C01877_Kx<N02626_b> {
        private N02625_a apH = N02625_a.START;

        public N02626_b(N02625_a n02625_a, C01878_Ky c01878_Ky) {
            super(c01878_Ky);
            this.apH = n02625_a;
        }

        public N02626_b a(N02625_a n02625_a) {
            this.apH = n02625_a;
            return this;
        }

        public N02625_a Li() {
            return this.apH;
        }
    }

    public static enum N02625_a {
        START,
        CENTER,
        END;

    }

    public static class N02627_c
    implements C01878_Ky {
        @Override
        public void clearCache() {
        }

        @Override
        public float getWidth() {
            return 0.0f;
        }

        @Override
        public float getHeight() {
            return 0.0f;
        }

        @Override
        public void r(float f2, float f3, float f4, float f5) {
        }
    }
}

