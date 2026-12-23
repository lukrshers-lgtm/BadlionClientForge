/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04597_asd
extends C04084_aiu {
    private static final long bVP = 1000000L;
    private static final long bVQ = 3850000L;
    private static final long bVR = 15400000L;
    private static final long bVS = 1668571356000L;
    private final transient MutableInt bVT = new MutableInt(-1);
    private final transient MutableInt bVU = new MutableInt(-1);
    private final transient C04708_aui aUG;
    private transient N05837_a bVV = this.bag();
    private transient int adj = 0;

    public C04597_asd() {
        super("DenRainTimer", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_CENTER, 0.05f, 0.07f, 202.0f, 44.0f, 1920, 1080));
        this.aUG = new C04708_aui(this);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05223_fT) {
            ++this.adj;
            if (this.adj > 20) {
                this.adj = 0;
                this.bVV = this.bag();
                if (!C02524_XH.F(this.mz().getWidth() / this.mz().getHeight(), 4.590909004211426, 0.1)) {
                    this.box.setSize(this.box.getWidth(), this.box.getWidth() * 44.0f / 202.0f);
                }
            }
        }
        if (event instanceof C05206_fC) {
            int n;
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (!c04083_ait.showDenRainTimer.isTrue() && !c04083_ait.showDenThunderTimer.isTrue()) {
                return;
            }
            boolean bl = C05125_db.getInstance().fD().isOpen();
            String string = (Object)((Object)C02489_WZ.GOLD) + "Den thunder" + (Object)((Object)C02489_WZ.GRAY) + ": " + this.bVV.bai();
            String string2 = (Object)((Object)C02489_WZ.GOLD) + "Den rain" + (Object)((Object)C02489_WZ.GRAY) + ": " + this.bVV.bah();
            if (bl) {
                string = (Object)((Object)C02489_WZ.GOLD) + "Den thunder" + (Object)((Object)C02489_WZ.GRAY) + ": 4h 32m";
                string2 = (Object)((Object)C02489_WZ.GOLD) + "Den rain" + (Object)((Object)C02489_WZ.GRAY) + ": 29m 51s";
            }
            if (!(!c04083_ait.showDenRainTimerOnlyInDen.isTrue() || C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInSpidersDen() || bl)) {
                return;
            }
            int n2 = 22;
            if (c04083_ait.showDenRainTimer.isTrue() && c04083_ait.showDenThunderTimer.isTrue() || bl) {
                n = Math.max(C05125_db.minecraft.UP().cq(string), C05125_db.minecraft.UP().cq(string2)) + 2;
                n2 = 44;
            } else if (c04083_ait.showDenRainTimer.isTrue()) {
                n = C05125_db.minecraft.UP().cq(string2) + 2;
            } else if (c04083_ait.showDenThunderTimer.isTrue()) {
                n = C05125_db.minecraft.UP().cq(string) + 2;
            } else {
                return;
            }
            n = (int)((double)n * (2.0 * this.getScaleY() / this.getScaleX()));
            this.bn(n, n2);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            if (c04083_ait.showDenRainTimerBackground.isTrue()) {
                this.aUG.c(0.0f, 0.0f, n, n2, this.graphicModeSettings.jg());
            }
            int n3 = -5;
            if (c04083_ait.showDenThunderTimer.isTrue() || bl) {
                this.b(1, n3, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.bVU, string, 1.0f));
                n3 += 10;
            }
            if (c04083_ait.showDenRainTimer.isTrue() || bl) {
                this.b(1, n3, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.bVT, string2, 1.0f));
            }
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && (c04083_ait.showDenRainTimer.isTrue() || c04083_ait.showDenThunderTimer.isTrue()) && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showDenRainTimer.setValue(false);
        c04083_ait.showDenThunderTimer.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Spiders Den", new Object[0]);
    }

    public N05837_a bag() {
        N05837_a n05837_a = new N05837_a();
        long l = (System.currentTimeMillis() - 1668571356000L) % 15400000L;
        long l2 = 15400000L - l;
        long l3 = l2 % 3850000L;
        n05837_a.bVW = l3 < 1000000L;
        n05837_a.bVX = l2 < 1000000L;
        n05837_a.bVY = n05837_a.bVW ? l3 : l3 - 1000000L;
        n05837_a.bVZ = n05837_a.bVX ? l2 : l2 - 1000000L;
        return n05837_a;
    }

    private static String al(long l) {
        if (l < 60000L) {
            return C02489_WZ.WHITE.toString() + l / 1000L + "s";
        }
        if (l < 3600000L) {
            return C02489_WZ.WHITE.toString() + l / 1000L / 60L + "m " + l / 1000L % 60L + "s";
        }
        return C02489_WZ.WHITE.toString() + l / 1000L / 60L / 60L + "h " + l / 1000L / 60L % 60L + "m";
    }

    public static class N05837_a {
        public boolean bVW;
        public boolean bVX;
        public long bVY;
        public long bVZ;

        public String bah() {
            if (this.bVW) {
                return (Object)((Object)C02489_WZ.GREEN) + "NOW! " + (Object)((Object)C02489_WZ.WHITE) + "(Ends in: " + C04597_asd.al(this.bVY) + ")";
            }
            return (Object)((Object)C02489_WZ.WHITE) + C04597_asd.al(this.bVY);
        }

        public String bai() {
            if (this.bVX) {
                return (Object)((Object)C02489_WZ.GREEN) + "NOW! " + (Object)((Object)C02489_WZ.WHITE) + "(Ends in: " + C04597_asd.al(this.bVZ) + ")";
            }
            return (Object)((Object)C02489_WZ.WHITE) + C04597_asd.al(this.bVZ);
        }
    }
}

