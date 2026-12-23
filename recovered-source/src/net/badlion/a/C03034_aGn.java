/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03034_aGn {
    private int status;
    private int newSetting;
    private boolean showServerSetting;

    public C03034_aGn(int n, int n2) {
        this.status = n;
        this.newSetting = n2;
        this.showServerSetting = false;
    }

    public C03034_aGn(int n, int n2, boolean bl) {
        this.status = n;
        this.newSetting = n2;
        this.showServerSetting = bl;
    }

    public int getStatus() {
        return this.status;
    }

    public int bxF() {
        return this.newSetting;
    }

    public boolean bxG() {
        return this.showServerSetting;
    }
}

