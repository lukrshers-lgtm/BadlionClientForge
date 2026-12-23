/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05184_eh;
import net.badlion.a.C05285_gc;
import net.badlion.a.C05844_rE;
import net.badlion.clientcommon.util.C07049_cx;

class C05848_rI
implements C07049_cx<C05285_gc> {
    final /* synthetic */ C05184_eh Mw;
    final /* synthetic */ C05844_rE Mv;

    C05848_rI(C05844_rE c05844_rE, C05184_eh c05184_eh) {
        this.Mv = c05844_rE;
        this.Mw = c05184_eh;
    }

    public void b(C05285_gc c05285_gc) {
        this.Mw.jO().setValue(c05285_gc);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.b((C05285_gc)((Object)object));
    }
}

