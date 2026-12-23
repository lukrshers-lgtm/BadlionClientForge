/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02490_Wa;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04741_avO;
import net.badlion.a.C04742_avP;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05236_fg;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class C04740_avN
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C04740_avN.class);
    @C02746_aBQ
    private final MutableDouble lightSensitivity = new MutableDouble(C05125_db.getInstance().fr().is1_18AndUp() ? 0.0 : 7.0);
    @C02746_aBQ
    private final MutableDouble reach = new MutableDouble(3.0);
    @C02746_aBQ
    private final MutableDouble lineWidth = new MutableDouble(1.0);
    @C02746_aBQ
    private C02797_aCO redColor = new C02797_aCO(-65536);
    @C02746_aBQ
    private C02797_aCO yellowColor = new C02797_aCO(-256);
    @C02746_aBQ
    private final MutableBoolean checkWater = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean checkSkylight = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean checkBiome = new MutableBoolean(false);
    @C02746_aBQ
    private final C02565_Xw.N03455_a renderKey = C02565_Xw.N03455_a.KEY_UNKNOWN;
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    private final C05295_gm renderKeybind = new C05295_gm();
    private final transient AtomicBoolean ciQ = new AtomicBoolean(false);
    private final transient AtomicReference<ArrayList<N06030_b>> ciR = new AtomicReference(new ArrayList());
    private final transient ExecutorService ciS = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Light Overlay").setDaemon(true).build());
    private transient boolean bBk = false;

    public C04740_avN() {
        super(C01883_LC.cW("Light Overlay"), C01883_LC.cW("Display Potential Mob Spawn Positions"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(88, 78);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.HIGHLIGHT_RENDER);
        this.registerEvent(C06391_a.RENDER_GAME);
        this.registerEvent(C06391_a.TICK_EVENT);
        super.init();
    }

    @Override
    public void reset() {
        this.reach.setValue((Number)this.reach);
        this.lightSensitivity.setValue(7.0);
        this.lineWidth.setValue(1.0);
        this.reach.setValue(3.0);
        this.redColor = new C02797_aCO(-65536);
        this.yellowColor = new C02797_aCO(-256);
        this.checkWater.setValue(false);
        this.checkSkylight.setValue(true);
        this.checkBiome.setValue(false);
        this.renderKeybind.reset();
        super.reset();
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.renderKeybind.b(this.renderKey);
            this.migratedKeys = true;
        }
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.cW("Light Overlay"), C01883_LC.cW("Enable Light Overlay"), this.renderKeybind, new C04741_avO(this)));
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        String string = C05125_db.getInstance().fr().is1_18AndUp() ? C01883_LC.b("Since 1.18 mobs only spawn on block light level 0!", new Object[0]) : null;
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Check Water", new Object[0]), this.checkWater), new C02657_Zi(C01883_LC.b("Sky-level Check", new Object[0]), this.checkSkylight), new C02657_Zi(C01883_LC.b("Check Biome", new Object[0]), C01883_LC.b("Only displays the overlay if the biome can spawn hostile mobs.", new Object[0]), this.checkBiome), new C02665_Zq(C01883_LC.b("Render Keybind", new Object[0]), this.renderKeybind), new C02661_Zm(C01883_LC.b("Light Sensitivity", new Object[0]), string, this.lightSensitivity, 0.0f, 12.0f, 1.0f), new C02661_Zm(C01883_LC.b("Cross Thickness", new Object[0]), this.lineWidth, 1.0f, 10.0f, 0.5f), new C02661_Zm(C01883_LC.b("Cross Reach", new Object[0]), this.reach, 1.0f, 10.0f, 1.0f));
        c02585_YP.a(C02580_YK.COLOR).a(new C02659_Zk(C01883_LC.b("Ceiling Cross Color", new Object[0]), this.redColor), new C02659_Zk(C01883_LC.b("Sky Cross Color", new Object[0]), this.yellowColor));
        this.yellowColor.init();
        this.redColor.init();
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled() || !this.bBk) {
            return;
        }
        if (event instanceof C05206_fC) {
            this.redColor.awr();
            this.yellowColor.awr();
        } else if (event instanceof C05223_fT) {
            if (this.ciQ.compareAndSet(false, true)) {
                this.ciS.submit(new C04742_avP(this));
            }
        } else if (event instanceof C05236_fg) {
            this.render();
        }
        super.onEvent(event);
    }

    public void render() {
        C02490_Wa c02490_Wa = C05125_db.jb;
        GL11.glEnable((int)2848);
        c02490_Wa.p(this.lineWidth.doubleValue());
        c02490_Wa.m(1, true);
        for (N06030_b n06030_b : this.ciR.get()) {
            this.a(c02490_Wa, n06030_b.x, n06030_b.y, n06030_b.z, n06030_b.ciU == N06029_a.BLOCK_LIGHT ? this.redColor : this.yellowColor);
        }
        c02490_Wa.RI();
        GL11.glDisable((int)2848);
    }

    private void a(C02490_Wa c02490_Wa, int n, int n2, int n3, C02797_aCO c02797_aCO) {
        int n4 = c02797_aCO.Z(n * 10, n2 * 10);
        int n5 = n4 >> 16 & 0xFF;
        int n6 = n4 >> 8 & 0xFF;
        int n7 = n4 & 0xFF;
        float f2 = c02797_aCO.getAlpha();
        Vector3dc vector3dc = C05125_db.ja.aff();
        float f3 = (float)vector3dc.x();
        float f4 = (float)(vector3dc.y() - (double)0.005f);
        float f5 = (float)vector3dc.z();
        c02490_Wa.a((float)n - f3, (float)n2 - f4, (float)n3 - f5, (float)(n + 1) - f3, (float)n2 - f4, (float)(n3 + 1) - f5, (float)n5 / 255.0f, (float)n6 / 255.0f, (float)n7 / 255.0f, f2);
        c02490_Wa.a((float)(n + 1) - f3, (float)n2 - f4, (float)n3 - f5, (float)n - f3, (float)n2 - f4, (float)(n3 + 1) - f5, (float)n5 / 255.0f, (float)n6 / 255.0f, (float)n7 / 255.0f, f2);
    }

    private void bjy() {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02599_Yd == null || c02374_UQ == null) {
            return;
        }
        ArrayList<N06030_b> arrayList = new ArrayList<N06030_b>(this.ciR.get().size());
        int n = this.reach.intValue();
        C02525_XI c02525_XI = new C02525_XI();
        int n2 = (int)Math.floor(c02374_UQ.lO());
        int n3 = (int)Math.floor(c02374_UQ.lP());
        int n4 = (int)Math.floor(c02374_UQ.lQ());
        for (int i = n2 - n; i <= n2 + n; ++i) {
            for (int j = n3 - n; j <= n3 + n; ++j) {
                for (int k = n4 - n; k <= n4 + n; ++k) {
                    c02525_XI.Q(i, j, k);
                    N06029_a n06029_a = c02599_Yd.a(c02525_XI, this.checkWater.booleanValue(), this.checkSkylight.getValue(), this.checkBiome.booleanValue(), this.lightSensitivity.intValue());
                    if (n06029_a == N06029_a.NONE) continue;
                    arrayList.add(new N06030_b(c02525_XI, n06029_a));
                }
            }
        }
        this.ciR.set(arrayList);
    }

    private boolean bjz() {
        if (this.isEnabled()) {
            this.bBk = !this.bBk;
            return true;
        }
        return false;
    }

    static /* synthetic */ boolean a(C04740_avN c04740_avN) {
        return c04740_avN.bjz();
    }

    static /* synthetic */ void b(C04740_avN c04740_avN) {
        c04740_avN.bjy();
    }

    static /* synthetic */ Logger LC() {
        return LOGGER;
    }

    static /* synthetic */ AtomicBoolean c(C04740_avN c04740_avN) {
        return c04740_avN.ciQ;
    }

    private static class N06030_b {
        public final int x;
        public final int y;
        public final int z;
        public final N06029_a ciU;

        public N06030_b(C02554_Xl c02554_Xl, N06029_a n06029_a) {
            this.x = c02554_Xl.getX();
            this.y = c02554_Xl.getY();
            this.z = c02554_Xl.getZ();
            this.ciU = n06029_a;
        }
    }

    public static enum N06029_a {
        SKY_LIGHT,
        BLOCK_LIGHT,
        NONE;

    }
}

