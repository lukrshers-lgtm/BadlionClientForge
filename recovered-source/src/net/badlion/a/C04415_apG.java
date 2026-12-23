/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04112_ajV;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C04269_amT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04415_apG
extends C04112_ajV {
    private static final C04269_amT[] bMd = new C04269_amT[]{new C04269_amT(C05125_db.minecraft.UX().b(C02449_Vm.DIAMOND_BOOTS)), new C04269_amT(C05125_db.minecraft.UX().b(C02449_Vm.CHAINMAIL_LEGGINGS)), new C04269_amT(C05125_db.minecraft.UX().b(C02449_Vm.DIAMOND_CHESTPLATE)), new C04269_amT(C05125_db.minecraft.UX().b(C02449_Vm.LEATHER_HELMET))};
    private final transient MutableInt[] bEK = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

    public C04415_apG() {
        super("SkyblockAddonsSlayerIndicatorBar", C04114_ajX.CUSTOM, 150, 122);
        this.defaultBox.setPosition(C05521_l.BOTTOM_CENTER, 0.0761f, 0.9676f);
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        return c04083_ait.slayerIndicator.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.slayerIndicator.setValue(false);
        super.setDisabled();
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        return C02489_WZ.WHITE;
    }

    @Override
    protected void d(C04083_ait c04083_ait) {
        C04269_amT c04269_amT;
        int n;
        C04269_amT[] c04269_amTArray = C05125_db.getInstance().fD().isOpen() ? bMd : C04083_ait.bhc.aFW();
        C05125_db.iW.aet();
        C05125_db.iW.r(2.0f, 2.0f, 1.0f);
        for (n = 0; n < 4; ++n) {
            c04269_amT = c04269_amTArray[3 - n];
            if (c04269_amT == null) continue;
            this.a(c04269_amT.BB(), 0, -1 + n * 16);
        }
        C05125_db.iW.aeu();
        C06920_aF.glTranslatef(32.0f, 8.0f, 0.0f);
        for (n = 0; n < 4; ++n) {
            c04269_amT = c04269_amTArray[3 - n];
            if (c04269_amT != null) {
                if (c04083_ait.fancyFont.isTrue()) {
                    float f2 = 2.0f * (float)this.getScaleY();
                    C06920_aF.glPushMatrix();
                    C06920_aF.glScaled(1.0 / this.getScaleX(), 1.0 / this.getScaleY(), 1.0);
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 2.0f * f2, -6.0f * f2, 11.0f * f2, c04269_amT.aOB(), c04083_ait.slayerIndicatorBarColor, true);
                    C06920_aF.glPopMatrix();
                } else if (C05125_db.jn.Mm()) {
                    C06920_aF.glPushMatrix(false);
                    C06920_aF.glScalef(2.0f, 2.0f, 1.0f, false);
                    C05125_db.jn.a(this.bEK[n], c04269_amT.aOB(), 1, 0, c04083_ait.slayerIndicatorBarColor, true);
                    C06920_aF.glPopMatrix(false);
                } else {
                    C05125_db.iW.aet();
                    C05125_db.iW.r(2.0f, 2.0f, 1.0f);
                    C05125_db.minecraft.UP().c(c04269_amT.aOB(), 1.0f, 0.0f, c04083_ait.slayerIndicatorBarColor.brd(), true);
                    C05125_db.iW.aeu();
                }
            }
            C06920_aF.glTranslatef(0.0f, 32.0f, 0.0f);
        }
    }

    @Override
    protected float e(C04083_ait c04083_ait) {
        return 150.0f;
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Slayer Armor Progress Indicator", new Object[0]);
    }
}

