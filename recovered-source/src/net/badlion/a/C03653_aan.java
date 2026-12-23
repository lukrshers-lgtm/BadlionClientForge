/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03080_aHg;
import net.badlion.a.C03651_aal;
import net.badlion.a.C03837_aeL;
import net.badlion.clientcommon.util.C07049_cx;

class C03653_aan
implements C07049_cx<C03080_aHg> {
    final /* synthetic */ C03651_aal aSY;

    C03653_aan(C03651_aal c03651_aal) {
        this.aSY = c03651_aal;
    }

    public void c(C03080_aHg c03080_aHg) {
        if (c03080_aHg instanceof C03837_aeL) {
            this.aSY.deleteSetting((C03837_aeL)c03080_aHg);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.c((C03080_aHg)object);
    }
}

