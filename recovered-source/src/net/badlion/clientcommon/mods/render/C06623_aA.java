/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import javax.sound.sampled.FloatControl;
import net.badlion.a.C01764_Iq;
import net.badlion.clientcommon.mods.render.C06671_aw;

class C06623_aA
implements C01764_Iq.N02551_a {
    final /* synthetic */ C06671_aw cbw;

    C06623_aA(C06671_aw c06671_aw) {
        this.cbw = c06671_aw;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        if (C06671_aw.ber() == null) {
            return;
        }
        FloatControl floatControl = (FloatControl)C06671_aw.ber().getControl(FloatControl.Type.MASTER_GAIN);
        C06671_aw.b(f, floatControl);
        C06671_aw.b(this.cbw).setValue((double)f);
    }
}

