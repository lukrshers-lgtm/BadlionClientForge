/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01660_Gs;

class C01662_Gu
implements C01343_At.N02094_a {
    final /* synthetic */ C01660_Gs aid;

    C01662_Gu(C01660_Gs c01660_Gs) {
        this.aid = c01660_Gs;
    }

    @Override
    public void onClick() {
        float f = this.aid.Fd() + 1.0f;
        if (f > (float)(this.aid.Fe().size() - 1)) {
            f = 0.0f;
        }
        this.aid.aI(f);
        if (C01660_Gs.a(this.aid) != null) {
            C01660_Gs.a(this.aid).update(Float.valueOf(f));
        }
    }
}

