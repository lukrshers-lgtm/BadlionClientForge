/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02184_Qm;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02187_Qp
implements C02392_Ui<String> {
    final /* synthetic */ C04963_azY aHG;
    final /* synthetic */ C02184_Qm.N03036_a aHE;
    final /* synthetic */ C02391_Uh aHH;
    final /* synthetic */ C02184_Qm aHF;

    C02187_Qp(C02184_Qm c02184_Qm, C04963_azY c04963_azY, C02184_Qm.N03036_a n03036_a, C02391_Uh c02391_Uh) {
        this.aHF = c02184_Qm;
        this.aHG = c04963_azY;
        this.aHE = n03036_a;
        this.aHH = c02391_Uh;
    }

    public void dx(@Nullable String string) {
        this.aHG.k(C02184_Qm.N03036_a.access$000(this.aHE), this.aHH.translate("options.on", new Object[0]).equals(string));
        if (this.aHE == C02184_Qm.N03036_a.ANIMATED_TEXTURES) {
            C05125_db.jS.bFB();
        }
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

