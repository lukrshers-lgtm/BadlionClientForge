/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06784_cz;
import net.badlion.clientcommon.util.C07049_cx;

class C06729_cA
implements C07049_cx<C06784_cz.N08321_b> {
    final /* synthetic */ C06784_cz cef;

    C06729_cA(C06784_cz c06784_cz) {
        this.cef = c06784_cz;
    }

    public void a(C06784_cz.N08321_b n08321_b) {
        double d = this.cef.getScaleX();
        double d2 = this.cef.getScaleY();
        C06784_cz.a(this.cef, n08321_b);
        this.cef.ccZ = n08321_b == C06784_cz.N08321_b.SIMPLE;
        this.cef.h(d, d2);
        this.cef.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C06784_cz.N08321_b)((Object)object));
    }
}

