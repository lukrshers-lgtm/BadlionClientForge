/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01472_DP;
import net.badlion.a.C01480_DX;
import net.badlion.a.C01481_DY;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03027_aGg;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05401_im;
import net.badlion.a.C06310_zu;

public class C01479_DW
extends C01472_DP {
    private final C05401_im adf;
    private final C03027_aGg adn;

    public C01479_DW(C05401_im c05401_im, C03027_aGg c03027_aGg) {
        super("", c03027_aGg.getUsername(), c03027_aGg.Fm(), c03027_aGg.bxw() ? C01883_LC.b("Incoming Friend Request", new Object[0]) : C01883_LC.b("Outgoing Friend Request", new Object[0]), new C02797_aCO(0), new C02797_aCO(-1), null);
        this.adf = c05401_im;
        this.adn = c03027_aGg;
        if (this.adn.bxw()) {
            this.adb.y((C06310_zu<?>)((C01300_AC)new C01300_AC(C05272_gP.wt).f(new C01480_DX(this, c03027_aGg))).bT("friends-menu-friends-container-entry-accept-friend"));
        }
        this.adb.y((C06310_zu<?>)((C01300_AC)new C01300_AC(C05272_gP.wu).f(new C01481_DY(this, c03027_aGg))).bT("friends-menu-friends-container-entry-deny-friend"));
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.H(n, n2) && this.adn.bxw() && n3 == 1) {
            this.adf.a(this.adn, n, n2);
            return true;
        }
        return super.m(n, n2, n3);
    }
}

