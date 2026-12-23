/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01764_Iq;
import net.badlion.a.C04754_avb;

class C04762_avj
implements C01764_Iq.N02551_a {
    final /* synthetic */ C04754_avb ciw;

    C04762_avj(C04754_avb c04754_avb) {
        this.ciw = c04754_avb;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        int n = (int)f;
        if (this.ciw.graphicModeSettings.jt() != n) {
            this.ciw.graphicModeSettings.V(n);
        }
    }
}

