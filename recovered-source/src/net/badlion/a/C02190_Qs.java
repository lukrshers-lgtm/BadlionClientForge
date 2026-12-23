/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02184_Qm;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02190_Qs
implements C02392_Ui<String> {
    final /* synthetic */ C02108_PP aHJ;
    final /* synthetic */ C02508_Ws aHK;
    final /* synthetic */ C02184_Qm aHF;

    C02190_Qs(C02184_Qm c02184_Qm, C02108_PP c02108_PP, C02508_Ws c02508_Ws) {
        this.aHF = c02184_Qm;
        this.aHJ = c02108_PP;
        this.aHK = c02508_Ws;
    }

    public void dx(@Nullable String string) {
        C02184_Qm.a(this.aHF, false);
        C05125_db.minecraft.getGameSettings().agp();
        C05125_db.getInstance().fK().save();
        this.aHJ.d(this.aHK);
        new C02184_Qm(this.aHK);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

