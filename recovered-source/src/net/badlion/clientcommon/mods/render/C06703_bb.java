/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01764_Iq;
import net.badlion.clientcommon.mods.render.C06648_aZ;
import net.badlion.clientcommon.util.C06890_E;

class C06703_bb
implements C01764_Iq.N02551_a {
    final /* synthetic */ C06648_aZ cbV;

    C06703_bb(C06648_aZ c06648_aZ) {
        this.cbV = c06648_aZ;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        C06648_aZ.cbT.forEach(string -> C06890_E.a(string, "BlurDir", f, 0.0f));
        C06648_aZ.a(this.cbV).setValue((double)f);
    }
}

