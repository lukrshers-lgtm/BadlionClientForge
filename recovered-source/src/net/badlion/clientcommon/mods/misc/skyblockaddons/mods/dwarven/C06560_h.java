/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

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

public class C06560_h
extends C04084_aiu {
    private static final int bMT = -237;
    private static final int bMU = -168;
    private static final int bMV = 236;
    private static final int bMW = 286;

    public C06560_h() {
        super("DwarvenMinesMap", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 402.0f, 402.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        C02374_UQ c02374_UQ;
        if (event instanceof C05206_fC && this.isEnabled() && !C05125_db.minecraft.getGameSettings().agV().ahX() && (c02374_UQ = C05125_db.minecraft.UQ()) != null) {
            float f2;
            float f3;
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl = C05125_db.getInstance().fD().isOpen();
            if (bl) {
                f3 = 0.5f;
                f2 = 0.5f;
            } else {
                f3 = (float)c02374_UQ.lO();
                f2 = (float)c02374_UQ.lQ();
                f3 = C02524_XH.v(f3, -237.0f, 236.0f);
                f2 = C02524_XH.v(f2, -168.0f, 286.0f);
                f3 = (f3 - -237.0f) / 473.0f;
                f2 = (f2 - -168.0f) / 454.0f;
            }
            this.aDZ();
            C05125_db.iW.aea();
            int n = 402;
            f3 *= (float)n;
            f2 *= (float)n;
            if (C05125_db.jl.c(C05272_gP.xS)) {
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                C05265_gI.b(0.0f, 0.0f, 0.0f, 0.0f, (float)n, (float)n);
            }
            if (C05125_db.jl.c(C05272_gP.xT)) {
                C06910_W.a(c04083_ait.dwarvenMinesMapColor.Ay());
                C05125_db.iW.aet();
                C05125_db.iW.s(f3, f2, 0.0f);
                C05125_db.iW.A(C05125_db.minecraft.Vk().WK() + 180.0f, 0.0f, 0.0f, 1.0f);
                C05265_gI.b(-7.5f, -10.5f, 0.0f, 0.0f, 15.0f, 21.0f);
                C05125_db.iW.aeu();
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
            C05125_db.iW.aeb();
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showDwarvenMinesMap.isTrue() && C04617_asx.isOnSkyblock() && C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isDwarvenMines() && !C04617_asx.getCurrentLocation().isCrystalHollows();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showDwarvenMinesMap.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Dwarven Mines Map", new Object[0]);
    }
}

