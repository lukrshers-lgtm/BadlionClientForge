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
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.DwarvenMinesScoreboard;

public class C04459_apy
extends C04112_ajV {
    private transient int bMb;
    private transient int max;

    public C04459_apy() {
        super("Drill Fuel Bar", C04114_ajX.BAR);
        this.defaultBox.setPosition(C05521_l.MIDDLE_RIGHT, 0.4087f, 0.8112f);
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        return c04083_ait.aDc().isEnabled() && c04083_ait.aDc().aXX() == DwarvenMinesScoreboard.DrillDisplayMode.MOVEABLE_BAR;
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.aDc().b(DwarvenMinesScoreboard.DrillDisplayMode.PROGRESS_BAR);
        super.setDisabled();
    }

    @Override
    protected float getValue() {
        return (float)this.bMb / (float)this.max;
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        return C02489_WZ.DARK_GREEN;
    }

    public void gx(int n) {
        this.bMb = n;
    }

    public void gy(int n) {
        this.max = n;
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Drill Fuel Display", new Object[0]);
    }
}

