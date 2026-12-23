/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04472_aqK
extends C04084_aiu {
    private final transient MutableInt stringRenderId = new MutableInt(-1);

    public C04472_aqK() {
        super("DungeonRoomName", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.6594f, 0.375f, 160.0f, 18.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Dungeon Room Name", new Object[0]);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showDungeonRoomName.isTrue() && C04617_asx.isInDungeon();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            C04205_alI c04205_alI;
            C04199_alC c04199_alC;
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            String string = "Room Not Found";
            boolean bl = C05125_db.getInstance().fD().isOpen();
            this.aDZ();
            if (!bl && C04083_ait.bhE.aJB().isPresent() && (c04199_alC = C04083_ait.bhE.aJB().get().aKW()) != null && (c04205_alI = c04199_alC.aLl()) != null) {
                string = c04205_alI.fu(false);
            }
            if (string == null) {
                string = "Looking for room";
            }
            this.b(0, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.stringRenderId, string, 1.0f));
            this.aEa();
        }
    }
}

