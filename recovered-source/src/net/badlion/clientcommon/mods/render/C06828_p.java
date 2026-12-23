/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06805_g$N08351_b;
import net.badlion.clientcommon.mods.render.C06827_o;
import net.badlion.clientcommon.util.C07049_cx;

class C06828_p
implements C07049_cx<String> {
    final /* synthetic */ C06805_g$N08351_b bZA;
    final /* synthetic */ C06827_o bZB;

    C06828_p(C06827_o c06827_o, C06805_g$N08351_b c06805_g$N08351_b) {
        this.bZB = c06827_o;
        this.bZA = c06805_g$N08351_b;
    }

    public void av(String string) {
        if (C06805_g$N08351_b.b(this.bZA).isTrue()) {
            this.bZA.bdm();
        }
        this.bZB.bZx.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

