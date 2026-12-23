/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01451_Cv;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01855_Kb;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06665_aq;
import net.badlion.clientcommon.mods.render.crosshair.C06775_a;
import net.badlion.clientcommon.mods.render.crosshair.PresetSnapshot;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07028_cc;

public class C01450_Cu
extends C06310_zu<C01450_Cu> {
    private static final C02797_aCO aaV = new C02797_aCO(-10066330);
    private static final C02474_WK aaW = C05125_db.jd.dY("blc/crosshair/crosshair_preview.png");
    private static final C02474_WK aaX = C05125_db.jd.dY("blc/crosshair/crosshair_preview_square.png");
    private final boolean aaY;

    public C01450_Cu(boolean bl, boolean bl2) {
        this.aaY = bl;
        ((C01450_Cu)this.bT("crosshair-preview-element" + (bl ? " crosshair-preview-element-square" : ""))).aH(1);
        if (C05125_db.getInstance().fu().hy() == C01855_Kb.SMALL) {
            this.bT("crosshair-preview-element-small-ui" + (bl ? "-square" : ""));
        }
        if (bl2) {
            this.d(new C06310_zu[]{((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC("crosshair-preview", C05272_gP.vJ).f(new C01451_Cv(this))).bo(true)).aH(2)).y((C06310_zu<?>)((C01730_II)new C01730_II(C01883_LC.b("Save to presets", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.MOUSE_RIGHT)).cF(true))});
        }
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        float f2;
        super.a(c01739_IR);
        C05125_db.iW.aen();
        C06920_aF.glPushMatrix();
        C05125_db.minecraft.UN().q(this.aaY ? aaX : aaW);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iY.a((double)this.x, (double)this.y, 0.0f, 0.0f, this.width, this.height, this.width, this.height);
        C06920_aF.glPopMatrix();
        C05265_gI.c(this.x, this.y, this.width, this.height, 1.0f, aaV);
        C06920_aF.glPushMatrix();
        C06920_aF.glTranslatef(this.x + this.width / 2.0f, this.y + this.height / 2.0f, 0.0f);
        C07028_cc.V((int)Math.ceil(this.x + 1.0f), (int)Math.ceil(this.y + 1.0f), (int)Math.floor(this.width - 2.0f), (int)Math.floor(this.height - 2.0f));
        if (C05125_db.getInstance().fu().hy() == C01855_Kb.SMALL) {
            C06920_aF.glScalef(0.5f, 0.5f, 1.0f);
        }
        C06665_aq c06665_aq = C05125_db.getInstance().getWrapper().getActiveModProfile().getCrosshair();
        if (!this.aaY) {
            float f3 = 0.0f;
            f2 = 0.0f;
            float f4 = 0.0f;
            if (c06665_aq.bee() != null) {
                PresetSnapshot presetSnapshot = c06665_aq.bee().getSnapshot();
                if (presetSnapshot != null) {
                    f3 = presetSnapshot.gap;
                    f2 = presetSnapshot.width;
                    f4 = presetSnapshot.height;
                }
            } else {
                f3 = c06665_aq.bei();
                f2 = c06665_aq.getWidth();
                f4 = c06665_aq.getHeight();
            }
            if (f3 != 0.0f && f2 >= 10.0f && f4 >= 10.0f) {
                C06920_aF.glScalef(0.5f, 0.5f, 1.0f);
            }
        }
        if (c06665_aq.beg() == C06775_a.PRESET) {
            boolean bl;
            boolean bl2 = bl = c06665_aq.bee() != null && c06665_aq.bee().getSnapshot() == null;
            if (bl) {
                f2 = 1.0f;
                switch (c06665_aq.beh()) {
                    case AUTO: {
                        f2 = C05125_db.minecraft.getGameSettings().ahp();
                        if (f2 != 0.0f) break;
                        f2 = 4.0f;
                        break;
                    }
                    case SMALL: {
                        f2 = 1.5f;
                        break;
                    }
                    case MEDIUM: {
                        f2 = 2.0f;
                        break;
                    }
                    case LARGE: {
                        f2 = 3.0f;
                    }
                }
                f2 += c06665_aq.bej().floatValue() * f2;
                C06920_aF.glScalef(f2, f2, 1.0f);
                C06920_aF.glTranslatef(-8.0f, -8.0f, 0.0f);
            }
            c06665_aq.a(true, false, c06665_aq.bee().getSnapshot());
        } else {
            c06665_aq.gl(true);
        }
        C07028_cc.bCZ();
        C06920_aF.glPopMatrix();
    }
}

