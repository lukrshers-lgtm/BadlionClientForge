/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05245_fp
extends Event {
    private final int qO;
    private boolean qU;
    private final boolean qV;
    private final boolean qW;
    private final boolean qX;

    public C05245_fp(int n, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        super(C06391_a.KEY_PRESS);
        this.qO = n;
        this.qU = bl;
        this.qV = bl2;
        this.qW = bl3;
        this.qX = bl4;
    }

    public int kO() {
        return this.qO;
    }

    public void setPressed(boolean bl) {
        this.qU = bl;
    }

    public boolean isPressed() {
        return this.qU;
    }

    public boolean lc() {
        return this.qV;
    }

    public boolean ld() {
        return this.qW;
    }

    public boolean le() {
        return this.qX;
    }
}

