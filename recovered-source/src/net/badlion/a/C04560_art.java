/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;

public class C04560_art
extends C02615_Yt {
    private static C02554_Xl bSW;
    private transient int adj = 0;
    private transient Map<Integer, N05780_a> bSX = new HashMap<Integer, N05780_a>();
    private transient Queue<Long> bSY = new LinkedList<Long>();

    public C04560_art() {
        super("Dropship Alert", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05223_fT) {
            ++this.adj;
            if (this.adj >= 200) {
                this.adj = 0;
                this.aZj();
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Integer, N05780_a> entry : this.bSX.entrySet()) {
                if (!entry.getValue().a(this)) continue;
                arrayList.add(entry.getKey());
            }
            for (Map.Entry<Integer, N05780_a> entry : arrayList) {
                this.bSX.remove(entry);
            }
            Long l = this.bSY.peek();
            if (l != null) {
                if (System.currentTimeMillis() > l) {
                    this.bSY.remove();
                } else {
                    long l2 = (l - System.currentTimeMillis()) / 1000L;
                    C04083_ait.bhb.a(C06479_u.N07949_b.DROPSHIP_ALERT, System.currentTimeMillis());
                    C04083_ait.bhb.gV(C02489_WZ.GOLD.toString() + l2 + "s");
                }
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showKuudraDropshipAlert.isTrue() && C04617_asx.isOnSkyblock() && C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation() == C04617_asx.KUUDRAS_HOLLOW;
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showKuudraDropshipAlert.setValue(false);
        super.setDisabled();
    }

    private void aZj() {
        if (C05125_db.minecraft.kA() == null) {
            return;
        }
        List<C02367_UJ> list = C05125_db.minecraft.kA().getEntities();
        for (C02367_UJ c02367_UJ : list) {
            if (!c02367_UJ.Xu() || this.bSX.get(c02367_UJ.WC()) != null) continue;
            this.bSX.put(c02367_UJ.WC(), new N05780_a(c02367_UJ.WC()));
        }
    }

    public void aZk() {
        this.bSY.add(System.currentTimeMillis() + 6000L);
    }

    private static C02554_Xl aZl() {
        if (bSW == null) {
            bSW = C05125_db.minecraft.Vs().T(-102, 100, -106);
        }
        return bSW;
    }

    private class N05780_a {
        private int boB;
        private N05781_b bSZ;

        N05780_a(int n) {
            this.boB = n;
            this.bSZ = N05781_b.WAITING_FOR_ALERT;
        }

        public boolean a(C04560_art c04560_art) {
            C02367_UJ c02367_UJ = this.kw();
            if (c02367_UJ == null || c02367_UJ.isDead()) {
                return true;
            }
            if (this.bSZ == N05781_b.WAITING_FOR_ALERT && c02367_UJ.a(C04560_art.aZl()) < 900.0) {
                this.bSZ = N05781_b.ALERTED;
                c04560_art.aZk();
            }
            return false;
        }

        private C02367_UJ kw() {
            if (C05125_db.minecraft.kA() == null) {
                return null;
            }
            return C05125_db.minecraft.kA().ea(this.boB);
        }
    }

    private static enum N05781_b {
        WAITING_FOR_ALERT,
        ALERTED;

    }
}

