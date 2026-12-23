/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.C07017_bx;

public final class C07037_cl {
    public String input;
    public int startIndex;
    public int endIndex;

    public C07037_cl(String string, int n, int n2) {
        this.input = string;
        this.startIndex = n;
        this.endIndex = n2;
    }

    public C07037_cl(String string) {
        this(string, 0, string.length());
    }

    public C07037_cl() {
    }

    public int parseInt() {
        return C07017_bx.parseInt(this.input, this.startIndex, this.endIndex);
    }

    public float bDh() {
        return C07017_bx.i(this.input, this.startIndex, this.endIndex);
    }

    public String toString() {
        return this.input.substring(this.startIndex, this.endIndex);
    }

    public C07037_cl mG(String string) {
        this.input = string;
        this.startIndex = 0;
        this.endIndex = string.length();
        return this;
    }

    public C07037_cl bDi() {
        return new C07037_cl(this.input, this.startIndex, this.endIndex);
    }
}

