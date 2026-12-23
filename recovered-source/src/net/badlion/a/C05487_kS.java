/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05480_kL;
import net.badlion.a.C05486_kR;
import net.badlion.clientcommon.util.C07049_cx;

class C05487_kS
implements C07049_cx<String> {
    final /* synthetic */ C05486_kR Do;

    C05487_kS(C05486_kR c05486_kR) {
        this.Do = c05486_kR;
    }

    public void av(String string) {
        C05480_kL.b(this.Do.Dm).setLabel(string);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

