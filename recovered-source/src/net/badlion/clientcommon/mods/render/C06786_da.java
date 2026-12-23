/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05212_fI;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07027_cb;

public class C06786_da
extends C02615_Yt {
    public static boolean ceM = false;
    private static C02474_WK ceN = C05125_db.jd.dY("blc/textures/mod/credits/sponsored_icon.png");

    public C06786_da() {
        super(C01883_LC.cW("SponsoredByBLC"), "", false, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME);
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && ceM) {
            float f2 = C07027_cb.bCU();
            C05125_db.iW.aet();
            C05125_db.iW.y(1.0 / (double)f2, 1.0 / (double)f2, 1.0);
            C05125_db.jl.a(ceN);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            int n = 125;
            int n2 = 111;
            C05125_db.iY.b(Math.max(0, C05125_db.minecraft.UI() - n - 6), Math.max(0, C05125_db.minecraft.UJ() - n2 + 4), 112.0f, 0.0f, n, n2, n + 112, n2);
            C05125_db.iW.aeu();
        }
        if (event instanceof C05212_fI) {
            ceM = false;
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        return false;
    }

    @Override
    public void setEnabled(boolean bl) {
    }
}

