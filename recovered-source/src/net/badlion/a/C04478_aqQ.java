/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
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

public class C04478_aqQ
extends C04084_aiu {
    private static final C02474_WK bFW = C05125_db.jd.n("skyblockaddons", "icons/livid.png");
    private final transient MutableInt stringRenderId = new MutableInt(-1);

    public C04478_aqQ() {
        super("LividHealthDisplay", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.3609f, 0.525f, 124.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            C02489_WZ c02489_WZ;
            String string;
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl = C04083_ait.bhE.aII();
            this.aDZ();
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            boolean bl2 = C05125_db.getInstance().fD().isOpen();
            if (bl2) {
                string = "6.2M";
                c02489_WZ = C02489_WZ.GREEN;
            } else if (!bl) {
                string = "Not in boss room";
                c02489_WZ = C02489_WZ.RED;
            } else if (C04083_ait.bhE.aIF() == -1) {
                string = "Not spawned yet";
                c02489_WZ = C02489_WZ.RED;
            } else {
                string = C04083_ait.bhE.aIH() + (Object)((Object)C02489_WZ.RED) + " \u2764";
                c02489_WZ = C02489_WZ.WHITE;
            }
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.jl.a(bFW);
            C05125_db.iY.b(0, 0, 0.0f, 16.0f, 16, 16, 16.0f, 16.0f);
            C06920_aF.glPopMatrix();
            this.b(18, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.stringRenderId, (Object)((Object)c02489_WZ) + string, 1.0f));
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        boolean bl = C04083_ait.bhE.aII();
        return c04083_ait.isEnabled() && c04083_ait.lividHealthDisplay.isTrue() && C04617_asx.isInDungeon() && (!c04083_ait.lividHealthDisplayOnlyInBossRoom.isTrue() || bl);
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.lividHealthDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Livid Health Display", new Object[0]);
    }
}

