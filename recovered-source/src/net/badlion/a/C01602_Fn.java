/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01601_Fm;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05592_mR;

class C01602_Fn
implements C01343_At.N02094_a {
    final /* synthetic */ C02613_Yr Gk;
    final /* synthetic */ C01601_Fm afX;

    C01602_Fn(C01601_Fm c01601_Fm, C02613_Yr c02613_Yr) {
        this.afX = c01601_Fm;
        this.Gk = c02613_Yr;
    }

    @Override
    public void onClick() {
        this.Gk.setModAdded(true);
        ((C05592_mR)C01601_Fm.a(this.afX)).refresh();
        C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.SUCCESS).lM(C01883_LC.b("Mods", new Object[0])).lN(C01883_LC.b("Successfully added {0}", this.Gk.getDisplayName())).byT());
    }
}

