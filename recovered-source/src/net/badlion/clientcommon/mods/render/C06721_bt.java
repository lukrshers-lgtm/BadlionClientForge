/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06720_bs;
import net.badlion.clientcommon.util.C07049_cx;

class C06721_bt
implements C07049_cx<C06720_bs.N08251_a> {
    final /* synthetic */ C06720_bs ccA;

    C06721_bt(C06720_bs c06720_bs) {
        this.ccA = c06720_bs;
    }

    public void a(C06720_bs.N08251_a n08251_a) {
        if (n08251_a != C06720_bs.a(this.ccA)) {
            double d = this.ccA.getScaleX();
            double d2 = this.ccA.getScaleY();
            C06720_bs.a(this.ccA, n08251_a);
            this.ccA.h(d, d2);
            this.ccA.refreshSettingsPage();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C06720_bs.N08251_a)((Object)object));
    }
}

