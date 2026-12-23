/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.mousestrokes;

import net.badlion.a.C01764_Iq;
import net.badlion.clientcommon.mods.render.mousestrokes.MouseStrokes;

class C06823_d
implements C01764_Iq.N02551_a {
    final /* synthetic */ MouseStrokes ckO;

    C06823_d(MouseStrokes mouseStrokes) {
        this.ckO = mouseStrokes;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        int n = (int)f;
        if (MouseStrokes.c(this.ckO).jt() != n) {
            MouseStrokes.c(this.ckO).V(n);
        }
    }
}

