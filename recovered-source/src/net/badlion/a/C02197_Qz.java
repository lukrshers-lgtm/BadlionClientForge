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

class C02197_Qz
implements C02392_Ui<String> {
    final /* synthetic */ String aHO;
    final /* synthetic */ C04963_azY aHG;
    final /* synthetic */ C02194_Qw aHN;

    C02197_Qz(C02194_Qw c02194_Qw, String string, C04963_azY c04963_azY) {
        this.aHN = c02194_Qw;
        this.aHO = string;
        this.aHG = c04963_azY;
    }

    public void dx(@Nullable String string) {
        boolean bl = this.aHO.equals(string);
        this.aHG.k("ofShowCapes", bl);
        C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getShowCloaks().setValue(bl);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

