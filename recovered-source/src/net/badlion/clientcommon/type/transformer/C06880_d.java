/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.transformer;

public class C06880_d {
    private final String name;
    private final String outerName;
    private final String innerName;
    private final int access;

    public C06880_d(String string, String string2, String string3, int n) {
        this.name = string;
        this.outerName = string2;
        this.innerName = string3;
        this.access = n;
    }

    public String getName() {
        return this.name;
    }

    public String bzM() {
        return this.outerName;
    }

    public String bzN() {
        return this.innerName;
    }

    public int getAccess() {
        return this.access;
    }
}

