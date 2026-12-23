/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05161_eK;
import net.badlion.a.C05171_eU;
import net.badlion.a.C05223_fT;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C06582_n
extends C02615_Yt {
    private static final int bGD = 1;
    private transient int adj = 0;
    private transient boolean bGE = false;

    public C06582_n() {
        super("Disable Enderman Teleport", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableDisableEndermanTeleportation.isTrue();
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.ATTACK_ENTITY);
        this.registerEvent(C06391_a.ENDERMAN_TELEPORT);
    }

    @Override
    public void onEvent(Event event) {
        C02367_UJ c02367_UJ;
        if (event instanceof C05161_eK && (c02367_UJ = ((C05161_eK)event).kw()).Xo() && !c02367_UJ.isDead()) {
            this.bGE = true;
        }
        if (event instanceof C05223_fT && this.bGE && this.adj++ > 1) {
            this.adj = 0;
            this.bGE = false;
        }
        if (event instanceof C05171_eU && this.bGE) {
            event.setCancelled(true);
        }
    }
}

