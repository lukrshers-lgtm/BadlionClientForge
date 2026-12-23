/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02194_Qw;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;

class C02159_QN
implements C02392_Ui<String> {
    final /* synthetic */ String[] aHY;
    final /* synthetic */ C02194_Qw aHN;

    C02159_QN(C02194_Qw c02194_Qw, String[] stringArray) {
        this.aHN = c02194_Qw;
        this.aHY = stringArray;
    }

    public void dx(String string) {
        for (int i = 0; i < this.aHY.length; ++i) {
            if (!this.aHY[i].equalsIgnoreCase(string)) continue;
            C05125_db.minecraft.getGameSettings().dz(i);
            C05125_db.minecraft.Vh();
            break;
        }
    }

    @Override
    public /* synthetic */ void onChange(Object object) {
        this.dx((String)object);
    }
}

