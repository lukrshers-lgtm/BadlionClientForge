/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04112_ajV;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;

public class C04458_apx
extends C04112_ajV {
    public C04458_apx() {
        super("SkyblockAddonsDefenceTextBar", C04114_ajX.TEXT);
        this.defaultBox.setPosition(C05521_l.BOTTOM_RIGHT, 0.4087f, 0.7345f);
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        return c04083_ait.showDefenceText.isTrue() && !C04617_asx.isInTheRift();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showDefenceText.setValue(false);
        super.setDisabled();
    }

    @Override
    protected String aHJ() {
        return String.valueOf(C04083_ait.bhf.aEA());
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        return c04083_ait.defenceTextBarColor;
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Defence Number", new Object[0]);
    }
}

