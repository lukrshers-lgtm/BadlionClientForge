/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02175_Qd;
import net.badlion.a.C02348_Tr;
import net.badlion.a.C02392_Ui;
import org.jetbrains.annotations.Nullable;

class C02309_TE
implements C02392_Ui<V> {
    final /* synthetic */ C02175_Qd aJO;
    final /* synthetic */ C02392_Ui aKq;
    final /* synthetic */ C02348_Tr aKl;

    C02309_TE(C02348_Tr c02348_Tr, C02175_Qd c02175_Qd, C02392_Ui c02392_Ui) {
        this.aKl = c02348_Tr;
        this.aJO = c02175_Qd;
        this.aKq = c02392_Ui;
    }

    @Override
    public void onChange(@Nullable V v) {
        this.aJO.TN();
        this.aKq.onChange(this.aJO.TL());
    }
}

