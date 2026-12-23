/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02241_Rq;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02200_RB
implements C02392_Ui<String> {
    final /* synthetic */ String[] aIp;
    final /* synthetic */ C02241_Rq aIo;

    C02200_RB(C02241_Rq c02241_Rq, String[] stringArray) {
        this.aIo = c02241_Rq;
        this.aIp = stringArray;
    }

    public void dx(@Nullable String string) {
        for (int i = 0; i < this.aIp.length; ++i) {
            String string2 = this.aIp[i];
            if (!string2.equalsIgnoreCase(string)) continue;
            C05125_db.minecraft.getGameSettings().dB(i);
            return;
        }
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

