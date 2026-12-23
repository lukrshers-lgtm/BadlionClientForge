/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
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
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06459_m;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06487_C
extends C04084_aiu {
    private static final C02474_WK bHG = C05125_db.jd.n("skyblockaddons", "icons/irongolem.png");
    private static final C02474_WK bHH = C05125_db.jd.n("skyblockaddons", "icons/endermangroup.png");
    private final transient MutableInt[] bFZ = new MutableInt[]{new MutableInt(-1), new MutableInt(-1)};

    public C06487_C() {
        super("EndstoneProtectorDisplay", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 171.0f, 32.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            if (!(C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInEnd() && C04083_ait.bhv.aES() != null || bl)) {
                return;
            }
            this.aDZ();
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            C06459_m.N07918_a n07918_a = C04083_ait.bhv.aES();
            if (bl && n07918_a == null) {
                n07918_a = C06459_m.N07918_a.STAGE_3;
            }
            int n = Math.min(n07918_a.ordinal(), 5);
            String string = String.format(Locale.ROOT, "Stage %s", n);
            int n2 = 20 + this.cq(string) + 2;
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.jl.a(bHG);
            C05125_db.iY.b(0, 0, 0.0f, 16.0f, 16, 16, 16.0f, 16.0f);
            C05125_db.jl.a(bHH);
            C05125_db.iY.b(n2, 0, 0.0f, 16.0f, 16, 16, 16.0f, 16.0f);
            C06920_aF.glPopMatrix();
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            this.b(18, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.bFZ[0], string, 1.0f, c04083_ait.endstoneProtectorDisplayColor));
            String string2 = String.valueOf(C04083_ait.bhv.aET());
            this.b(n2 + 16 + 2, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.bFZ[1], string2, 1.0f, c04083_ait.endstoneProtectorDisplayColor));
            this.aEa();
        }
        super.onEvent(event);
    }

    private int cq(String string) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.fancyFont.isTrue()) {
            float f2 = 2.0f * (float)this.getScaleY();
            return (int)(C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, string) / f2);
        }
        return C05125_db.minecraft.UP().cq(string);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showEndstoneProtectorDisplay.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showEndstoneProtectorDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Endstone Protector Display", new Object[0]);
    }
}

