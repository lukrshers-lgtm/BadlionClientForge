/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01764_Iq;
import net.badlion.clientcommon.mods.render.C06634_aL;

class C06635_aM
implements C01764_Iq.N02551_a {
    final /* synthetic */ C06634_aL cbC;

    C06635_aM(C06634_aL c06634_aL) {
        this.cbC = c06634_aL;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        C06634_aL.a(this.cbC).setValue((double)f);
        if (!c01764_Iq.Gr()) {
            C06634_aL.b(this.cbC);
        }
    }
}

