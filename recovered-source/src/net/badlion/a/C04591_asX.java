/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04585_asR;
import net.badlion.a.C04590_asW;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04591_asX
extends C06681_bF {
    @C02746_aBQ
    private MutableBoolean vanillaStyle = new MutableBoolean(true);
    private final transient C04708_aui aUG;

    public C04591_asX() {
        super("SurvivalInventoryViewer", "", false, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.BOTTOM_RIGHT, 1.0f, 1.0f, 640.0f, 214.0f, 1920, 1080));
        this.aUG = new C04708_aui(this);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void reset() {
        this.vanillaStyle.setTrue();
        super.reset();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        super.onEvent(event);
        if (event instanceof C05206_fC) {
            int n;
            this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
            this.aDZ();
            if (this.vanillaStyle.isTrue()) {
                C05125_db.minecraft.UN().q(C05125_db.jd.dY("textures/gui/container/inventory.png"));
                int n2 = this.ayh();
                n = this.ayg();
                float f2 = 0.02734375f;
                float f3 = 0.32421875f;
                float f4 = 0.66015625f;
                float f5 = 0.53515625f;
                C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
                C05125_db.ja.A(0.0, n, 0.0).b(f2, f5).endVertex();
                C05125_db.ja.A(n2, n, 0.0).b(f4, f5).endVertex();
                C05125_db.ja.A(n2, 0.0, 0.0).b(f4, f3).endVertex();
                C05125_db.ja.A(0.0, 0.0, 0.0).b(f2, f3).endVertex();
                C05125_db.ja.RI();
            }
            C02446_Vj c02446_Vj = C05125_db.minecraft.UQ().YN();
            n = 0;
            int n3 = 0;
            for (int i = 9; i < c02446_Vj.getContents().size(); ++i) {
                C02444_Vh c02444_Vh;
                if (i != 9 && i % 9 == 0) {
                    n = 0;
                    n3 += 71;
                }
                if ((c02444_Vh = c02446_Vj.getContents().get(i)) != null && !c02444_Vh.isEmpty()) {
                    C06920_aF.glPushMatrix();
                    try {
                        C06920_aF.glTranslatef(n + 4, n3 + 4, 10.0f);
                        C06920_aF.glScalef(4.0f, 4.0f, 1.0f);
                        this.e(c02444_Vh, 0, 0);
                        if (c02444_Vh.getStackSize() > 1) {
                            C06920_aF.glTranslatef(0.0f, 0.0f, 10.0f);
                            String string = String.valueOf(c02444_Vh.getStackSize());
                            int n4 = C05125_db.minecraft.UP().cq(string);
                            C05125_db.minecraft.UP().c(string, 17 - n4, 9.0f, -1, true);
                        }
                    }
                    finally {
                        C06920_aF.glPopMatrix();
                    }
                }
                n += 71;
            }
            this.aEa();
        }
    }

    @Override
    public boolean isEnabled() {
        return ((C04585_asR)this.getParentMod()).a(C04590_asW.INVENTORY_VIEWER);
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getSurvival();
    }

    public MutableBoolean bbQ() {
        return this.vanillaStyle;
    }
}

