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

final class C02316_TL
implements C02392_Ui<C02348_Tr.N03210_a> {
    C02316_TL() {
    }

    public void a(@Nullable C02348_Tr.N03210_a n03210_a) {
        String string = n03210_a == C02348_Tr.N03210_a.ON ? "true" : (n03210_a == C02348_Tr.N03210_a.OFF ? "false" : "default");
        C05125_db.getInstance().fM().k("oldHandLight", string);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.a((C02348_Tr.N03210_a)((Object)object));
    }
}

