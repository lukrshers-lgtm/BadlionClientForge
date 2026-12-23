/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public class C06933_aS {
    private final String hash;
    private final int index;

    public C06933_aS(String string, int n) {
        this.hash = string;
        this.index = n;
    }

    public String getHash() {
        if (this.hash == null) {
            throw new NullPointerException("Hash cannot be null");
        }
        return this.hash;
    }

    public int getIndex() {
        return this.index;
    }
}

