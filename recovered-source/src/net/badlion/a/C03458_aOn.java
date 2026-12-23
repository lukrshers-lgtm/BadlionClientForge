/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02508_Ws;
import net.badlion.a.C02551_Xi;
import net.badlion.a.C03457_aOm;
import net.minecraft.client.gui.GuiYesNoCallback;

class C03458_aOn
implements GuiYesNoCallback {
    final /* synthetic */ C02551_Xi cTT;
    final /* synthetic */ C03457_aOm cTU;

    C03458_aOn(C03457_aOm c03457_aOm, C02551_Xi c02551_Xi) {
        this.cTU = c03457_aOm;
        this.cTT = c02551_Xi;
    }

    @Override
    public void confirmClicked(boolean bl, int n) {
        if (bl) {
            this.cTT.ajd();
        } else {
            this.cTT.aje();
        }
        this.cTU.k((C02508_Ws)null);
    }
}

