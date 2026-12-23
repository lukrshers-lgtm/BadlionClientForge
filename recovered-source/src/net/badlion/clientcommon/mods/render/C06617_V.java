/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01764_Iq;
import net.badlion.clientcommon.mods.render.C06615_T;

class C06617_V
implements C01764_Iq.N02551_a {
    final /* synthetic */ C06615_T caR;

    C06617_V(C06615_T c06615_T) {
        this.caR = c06615_T;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        C06615_T.a(this.caR, f);
        this.caR.gk(false);
    }
}

