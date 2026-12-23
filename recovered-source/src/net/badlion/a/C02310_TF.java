/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02348_Tr;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02310_TF
implements C02392_Ui<V> {
    final /* synthetic */ String aKr;
    final /* synthetic */ C02348_Tr aKl;

    C02310_TF(C02348_Tr c02348_Tr, String string) {
        this.aKl = c02348_Tr;
        this.aKr = string;
    }

    @Override
    public void onChange(@Nullable V v) {
        C05125_db.getInstance().fM().k(this.aKr, v);
    }
}

