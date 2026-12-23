/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05221_fR;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06520_aH
extends C04084_aiu {
    private static final List<String> bLX = Arrays.asList("NECRON_BLADE", "HYPERION", "ASTRAEA", "VALKYRIE", "SCYLLA");
    private static final C02474_WK bJe = C05125_db.jd.n("skyblockaddons", "icons/wither.png");
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private transient boolean bLY = false;

    public C06520_aH() {
        super("WitherImpactTimer", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_CENTER, 0.259375f, 0.2979351f, 147.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.SOUND_EVENT);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onEvent(Event event) {
        Object object;
        Object object2;
        if (event instanceof C05206_fC && ((C02615_Yt)(object2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons())).isEnabled() && ((C04083_ait)object2).showWitherImpactTimer.isTrue() && this.bLY) {
            void var6_14;
            boolean bl = C05125_db.getInstance().fD().isOpen();
            long l = C04083_ait.bhp.gF("WITHER_IMPACT");
            String object3 = "";
            if (bl) {
                l = 2000L;
            }
            if (l != 0L) {
                String string;
                double d2 = (double)l / 1000.0;
                String string2 = ((C04083_ait)object2).witherImpact1Dp.isTrue() ? String.format(Locale.ROOT, "%.1f", d2) : String.format(Locale.ROOT, "%d", (int)d2 + 1);
                switch (((C04083_ait)object2).witherImpactDisplayMode) {
                    case FULL: {
                        string = " second";
                        break;
                    }
                    case REDUCED: {
                        string = " s";
                        break;
                    }
                    case TINY: {
                        string = "s";
                        break;
                    }
                    default: {
                        string = "";
                    }
                }
                object = l < 1000L ? C02489_WZ.GOLD : C02489_WZ.RED;
                String string3 = object + string2 + string;
            } else {
                if (((C04083_ait)object2).witherImpactHideWhenReady.isTrue()) {
                    return;
                }
                switch (((C04083_ait)object2).witherImpactDisplayMode) {
                    case FULL: {
                        String string = (Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Ready", new Object[0]);
                        break;
                    }
                    case REDUCED: {
                        if (((C04083_ait)object2).witherImpact1Dp.isTrue()) {
                            String string = (Object)((Object)C02489_WZ.GREEN) + "0.0 s";
                            break;
                        }
                        String string = (Object)((Object)C02489_WZ.GREEN) + "0 s";
                        break;
                    }
                    case TINY: {
                        if (((C04083_ait)object2).witherImpact1Dp.isTrue()) {
                            String string = (Object)((Object)C02489_WZ.GREEN) + "0.0s";
                            break;
                        }
                        String string = (Object)((Object)C02489_WZ.GREEN) + "0s";
                    }
                }
            }
            this.aDZ();
            if (((C04083_ait)object2).witherImpactDisplayMode != N08004_a.TINY) {
                C06920_aF.glPushMatrix();
                C06920_aF.glScalef(2.0f, 2.0f, 1.0f);
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                C05125_db.iW.aea();
                C05125_db.jl.a(bJe);
                C05125_db.iY.b(0, 0, 16.0f, 0.0f, 16, 16, 16.0f, 16.0f);
                C06920_aF.glPopMatrix();
            }
            this.b(18, 0, ((C04083_ait)object2).fancyFont.isTrue(), new C07042_cq(this.stringRenderId, (String)var6_14, 1.0f));
            this.aEa();
        }
        if (event instanceof C05223_fT && ((C02615_Yt)(object2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons())).isEnabled() && ((C04083_ait)object2).showWitherImpactTimer.isTrue()) {
            this.bLY = false;
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ != null) {
                C02446_Vj c02446_Vj = c02374_UQ.YN();
                for (C02444_Vh c02444_Vh : c02446_Vj.getContents()) {
                    if (c02444_Vh == null || (object = C04569_asB.ad(c02444_Vh)) == null || !bLX.contains(object)) continue;
                    this.bLY = true;
                    break;
                }
            }
        }
        if (event instanceof C05221_fR && (((C05221_fR)(object2 = (C05221_fR)event)).lM().equals("mob.zombie.remedy") || ((C05221_fR)object2).lM().equals("entity.zombie_villager.cure")) && C02524_XH.F(((C05221_fR)object2).lS(), 0.698, 0.01) && ((C05221_fR)object2).lR() == 1.0f) {
            C04083_ait.bhp.y("WITHER_IMPACT", 5);
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && C04617_asx.isOnSkyblock() && c04083_ait.showWitherImpactTimer.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showWitherImpactTimer.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Wither Impact Timer", new Object[0]);
    }

    public static enum N08004_a {
        FULL,
        REDUCED,
        TINY;

    }
}

