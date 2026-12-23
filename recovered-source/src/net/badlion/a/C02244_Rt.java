/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02241_Rq;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02508_Ws;
import org.jetbrains.annotations.Nullable;

class C02244_Rt
implements C02392_Ui<String> {
    final /* synthetic */ C02108_PP aHJ;
    final /* synthetic */ C02508_Ws aHK;
    final /* synthetic */ C02241_Rq aIo;

    C02244_Rt(C02241_Rq c02241_Rq, C02108_PP c02108_PP, C02508_Ws c02508_Ws) {
        this.aIo = c02241_Rq;
        this.aHJ = c02108_PP;
        this.aHK = c02508_Ws;
    }

    public void dx(@Nullable String string) {
        this.aHJ.d(this.aHK);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

