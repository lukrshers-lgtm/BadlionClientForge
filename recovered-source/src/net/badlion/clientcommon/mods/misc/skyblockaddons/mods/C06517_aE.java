/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06437_I;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06517_aE
extends C04084_aiu {
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private transient C06437_I.N07874_c bLP = null;

    public C06517_aE() {
        super("VoidgloomNukeTimer", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 0.23125f, 0.020648967f, 146.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        C04083_ait c04083_ait;
        if (event instanceof C05206_fC && (c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled() && c04083_ait.voidgloomBeaconTimer.isTrue()) {
            this.aDZ();
            if (this.bLP == null) {
                object = (Object)((Object)C02489_WZ.RED) + C01883_LC.b("No Beacon", new Object[0]);
            } else {
                long l = 5000L - (System.currentTimeMillis() - this.bLP.aHc());
                if (l > 0L) {
                    long l2 = l / 10L % 100L;
                    object = (Object)((Object)C02489_WZ.RED) + l / 1000L + "." + (l2 < 10L ? "0" : "") + l2;
                } else {
                    this.bLP = null;
                    object = (Object)((Object)C02489_WZ.RED) + C01883_LC.b("No Beacon", new Object[0]);
                }
            }
            this.a(0, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.stringRenderId, (String)object, 1.0f));
            this.aEa();
        }
        if (event instanceof C05223_fT && (c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled() && c04083_ait.voidgloomBeaconTimer.isTrue()) {
            object = C05125_db.minecraft.UQ();
            this.bLP = object != null ? C04083_ait.bhG.I(object.lO(), object.lP(), object.lQ()) : null;
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showVoidgloomInfo.isTrue() && C04617_asx.isOnSkyblock() && C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInEnd();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showVoidgloomInfo.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Voidgloom Info", new Object[0]);
    }
}

