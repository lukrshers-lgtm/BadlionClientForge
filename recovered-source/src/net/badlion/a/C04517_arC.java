/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07028_cc;

public class C04517_arC
extends C04084_aiu {
    private static final int bMT = -368;
    private static final int bMU = -400;
    private static final int bMV = 302;
    private static final int bMW = 320;

    public C04517_arC() {
        super("Rift Map", "", true, new C02618_Yw[0]);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 302.0f, 302.0f, 1920, 1080));
        this.setShowInModslist(false);
    }

    @Override
    public void onEvent(Event event) {
        float f2;
        float f3;
        super.onEvent(event);
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (!(event instanceof C05206_fC) || c02374_UQ == null) {
            return;
        }
        boolean bl = C05125_db.getInstance().fD().isOpen();
        if (bl) {
            f3 = 0.5f;
            f2 = 0.5f;
        } else {
            f3 = (float)c02374_UQ.lO();
            f2 = (float)c02374_UQ.lQ();
            f3 = C02524_XH.v(f3, -368.0f, 302.0f);
            f2 = C02524_XH.v(f2, -400.0f, 320.0f);
            f3 = (f3 - -368.0f) / 670.0f;
            f2 = (f2 - -400.0f) / 720.0f;
        }
        int n = 302;
        f3 *= (float)n;
        f2 *= (float)n;
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        this.aDZ();
        C05125_db.iW.aea();
        if (C05125_db.jl.c(C05272_gP.yl)) {
            C07028_cc.V((int)this.box.getX(), (int)this.box.getY(), (int)this.box.getWidth(), (int)this.box.getHeight());
            C05125_db.iW.aet();
            C05125_db.iW.s(f3, f2, 0.0f);
            C05125_db.iW.r(5.0f, 5.0f, 1.0f);
            C05125_db.iW.s(-f3, -f2, 0.0f);
            C05265_gI.b(0.0f, 0.0f, 0.0f, 0.0f, (float)n, (float)n);
            C05125_db.iW.aeu();
            C07028_cc.bCZ();
        }
        if (C05125_db.jl.c(C05272_gP.xT)) {
            C04083_ait c04083_ait = this.getActiveModProfile().getSkyblockAddons();
            C06910_W.a(c04083_ait.riftMapMarkerColor.Ay());
            double d2 = c04083_ait.riftMapMarkerScale.getValue();
            C05125_db.iW.aet();
            C05125_db.iW.s(f3, f2, 0.0f);
            C05125_db.iW.y(d2, d2, 0.0);
            C05125_db.iW.A(C05125_db.minecraft.Vk().WK() + 180.0f, 0.0f, 0.0f, 1.0f);
            C05265_gI.b(-7.0f, -10.5f, 0.0f, 0.0f, 14.0f, 22.0f);
            C05125_db.iW.aeu();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        this.aEa();
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = this.getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showRiftMap.isTrue() && C04617_asx.isInTheRift();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = this.getActiveModProfile().getSkyblockAddons();
        c04083_ait.showRiftMap.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Rift Map", new Object[0]);
    }
}

