/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 */
package net.badlion.a;

import org.joml.Vector2i;

public enum C04340_anl {
    A(false, false, false),
    B(true, false, false),
    C(false, true, false),
    D(true, true, false),
    E(false, false, true),
    F(true, false, true),
    G(false, true, true),
    H(true, true, true);

    private final boolean swapXY;
    private final boolean flipX;
    private final boolean flipY;

    private C04340_anl(boolean bl, boolean bl2, boolean bl3) {
        this.swapXY = bl;
        this.flipX = bl2;
        this.flipY = bl3;
    }

    public boolean isSwapXY() {
        return this.swapXY;
    }

    public Vector2i transform(int n, int n2, int n3, int n4) {
        --n3;
        --n4;
        if (this.swapXY) {
            int n5 = n2;
            n2 = n;
            n = n5;
        }
        if (this.flipX) {
            n = n3 - n;
        }
        if (this.flipY) {
            n2 = n4 - n2;
        }
        return new Vector2i(n, n2);
    }
}

