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

public class C04411_apC
extends C04112_ajV {
    public C04411_apC() {
        super("SkyblockAddonsManaBar", C04114_ajX.BAR);
        this.defaultBox.setPosition(C05521_l.BOTTOM_RIGHT, 0.4087f, 0.888f);
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        return c04083_ait.showManaBar.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showManaBar.setValue(false);
        super.setDisabled();
    }

    @Override
    protected float getValue() {
        return (float)C04083_ait.bhf.aEv() / (float)C04083_ait.bhf.aEw();
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        return c04083_ait.manaBarColor;
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Mana Bar", new Object[0]);
    }
}

