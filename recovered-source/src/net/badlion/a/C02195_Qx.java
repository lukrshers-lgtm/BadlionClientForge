/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02194_Qw;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02195_Qx
implements C02392_Ui<String> {
    final /* synthetic */ String[] aHM;
    final /* synthetic */ C04963_azY aHG;
    final /* synthetic */ C02194_Qw aHN;

    C02195_Qx(C02194_Qw c02194_Qw, String[] stringArray, C04963_azY c04963_azY) {
        this.aHN = c02194_Qw;
        this.aHM = stringArray;
        this.aHG = c04963_azY;
    }

    public void dx(@Nullable String string) {
        int n;
        int n2 = 0;
        for (n = 0; n < this.aHM.length; ++n) {
            if (!this.aHM[n].equals(string)) continue;
            n2 = n;
            break;
        }
        this.aHG.k("ofClouds", n2);
        if (n2 == 0) {
            n = C05125_db.minecraft.getGameSettings().ahH() == 0 ? 1 : 0;
            C05125_db.minecraft.getGameSettings().dy(n != 0 ? 1 : 2);
        } else {
            C05125_db.minecraft.getGameSettings().dy(n2 == 3 ? 0 : n2);
        }
        C05125_db.minecraft.getGameSettings().ahu();
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

