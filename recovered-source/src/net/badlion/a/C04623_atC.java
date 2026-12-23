/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04661_ato;
import net.badlion.clientcommon.util.C07049_cx;

class C04623_atC
implements C07049_cx<String> {
    final /* synthetic */ C04661_ato bZg;

    C04623_atC(C04661_ato c04661_ato) {
        this.bZg = c04661_ato;
    }

    public void av(String string) {
        C04661_ato.a(this.bZg, true);
        C04661_ato.b(this.bZg, string);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

