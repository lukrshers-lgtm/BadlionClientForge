/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01878_Ky;

public abstract class C01879_Kz
implements C01878_Ky {
    protected C01878_Ky apg;

    public C01879_Kz() {
    }

    public C01879_Kz(C01878_Ky c01878_Ky) {
        this.apg = c01878_Ky;
    }

    @Override
    public void clearCache() {
        if (this.apg == null) {
            return;
        }
        this.apg.clearCache();
    }

    @Override
    public float getWidth() {
        if (this.apg == null) {
            return 0.0f;
        }
        return this.apg.getWidth();
    }

    @Override
    public float getHeight() {
        if (this.apg == null) {
            return 0.0f;
        }
        return this.apg.getHeight();
    }

    @Override
    public void r(float f2, float f3, float f4, float f5) {
        if (this.apg == null) {
            return;
        }
        this.apg.r(f2, f3, f4, f5);
    }
}

