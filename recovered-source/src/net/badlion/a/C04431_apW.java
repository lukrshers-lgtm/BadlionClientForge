/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02599_Yd;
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

public class C04431_apW
extends C04084_aiu {
    private static final int bMT = -765;
    private static final int bMU = -1085;
    private static final int bMV = 29;
    private static final int bMW = -415;
    private transient C04083_ait bGg;

    public C04431_apW() {
        super("Crimson Isle Map", "", true, new C02618_Yw[0]);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 370.0f, 320.0f, 1920, 1080));
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        this.bGg = this.getActiveModProfile().getSkyblockAddons();
        this.setDynamicallyEnabled();
        super.init();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = this.getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.isEnabled()) {
            return false;
        }
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        return c04617_asx != null && c04617_asx.isInNether() && this.bGg.enableCrimsonIsleMap.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableCrimsonIsleMap.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Crimson Isle Map", new Object[0]);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled() && !C05125_db.minecraft.getGameSettings().agV().ahX()) {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ == null) {
                return;
            }
            C02599_Yd c02599_Yd = c02374_UQ.kA();
            if (c02599_Yd != null) {
                float f2;
                float f3;
                boolean bl = C05125_db.getInstance().fD().isOpen();
                if (bl) {
                    f3 = 0.5f;
                    f2 = 0.5f;
                } else {
                    f3 = (float)c02374_UQ.lO();
                    f2 = (float)c02374_UQ.lQ();
                    f3 = C02524_XH.v(f3, -765.0f, 29.0f);
                    f2 = C02524_XH.v(f2, -1085.0f, -415.0f);
                    f3 = (f3 - -765.0f) / 794.0f;
                    f2 = (f2 - -1085.0f) / 670.0f;
                }
                this.aDZ();
                C05125_db.iW.aea();
                int n = 567;
                int n2 = 481;
                f3 *= (float)n;
                f2 *= (float)n2;
                if (C05125_db.jl.c(C05272_gP.yj)) {
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    C05125_db.iW.r(0.65f, 0.65f, 0.0f);
                    C05265_gI.b(0.0f, 0.0f, 0.0f, 0.0f, (float)n, (float)n2);
                }
                if (C05125_db.jl.c(C05272_gP.xT)) {
                    C06910_W.a(this.bGg.crimsonMapMarkerColor.Ay());
                    double d2 = this.bGg.crimsonMapMarkerScale.getValue();
                    C05125_db.iW.aet();
                    C05125_db.iW.s(f3, f2, 0.0f);
                    C05125_db.iW.y(d2, d2, 0.0);
                    C05125_db.iW.A(C05125_db.minecraft.Vk().WK() + 180.0f, 0.0f, 0.0f, 1.0f);
                    C05265_gI.b(-7.5f, -10.5f, 0.0f, 0.0f, 15.0f, 21.0f);
                    C05125_db.iW.aeu();
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                }
                C05125_db.iW.aeb();
                this.aEa();
            }
        }
    }
}

