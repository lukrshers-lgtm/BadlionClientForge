/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01764_Iq;
import net.badlion.clientcommon.mods.render.C06621_Z;

class C06657_ai
implements C01764_Iq.N02551_a {
    final /* synthetic */ C06621_Z cbb;

    C06657_ai(C06621_Z c06621_Z) {
        this.cbb = c06621_Z;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        C06621_Z.d(this.cbb).setValue((Number)Float.valueOf(f));
        C06621_Z.e(this.cbb).update(null);
    }
}

