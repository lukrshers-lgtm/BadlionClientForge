/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04559_ars
extends C04084_aiu {
    private final transient MutableInt[] bzH = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

    public C04559_ars() {
        super("JerryBoxTracker", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 0.5f, 0.5f, 250.0f, 90.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        C04083_ait c04083_ait;
        if (event instanceof C05206_fC && (c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled() && c04083_ait.jerrySpawnTracker.isTrue() && C04617_asx.isOnSkyblock() && "Jerry".equals(C04083_ait.bhM.aNi())) {
            this.aDZ();
            PersistentValuesManager.a a2 = C04083_ait.bhr.aFf();
            this.b(0, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.bzH[0], C01883_LC.b("{0}Green Jerry Boxes: {1}", new Object[]{C02489_WZ.GREEN, a2.greenJerryBoxes}), 1.0f, C02797_aCO.afV), new C07042_cq(this.bzH[1], C01883_LC.b("{0}Blue Jerry Boxes: {1}", new Object[]{C02489_WZ.BLUE, a2.blueJerryBoxes}), 1.0f, C02797_aCO.afV), new C07042_cq(this.bzH[2], C01883_LC.b("{0}Purple Jerry Boxes: {1}", new Object[]{C02489_WZ.DARK_PURPLE, a2.purpleJerryBoxes}), 1.0f, C02797_aCO.afV), new C07042_cq(this.bzH[3], C01883_LC.b("{0}Golden Jerry Boxes: {1}", new Object[]{C02489_WZ.GOLD, a2.goldenJerryBoxes}), 1.0f, C02797_aCO.afV));
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.jerrySpawnTracker.isTrue() && C04617_asx.isOnSkyblock() && "Jerry".equals(C04083_ait.bhM.aNi());
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.jerrySpawnTracker.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Jerry Mayor - Jerry Spawn Tracker", new Object[0]);
    }
}

