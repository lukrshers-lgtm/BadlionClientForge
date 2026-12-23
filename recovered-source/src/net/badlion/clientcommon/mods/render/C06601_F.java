/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01764_Iq;
import net.badlion.clientcommon.mods.render.C06599_D;

class C06601_F
implements C01764_Iq.N02551_a {
    final /* synthetic */ C06599_D cak;

    C06601_F(C06599_D c06599_D) {
        this.cak = c06599_D;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        int n = (int)f;
        if (this.cak.graphicModeSettings.jt() != n) {
            this.cak.graphicModeSettings.V(n);
        }
    }
}

