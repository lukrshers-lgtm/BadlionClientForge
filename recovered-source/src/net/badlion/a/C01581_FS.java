/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01580_FR;
import net.badlion.clientcommon.util.C07049_cx;

class C01581_FS
implements C07049_cx<Boolean> {
    final /* synthetic */ C01580_FR agX;

    C01581_FS(C01580_FR c01580_FR) {
        this.agX = c01580_FR;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            C01580_FR.b(this.agX).getBoxes().remove(C01580_FR.a(this.agX));
            C01580_FR.c(this.agX).rR();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

