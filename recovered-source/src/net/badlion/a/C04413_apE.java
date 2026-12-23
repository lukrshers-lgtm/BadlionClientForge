/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04112_ajV;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C04602_asi;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;

public class C04413_apE
extends C04112_ajV {
    public C04413_apE() {
        super("SkyblockAddonsSkillBar", C04114_ajX.BAR);
        this.defaultBox.setPosition(C05521_l.BOTTOM_RIGHT, 0.4087f, 0.9735f);
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        return c04083_ait.showSkillBar.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showSkillBar.setValue(false);
        super.setDisabled();
    }

    @Override
    protected float getValue() {
        if (!C04083_ait.bhg.bau().isPresent()) {
            return 0.0f;
        }
        C04602_asi.N05844_a n05844_a = C04083_ait.bhg.g(C04083_ait.bhg.bau().get().bav());
        return (float)(n05844_a.baz() / n05844_a.baA());
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        return c04083_ait.skillBarColor;
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Skill Bar", new Object[0]);
    }
}

