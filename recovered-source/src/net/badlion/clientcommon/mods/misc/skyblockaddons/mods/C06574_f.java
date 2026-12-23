/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02599_Yd;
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
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06574_f
extends C04084_aiu {
    private static final C02444_Vh bGa = C05125_db.minecraft.UX().b(C02449_Vm.WATER_BUCKET);
    private transient long bGb = -1L;
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private transient C02599_Yd aVd;

    public C06574_f() {
        super("BirchParkRainmakerTimer", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_CENTER, 0.05f, 0.07f, 168.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05206_fC) {
            String string;
            C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
            if (this.aVd != c02599_Yd) {
                this.bGb = -1L;
                this.aVd = c02599_Yd;
            }
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl = C05125_db.getInstance().fD().isOpen();
            if (!(C04617_asx.getCurrentLocation() == C04617_asx.BIRCH_PARK && this.bGb != -1L || bl)) {
                return;
            }
            int n = (int)(this.bGb - System.currentTimeMillis()) / 1000;
            if (this.bGb != -1L && n > 0) {
                StringBuilder stringBuilder = new StringBuilder();
                int n2 = n / 3600;
                int n3 = n / 60 % 60;
                int n4 = n % 60;
                if (n2 > 0) {
                    stringBuilder.append(n2).append(":");
                }
                if (n3 < 10 && n2 > 0) {
                    stringBuilder.append("0");
                }
                stringBuilder.append(n3).append(":");
                if (n4 < 10) {
                    stringBuilder.append("0");
                }
                stringBuilder.append(n4);
                string = stringBuilder.toString();
            } else {
                if (!bl) {
                    return;
                }
                string = "1:23";
            }
            this.aDZ();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            this.a(bGa, 0, -1);
            C06920_aF.glPopMatrix();
            this.b(18, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.stringRenderId, string, 1.0f, c04083_ait.birchParkRainmakerTimerColor));
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showBirchParkRainmakerTimer.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showBirchParkRainmakerTimer.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Show Birch Park Rainmaker Timer", new Object[0]);
    }

    public void ac(long l) {
        this.bGb = l;
    }

    public long aTa() {
        return this.bGb;
    }
}

