/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C04009_ahY;
import net.badlion.a.C05125_db;

public class C04010_ahZ
extends C04006_ahV {
    public C04010_ahZ(C04009_ahY c04009_ahY) {
        super(c04009_ahY);
    }

    @Override
    protected void aBC() {
        C02367_UJ c02367_UJ = C05125_db.minecraft.Vk();
        this.bfY.n(c02367_UJ.lO(), c02367_UJ.lP(), c02367_UJ.lQ());
        this.bfY.d(c02367_UJ.WL(), c02367_UJ.WK());
    }

    @Override
    protected void endUpdate() {
    }

    @Override
    protected void P(float f2, float f3) {
    }

    @Override
    protected void Q(float f2, float f3) {
    }

    @Override
    protected void R(float f2, float f3) {
    }

    @Override
    protected void S(float f2, float f3) {
    }

    @Override
    protected void T(float f2, float f3) {
    }

    @Override
    protected void U(float f2, float f3) {
        C05125_db.getInstance().fC().wr().aBO();
    }

    @Override
    public void tick() {
        C02367_UJ c02367_UJ = C05125_db.minecraft.Vk();
        if (c02367_UJ != null) {
            this.bfY.d(c02367_UJ.WL(), c02367_UJ.WK());
            this.bfY.dL();
        }
    }
}

