/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.UUID;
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
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06551_d
extends C04084_aiu {
    private static final C02474_WK bFW = C05125_db.jd.n("skyblockaddons", "icons/zealotspereye.png");
    private static final C02474_WK bFX = C05125_db.jd.n("skyblockaddons", "icons/slash.png");
    private final transient MutableInt stringRenderId = new MutableInt(-1);

    public C06551_d() {
        super("AverageZealotsPerEyeCounter", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.3672f, 0.25f, 124.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            this.aDZ();
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            PersistentValuesManager.a a2 = C04083_ait.bhr.aFf();
            boolean bl = C05125_db.getInstance().fD().isOpen();
            UUID uUID = C05125_db.getInstance().getActiveModProfile().getModProfileInfo().anI();
            PersistentValuesManager.b b2 = a2.z(uUID);
            if (b2 == null) {
                if (a2.kills > 0 || a2.totalKills > 0 || a2.summoningEyeCount > 0) {
                    b2 = new PersistentValuesManager.b(a2.kills, a2.totalKills, a2.summoningEyeCount);
                    a2.kills = 0;
                    a2.totalKills = 0;
                    a2.summoningEyeCount = 0;
                } else {
                    b2 = new PersistentValuesManager.b();
                }
                a2.a(b2);
            }
            String string = bl ? "123" : (b2.summoningEyeCount == 0 ? "0" : String.valueOf(Math.round((double)b2.totalKills / (double)b2.summoningEyeCount)));
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.jl.a(bFW);
            C05125_db.iY.b(0, 0, 0.0f, 16.0f, 16, 16, 16.0f, 16.0f);
            C05125_db.jl.a(bFX);
            C05125_db.iY.b(0, 0, 0.0f, 16.0f, 16, 16, 16.0f, 16.0f);
            C06920_aF.glPopMatrix();
            this.b(18, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.stringRenderId, string, 1.0f, c04083_ait.showAverageZealotsPerEyeColor));
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showShowAverageZealotsPerEye.isTrue() && C04617_asx.isOnSkyblock() && C04617_asx.getCurrentLocation() != null && (c04083_ait.zealotCounterEndOnly.getValue() == false || C04617_asx.getCurrentLocation().isInEnd());
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showShowAverageZealotsPerEye.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Zealot Counter - Show Average Zealots Per Eye", new Object[0]);
    }
}

