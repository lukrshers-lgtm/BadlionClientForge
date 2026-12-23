/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01764_Iq;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05580_mF;

class C05584_mJ
implements C01764_Iq.N02551_a {
    final /* synthetic */ C05580_mF FX;

    C05584_mJ(C05580_mF c05580_mF) {
        this.FX = c05580_mF;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        C05580_mF.a(this.FX).hg((int)f);
        C05580_mF.b(this.FX).ca(C01883_LC.b("Add or Subtract Background Width: {0}", (int)f));
    }
}

