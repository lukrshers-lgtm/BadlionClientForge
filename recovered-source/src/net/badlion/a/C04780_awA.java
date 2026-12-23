/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02506_Wq;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04831_awz;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

class C04780_awA {
    private final C04831_awz ckR;
    private final C04708_aui aUG;
    private final MutableInt renderStringId;

    C04780_awA(C04831_awz c04831_awz) {
        this.ckR = c04831_awz;
        this.aUG = new C04708_aui(c04831_awz);
        this.renderStringId = new MutableInt(-1);
        c04831_awz.h(new C04991_b(C05521_l.BOTTOM_CENTER, 0.204f, 0.5f, 161.0f, 22.0f, 1920, 1080));
        c04831_awz.getGraphicModeSettings().jg().setEnabled(false);
    }

    void b(C02585_YP c02585_YP) {
        c02585_YP.fg(C01883_LC.b("Options", new Object[0])).a(new C02654_Zf<N06077_a>(C01883_LC.b("Display", new Object[0]), this.ckR.displayMode, N06077_a.values(), n06077_a -> {
            if (n06077_a != this.ckR.displayMode) {
                double d2 = this.ckR.getScaleX();
                double d3 = this.ckR.getScaleY();
                this.ckR.displayMode = n06077_a;
                this.ckR.h(d2, d3);
            }
        }), new C02657_Zi(C01883_LC.b("Rounded Corners", new Object[0]), this.ckR.getGraphicModeSettings().jo()), new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.ckR.getGraphicModeSettings().jg()).aoM(), new C02668_Zt(C01883_LC.b("Background Border", new Object[0]), this.ckR.getGraphicModeSettings().jh()).aoM());
    }

    void init() {
        this.ckR.textColor.init();
    }

    void reset() {
        this.ckR.displayMode = N06077_a.ICON;
        this.ckR.textColor.setColor(-1);
        this.ckR.textColor.d(C02797_aCO.N03726_a.STATIC);
        this.ckR.getGraphicModeSettings().jg().bBg();
        this.ckR.getGraphicModeSettings().jg().setEnabled(false);
        this.ckR.getGraphicModeSettings().iG().setValue(false);
    }

    void render() {
        this.ckR.getGraphicModeSettings().jg().awr();
        this.ckR.textColor.awr();
        this.ckR.fd(true);
        int n = C05125_db.getInstance().fD().isOpen() ? 20 : (int)C05125_db.minecraft.UQ().Zf();
        if (this.ckR.displayMode == N06077_a.ICON) {
            if (n > 1) {
                int n2 = n / 2;
                int n3 = 8 * n2 + 2;
                if (this.ckR.getGraphicModeSettings().jg().isEnabled()) {
                    float f2 = 0.0f;
                    switch (this.ckR.mz().getQuadrant()) {
                        case TOP_CENTER: 
                        case MIDDLE_CENTER: 
                        case BOTTOM_CENTER: {
                            f2 = -((float)this.ckR.ayh() / 2.0f - (float)n3 / 2.0f);
                            break;
                        }
                        case TOP_RIGHT: 
                        case MIDDLE_RIGHT: 
                        case BOTTOM_RIGHT: {
                            f2 = -(this.ckR.ayh() - n3);
                        }
                    }
                    this.aUG.c(f2, 0.0f, n3, this.ckR.ayg(), this.ckR.getGraphicModeSettings().jg());
                }
                C05125_db.iW.aen();
                C05125_db.iW.aea();
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                if (C05125_db.getInstance().fr().is1_20_2AndUp()) {
                    C02506_Wq c02506_Wq = C05125_db.iY.afs();
                    C02506_Wq c02506_Wq2 = C05125_db.iY.afr();
                    for (int i = 0; i < n2; ++i) {
                        C05125_db.minecraft.UN().q(c02506_Wq.afD());
                        C05125_db.iY.a((double)(8 * i), 1.0, c02506_Wq.x(), c02506_Wq.y(), c02506_Wq.afE(), c02506_Wq.afF(), c02506_Wq.afG(), c02506_Wq.afH());
                        C05125_db.minecraft.UN().q(c02506_Wq2.afD());
                        C05125_db.iY.a((double)(8 * i), 1.0, c02506_Wq2.x(), c02506_Wq2.y(), c02506_Wq2.afE(), c02506_Wq2.afF(), c02506_Wq2.afG(), c02506_Wq2.afH());
                    }
                } else {
                    C05125_db.minecraft.UN().q(C05125_db.iY.afq());
                    for (int i = 0; i < n2; ++i) {
                        C05125_db.iY.c(8 * i, 1, 16.0f, 27.0f, 9, 9, 256.0f, 256.0f);
                        C05125_db.iY.c(8 * i, 1, 52.0f, 27.0f, 9, 9, 256.0f, 256.0f);
                    }
                }
            }
        } else {
            float f3 = 2.0f * (float)this.ckR.getScaleY();
            int n4 = !this.ckR.getGraphicModeSettings().iG().booleanValue() ? (int)((float)C05125_db.minecraft.UP().cq(String.valueOf(n)) * f3) : (int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f * f3, String.valueOf(n));
            if (n4 > this.ckR.ayh()) {
                n4 = this.ckR.ayh();
            }
            this.aUG.c(0.0f, 0.0f, n4, this.ckR.ayg(), this.ckR.getGraphicModeSettings().jg());
            this.ckR.a((int)((double)n4 * this.ckR.getScaleX()), this.ckR.getHeight(), new C07042_cq(this.renderStringId, String.valueOf(n), 0.4f, this.ckR.textColor));
        }
        this.ckR.fe(true);
    }

    static enum N06077_a {
        ICON(82, 11),
        NUMBER(14, 10);

        final C05203_f defaultBox;

        private N06077_a(int n2, int n3) {
            this.defaultBox = new C04991_b(C05521_l.MIDDLE_CENTER, 0.5f, 0.5f, n2, n3, 1920, 1080);
        }
    }
}

