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
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C03689_abW;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05246_fq;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C03688_abV
extends C02615_Yt {
    private static final C02797_aCO DEFAULT_COLOR = new C02797_aCO(-1);
    @C02746_aBQ
    private final MutableDouble weatherEnum = new MutableDouble(0.0);
    @C02746_aBQ
    private final MutableDouble strength = new MutableDouble(1.0);
    @C02746_aBQ
    private final MutableDouble lightningFreq = new MutableDouble(1.0);
    @C02746_aBQ
    private final MutableDouble radiusXZ = new MutableDouble(128.0);
    @C02746_aBQ
    private final MutableDouble shiftY = new MutableDouble(0.0);
    @C02746_aBQ
    private final MutableBoolean thunderStorm = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean thunderSound = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    private final C02797_aCO weatherColor = new C02797_aCO();
    private transient N04774_a aVK = N04774_a.CLEAR;

    public C03688_abV() {
        super(C01883_LC.cW("Weather Changer"), C01883_LC.cW("Change the weather"), false, C02618_Yw.VISUAL);
        this.iconDimension = new C06935_aU(128, 128);
        this.forceNoLiteIcon = true;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME);
        this.registerEvent(C06391_a.MOTION_UPDATE);
        super.init();
    }

    @Override
    public void reset() {
        this.aVK = N04774_a.CLEAR;
        this.weatherEnum.setValue(N04774_a.CLEAR.getVal());
        this.weatherColor.setColor(-1);
        this.strength.setValue(1.0);
        this.lightningFreq.setValue(1.0);
        this.radiusXZ.setValue(128.0);
        this.shiftY.setValue(0.0);
        this.thunderStorm.setValue(false);
        this.thunderSound.setValue(true);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Thunderstorm", new Object[0]), this.thunderStorm), new C02657_Zi(C01883_LC.b("Play Thunder Sound", new Object[0]), this.thunderSound), new C02654_Zf<N04774_a>(C01883_LC.b("Weather", new Object[0]), this.aVK, N04774_a.values(), new C03689_abW(this)), new C02661_Zm(C01883_LC.b("Precipitation Strength", new Object[0]), this.strength, 0.0f, 1.0f, 0.1f), new C02661_Zm(C01883_LC.b("Lightning Frequency", new Object[0]), this.lightningFreq, 1.0f, 10.0f, 1.0f), new C02661_Zm(C01883_LC.b("Lighting X/Z Radius", new Object[0]), this.radiusXZ, 0.0f, 512.0f, 1.0f), new C02661_Zm(C01883_LC.b("Lightning Y Offset", new Object[0]), this.shiftY, -64.0f, 64.0f, 2.0f));
        c02585_YP.a(C02580_YK.COLOR).a(new C02584_YO[]{new C02659_Zk(C01883_LC.b("Snow/Rain Color", new Object[0]), this.weatherColor).aoL()});
        return c02585_YP.r(this);
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() || this.asv() && !this.isForceDisabled();
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && event instanceof C05246_fq) {
            for (N04774_a n04774_a : N04774_a.values()) {
                if (this.weatherEnum.getValue() != n04774_a.val) continue;
                this.aVK = n04774_a;
            }
        }
        if (event instanceof C05206_fC) {
            this.weatherColor.awr();
        }
        super.onEvent(event);
    }

    public C02797_aCO asl() {
        return this.isEnabled() && !this.asv() ? this.weatherColor : DEFAULT_COLOR;
    }

    public boolean asm() {
        return this.aso() || this.asp();
    }

    public boolean asn() {
        return this.isEnabled() && (this.aVK == N04774_a.CLEAR || this.asv());
    }

    public boolean aso() {
        return this.isEnabled() && this.aVK == N04774_a.FORCE_RAIN && !this.asv();
    }

    public boolean asp() {
        return this.isEnabled() && this.aVK == N04774_a.FORCE_SNOW && !this.asv();
    }

    public float asq() {
        if (this.aVK == N04774_a.CLEAR || this.asv()) {
            return 0.0f;
        }
        return this.strength.floatValue();
    }

    public boolean asr() {
        return this.isEnabled() && this.thunderStorm.booleanValue() && !this.asv();
    }

    public boolean ass() {
        return this.thunderSound.booleanValue() && !this.asv();
    }

    public float ast() {
        if (this.thunderStorm.booleanValue() && !this.asv()) {
            return this.asu() / 100.0f;
        }
        return 0.0f;
    }

    public float asu() {
        return this.lightningFreq.floatValue() * this.lightningFreq.floatValue();
    }

    private boolean asv() {
        if (!C03210_aKD.bEz()) {
            return false;
        }
        return C05125_db.getInstance().fK().q("ofWeather", true) == false;
    }

    public double[] asw() {
        double[] dArray = new double[]{0.0, 0.0, 0.0};
        dArray[0] = (Math.random() - 0.5) * 2.0 * this.radiusXZ.getValue();
        dArray[2] = (Math.random() - 0.5) * 2.0 * this.radiusXZ.getValue();
        dArray[1] = (Math.random() - 0.5) * 2.0 * this.shiftY.getValue();
        return dArray;
    }

    static /* synthetic */ MutableDouble a(C03688_abV c03688_abV) {
        return c03688_abV.weatherEnum;
    }

    static /* synthetic */ N04774_a a(C03688_abV c03688_abV, N04774_a n04774_a) {
        c03688_abV.aVK = n04774_a;
        return c03688_abV.aVK;
    }

    public static enum N04774_a {
        CLEAR(0.0, C01883_LC.cW("Clear")),
        NATURAL_PRECIPITATION(1.0, C01883_LC.cW("Natural Precipitation")),
        FORCE_RAIN(2.0, C01883_LC.cW("Force Rain")),
        FORCE_SNOW(3.0, C01883_LC.cW("Force Snow"));

        private final double val;
        private final String niceName;

        private N04774_a(double d2, String string2) {
            this.val = d2;
            this.niceName = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }

        public double getVal() {
            return this.val;
        }
    }
}

