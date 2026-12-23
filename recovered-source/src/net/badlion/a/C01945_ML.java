/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01959_MZ;

public class C01945_ML {
    private final C01959_MZ ayM;
    private boolean empty;
    private boolean loaded;
    private float ayN;
    private float ayO;

    public C01945_ML(boolean bl, C01959_MZ c01959_MZ) {
        this.empty = bl;
        this.ayM = c01959_MZ;
    }

    public C01959_MZ Ps() {
        return this.ayM;
    }

    public boolean isEmpty() {
        return this.empty;
    }

    public boolean isLoaded() {
        return this.loaded;
    }

    public float Pt() {
        return this.ayN;
    }

    public float Pu() {
        return this.ayO;
    }

    public void setEmpty(boolean bl) {
        this.empty = bl;
    }

    public void dk(boolean bl) {
        this.loaded = bl;
    }

    public void bF(float f2) {
        this.ayN = f2;
    }

    public void bG(float f2) {
        this.ayO = f2;
    }
}

