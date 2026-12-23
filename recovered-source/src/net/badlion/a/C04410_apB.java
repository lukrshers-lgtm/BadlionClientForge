/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C04417_apI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;

public class C04410_apB
extends C04417_apI {
    public C04410_apB() {
        super("SkyblockAddonsHealthUpdatesBar", C04114_ajX.TEXT);
        this.defaultBox.setPosition(C05521_l.BOTTOM_CENTER, 0.9133f, 0.6755f);
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        return c04083_ait.showHealthUpdates.isTrue() && super.f(c04083_ait);
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showHealthUpdates.setValue(false);
        super.setDisabled();
    }

    @Override
    protected String aHJ() {
        Integer n = this.aEC();
        if (n == null) {
            return "";
        }
        return (n > 0 ? "+" : "-") + Math.abs(n);
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        Integer n = this.aEC();
        if (n == null) {
            return c04083_ait.healthUpdatesBarColor;
        }
        return n > 0 ? C02489_WZ.GREEN : C02489_WZ.RED;
    }

    private Integer aEC() {
        if (C05125_db.getInstance().fD().isOpen()) {
            return -30;
        }
        return C04083_ait.bhf.aEC();
    }
}

