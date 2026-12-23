/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06700_bY;
import net.badlion.clientcommon.util.C07049_cx;

class C06759_ce
implements C07049_cx<C06700_bY.N08227_a> {
    final /* synthetic */ C06700_bY cdw;

    C06759_ce(C06700_bY c06700_bY) {
        this.cdw = c06700_bY;
    }

    public void a(C06700_bY.N08227_a n08227_a) {
        C06700_bY.a(this.cdw, n08227_a);
        this.cdw.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C06700_bY.N08227_a)((Object)object));
    }
}

