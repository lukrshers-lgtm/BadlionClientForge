/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;

@C03376_aNK
public class C03377_aNL {
    public static final C03377_aNL DEFAULT = new C03377_aNL(1, 150, false);
    private int frames;
    private int frameDelay;
    private boolean customFrameDelay = false;

    public C03377_aNL(int n, int n2, boolean bl) {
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

    public void jn(int n) {
        this.frames = n;
    }

    public void jo(int n) {
        this.frameDelay = n;
    }

    public void hJ(boolean bl) {
        this.customFrameDelay = bl;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03377_aNL)) {
            return false;
        }
        C03377_aNL c03377_aNL = (C03377_aNL)object;
        if (!c03377_aNL.G(this)) {
            return false;
        }
        if (this.btP() != c03377_aNL.btP()) {
            return false;
        }
        if (this.bHy() != c03377_aNL.bHy()) {
            return false;
        }
        return this.btO() == c03377_aNL.btO();
    }

    protected boolean G(Object object) {
        return object instanceof C03377_aNL;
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
        return "CosmeticAnimationData(frames=" + this.btP() + ", frameDelay=" + this.bHy() + ", customFrameDelay=" + this.btO() + ")";
    }
}

