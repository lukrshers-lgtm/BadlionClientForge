/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02169_QX;
import net.badlion.a.C02283_Sf;
import net.badlion.a.C02392_Ui;
import org.jetbrains.annotations.Nullable;

class C02227_Rc
implements C02392_Ui<String> {
    final /* synthetic */ C02108_PP aHJ;
    final /* synthetic */ C02283_Sf aIj;
    final /* synthetic */ C02169_QX aIi;

    C02227_Rc(C02169_QX c02169_QX, C02108_PP c02108_PP, C02283_Sf c02283_Sf) {
        this.aIi = c02169_QX;
        this.aHJ = c02108_PP;
        this.aIj = c02283_Sf;
    }

    public void dx(@Nullable String string) {
        this.aHJ.d(this.aIj.aJp.get());
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

