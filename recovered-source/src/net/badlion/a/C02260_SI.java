/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02241_Rq;
import net.badlion.a.C02283_Sf;
import net.badlion.a.C02392_Ui;
import org.jetbrains.annotations.Nullable;

class C02260_SI
implements C02392_Ui<String> {
    final /* synthetic */ C02283_Sf aJs;

    C02260_SI(C02283_Sf c02283_Sf) {
        this.aJs = c02283_Sf;
    }

    public void dx(@Nullable String string) {
        new C02241_Rq(this.aJs.aJp.get());
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

