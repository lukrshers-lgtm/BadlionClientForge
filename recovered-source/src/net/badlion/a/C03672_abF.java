/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01764_Iq;
import net.badlion.a.C03669_abC;
import net.badlion.a.C03710_abr$N04802_a;

class C03672_abF
implements C01764_Iq.N02551_a {
    final /* synthetic */ C03710_abr$N04802_a aUV;
    final /* synthetic */ C03669_abC aUW;

    C03672_abF(C03669_abC c03669_abC, C03710_abr$N04802_a c03710_abr$N04802_a) {
        this.aUW = c03669_abC;
        this.aUV = c03710_abr$N04802_a;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        this.aUV.setScale(f);
    }
}

