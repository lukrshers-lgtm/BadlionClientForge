/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06018_uT;
import net.badlion.clientcommon.util.C07049_cx;

class C06088_vk
implements C07049_cx<String> {
    final /* synthetic */ C06018_uT PZ;

    C06088_vk(C06018_uT c06018_uT) {
        this.PZ = c06018_uT;
    }

    public void av(String string) {
        C06018_uT.a(this.PZ, string);
        this.PZ.xf();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

