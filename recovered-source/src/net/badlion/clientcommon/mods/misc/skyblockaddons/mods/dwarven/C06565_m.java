/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06565_m
extends C04084_aiu {
    private static final C02474_WK bRG = C05125_db.jd.n("skyblockaddons", "icons/fallenstar.png");
    private static final int[] bRH = new int[]{7, 14, 21, 28};
    private static final int bRI = 0;
    private static final int bRJ = 6;
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private transient String text = "";

    public C06565_m() {
        super("FallenStarTimer", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_CENTER, 0.9f, 0.2f, 130.0f, 30.0f, 1920, 1080));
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
            int n = (int)(this.aYd() / 60000L);
            this.text = n == 0 ? C01883_LC.b("Now", new Object[0]) : (n == 1 ? C01883_LC.b("1 min", new Object[0]) : C01883_LC.b("{0} mins", n));
        }
        if (!(event instanceof C05206_fC)) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.aDZ();
        this.a(bRG, 0, 0, 28, 28, 1.0);
        this.b(20, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.stringRenderId, this.text, 1.0f, c04083_ait.showFallenStarTimerColor));
        this.aEa();
        super.onEvent(event);
    }

    private long aYd() {
        long l = C04569_asB.baU();
        int n = C04569_asB.baV() - C04569_asB.baX();
        long l2 = Long.MAX_VALUE;
        long l3 = System.currentTimeMillis();
        for (int i = 0; i <= 1; ++i) {
            for (int j = 0; j <= 1; ++j) {
                for (int n2 : bRH) {
                    long l4;
                    long l5 = C04569_asB.a(l + (long)i, n + j * 31 + n2, 0L, 0L);
                    if (l5 >= l2 || l3 >= (l4 = C04569_asB.a(l + (long)i, n + n2, 6L, 0L))) continue;
                    if (l3 >= l5) {
                        return 0L;
                    }
                    l2 = l5;
                }
            }
        }
        return l2 - l3;
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Fallen Star Cult Meeting Timer", new Object[0]);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showFallenStarTimer.isTrue() && (C04617_asx.isOnSkyblock() || c04083_ait.showFallenStarTimerInOtherGames.isTrue());
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!C04617_asx.isOnSkyblock()) {
            c04083_ait.showFallenStarTimerInOtherGames.setValue(false);
        } else {
            c04083_ait.showFallenStarTimer.setValue(false);
        }
        super.setDisabled();
    }
}

