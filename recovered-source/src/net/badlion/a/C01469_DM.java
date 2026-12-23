/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01310_AM;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01470_DN;
import net.badlion.a.C02572_YC;
import net.badlion.a.C05333_hX;
import net.badlion.a.C06267_zD;
import net.badlion.a.C06310_zu;

public class C01469_DM
extends C01310_AM<C01469_DM> {
    private final C05333_hX acX;
    private final C02572_YC acY;

    public C01469_DM(C05333_hX c05333_hX, C02572_YC c02572_YC) {
        this.acX = c05333_hX;
        this.acY = c02572_YC;
        ((C01469_DM)((C01469_DM)this.bT("tutorial-menu-step-4-profile-selector")).j(new C01470_DN(this, c05333_hX, c02572_YC))).d(new C06310_zu[]{new C06267_zD(this.acY.kr()).bT("tutorial-menu-step-4-profile-selector-image"), new C01331_Ah(this.acY.getName()).bT("tutorial-menu-step-4-profile-selector-text"), new C01331_Ah(this.acY.getDescription()).bT("tutorial-menu-step-4-profile-selector-subtext")});
    }

    @Override
    public void onClick() {
        super.onClick();
        this.acX.a(this.acY);
    }
}

