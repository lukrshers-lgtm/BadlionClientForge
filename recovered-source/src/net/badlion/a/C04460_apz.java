/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02458_Vv;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C04417_apI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;

public class C04460_apz
extends C04417_apI {
    public C04460_apz() {
        super("SkyblockAddonsHealthBar", C04114_ajX.BAR);
        this.defaultBox.setPosition(C05521_l.BOTTOM_CENTER, 0.4087f, 0.8112f);
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        return c04083_ait.showHealthBar.isTrue() && super.f(c04083_ait);
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showHealthBar.setValue(false);
        super.setDisabled();
    }

    @Override
    protected float getValue() {
        int n = C04083_ait.bhf.aEx();
        int n2 = C04083_ait.bhf.aEz();
        int n3 = C04083_ait.bhf.aEy();
        float f2 = (float)(n + n2) / (float)n3;
        return Math.min(1.0f, f2);
    }

    @Override
    protected float aHI() {
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().changeBarColorForAbsorption.isTrue()) {
            float f2 = (float)C04083_ait.bhf.aEz() / (float)C04083_ait.bhf.aEy();
            return Math.min(1.0f, f2);
        }
        return 0.0f;
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c04083_ait.changeBarColorForPotions.isTrue()) {
            C02458_Vv c02458_Vv = C05125_db.minecraft.Vf();
            if (c02374_UQ.a(c02458_Vv.aco())) {
                return C02489_WZ.DARK_GREEN;
            }
            if (c02374_UQ.a(c02458_Vv.acp())) {
                return C02489_WZ.DARK_GRAY;
            }
        }
        return c04083_ait.healthBarColor;
    }

    @Override
    protected C02489_WZ h(C04083_ait c04083_ait) {
        return C02489_WZ.GOLD;
    }
}

