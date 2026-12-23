/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C04417_apI;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;

public class C04409_apA
extends C04417_apI {
    public C04409_apA() {
        super("SkyblockAddonsHealthTextBar", C04114_ajX.TEXT);
        this.defaultBox.setPosition(C05521_l.BOTTOM_CENTER, 0.9133f, 0.7345f);
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        return c04083_ait.showHealthText.isTrue() && super.f(c04083_ait);
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showHealthText.setValue(false);
        super.setDisabled();
    }

    @Override
    protected String aHJ() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (C04617_asx.isInTheRift()) {
            return (int)c02374_UQ.Xw() + "/" + (int)c02374_UQ.YF();
        }
        int n = C04083_ait.bhf.aEx() + C04083_ait.bhf.aEz();
        return n + "/" + C04083_ait.bhf.aEy();
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        return c04083_ait.healthTextBarColor;
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Health Number", new Object[0]);
    }
}

