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
import net.badlion.a.C02058_OS;
import net.badlion.a.C02063_OX;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C04862_axd;
import net.badlion.a.C04863_axe;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

@C02754_aBY(bpX="3.6")
public class C04861_axc
extends C02615_Yt {
    @C02746_aBQ
    private final MutableBoolean shadowMapping = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean entityShadows = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableDouble shadowMapResolution = new MutableDouble(2.0);
    @C02746_aBQ
    private final MutableDouble shadowMapRenderDistance = new MutableDouble(10.0);
    @C02746_aBQ
    private final MutableBoolean wavingPlants = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableDouble plantSpeed = new MutableDouble(1.0);
    @Deprecated
    @C02746_aBQ
    private final MutableDouble waveStrength = new MutableDouble(1.0);
    @C02746_aBQ
    private final MutableBoolean fancyWater = new MutableBoolean(true);

    public C04861_axc() {
        super(C01883_LC.cW("Shaders"), C01883_LC.cW("BLC Shaders"), false, C02618_Yw.VISUAL);
        this.setSection(C04906_ayU.cov);
    }

    @Override
    public void init() {
        super.init();
        if (C05125_db.jA != null) {
            int n = (int)(1024.0 * this.shadowMapResolution.getValue());
            C05125_db.jA.cq(n);
            C05125_db.jA.m(this.shadowMapRenderDistance.getValue() * 16.0);
        }
        C04861_axc.bkW();
    }

    @Override
    public void reset() {
        this.shadowMapping.setValue(false);
        this.shadowMapResolution.setValue(2.0);
        this.shadowMapRenderDistance.setValue(10.0);
        this.wavingPlants.setValue(true);
        this.plantSpeed.setValue(1.0);
        this.fancyWater.setValue(true);
        if (C05125_db.jw != null) {
            C05125_db.jw.reload();
            C02063_OX.RX();
        }
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Shadows", new Object[0]), this.shadowMapping), new C02657_Zi(C01883_LC.b("Entity Shadows", new Object[0]), this.entityShadows), new C02661_Zm(C01883_LC.b("Shadow Resolution", new Object[0]), this.shadowMapResolution, 0.5f, 8.0f, 0.1f).K(new C04862_axd(this)), new C02661_Zm(C01883_LC.b("Shadow Render Distance", new Object[0]), this.shadowMapRenderDistance, 1.0f, 16.0f, 0.1f).K(new C04863_axe(this)), new C02657_Zi(C01883_LC.b("Waving Plants", new Object[0]), C01883_LC.b("Graphics Setting must be on Fancy or Fabulous for leaves", new Object[0]), this.wavingPlants), new C02661_Zm(C01883_LC.b("Plant Wave Speed", new Object[0]), this.plantSpeed, 1.0f, 10.0f, 0.01f), new C02657_Zi(C01883_LC.b("Water Shading", new Object[0]), this.fancyWater)});
        return c02585_YP.r(this);
    }

    @Override
    public void setEnabled(boolean bl) {
        if (bl && C05125_db.getInstance().fu().hE()) {
            C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("BLC Shaders", new Object[0]), C01883_LC.b("BLC Shaders is currently a beta feature and is actively being worked on. New features will be added regularly.", new Object[0]), C01883_LC.b("Ok", new Object[0]), null, null), true);
            C05125_db.getInstance().fu().z(false);
        }
        if (bl) {
            C04861_axc.bkW();
        }
        super.setEnabled(bl);
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && C02058_OS.aEC != null;
    }

    public boolean bkR() {
        return this.shadowMapping.getValue();
    }

    public double bkS() {
        return this.shadowMapRenderDistance.getValue();
    }

    public boolean ahP() {
        return this.entityShadows.booleanValue();
    }

    public boolean bkT() {
        return this.wavingPlants.booleanValue();
    }

    public boolean bkU() {
        return this.fancyWater.booleanValue();
    }

    public float bkV() {
        return this.plantSpeed.floatValue();
    }

    private static void bkW() {
        C06966_az c06966_az = C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getExperimentalWorldOptimizations();
        if (c06966_az.isTrue()) {
            c06966_az.setFalse();
            C05125_db.jr.onSettingsChanged();
            C05125_db.minecraft.Vh();
        }
    }
}

