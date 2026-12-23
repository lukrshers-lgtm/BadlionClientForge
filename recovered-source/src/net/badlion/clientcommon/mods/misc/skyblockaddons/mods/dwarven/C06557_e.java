/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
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
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06558_f;
import net.badlion.clientcommon.util.C06910_W;

public class C06557_e
extends C04084_aiu {
    private static final int bMT = 202;
    private static final int bMU = 202;
    private static final int bMV = 621;
    private static final int bMW = 621;
    private transient C04083_ait bGg;

    public C06557_e() {
        super("Crystal Hollows Map", "", true, new C02618_Yw[0]);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 302.0f, 302.0f, 1920, 1080));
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
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        return this.bGg.isEnabled() && this.bGg.showCrystalHollowsMap.isTrue() && c04617_asx != null && c04617_asx.isCrystalHollows();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showCrystalHollowsMap.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Crystal Hollows Map", new Object[0]);
    }

    @Override
    public void onEvent(Event event) {
        float f2;
        float f3;
        if (!(event instanceof C05206_fC) || !this.isEnabled()) {
            return;
        }
        if (C05125_db.minecraft.getGameSettings().agV().ahX()) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C02599_Yd c02599_Yd = c02374_UQ.kA();
        if (c02599_Yd == null) {
            return;
        }
        boolean bl = C05125_db.getInstance().fD().isOpen();
        if (bl) {
            f3 = 0.5f;
            f2 = 0.5f;
        } else {
            f3 = (float)c02374_UQ.lO();
            f2 = (float)c02374_UQ.lQ();
            f3 = (f3 - 202.0f) / 621.0f;
            f2 = (f2 - 202.0f) / 621.0f;
        }
        this.aDZ();
        C05125_db.iW.aea();
        int n = 302;
        f3 *= (float)n;
        f2 *= (float)n;
        if (C05125_db.jl.c(C05272_gP.xU)) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05265_gI.b(0.0f, 0.0f, 0.0f, 0.0f, (float)n, (float)n);
        }
        if (this.bGg.showCrystalHollowsWaypoints.isTrue() && this.bGg.showCrystalHollowsWaypointOnMap.isTrue() && this.bGg.aDh() != null) {
            for (C06558_f.N08057_a n08057_a : this.bGg.aDh().aXP()) {
                if (n08057_a.aXS() == null || n08057_a.aXS().isEmpty() || !C05125_db.jl.lZ(n08057_a.aXS())) continue;
                float f4 = n08057_a.getX();
                float f5 = n08057_a.getZ();
                f4 = (f4 - 202.0f) / 621.0f;
                f5 = (f5 - 202.0f) / 621.0f;
                C05125_db.iW.aet();
                C05125_db.iW.s(f4 *= (float)n, f5 *= (float)n, 0.0f);
                C05265_gI.b(-10.5f, -10.5f, 0.0f, 0.0f, 25.0f, 25.0f);
                C05125_db.iW.aeu();
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
        }
        if (C05125_db.jl.c(C05272_gP.xT)) {
            C06910_W.a(this.bGg.dwarvenMinesMapColor.Ay());
            C05125_db.iW.aet();
            C05125_db.iW.s(f3, f2, 0.0f);
            C05125_db.iW.A(C05125_db.minecraft.Vk().WK() + 180.0f, 0.0f, 0.0f, 1.0f);
            C05265_gI.b(-7.5f, -10.5f, 0.0f, 0.0f, 15.0f, 21.0f);
            C05125_db.iW.aeu();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        C05125_db.iW.aeb();
        this.aEa();
        super.onEvent(event);
    }
}

