/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C03080_aHg;
import net.badlion.clientcommon.mods.render.C06805_g;
import net.badlion.clientcommon.mods.render.C06805_g$N08351_b;
import net.badlion.clientcommon.util.C07049_cx;

class C06826_n
implements C07049_cx<C03080_aHg> {
    final /* synthetic */ C06805_g bZx;

    C06826_n(C06805_g c06805_g) {
        this.bZx = c06805_g;
    }

    public void c(C03080_aHg c03080_aHg) {
        if (c03080_aHg instanceof C06805_g$N08351_b) {
            C06805_g.b(this.bZx).remove(c03080_aHg);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.c((C03080_aHg)object);
    }
}

