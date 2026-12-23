/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01764_Iq;
import net.badlion.clientcommon.mods.render.C06750_cV;

class C06752_cX
implements C01764_Iq.N02551_a {
    final /* synthetic */ C06750_cV ceL;

    C06752_cX(C06750_cV c06750_cV) {
        this.ceL = c06750_cV;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        C06750_cV.b(this.ceL).setValue((double)(10.0f - f));
    }
}

