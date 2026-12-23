/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01603_Fo;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05592_mR;

class C01604_Fp
implements C01343_At.N02094_a {
    final /* synthetic */ C04905_ayT afZ;
    final /* synthetic */ C01603_Fo aga;

    C01604_Fp(C01603_Fo c01603_Fo, C04905_ayT c04905_ayT) {
        this.aga = c01603_Fo;
        this.afZ = c04905_ayT;
    }

    @Override
    public void onClick() {
        this.afZ.gQ(true);
        ((C05592_mR)C01603_Fo.a(this.aga)).refresh();
        C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.SUCCESS).lM(C01883_LC.b("Mods", new Object[0])).lN(C01883_LC.b("Successfully added mod group {0}", this.afZ.getName())).byT());
    }
}

