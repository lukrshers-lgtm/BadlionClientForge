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

public class C04412_apD
extends C04112_ajV {
    public C04412_apD() {
        super("SkyblockAddonsManaTextBar", C04114_ajX.TEXT);
        this.defaultBox.setPosition(C05521_l.BOTTOM_RIGHT, 0.1944f, 0.7345f);
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        return c04083_ait.showManaText.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showManaText.setValue(false);
        super.setDisabled();
    }

    @Override
    protected String aHJ() {
        return C04083_ait.bhf.aEv() + "/" + C04083_ait.bhf.aEw();
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        return c04083_ait.manaTextBarColor;
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Mana Bar", new Object[0]);
    }
}

