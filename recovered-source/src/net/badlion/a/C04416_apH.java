/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04112_ajV;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;

public class C04416_apH
extends C04112_ajV {
    public C04416_apH() {
        super("SkyblockAddonsSpeedPercentageBar", C04114_ajX.TEXT);
        this.defaultBox.setPosition(C05521_l.BOTTOM_RIGHT, 0.1944f, 0.6755f);
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        return c04083_ait.showSpeedPercentage.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showSpeedPercentage.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Speed Percentage", new Object[0]);
    }

    @Override
    protected String aHJ() {
        int n = (int)(C05125_db.minecraft.UQ().Zj() * 1000.0f);
        return n + "%";
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        return c04083_ait.speedPercentageBarColor;
    }
}

