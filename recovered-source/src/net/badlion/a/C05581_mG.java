/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05580_mF;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;

class C05581_mG
implements C01343_At.N02094_a {
    final /* synthetic */ C05580_mF FX;

    C05581_mG(C05580_mF c05580_mF) {
        this.FX = c05580_mF;
    }

    @Override
    public void onClick() {
        if (C05580_mF.a(this.FX).bhX()) {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Cannot Add Line", new Object[0]), C01883_LC.b("This custom text is already at maximum length. Remove some text to add more.", new Object[0]), C01883_LC.b("Okay", new Object[0]), null, null);
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
            return;
        }
        C05580_mF.a(this.FX).bhO();
        this.FX.rR();
    }
}

