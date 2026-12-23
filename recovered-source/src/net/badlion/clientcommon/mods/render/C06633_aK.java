/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04238_alp;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.Nullable;

public class C06633_aK
extends C02615_Yt {
    @C02746_aBQ
    private C02797_aCO color = new C02797_aCO(new C06908_U(1.0f, 0.0f, 0.0f, 1.0f));
    @C02746_aBQ
    private C06966_az overrideDensity = new C06966_az(true);
    @C02746_aBQ
    private float density = 0.0f;
    @C02746_aBQ
    @C02754_aBY(bpX="4.3.2")
    private MutableBoolean shouldOverrideVanillaFogValues = new MutableBoolean(false);

    public C06633_aK() {
        super(C01883_LC.cW("Fog Customizer"), C01883_LC.cW("Customize fog color & density"), false, C02618_Yw.VISUAL);
        this.names.add("Fog Color");
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f3) {
        C02585_YP c02585_YP = new C02585_YP(this, f3);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        if (c02608_Ym != null && c02608_Ym.getBetterframesConfig().getNoFog().isTrue() || C05125_db.iV.isPresent() && C05125_db.iV.get().Wh().aim() == 3) {
            this.overrideDensity.a(false, C01883_LC.b("Enable Fog in your video settings for this to work.", new Object[0]));
        } else if (this.overrideDensity.bBv()) {
            this.overrideDensity.Z(null);
        }
        c02587_YR.a((C02584_YO<?, ?>)new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Override Vanilla Density", new Object[0]), this.overrideDensity.getForceReason(), this.overrideDensity, this.refreshSettingsPageCallback()), "fog_customizer_density", this::refreshSettingsPage).b(this.overrideDensity.isTrue(), new C02661_Zm(C01883_LC.b("Density", new Object[0]), (c01764_Iq, f2) -> {
            this.density = f2 / 100.0f;
        }, this.density * 100.0f, 0.0f, 100.0f, 1.0f)));
        c02587_YR.a((C02584_YO<?, ?>)new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.color, false).aoL());
        c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Override Vanilla Fog Values", new Object[0]), C01883_LC.b("Ignore additional vanilla fog calculations like nightvision", new Object[0]), this.shouldOverrideVanillaFogValues));
        return c02585_YP.r(this);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.TICK_EVENT);
    }

    @Override
    public void reset() {
        this.overrideDensity.setTrue();
        this.density = 0.0f;
        this.color.b(new C06908_U(1.0f, 0.0f, 0.0f, 1.0f));
        this.shouldOverrideVanillaFogValues.setValue(false);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05223_fT) {
            this.color.awr();
        }
    }

    public float dq(float f2) {
        if (!this.isEnabled()) {
            return f2;
        }
        return f2 - this.beu() * f2;
    }

    public float dr(float f2) {
        return f2;
    }

    public float ds(float f2) {
        if (!this.isEnabled()) {
            return f2 * 0.05f;
        }
        return (f2 - this.beu() / 2.0f * f2) * 0.05f;
    }

    public float dt(float f2) {
        if (!this.isEnabled()) {
            return f2;
        }
        return f2 - C02524_XH.v(this.beu() / 2.0f, 0.0f, 0.98f) * f2;
    }

    private float beu() {
        return this.overrideDensity.isTrue() ? this.density : 0.0f;
    }

    @Nullable
    public C02797_aCO bev() {
        if (!this.isEnabled()) {
            return null;
        }
        return this.color;
    }

    public boolean bew() {
        return this.isEnabled() && this.shouldOverrideVanillaFogValues.isTrue();
    }

    public static C06633_aK bex() {
        return C05125_db.getInstance().getActiveModProfile().getFogCustomizer();
    }
}

