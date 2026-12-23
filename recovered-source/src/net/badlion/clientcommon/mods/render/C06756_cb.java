/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01764_Iq;
import net.badlion.clientcommon.mods.render.C06700_bY;

class C06756_cb
implements C01764_Iq.N02551_a {
    final /* synthetic */ C06700_bY cdw;

    C06756_cb(C06700_bY c06700_bY) {
        this.cdw = c06700_bY;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        int n = (int)f;
        if (this.cdw.graphicModeSettings.jt() != n) {
            this.cdw.graphicModeSettings.V(n);
        }
    }
}

