/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05401_im;
import net.badlion.clientcommon.util.C07049_cx;

class C05403_io
implements C07049_cx<String> {
    final /* synthetic */ C05401_im Bb;

    C05403_io(C05401_im c05401_im) {
        this.Bb = c05401_im;
    }

    public void av(String string) {
        if (C05401_im.c(this.Bb) == C05401_im.N06769_a.FRIENDS) {
            C05401_im.d(this.Bb).aK(string);
            C05401_im.e(this.Bb).aK(string);
            C05401_im.f(this.Bb).Bl();
        } else {
            C05401_im.g(this.Bb).aK(string);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

