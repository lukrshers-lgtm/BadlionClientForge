/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02348_Tr;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02508_Ws;
import org.jetbrains.annotations.Nullable;

class C02356_Tz
implements C02392_Ui<String> {
    final /* synthetic */ C02508_Ws aHK;
    final /* synthetic */ C02348_Tr aKl;

    C02356_Tz(C02348_Tr c02348_Tr, C02508_Ws c02508_Ws) {
        this.aKl = c02348_Tr;
        this.aHK = c02508_Ws;
    }

    public void dx(@Nullable String string) {
        C02348_Tr.a(this.aKl).d(this.aHK);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

