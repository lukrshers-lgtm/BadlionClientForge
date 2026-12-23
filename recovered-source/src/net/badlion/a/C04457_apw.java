/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.math.BigDecimal;
import java.math.RoundingMode;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04112_ajV;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;

public class C04457_apw
extends C04112_ajV {
    public C04457_apw() {
        super("SkyblockAddonsDefencePercentageBar", C04114_ajX.TEXT);
        this.defaultBox.setPosition(C05521_l.BOTTOM_RIGHT, 0.4087f, 0.6755f);
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        return c04083_ait.showDefencePercentage.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showDefencePercentage.setValue(false);
        super.setDisabled();
    }

    @Override
    protected String aHJ() {
        double d2 = C04083_ait.bhf.aEA();
        double d3 = d2 / 100.0 / (d2 / 100.0 + 1.0) * 100.0;
        BigDecimal bigDecimal = new BigDecimal(d3).setScale(1, RoundingMode.HALF_UP);
        return bigDecimal + "%";
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        return c04083_ait.defencePercentageBarColor;
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Defence Percentage", new Object[0]);
    }
}

