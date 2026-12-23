/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01705_Hk;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07040_co;

class C01707_Hm
implements C07040_co<Boolean> {
    final /* synthetic */ C02374_UQ aiZ;
    final /* synthetic */ C01705_Hk aja;

    C01707_Hm(C01705_Hk c01705_Hk, C02374_UQ c02374_UQ) {
        this.aja = c01705_Hk;
        this.aiZ = c02374_UQ;
    }

    public Boolean oX() {
        return C05125_db.getInstance().fC().wr().aBS() == this.aiZ;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

