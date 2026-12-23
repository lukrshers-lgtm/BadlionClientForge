/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01863_Kj;
import net.badlion.a.C01876_Kw;
import net.badlion.a.C05264_gH;

public class C01874_Ku
implements C01876_Kw {
    private final float aow;

    public C01874_Ku(float f2) {
        this.aow = f2;
    }

    @Override
    public float a(C05264_gH<?> c05264_gH, float f2, C01863_Kj.N02659_a n02659_a) {
        return this.aow;
    }

    @Override
    public String KA() {
        return (int)this.aow + "px Fixed";
    }
}

