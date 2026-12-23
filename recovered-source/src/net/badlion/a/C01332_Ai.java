/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01813_Jm;
import net.badlion.clientcommon.util.C07046_cu;

class C01332_Ai
implements C07046_cu<String> {
    final /* synthetic */ float XW;
    final /* synthetic */ C01813_Jm XX;
    final /* synthetic */ C01331_Ah XY;

    C01332_Ai(C01331_Ah c01331_Ah, float f, C01813_Jm c01813_Jm) {
        this.XY = c01331_Ah;
        this.XW = f;
        this.XX = c01813_Jm;
    }

    public float cc(String string) {
        return C01331_Ah.a(this.XY, string, this.XW, this.XX);
    }

    @Override
    public /* synthetic */ float f(Object object) {
        return this.cc((String)object);
    }
}

