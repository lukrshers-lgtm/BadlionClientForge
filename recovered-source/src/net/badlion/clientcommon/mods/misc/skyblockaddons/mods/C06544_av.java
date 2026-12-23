/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;

public class C06544_av
extends C04084_aiu {
    private static final C02474_WK ICONS = C05125_db.jd.n("skyblockaddons", "ticker.png");

    public C06544_av() {
        super("TickerChargesDisplay", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.BOTTOM_RIGHT, 0.9f, 0.3f, 84.0f, 18.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            int n;
            boolean bl = C05125_db.getInstance().fD().isOpen();
            int n2 = C04083_ait.bhf.aED();
            int n3 = n = bl ? 3 : n2;
            if (n2 == -1 && !bl) {
                return;
            }
            this.aDZ();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.minecraft.UN().q(ICONS);
            int n4 = bl ? 4 : C04083_ait.bhf.aEE();
            for (int i = 0; i < n4; ++i) {
                if (i < n) {
                    C05125_db.iY.b(i * 11, 0, 0.0f, 0.0f, 9, 9, 18.0f, 9.0f);
                    continue;
                }
                C05125_db.iY.b(i * 11, 0, 9.0f, 0.0f, 9, 9, 18.0f, 9.0f);
            }
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showTickerChargesDisplay.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showTickerChargesDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Show Ticker Charges", new Object[0]);
    }
}

