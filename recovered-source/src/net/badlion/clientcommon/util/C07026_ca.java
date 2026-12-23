/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public enum C07026_ca {
    AUTO("Auto", 0),
    SMALL("Small", 1),
    NORMAL("Normal", 2),
    LARGE("Large", 3);

    private final String niceName;
    private final int scaleFactor;

    private C07026_ca(String string2, int n2) {
        this.niceName = string2;
        this.scaleFactor = n2;
    }

    public String toString() {
        return this.niceName;
    }

    public int getScaleFactor() {
        return this.scaleFactor;
    }
}

