/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01545_Ej;
import net.badlion.a.C05125_db;

class C01546_Ek
implements C01343_At.N02094_a {
    final /* synthetic */ Class UU;
    final /* synthetic */ C01545_Ej ady;

    C01546_Ek(C01545_Ej c01545_Ej, Class clazz) {
        this.ady = c01545_Ej;
        this.UU = clazz;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().fI().k(this.UU);
    }
}

