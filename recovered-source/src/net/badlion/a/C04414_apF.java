/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04112_ajV;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C04115_ajY;
import net.badlion.a.C04602_asi;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;

public class C04414_apF
extends C04112_ajV {
    private transient String bMc = "";

    public C04414_apF() {
        super("SkyblockAddonsSkillTextBar", C04114_ajX.TEXT, 300, 16);
        this.defaultBox.setPosition(C05521_l.BOTTOM_RIGHT, 0.2951f, 0.6018f);
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        return c04083_ait.showCollectionProgress.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showCollectionProgress.setValue(false);
        super.setDisabled();
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        return c04083_ait.skillTextBarColor;
    }

    @Override
    protected String aHJ() {
        if (C05125_db.getInstance().fD().isOpen()) {
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            StringBuilder stringBuilder = new StringBuilder();
            if (c04083_ait.showSkillXPGained.isTrue()) {
                stringBuilder.append("+123 ");
            }
            if (c04083_ait.skillPercentageInsteadOfXP.isTrue()) {
                stringBuilder.append("40% ");
            } else {
                stringBuilder.append("(2000/5000) ");
            }
            if (c04083_ait.actionsUntilNextLevel.isTrue()) {
                stringBuilder.append(" - ").append(C01883_LC.b("{0} Left", 3000)).append(" ");
            }
            stringBuilder.setLength(stringBuilder.length() - 1);
            return stringBuilder.toString();
        }
        if (C04083_ait.bhg.bau().isPresent()) {
            C04602_asi.N05845_b n05845_b = C04083_ait.bhg.bau().get();
            if (System.currentTimeMillis() - n05845_b.getTimestamp() < 3000L) {
                return this.bMc;
            }
        }
        return "";
    }

    @Override
    protected void d(C04083_ait c04083_ait) {
        C04115_ajY c04115_ajY = null;
        if (C05125_db.getInstance().fD().isOpen()) {
            c04115_ajY = C04115_ajY.FARMING;
        } else if (C04083_ait.bhg.bau().isPresent() && !this.bMc.isEmpty()) {
            C04602_asi.N05845_b n05845_b = C04083_ait.bhg.bau().get();
            if (System.currentTimeMillis() - n05845_b.getTimestamp() < 3000L) {
                c04115_ajY = n05845_b.bav();
            }
        }
        if (c04115_ajY != null && !c04115_ajY.getItem().isEmpty()) {
            this.a(c04115_ajY.getItem(), 0, -1);
        }
    }

    @Override
    protected float e(C04083_ait c04083_ait) {
        return 20.0f;
    }

    public void iY(String string) {
        this.bMc = string;
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Skill Bar", new Object[0]);
    }
}

