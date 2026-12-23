/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02194_Qw;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02150_QE
implements C02392_Ui<String> {
    final /* synthetic */ String aHO;
    final /* synthetic */ C02194_Qw aHN;

    C02150_QE(C02194_Qw c02194_Qw, String string) {
        this.aHN = c02194_Qw;
        this.aHO = string;
    }

    public void dx(@Nullable String string) {
        boolean bl = this.aHO.equals(string);
        C05125_db.minecraft.getGameSettings().em(bl);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

