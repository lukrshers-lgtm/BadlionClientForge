/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05480_kL;
import net.badlion.a.C05482_kN;
import net.badlion.clientcommon.util.C07049_cx;

class C05483_kO
implements C07049_cx<String> {
    final /* synthetic */ C05482_kN Dn;

    C05483_kO(C05482_kN c05482_kN) {
        this.Dn = c05482_kN;
    }

    public void av(String string) {
        C05480_kL.a(this.Dn.Dm).setLabel(string);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

