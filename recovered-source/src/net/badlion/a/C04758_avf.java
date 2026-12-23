/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04757_ave;
import net.badlion.a.C04768_avp;
import net.badlion.clientcommon.util.C07049_cx;

class C04758_avf
implements C07049_cx<String> {
    final /* synthetic */ C04768_avp cix;
    final /* synthetic */ C04757_ave ciy;

    C04758_avf(C04757_ave c04757_ave, C04768_avp c04768_avp) {
        this.ciy = c04757_ave;
        this.cix = c04768_avp;
    }

    public void av(String string) {
        this.cix.setName(string);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

