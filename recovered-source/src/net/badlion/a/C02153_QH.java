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

class C02153_QH
implements C02392_Ui<String> {
    final /* synthetic */ C04963_azY aHG;
    final /* synthetic */ String aHO;
    final /* synthetic */ C02194_Qw aHN;

    C02153_QH(C02194_Qw c02194_Qw, C04963_azY c04963_azY, String string) {
        this.aHN = c02194_Qw;
        this.aHG = c04963_azY;
        this.aHO = string;
    }

    public void dx(@Nullable String string) {
        this.aHG.k("ofSwampColors", this.aHO.equals(string));
        C05125_db.minecraft.Vh();
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

