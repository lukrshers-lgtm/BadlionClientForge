/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04610_asq;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05248_fs;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04546_arf
extends C04084_aiu {
    private final transient MutableInt bIX = new MutableInt(-1);
    private final transient C04708_aui aUG = new C04708_aui(this);
    private final transient C02555_Xm bSb = C06942_ab.mp("Warning! Mouse Lock Active");
    private final transient C02555_Xm bSc = C06942_ab.mp("Mouse Lock Warning Text");
    private transient boolean acx = false;
    private transient boolean bSd = false;

    public C04546_arf() {
        super("SkyblockFarmingMouseLock", "", false, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.5f, 0.5f, 320.0f, 30.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.MOUSE_MOVE_POLL);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event.getEventType() == C06391_a.MOUSE_MOVE_POLL) {
            C05248_fs c05248_fs = (C05248_fs)event;
            if (this.aYp()) {
                if (!this.acx && Math.abs(c05248_fs.li()) <= 1.0 && Math.abs(c05248_fs.lj()) <= 1.0) {
                    this.acx = true;
                }
                if (this.acx) {
                    event.setCancelled(true);
                }
            } else {
                this.acx = false;
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        boolean bl = c04083_ait.mouseLock.isTrue();
        boolean bl2 = c04083_ait.mouseLockScatha.isTrue();
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        boolean bl3 = C05125_db.minecraft.UQ() != null && c04617_asx != null && c04083_ait.isEnabled() && C04617_asx.isOnSkyblock();
        bl3 = bl3 && !this.bSd;
        boolean bl4 = bl3 = bl3 && (bl && c04617_asx == C04617_asx.THE_GARDEN || bl2 && c04617_asx.isInCrystalHollows());
        if (!bl3) {
            this.acx = false;
        }
        return bl3;
    }

    @Override
    protected void eF(boolean bl) {
        C02797_aCO c02797_aCO;
        if ((C05125_db.getInstance().fD().isOpen() || this.aYp()) && (c02797_aCO = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().mouseLockWarningColor).isEnabled()) {
            this.aDZ();
            this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.getGraphicModeSettings().jg());
            this.a(this.bIX, bl ? this.bSc : this.bSb, c02797_aCO);
            this.aEa();
        }
    }

    private boolean aYp() {
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        if (c04617_asx == null) {
            return false;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return false;
        }
        C02444_Vh c02444_Vh = c02374_UQ.YL();
        if (c02444_Vh.isEmpty()) {
            return false;
        }
        C02442_Vf c02442_Vf = c02444_Vh.kC();
        if (c02442_Vf == null) {
            return false;
        }
        if (c04617_asx == C04617_asx.THE_GARDEN && (c02442_Vf.aaj() || c02442_Vf.aag())) {
            return true;
        }
        if (c04617_asx.isInCrystalHollows()) {
            String string = C04610_asq.ad(c02444_Vh);
            if (string != null && string.contains("DRILL")) {
                return true;
            }
            return c02442_Vf.aai();
        }
        return false;
    }

    public void aYq() {
        this.bSd = !this.bSd;
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    public void setDisabled() {
        C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().mouseLock.setFalse();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Mouse Lock", new Object[0]);
    }
}

