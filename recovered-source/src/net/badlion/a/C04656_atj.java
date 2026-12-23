/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01764_Iq;
import net.badlion.a.C04654_ath;

class C04656_atj
implements C01764_Iq.N02551_a {
    final /* synthetic */ C04654_ath bYH;

    C04656_atj(C04654_ath c04654_ath) {
        this.bYH = c04654_ath;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        C04654_ath.a(this.bYH).setValue(f);
        C04654_ath.a(this.bYH, true);
    }
}

