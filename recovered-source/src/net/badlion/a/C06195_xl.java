/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06184_xa;
import net.badlion.clientcommon.util.C07049_cx;

class C06195_xl
implements C07049_cx<String> {
    final /* synthetic */ C06184_xa RV;

    C06195_xl(C06184_xa c06184_xa) {
        this.RV = c06184_xa;
    }

    public void av(String string) {
        if (string.isEmpty()) {
            return;
        }
        C06184_xa.a(this.RV, string);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

