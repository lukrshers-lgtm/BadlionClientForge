/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C05125_db;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06094_vq;
import net.badlion.clientcommon.util.C07049_cx;

class C06095_vr
implements C07049_cx<String> {
    final /* synthetic */ C06094_vq Qe;

    C06095_vr(C06094_vq c06094_vq) {
        this.Qe = c06094_vq;
    }

    public void av(String string) {
        if (!C06018_uT.i(this.Qe.PZ).containsKey(string)) {
            C06018_uT.i(this.Qe.PZ).put(string, new ArrayList());
            C06018_uT.b(this.Qe.PZ, string);
            C05125_db.getInstance().fB();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

