/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03080_aHg;
import net.badlion.a.C04681_auH;
import net.badlion.a.C04696_auW;
import net.badlion.clientcommon.util.C07049_cx;

class C04684_auK
implements C07049_cx<C03080_aHg> {
    final /* synthetic */ C04681_auH cif;

    C04684_auK(C04681_auH c04681_auH) {
        this.cif = c04681_auH;
    }

    public void c(C03080_aHg c03080_aHg) {
        if (c03080_aHg instanceof C04696_auW) {
            C04696_auW c04696_auW = (C04696_auW)c03080_aHg;
            C04681_auH.b(this.cif).remove(c04696_auW);
            C04681_auH.a(this.cif, c04696_auW);
            this.cif.gF(true);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.c((C03080_aHg)object);
    }
}

