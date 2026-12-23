/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C02952_aFK;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05180_ed;
import net.badlion.a.C05469_kA;
import net.badlion.a.C05512_kr;
import net.badlion.a.C05520_kz;

public class C05519_ky
extends C05512_kr {
    @C02752_aBW
    public static final String CR = C01883_LC.b("Spray Wheel", new Object[0]);

    public C05519_ky() {
        super(false, C03374_aNI.SPRAY);
    }

    @Override
    protected void qA() {
        this.CL.f(new C05520_kz(this));
    }

    @Override
    protected void qB() {
        this.CM.f(new C05469_kA(this));
    }

    @Override
    public String aH(String string) {
        C05180_ed c05180_ed = C05125_db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
        C02952_aFK c02952_aFK = c05180_ed.Z(string);
        if (c02952_aFK != null) {
            return c02952_aFK.getKey();
        }
        return null;
    }

    @Override
    public void am(int n) {
        C05180_ed c05180_ed = C05125_db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
        C05125_db.getInstance().eY().bsF().a(c05180_ed.W(n));
    }
}

