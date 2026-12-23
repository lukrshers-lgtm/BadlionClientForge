/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03731_acL;
import net.badlion.a.C03737_acR;
import net.badlion.a.C03741_acV;
import net.badlion.a.C03743_acX;
import net.badlion.a.C05125_db;
import net.badlion.a.C05213_fJ;

public class C03740_acU {
    private String serverIp;
    private long lastLogin;

    public String Vz() {
        return this.serverIp;
    }

    public long atN() {
        return this.lastLogin;
    }

    public C02555_Xm afB() {
        return C05125_db.minecraft.UU().afw().afB();
    }

    private void atO() {
        C05125_db.minecraft.UU().afw().k(null);
    }

    public void a(C03628_aaO c03628_aaO, C05213_fJ c05213_fJ) {
        C03737_acR c03737_acR = C03628_aaO.aTB;
        C03731_acL c03731_acL = C03628_aaO.aTF;
        C03628_aaO.aTA.atc();
        this.serverIp = c05213_fJ.getServerName().toLowerCase(Locale.ROOT);
        this.lastLogin = System.currentTimeMillis();
        c03737_acR.atM().execute(new C03741_acV(this, c03731_acL, c03628_aaO));
    }

    public void c(C03628_aaO c03628_aaO) {
        C03731_acL c03731_acL = C03628_aaO.aTF;
        C03628_aaO.aTA.atc();
        this.serverIp = C05125_db.minecraft.Vz();
        this.lastLogin = System.currentTimeMillis();
        if (c03731_acL.atB() && c03628_aaO.apC().isEnabled()) {
            c03628_aaO.login();
        }
    }

    public void atP() {
        C03737_acR c03737_acR = C03628_aaO.aTB;
        C03731_acL c03731_acL = C03628_aaO.aTF;
        c03737_acR.a(C03737_acR.N04833_a.LOGOUT, new C03743_acX(this, c03731_acL));
        this.atO();
    }
}

