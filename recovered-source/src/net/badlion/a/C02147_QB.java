/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02194_Qw;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05125_db;

class C02147_QB
implements C02392_Ui<Integer> {
    final /* synthetic */ String aHR;
    final /* synthetic */ String[] aHQ;
    final /* synthetic */ C04963_azY aHG;
    final /* synthetic */ C02194_Qw aHN;

    C02147_QB(C02194_Qw c02194_Qw, String string, String[] stringArray, C04963_azY c04963_azY) {
        this.aHN = c02194_Qw;
        this.aHR = string;
        this.aHQ = stringArray;
        this.aHG = c04963_azY;
    }

    public void j(Integer n) {
        boolean bl = this.aHR.equals(this.aHQ[n]);
        this.aHG.k("ofFogType", bl ? 2 : 3);
        C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getNoFog().setValue(!bl);
    }

    @Override
    public /* synthetic */ void onChange(Object object) {
        this.j((Integer)object);
    }
}

