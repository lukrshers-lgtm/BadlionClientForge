/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01764_Iq;
import net.badlion.clientcommon.mods.render.C06715_bn;

class C06717_bp
implements C01764_Iq.N02551_a {
    final /* synthetic */ C06715_bn cch;

    C06717_bp(C06715_bn c06715_bn) {
        this.cch = c06715_bn;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        this.cch.graphicModeSettings.js().setValue(Float.valueOf(f));
    }
}

