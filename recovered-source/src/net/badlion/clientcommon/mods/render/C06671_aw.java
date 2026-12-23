/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.render;

import java.util.Arrays;
import java.util.Map;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06623_aA;
import net.badlion.clientcommon.mods.render.C06672_ax;
import net.badlion.clientcommon.mods.render.C06674_az;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07027_cb;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@C02754_aBY(bpX="3.6")
public class C06671_aw
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C06671_aw.class);
    public static final C02474_WK cbs = C05125_db.jd.dY("minecraft:blc/damagetint/vignette.png");
    @Deprecated
    private static Clip cbt = null;
    @C02746_aBQ
    private final MutableDouble intensity = new MutableDouble(1.0);
    @C02746_aBQ
    private final MutableDouble threshold = new MutableDouble(30.0);
    @C02746_aBQ
    private final MutableBoolean heartbeat = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableDouble volume = new MutableDouble((double)0.8f);
    private transient boolean cbu;

    public C06671_aw() {
        super(C01883_LC.cW("Damage Tint"), C01883_LC.cW("Tints your screen red when you are low on health"), false, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(96, 96);
        this.names.addAll(Arrays.asList("Low HP Tint", "Health"));
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME_PRE);
        super.init();
    }

    @Override
    public void reset() {
        this.intensity.setValue(1.0);
        this.threshold.setValue(30.0);
        this.heartbeat.setValue(false);
        this.volume.setValue(2.0);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02661_Zm(C01883_LC.b("Health Threshold %", new Object[0]), this.threshold, 1.0f, 100.0f, 1.0f), new C02661_Zm(C01883_LC.b("Intensity", new Object[0]), C01883_LC.b("Intensity of the vignette", new Object[0]), new C06674_az(this), this.intensity.floatValue(), 0.6f, 1.0f, 0.1f));
        c02585_YP.a(C02580_YK.SOUND).a(new C02657_Zi(C01883_LC.b("Heartbeat", new Object[0]), this.heartbeat), new C02661_Zm(C01883_LC.b("Volume", new Object[0]), new C06623_aA(this), this.volume.floatValue(), 0.0f, 1.0f, 0.1f));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        float f2;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || c02374_UQ.YV() && !this.cbu || c02374_UQ.isDead() || c02374_UQ.YW()) {
            return;
        }
        float f3 = c02374_UQ.Xw();
        if (f3 <= (f2 = this.threshold.floatValue() / 100.0f * c02374_UQ.YF()) || this.cbu) {
            double d2 = C07027_cb.bCY();
            double d3 = C07027_cb.bCW();
            C05125_db.iW.adY();
            C05125_db.iW.dM(false);
            C05125_db.iW.aea();
            C05125_db.iW.n(0, 769, 1, 0);
            C05125_db.minecraft.UN().q(cbs);
            C05125_db.iW.color(0.1f, this.intensity.floatValue(), this.intensity.floatValue(), 1.0f);
            C02496_Wg c02496_Wg = C05125_db.ja;
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
            c02496_Wg.A(0.0, d2, -90.0).b(0.0, 1.0).endVertex();
            c02496_Wg.A(d3, d2, -90.0).b(1.0, 1.0).endVertex();
            c02496_Wg.A(d3, 0.0, -90.0).b(1.0, 0.0).endVertex();
            c02496_Wg.A(0.0, 0.0, -90.0).b(0.0, 0.0).endVertex();
            c02496_Wg.RI();
            C05125_db.iW.dM(true);
            C05125_db.iW.adZ();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.n(770, 771, 1, 0);
            if (this.heartbeat.booleanValue() && cbt != null && !cbt.isActive()) {
                FloatControl floatControl = (FloatControl)cbt.getControl(FloatControl.Type.MASTER_GAIN);
                C06671_aw.a(this.volume.floatValue(), floatControl);
                cbt.setFramePosition(0);
                cbt.start();
            }
        }
    }

    private static void beq() {
        cbt.stop();
        cbt.setFramePosition(0);
    }

    private static void a(float f2, FloatControl floatControl) {
        float f3 = f2 <= 0.0f ? floatControl.getMinimum() : Math.max(floatControl.getMinimum(), -20.0f);
        float f4 = floatControl.getMaximum();
        float f5 = (float)((double)f3 + (double)(f4 - f3) * Math.log10(1.0f + 9.0f * f2) / C02524_XH.aPy);
        f5 = C02524_XH.v(f5, f3, f4);
        floatControl.setValue(f5);
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    static /* synthetic */ Clip a(Clip clip) {
        cbt = clip;
        return cbt;
    }

    static /* synthetic */ Clip ber() {
        return cbt;
    }

    static /* synthetic */ void bes() {
        C06671_aw.beq();
    }

    static /* synthetic */ boolean a(C06671_aw c06671_aw, boolean bl) {
        c06671_aw.cbu = bl;
        return c06671_aw.cbu;
    }

    static /* synthetic */ MutableDouble a(C06671_aw c06671_aw) {
        return c06671_aw.intensity;
    }

    static /* synthetic */ void b(float f2, FloatControl floatControl) {
        C06671_aw.a(f2, floatControl);
    }

    static /* synthetic */ MutableDouble b(C06671_aw c06671_aw) {
        return c06671_aw.volume;
    }

    static {
        C05125_db.jp.l(new C06672_ax());
    }
}

