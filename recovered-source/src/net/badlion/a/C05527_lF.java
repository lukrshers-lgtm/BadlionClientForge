/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05528_lG;
import net.badlion.a.C05529_lH;
import net.badlion.a.C05530_lI;
import net.badlion.a.C05531_lJ;
import net.badlion.a.C05532_lK;
import net.badlion.a.C05534_lM;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05527_lF
extends C06223_yM {
    public C05527_lF() {
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        Object t = ((C06309_zt)new C06309_zt().bT("lite-editing-popup")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("lite-editing-anchor-popup")).d(new C06310_zu[]{new C01729_IH("lite-editing-anchor-popup", (String)null, C01883_LC.b("Mod Snapping", new Object[0])).s(new C05529_lH(this, betterFramesConfig)).f(new C05528_lG(this, betterFramesConfig)), new C01729_IH("lite-editing-anchor-popup", (String)null, C01883_LC.b("Manual Alignment", new Object[0])).s(new C05531_lJ(this, betterFramesConfig)).f(new C05530_lI(this, betterFramesConfig)), new C01729_IH("lite-editing-anchor-popup", (String)null, C01883_LC.b("Reset Mods", new Object[0])).f(new C05532_lK(this)), new C01729_IH("lite-editing-anchor-popup", (String)null, C01883_LC.b("Help", new Object[0])).f(new C05534_lM(this))})});
        this.zy().be(true).bf(true);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        boolean bl = super.p(n, n2, n3);
        if (!bl) {
            this.close();
        }
        return bl;
    }
}

