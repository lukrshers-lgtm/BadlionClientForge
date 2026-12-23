/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01764_Iq;
import net.badlion.clientcommon.mods.render.C06671_aw;

class C06674_az
implements C01764_Iq.N02551_a {
    final /* synthetic */ C06671_aw cbw;

    C06674_az(C06671_aw c06671_aw) {
        this.cbw = c06671_aw;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        if (!c01764_Iq.Gr()) {
            C06671_aw.a(this.cbw, false);
            return;
        }
        C06671_aw.a(this.cbw).setValue((double)f);
        C06671_aw.a(this.cbw, true);
    }
}

