/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02277_SZ;
import net.badlion.a.C02342_Tl;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03410_aNs;
import org.jetbrains.annotations.Nullable;

class C02343_Tm
implements C02392_Ui<String> {
    final /* synthetic */ C03410_aNs aJR;
    final /* synthetic */ C02342_Tl aJW;

    C02343_Tm(C02342_Tl c02342_Tl, C03410_aNs c03410_aNs) {
        this.aJW = c02342_Tl;
        this.aJR = c03410_aNs;
    }

    public void dx(@Nullable String string) {
        if (this.aJR != null) {
            new C02277_SZ(C02277_SZ.c(this.aJW.aJL), (C02508_Ws)C02277_SZ.d(this.aJW.aJL).get(), this.aJR, C02277_SZ.a(this.aJW.aJL));
        }
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

