/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06156_wz;
import net.badlion.clientcommon.util.C07049_cx;

class C06105_wA
implements C07049_cx<String> {
    final /* synthetic */ C06156_wz Rp;

    C06105_wA(C06156_wz c06156_wz) {
        this.Rp = c06156_wz;
    }

    public void av(String string) {
        if (string.isEmpty()) {
            if (this.Rp.Rm) {
                this.Rp.xv();
            }
            return;
        }
        this.Rp.bw(string);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

