/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02807_aCY;

public final class C02890_aEB {
    public final String key;
    public final String path;
    public final int cuX;

    public C02890_aEB(String string, String string2, int n) {
        this.key = string;
        this.path = string2;
        this.cuX = n;
    }

    public C02890_aEB(String string, String string2) {
        this(string, string2, -1);
    }

    public String bvS() {
        return this.path + C02807_aCY.getExtension();
    }
}

