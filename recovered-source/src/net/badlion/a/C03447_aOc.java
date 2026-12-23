/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;

@C03376_aNK
public class C03447_aOc {
    private final int frames;
    private final int frameDelay;
    private boolean customFrameDelay;

    public C03447_aOc(int n, int n2, boolean bl) {
        this.frames = n;
        this.frameDelay = n2;
        this.customFrameDelay = bl;
    }

    public int btP() {
        return this.frames;
    }

    public int bHy() {
        return this.frameDelay;
    }

    public boolean btO() {
        return this.customFrameDelay;
    }

    public void hJ(boolean bl) {
        this.customFrameDelay = bl;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03447_aOc)) {
            return false;
        }
        C03447_aOc c03447_aOc = (C03447_aOc)object;
        if (!c03447_aOc.G(this)) {
            return false;
        }
        if (this.btP() != c03447_aOc.btP()) {
            return false;
        }
        if (this.bHy() != c03447_aOc.bHy()) {
            return false;
        }
        return this.btO() == c03447_aOc.btO();
    }

    protected boolean G(Object object) {
        return object instanceof C03447_aOc;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.btP();
        n2 = n2 * 59 + this.bHy();
        n2 = n2 * 59 + (this.btO() ? 79 : 97);
        return n2;
    }

    public String toString() {
        return "ModelAnimationData(frames=" + this.btP() + ", frameDelay=" + this.bHy() + ", customFrameDelay=" + this.btO() + ")";
    }
}

