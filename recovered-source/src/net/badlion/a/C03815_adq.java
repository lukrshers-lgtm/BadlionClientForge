/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03779_adG;
import net.badlion.a.C03784_adL;
import net.badlion.a.C03810_adl;

final class C03815_adq
implements C03784_adL<C03779_adG, C03810_adl> {
    C03815_adq() {
    }

    public void a(C03779_adG c03779_adG, C03810_adl c03810_adl) {
        c03779_adG.w(c03810_adl.getString("game"), c03810_adl.getInt("coinsReceived"));
    }

    @Override
    public /* synthetic */ void accept(Object object, Object object2) {
        this.a((C03779_adG)object, (C03810_adl)object2);
    }
}

