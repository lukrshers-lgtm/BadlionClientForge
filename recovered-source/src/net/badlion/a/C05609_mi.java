/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05608_mh;
import net.badlion.clientcommon.util.C07049_cx;

class C05609_mi
implements C07049_cx<String> {
    final /* synthetic */ C05608_mh EW;

    C05609_mi(C05608_mh c05608_mh) {
        this.EW = c05608_mh;
    }

    public void av(String string) {
        C05608_mh.a(this.EW);
        C05608_mh.b(this.EW).l(C05608_mh.a(this.EW, string));
        C05608_mh.b(this.EW).bm(true);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

