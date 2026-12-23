/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C03204_aJy;

public final class C03163_aJJ
extends C03204_aJy<FloatBuffer> {
    public C03163_aJJ(FloatBuffer floatBuffer, float[] fArray, int n, int n2) {
        super(floatBuffer, fArray, n, n2);
    }

    public C03163_aJJ(FloatBuffer floatBuffer, float[] fArray, int n) {
        super(floatBuffer, fArray, n);
    }

    public C03163_aJJ(FloatBuffer floatBuffer, float[] fArray) {
        super(floatBuffer, fArray);
    }

    public C03163_aJJ(FloatBuffer floatBuffer, int n) {
        super(floatBuffer, n);
    }

    @Override
    protected void b(float[] fArray, int n, int n2) {
        ((FloatBuffer)this.cJO).put(fArray, n, n2);
    }
}

