/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01764_Iq;
import net.badlion.clientcommon.mods.render.C06681_bF;

class C06686_bK
implements C01764_Iq.N02551_a {
    final /* synthetic */ C06681_bF cdh;

    C06686_bK(C06681_bF c06681_bF) {
        this.cdh = c06681_bF;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        int n = (int)f;
        if (this.cdh.graphicModeSettings.jt() != n) {
            this.cdh.graphicModeSettings.V(n);
        }
    }
}

