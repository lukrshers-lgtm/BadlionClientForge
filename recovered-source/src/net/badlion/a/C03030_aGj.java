/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C03025_aGe;
import net.badlion.a.C03026_aGf;

@C02744_aBO
public class C03030_aGj {
    private final String username;
    private final C03026_aGf onlineStatus;
    private final C03025_aGe setting;
    private final boolean showServerToFriends;
    private final boolean showLastOnline;

    public C03030_aGj(String string, C03026_aGf c03026_aGf, C03025_aGe c03025_aGe, boolean bl, boolean bl2) {
        this.username = string;
        this.onlineStatus = c03026_aGf;
        this.setting = c03025_aGe;
        this.showServerToFriends = bl;
        this.showLastOnline = bl2;
    }

    public C03030_aGj() {
        this.username = "";
        this.onlineStatus = C03026_aGf.OFFLINE;
        this.setting = C03025_aGe.EVERYONE;
        this.showServerToFriends = false;
        this.showLastOnline = true;
    }

    public String getUsername() {
        return this.username;
    }

    public C03026_aGf bxu() {
        return this.onlineStatus;
    }

    public C03025_aGe bxx() {
        return this.setting;
    }

    public boolean bxy() {
        return this.showServerToFriends;
    }

    public boolean bxz() {
        return this.showLastOnline;
    }
}

