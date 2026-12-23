/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05285_gc;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C07049_cx;

class C06691_bP
implements C07049_cx<C05285_gc> {
    final /* synthetic */ C06681_bF cdh;

    C06691_bP(C06681_bF c06681_bF) {
        this.cdh = c06681_bF;
    }

    public void b(C05285_gc c05285_gc) {
        this.cdh.textModeSettings.jO().setValue(c05285_gc);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.b((C05285_gc)((Object)object));
    }
}

