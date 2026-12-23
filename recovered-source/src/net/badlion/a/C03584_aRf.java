/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C03584_aRf {
    private boolean cYV = false;
    private boolean cYW = true;

    public C03584_aRf() {
    }

    @Deprecated
    public C03584_aRf(boolean bl) {
        this.cYV = bl;
    }

    public C03584_aRf id(boolean bl) {
        this.cYV = bl;
        return this;
    }

    public C03584_aRf ie(boolean bl) {
        this.cYW = bl;
        return this;
    }

    public boolean bJW() {
        return this.cYV;
    }

    public boolean bJX() {
        return this.cYW;
    }
}

