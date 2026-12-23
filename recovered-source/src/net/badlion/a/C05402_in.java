/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03026_aGf;
import net.badlion.a.C05401_im;
import net.badlion.clientcommon.util.C07049_cx;

class C05402_in
implements C07049_cx<C03026_aGf> {
    final /* synthetic */ C05401_im Bb;

    C05402_in(C05401_im c05401_im) {
        this.Bb = c05401_im;
    }

    public void a(C03026_aGf c03026_aGf) {
        C03026_aGf c03026_aGf2 = C05401_im.a(this.Bb).LD().bxp();
        C05401_im.a(this.Bb).b(c03026_aGf);
        C05401_im.b(this.Bb);
        if (c03026_aGf2 != c03026_aGf) {
            C05401_im.a(this.Bb).zc();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C03026_aGf)((Object)object));
    }
}

