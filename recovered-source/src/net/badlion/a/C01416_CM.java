/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01415_CL;
import net.badlion.a.C05268_gL;
import net.badlion.clientcommon.util.C07049_cx;

class C01416_CM
implements C07049_cx<String> {
    final /* synthetic */ C01415_CL abB;

    C01416_CM(C01415_CL c01415_CL) {
        this.abB = c01415_CL;
    }

    public void av(String string) {
        if (C01415_CL.a(this.abB) == null) {
            return;
        }
        if (C01415_CL.b(this.abB) != null) {
            C01415_CL.b(this.abB).dN(string);
        }
        float f = C01415_CL.a(this.abB).getWidth();
        this.abB.bm(true);
        if (f < C01415_CL.a(this.abB).getWidth()) {
            C05268_gL c05268_gL = C01415_CL.c(this.abB).Bj().By();
            c05268_gL.y(c05268_gL.nI() - c05268_gL.nH());
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

