/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01764_Iq;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06639_aQ;

class C06644_aV
implements C01764_Iq.N02551_a {
    final /* synthetic */ C06639_aQ cbQ;

    C06644_aV(C06639_aQ c06639_aQ) {
        this.cbQ = c06639_aQ;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        if (!c01764_Iq.Gr() && this.cbQ.beF()) {
            C05125_db.minecraft.Vh();
        }
        C06639_aQ.a(this.cbQ).setValue((double)f);
    }
}

