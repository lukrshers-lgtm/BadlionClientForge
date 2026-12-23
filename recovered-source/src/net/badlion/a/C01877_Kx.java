/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01878_Ky;

public abstract class C01877_Kx<T extends C01877_Kx<T>>
implements C01878_Ky {
    private C01878_Ky apf;

    public C01877_Kx() {
        this.apf = null;
    }

    public C01877_Kx(C01878_Ky c01878_Ky) {
        this.apf = c01878_Ky;
    }

    public T a(C01878_Ky c01878_Ky) {
        if (c01878_Ky == null) {
            throw new NullPointerException("Component cant be null!");
        }
        this.apf = c01878_Ky;
        return (T)this;
    }

    @Override
    public float getWidth() {
        return this.apf == null ? 0.0f : this.apf.getWidth();
    }

    @Override
    public float getHeight() {
        return this.apf == null ? 0.0f : this.apf.getHeight();
    }

    @Override
    public void r(float f2, float f3, float f4, float f5) {
        if (this.apf == null) {
            return;
        }
        this.apf.r(f2, f3, f4, f5);
    }

    @Override
    public void clearCache() {
        if (this.apf == null) {
            return;
        }
        this.apf.clearCache();
    }
}

