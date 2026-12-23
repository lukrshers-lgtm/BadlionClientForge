/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01764_Iq;
import net.badlion.a.C04681_auH;

class C04682_auI
implements C01764_Iq.N02551_a {
    final /* synthetic */ C04681_auH cif;

    C04682_auI(C04681_auH c04681_auH) {
        this.cif = c04681_auH;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        int n = (int)f;
        if (C04681_auH.a(this.cif).jt() != n) {
            C04681_auH.a(this.cif).V(n);
        }
    }
}

