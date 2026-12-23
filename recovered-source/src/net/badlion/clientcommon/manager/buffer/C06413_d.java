/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.manager.buffer;

public class C06413_d {
    private boolean Cj = false;
    private int asS = 0;
    private int asT = 0;

    public void ao(int n, int n2) {
        if (this.Cj) {
            if (n < this.asS) {
                int n3 = this.asS - n + this.asT;
                this.asS = n;
                this.asT = n3;
            } else if (n > this.asS) {
                this.asT = n + n2 - this.asS;
            }
        } else {
            this.Cj = true;
            this.asS = n;
            this.asT = n2;
        }
    }

    public void reset() {
        this.asS = 0;
        this.asT = 0;
        this.Cj = false;
    }

    public int Mz() {
        return this.asS;
    }

    public int MA() {
        return this.asT;
    }

    public boolean isChanged() {
        return this.Cj;
    }
}

