/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05115_dR;
import net.badlion.a.C05294_gl;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.clientcommon.util.C06966_az;

@C02744_aBO
public class C05114_dQ
implements C05294_gl {
    private C05295_gm openKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_P, true, false, false);
    private final C06966_az joinLeaveNotifications = new C06966_az(true);

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        this.openKeybind.a(C02565_Xw.N03455_a.KEY_P, true, false, false);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Party", new Object[0]), C01883_LC.b("Open Party Menu", new Object[0]), this.openKeybind, new C05115_dR(this)));
    }

    public C05295_gm jv() {
        return this.openKeybind;
    }

    public C06966_az jw() {
        return this.joinLeaveNotifications;
    }
}

