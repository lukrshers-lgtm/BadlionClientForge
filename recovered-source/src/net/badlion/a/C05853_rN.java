/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02581_YL;
import net.badlion.a.C05852_rM;

class C05853_rN
implements C01343_At.N02094_a {
    final /* synthetic */ C02581_YL Mn;
    final /* synthetic */ C05852_rM MC;

    C05853_rN(C05852_rM c05852_rM, C02581_YL c02581_YL) {
        this.MC = c05852_rM;
        this.Mn = c02581_YL;
    }

    @Override
    public void onClick() {
        if (!C05852_rM.a(this.MC).contains(this.Mn.getInternalName())) {
            C05852_rM.a(this.MC).add(this.Mn.getInternalName());
        } else {
            C05852_rM.a(this.MC).remove(this.Mn.getInternalName());
        }
        C05852_rM.a(this.MC, C05852_rM.b(this.MC).Eg().DU());
    }
}

