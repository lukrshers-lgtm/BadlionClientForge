/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C04238_alp;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C03686_abT
extends C02615_Yt {
    private static long aVk;
    @C02746_aBQ
    private final MutableDouble timeMultiplier = new MutableDouble(1.0);
    @C02746_aBQ
    private final MutableBoolean timeFrozen = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableDouble time = new MutableDouble(0.0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    private N04769_a overWorldSkyType = N04769_a.REGULAR;
    private transient N04770_b aVl = N04770_b.ALWAYS_DAY;
    private transient long aVm = 0L;

    public C03686_abT() {
        super(C01883_LC.cW("Time Changer"), C01883_LC.cW("Change the time of the day or speed of day cycle"), false, C02618_Yw.VISUAL);
        this.iconDimension = new C06935_aU(90, 90);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931120-TimeChanger-Mod");
    }

    public boolean ash() {
        return this.timeFrozen.booleanValue();
    }

    public N04769_a asi() {
        return this.overWorldSkyType;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.TICK_EVENT);
        super.init();
        if (this.time.getValue() > 22700.0) {
            this.time.setValue(22700.0 - this.time.getValue());
        }
    }

    @Override
    public void reset() {
        this.timeMultiplier.setValue(1.0);
        this.timeFrozen.setValue(false);
        this.time.setValue(0.0);
        this.overWorldSkyType = N04769_a.REGULAR;
        this.aVl = N04770_b.ALWAYS_DAY;
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f3) {
        C02585_YP c02585_YP = new C02585_YP(this, f3);
        c02585_YP.fg(C01883_LC.b("Settings", new Object[0])).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("General", new Object[0]), (MutableBoolean)null, null).b(new C02584_YO[]{new C02654_Zf<N04769_a>(C01883_LC.b("Overworld Sky Type", new Object[0]), this.overWorldSkyType, N04769_a.values(), n04769_a -> {
            this.overWorldSkyType = n04769_a;
            this.refreshSettingsPage();
        })}).b(this.timeFrozen.isFalse() && this.overWorldSkyType == N04769_a.REGULAR, new C02661_Zm(C01883_LC.b("Time Speed", new Object[0]), this.timeMultiplier, 0.0f, 20.0f, 0.1f))}).a(this.overWorldSkyType == N04769_a.REGULAR, new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Freeze Time", new Object[0]), this.timeFrozen, this.refreshSettingsPageCallback()), "timechanger_freezetime", this::refreshSettingsPage).b(this.timeFrozen.isTrue(), new C02654_Zf<N04770_b>(C01883_LC.b("Time Preset", new Object[0]), this.aVl, N04770_b.values(), n04770_b -> {
            this.time.setValue((double)n04770_b.getTime());
            this.aVl = n04770_b;
            this.refreshSettingsPage();
        }), new C02661_Zm(C01883_LC.b("Day", new Object[0]), (c01764_Iq, f2) -> {
            if (!this.isEnabled()) {
                return;
            }
            this.time.setValue((double)f2);
            this.aVm = (long)f2;
            C05125_db.minecraft.kA().r((long)f2);
        }, this.time.floatValue(), -1300.0f, 22700.0f, 10.0f)));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && event instanceof C05223_fT && !this.gameInstance.Vt()) {
            C02599_Yd c02599_Yd;
            if (!this.timeFrozen.booleanValue() && (c02599_Yd = C05125_db.minecraft.kA()) != null) {
                this.aVm = (long)((double)this.aVm + this.timeMultiplier.doubleValue());
                c02599_Yd.r(this.aVm);
            }
            this.aVl = this.ei((int)this.time.getValue().doubleValue());
        }
        super.onEvent(event);
    }

    public long a(long l, long l2) {
        if (this.timeFrozen.booleanValue()) {
            return this.time.getValue().longValue();
        }
        return l2;
    }

    private N04770_b ei(int n) {
        int n2 = Math.abs(N04770_b.ALWAYS_DAY.time - n);
        N04770_b n04770_b = N04770_b.ALWAYS_DAY;
        for (N04770_b n04770_b2 : N04770_b.values()) {
            int n3 = Math.abs(n04770_b2.time - n);
            if (n3 >= n2) continue;
            n04770_b = n04770_b2;
            n2 = n3;
        }
        return n04770_b;
    }

    public static void s(long l) {
        aVk = l;
    }

    public static long asj() {
        return aVk;
    }

    public static enum N04769_a {
        REGULAR(C01883_LC.cW("Default")),
        NETHER(C01883_LC.cW("Nether")),
        END(C01883_LC.cW("The End"));

        private final String niceName;

        private N04769_a(String string2) {
            this.niceName = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }
    }

    private static enum N04770_b {
        ALWAYS_DAY(0, C01883_LC.cW("Always Day")),
        ALWAYS_NIGHT(15000, C01883_LC.cW("Always Night")),
        ALWAYS_MIDNIGHT(18000, C01883_LC.cW("Always Midnight")),
        ALWAYS_SUNSET(13150, C01883_LC.cW("Always Sunset"));

        private final int time;
        private final String niceName;

        private N04770_b(int n2, String string2) {
            this.time = n2;
            this.niceName = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }

        public int getTime() {
            return this.time;
        }
    }
}

