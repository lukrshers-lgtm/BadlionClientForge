/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02277_SZ;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02508_Ws;
import org.jetbrains.annotations.Nullable;

class C02337_Tg
implements C02392_Ui<String> {
    final /* synthetic */ C02508_Ws aHK;
    final /* synthetic */ C02277_SZ aJL;

    C02337_Tg(C02277_SZ c02277_SZ, C02508_Ws c02508_Ws) {
        this.aJL = c02277_SZ;
        this.aHK = c02508_Ws;
    }

    public void dx(@Nullable String string) {
        C02277_SZ.b(this.aJL).d(this.aHK);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

