/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C04704_aue;
import net.badlion.a.C05580_mF;

class C05590_mP
implements C01428_CY.N02183_a {
    final /* synthetic */ C04704_aue FY;
    final /* synthetic */ C05580_mF FX;

    C05590_mP(C05580_mF c05580_mF, C04704_aue c04704_aue) {
        this.FX = c05580_mF;
        this.FY = c04704_aue;
    }

    @Override
    public boolean onMove(C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) {
        return C05580_mF.a(this.FX, this.FY, c01483_Da, c01483_Da2, c01428_CY);
    }
}

