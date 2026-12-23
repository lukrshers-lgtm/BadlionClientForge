/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04268_amS;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;

public class C06508_W
extends C04084_aiu {
    public static final C02797_aCO baU = new C02797_aCO();
    private static final List<C04268_amS> bJc = new ArrayList<C04268_amS>(Arrays.asList(new C04268_amS((Object)((Object)C02489_WZ.DARK_PURPLE) + "Forceful Ember Chestplate", null, 1), new C04268_amS("Boat", null, -1), new C04268_amS((Object)((Object)C02489_WZ.BLUE) + "Aspect of the End", null, 1)));

    public C06508_W() {
        super("ItemPickupLog", C01883_LC.cW("Item Pickup Log"), true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 338.0f, 60.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            Collection<C04268_amS> collection;
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (!c04083_ait.isEnabled() || c04083_ait.itemPickupLog.isFalse() || !C04617_asx.isOnSkyblock()) {
                return;
            }
            Collection<C04268_amS> collection2 = collection = C05125_db.getInstance().fD().isOpen() ? bJc : C04083_ait.bhc.aFV();
            if (collection.isEmpty()) {
                return;
            }
            this.aDZ();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            int n = 0;
            for (C04268_amS c04268_amS : collection) {
                String string = (c04268_amS.aOz() > 0 ? (Object)((Object)C02489_WZ.GREEN) + "+" : (Object)((Object)C02489_WZ.RED) + "-") + " " + Math.abs(c04268_amS.aOz()) + "x " + (Object)((Object)C02489_WZ.RESET) + c04268_amS.getDisplayName();
                this.a(c04268_amS.getRenderStringId(), 1.0f, (float)n, string, c04083_ait.fancyFont.isTrue(), baU);
                n += 10;
            }
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.itemPickupLog.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.itemPickupLog.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.cW("Item Pickup Log");
    }
}

