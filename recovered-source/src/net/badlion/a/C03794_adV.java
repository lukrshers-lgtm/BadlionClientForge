/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector2d
 *  org.joml.Vector2dc
 */
package net.badlion.a;

import java.nio.file.Path;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03793_adU;
import net.badlion.a.C03829_aeD;
import net.badlion.a.C03833_aeH;
import net.badlion.a.C03835_aeJ;
import net.badlion.a.C03874_aew;
import net.badlion.a.C05125_db;
import net.badlion.a.C05162_eL;
import net.badlion.a.C05212_fI;
import net.badlion.a.C05215_fL;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05244_fo;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06633_aK;
import net.badlion.clientcommon.util.C07064_p;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2d;
import org.joml.Vector2dc;

public class C03794_adV
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C03794_adV.class);
    private transient C03833_aeH aXw;
    private transient C03829_aeD aXx;
    @C02746_aBQ
    private N04896_a lodResolution = N04896_a.MEDIUM;
    @C02746_aBQ
    private N04896_a cpuUtilization = N04896_a.MEDIUM;
    @C02746_aBQ
    private MutableBoolean instancedRendering = new MutableBoolean(false);
    @C02746_aBQ
    private MutableDouble renderDistance = new MutableDouble(64.0);
    @C02746_aBQ
    private MutableBoolean smartFogDistance = new MutableBoolean(true);
    public transient Vector2dc aXy = new Vector2d();
    public final transient C07064_p aXz = new C07064_p(0.0, C07064_p.N08660_a.SIN_IN_OUT);

    public C03794_adV() {
        super(C01883_LC.cW("Better Chunks"), C01883_LC.cW("Allows Super High Render Distances"), false, C02618_Yw.VISUAL);
        this.names.add("Distant Horizons");
    }

    @Override
    protected String getIconPath() {
        return "blc/textures/mod/menu/icon/distanthorizons.png";
    }

    public static boolean auy() {
        C03794_adV c03794_adV = C05125_db.getInstance().getActiveModProfile().getDistantHorizons();
        return c03794_adV.isEnabled() && c03794_adV.auD();
    }

    public static boolean auz() {
        return C03794_adV.auy();
    }

    public static boolean auA() {
        return C03794_adV.auy();
    }

    public static float auB() {
        C03794_adV c03794_adV = C05125_db.getInstance().getActiveModProfile().getDistantHorizons();
        return c03794_adV.auI() * 16 * 4;
    }

    public static float auC() {
        int n = C05125_db.minecraft.getGameSettings().agr();
        return n * 16 - Math.min(16, n * 2);
    }

    public static float aef() {
        return C06633_aK.bex().dq(C03794_adV.aeg() * 4.0f / 5.0f);
    }

    public static float aeg() {
        C03794_adV c03794_adV = C05125_db.getInstance().getActiveModProfile().getDistantHorizons();
        if (c03794_adV.smartFogDistance.isFalse()) {
            return c03794_adV.auI() * 16 - 16;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        float f2 = C05125_db.minecraft.US().akf();
        Vector2d vector2d = new Vector2d(c02374_UQ.bV(f2), c02374_UQ.bX(f2));
        double d2 = vector2d.distance(c03794_adV.aXy);
        return (float)Math.max(Math.max(0.0, c03794_adV.aXz.getValue() - d2), (double)C03794_adV.auC());
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.WORLD_SWITCH);
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.BLOCK_CHANGE);
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        this.registerEvent(C06391_a.SINGLEPLAYER_DISCONNECT);
        C03793_adU.a(this.cpuUtilization);
        super.init();
    }

    @Override
    public void reset() {
        this.lodResolution = N04896_a.MEDIUM;
        this.cpuUtilization = N04896_a.MEDIUM;
        this.instancedRendering.setFalse();
        this.renderDistance.setValue(64.0);
        this.smartFogDistance.setTrue();
        C03793_adU.a(this.cpuUtilization);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02654_Zf<N04896_a>(C01883_LC.b("LOD Resolution", new Object[0]), this.lodResolution, N04896_a.values(), n04896_a -> {
            this.lodResolution = n04896_a;
        }, N04896_a::getName), new C02654_Zf<N04896_a>(C01883_LC.b("CPU Utilization", new Object[0]), this.cpuUtilization, N04896_a.values(), n04896_a -> {
            this.cpuUtilization = n04896_a;
            C03793_adU.a(this.cpuUtilization);
        }, N04896_a::getName), new C02661_Zm(C01883_LC.b("Render Distance", new Object[0]), this.renderDistance, 16.0f, 512.0f, 16.0f));
        c02585_YP.fg(C01883_LC.b("Fog", new Object[0])).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Smart Fog Distance", new Object[0]), this.smartFogDistance)});
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.auD()) {
            if (this.aXx != null || this.aXw != null) {
                this.auE();
            }
            return;
        }
        if (event instanceof C05223_fT && this.aXw == null && this.aXx == null && this.auD()) {
            this.auG();
            this.auH();
        }
        if (event instanceof C05223_fT && this.aXx != null) {
            this.aXx.KO();
        }
        if (event instanceof C05162_eL && this.aXx != null) {
            this.aXx.a((C05162_eL)event);
        }
        if (event instanceof C05244_fo && ((C05244_fo)event).lb()) {
            this.auF();
            if (this.auD()) {
                this.auG();
                this.auH();
            }
        }
        if (event instanceof C05212_fI || event instanceof C05215_fL) {
            this.auF();
        }
        super.onEvent(event);
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        if (!bl) {
            this.auE();
        }
    }

    private boolean auD() {
        return C05125_db.getInstance().fr().is1_20AndUp() && C05125_db.minecraft.Vu() && !C02470_WG.aig();
    }

    private void auE() {
        if (this.aXw != null) {
            try {
                this.aXw.close();
            }
            catch (Exception exception) {
                throw new RuntimeException(exception);
            }
            this.aXw = null;
        }
        this.auF();
    }

    private void auF() {
        this.aXz.d(0.0, 0L);
        if (this.aXx != null) {
            this.aXx.delete();
            this.aXx = null;
        }
    }

    private void auG() {
        if (C05125_db.minecraft.kA() == null) {
            return;
        }
        Path path = C05125_db.minecraft.kA().ann();
        if (this.aXw != null) {
            if (this.aXw.b(path)) {
                return;
            }
            this.auE();
        }
        try {
            this.aXw = new C03835_aeJ(path);
        }
        catch (Exception exception) {
            LOGGER.throwing((Throwable)exception);
        }
    }

    private void auH() {
        if (this.aXx == null && this.aXw != null) {
            this.aXx = new C03829_aeD(this.aXw, this, this.auK());
        }
    }

    public void a(C03874_aew c03874_aew) {
        if (!this.auD()) {
            return;
        }
        if (!this.isEnabled()) {
            this.auE();
            return;
        }
        if (this.aXx != null) {
            this.aXx.b(c03874_aew);
        }
    }

    public int auI() {
        return C02524_XH.O(this.renderDistance.getValue().intValue(), 0, 512);
    }

    public int auJ() {
        return this.lodResolution.getQualityDropoff();
    }

    public boolean auK() {
        return false;
    }

    public static boolean auL() {
        return false;
    }

    public static boolean auM() {
        return true;
    }

    public static enum N04896_a {
        POTATO(C01883_LC.cW("Potato"), 100, 0.0),
        LOW(C01883_LC.cW("Low"), 200, 0.25),
        MEDIUM(C01883_LC.cW("Medium"), 400, 0.5),
        HIGH(C01883_LC.cW("High"), 800, 0.8),
        CRAZY(C01883_LC.cW("Crazy"), 1400, 1.25);

        private final String name;
        private final int qualityDropoff;
        private final int concurrency;

        private N04896_a(String string2, int n2, double d2) {
            this.name = string2;
            this.qualityDropoff = n2;
            this.concurrency = (int)Math.max(1.0, (double)Runtime.getRuntime().availableProcessors() * d2);
        }

        public String getName() {
            return C01883_LC.translate(this.name, new Object[0]);
        }

        public int getQualityDropoff() {
            return this.qualityDropoff;
        }

        public int getConcurrency() {
            return this.concurrency;
        }
    }
}

