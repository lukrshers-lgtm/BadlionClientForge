/*
 * Decompiled with CFR 0.152.
 */
package com.mlomb.freetypejni;

public class LibraryVersion {
    private int major;
    private int minor;
    private int patch;

    public LibraryVersion(int n, int n2, int n3) {
        this.major = n;
        this.minor = n2;
        this.patch = n3;
    }

    public int getMajor() {
        return this.major;
    }

    public int getMinor() {
        return this.minor;
    }

    public int getPatch() {
        return this.patch;
    }

    public String toString() {
        return this.major + "." + this.minor + "." + this.patch;
    }
}

