/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01387_Bk;
import net.badlion.clientcommon.util.C07040_co;

class C01391_Bo
implements C07040_co<Boolean> {
    final /* synthetic */ C01387_Bk ZI;

    C01391_Bo(C01387_Bk c01387_Bk) {
        this.ZI = c01387_Bk;
    }

    public Boolean oX() {
        return this.ZI.ZF.pX() != null && this.ZI.ZF.pX().equals(this.ZI.Cf);
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

