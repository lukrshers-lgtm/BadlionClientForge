/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02474_WK;
import net.badlion.a.C02555_Xm;

public class C02362_UE {
    private final String id;
    private final C02555_Xm aLk;
    private final C02555_Xm aLl;
    private final C02474_WK qt;
    private final boolean readOnly;

    public C02362_UE(String string, C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, C02474_WK c02474_WK, boolean bl) {
        this.id = string;
        this.aLk = c02555_Xm;
        this.aLl = c02555_Xm2;
        this.qt = c02474_WK;
        this.readOnly = bl;
    }

    public String getId() {
        return this.id;
    }

    public C02555_Xm Wu() {
        return this.aLk;
    }

    public C02555_Xm Wv() {
        return this.aLl;
    }

    public C02474_WK Ww() {
        return this.qt;
    }

    public boolean isReadOnly() {
        return this.readOnly;
    }
}

