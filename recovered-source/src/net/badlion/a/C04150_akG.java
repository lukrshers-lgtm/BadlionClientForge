/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;

public enum C04150_akG {
    D(0, C05272_gP.yd),
    C(100, C05272_gP.ye),
    B(160, C05272_gP.yf),
    A(230, C05272_gP.yg),
    S(270, C05272_gP.yh),
    S_PLUS(300, C05272_gP.yi);

    private final int scoreRequired;
    private final C05270_gN texture;

    private C04150_akG(int n2, C05270_gN c05270_gN) {
        this.scoreRequired = n2;
        this.texture = c05270_gN;
    }

    public int getScoreRequired() {
        return this.scoreRequired;
    }

    public C05270_gN getTexture() {
        return this.texture;
    }
}

