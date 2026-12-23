/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03614_aaA;
import net.badlion.a.C03622_aaI;
import net.badlion.clientcommon.util.C07049_cx;

class C03624_aaK
implements C07049_cx<String> {
    final /* synthetic */ C03614_aaA.N04672_a aTr;
    final /* synthetic */ C03622_aaI aTq;

    C03624_aaK(C03622_aaI c03622_aaI, C03614_aaA.N04672_a n04672_a) {
        this.aTq = c03622_aaI;
        this.aTr = n04672_a;
    }

    public void av(String string) {
        this.aTr.setMessage(string);
        this.aTr.setName(string);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

