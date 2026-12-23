/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01764_Iq;
import net.badlion.a.C03710_abr;
import net.badlion.a.C05125_db;

class C03717_aby
implements C01764_Iq.N02551_a {
    final /* synthetic */ C03710_abr aUU;

    C03717_aby(C03710_abr c03710_abr) {
        this.aUU = c03710_abr;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        C03710_abr.b(this.aUU).setValue((double)f);
        if (this.aUU.isEnabled() && !c01764_Iq.Gr()) {
            C05125_db.minecraft.Vh();
        }
    }
}

