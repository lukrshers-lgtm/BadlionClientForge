/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02175_Qd;
import net.badlion.a.C02277_SZ;
import net.badlion.a.C02392_Ui;
import org.jetbrains.annotations.Nullable;

class C02334_Td
implements C02392_Ui<String> {
    final /* synthetic */ C02175_Qd aJO;
    final /* synthetic */ C02392_Ui aJP;
    final /* synthetic */ C02277_SZ aJL;

    C02334_Td(C02277_SZ c02277_SZ, C02175_Qd c02175_Qd, C02392_Ui c02392_Ui) {
        this.aJL = c02277_SZ;
        this.aJO = c02175_Qd;
        this.aJP = c02392_Ui;
    }

    public void dx(@Nullable String string) {
        this.aJO.TN();
        this.aJP.onChange(this.aJO.TL());
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

