/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02040_OA;
import net.badlion.a.C03069_aHV;
import net.badlion.a.C03130_aId;

class C02041_OB
implements C01343_At.N02094_a {
    final /* synthetic */ C03130_aId aDy;
    final /* synthetic */ C02040_OA aDz;

    C02041_OB(C02040_OA c02040_OA, C03130_aId c03130_aId) {
        this.aDz = c02040_OA;
        this.aDy = c03130_aId;
    }

    @Override
    public void onClick() {
        C03069_aHV c03069_aHV = C02040_OA.a(this.aDz).n(this.aDy.bzm());
        if (c03069_aHV != null) {
            C02040_OA.a(this.aDz).Ry().a(c03069_aHV, false);
        }
    }
}

