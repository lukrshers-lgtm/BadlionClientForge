/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06805_g;
import net.badlion.clientcommon.mods.render.C06805_g$N08351_b;
import net.badlion.clientcommon.mods.render.C06827_o;
import net.badlion.clientcommon.util.C07049_cx;

class C06830_r
implements C07049_cx<C06805_g.N08350_a> {
    final /* synthetic */ C06805_g$N08351_b bZA;
    final /* synthetic */ C06827_o bZB;

    C06830_r(C06827_o c06827_o, C06805_g$N08351_b c06805_g$N08351_b) {
        this.bZB = c06827_o;
        this.bZA = c06805_g$N08351_b;
    }

    public void a(C06805_g.N08350_a n08350_a) {
        C06805_g$N08351_b.a(this.bZA, n08350_a);
        this.bZB.bZx.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C06805_g.N08350_a)((Object)object));
    }
}

