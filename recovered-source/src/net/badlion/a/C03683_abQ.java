/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02046_OG;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02616_Yu;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02898_aEJ;
import net.badlion.a.C03053_aHF;
import net.badlion.a.C03054_aHG;
import net.badlion.a.C03071_aHX;
import net.badlion.a.C03073_aHZ;
import net.badlion.a.C03684_abR;
import net.badlion.a.C03685_abS;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07006_bm;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;

@C02754_aBY(bpX="3.11.1")
public class C03683_abQ
extends C02615_Yt
implements C02616_Yu {
    private static final Logger LOGGER = LogManager.getLogger(C03683_abQ.class);
    private static final Map<UUID, N04765_b> aVa = new ConcurrentHashMap<UUID, N04765_b>();
    private static final List<N04765_b> aqj = new ArrayList<N04765_b>();
    private static final Map<UUID, Long> aVb = new ConcurrentHashMap<UUID, Long>();
    private static final Map<UUID, Long> aVc = new ConcurrentHashMap<UUID, Long>();
    @C02746_aBQ
    @C02754_aBY(bpX="3.11.1")
    private final MutableDouble iconSize = new MutableDouble(1.0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.11.1")
    private final MutableBoolean hideWhenNear = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.11.1")
    private final MutableBoolean showDistance = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.11.1")
    private final MutableBoolean showFadeAnimation = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.11.1")
    private final MutableDouble animationFadeSpeedSeconds = new MutableDouble(0.5);
    private transient String textureKey;
    private transient C02599_Yd aVd = null;
    private final transient Function<C03054_aHG, Float> aVe = new C03684_abR(this);
    private final transient Runnable aVf = () -> {
        for (N04765_b n04765_b : aqj) {
            C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
            int n = (int)(255.0f * n04765_b.getOpacity()) + 10;
            if (n <= 50) continue;
            C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
            C02374_UQ c02374_UQ = this.r(n04765_b.asf());
            n = Math.min(n, 255);
            int n2 = C06910_W.S(n, 255, 255, 255);
            double d2 = this.a(n04765_b);
            String string = (int)d2 + "M";
            int n3 = C05125_db.minecraft.UP().cq(string);
            int n4 = n3 / 2;
            double d3 = n04765_b.getX() - c02460_Vx.act();
            double d4 = n04765_b.getY() - c02460_Vx.acu() - 3.0;
            double d5 = n04765_b.lg() - c02460_Vx.acv();
            double d6 = 0.5 + C02898_aEJ.a(d4, c02749_aBT, c02374_UQ);
            C05125_db.iW.aet();
            C02898_aEJ.a(d3, c02374_UQ == null ? 0.0 : d6, d5, c02749_aBT);
            C05125_db.minecraft.UP().dD(true);
            C05125_db.minecraft.UP().a(string, (float)(-n4), c02374_UQ == null ? -2.0f : 0.0f, n2, true, 0);
            C05125_db.minecraft.UP().dD(false);
            C05125_db.iW.aeb();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aeu();
        }
    };

    public C03683_abQ() {
        super(C01883_LC.cW("Team Marker"), C01883_LC.cW("See where your BLC Party teammates are."), false, new C02618_Yw[0]);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.WORLD_SWITCH);
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.WORLD_RENDER_LAST);
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
    }

    @Override
    public void reset() {
        super.reset();
        this.iconSize.setValue(1.0);
        this.hideWhenNear.setValue(true);
        this.showDistance.setValue(true);
        this.showFadeAnimation.setValue(true);
        this.animationFadeSpeedSeconds.setValue(0.5);
        this.refreshSettingsPage();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        c02587_YR.a(new C02661_Zm(C01883_LC.b("Icon Size", new Object[0]), this.iconSize, 0.5f, 2.0f, 0.1f), new C02657_Zi(C01883_LC.b("Hide when in sight", new Object[0]), this.hideWhenNear), new C02657_Zi(C01883_LC.b("Show distance above team markers", new Object[0]), this.showDistance), new C02657_Zi(C01883_LC.b("Show marker fading animation", new Object[0]), this.showFadeAnimation, mutableBoolean -> this.refreshSettingsPage()));
        if (this.showFadeAnimation.booleanValue()) {
            c02587_YR.a((C02584_YO<?, ?>)new C02661_Zm(C01883_LC.b("Fading animation speed (seconds)", new Object[0]), this.animationFadeSpeedSeconds, 0.25f, 1.0f, 0.05f));
        }
        return c02585_YP.r(this);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onEvent(Event event) {
        Object object;
        Object object2;
        if (event.getEventType() == C06391_a.WORLD_RENDER) {
            object2 = aVa;
            synchronized (object2) {
                for (N04765_b n04765_b : aVa.values()) {
                    n04765_b.setOpacity(this.s(n04765_b.asf()));
                    object = this.r(n04765_b.asf());
                    if (object != null && (!this.hideWhenNear.booleanValue() || !this.f((C02374_UQ)object))) continue;
                    aqj.remove(n04765_b);
                }
                C03053_aHF.a(aqj, false, 1.0f, this.aVe, this.showDistance.booleanValue() ? this.aVf : null);
                aqj.clear();
            }
        }
        if (event.getEventType() == C06391_a.WORLD_RENDER_LAST) {
            object2 = aVa;
            synchronized (object2) {
                for (N04765_b n04765_b : aVa.values()) {
                    if (!n04765_b.asg()) {
                        object = aVc.get(n04765_b.asf());
                        if (object == null) {
                            aVc.put(n04765_b.asf(), System.currentTimeMillis());
                        } else if ((Long)object == -1L) continue;
                    }
                    aqj.add(n04765_b);
                }
            }
        }
        if (event.getEventType() == C06391_a.SERVER_DISCONNECT) {
            this.aqW();
        }
        if (event.getEventType() == C06391_a.TICK_EVENT && this.aVd != (object2 = C05125_db.minecraft.kA())) {
            this.aqW();
            this.aVd = object2;
        }
        if (event.getEventType() == C06391_a.WORLD_SWITCH) {
            C03683_abQ.ase();
        }
    }

    private C02374_UQ r(UUID uUID) {
        for (C02374_UQ c02374_UQ : C05125_db.minecraft.kA().anh()) {
            if (!c02374_UQ.WM().equals(uUID)) continue;
            return c02374_UQ;
        }
        return null;
    }

    private boolean f(C02374_UQ c02374_UQ) {
        C02374_UQ c02374_UQ2 = C05125_db.minecraft.UQ();
        C02566_Xx c02566_Xx = C05125_db.minecraft.kA().a((Vector3dc)new Vector3d(c02374_UQ2.lO(), c02374_UQ2.lP() + (double)(c02374_UQ2.getHeight() * 0.85f), c02374_UQ2.lQ()), (Vector3dc)new Vector3d(c02374_UQ.lO(), c02374_UQ.lP() + (double)(c02374_UQ.getHeight() * 0.85f), c02374_UQ.lQ()));
        return c02566_Xx == null || c02566_Xx.ajV() != C02566_Xx.N03457_a.BLOCK;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(UUID uUID, double d2, double d3, double d4) {
        Map<UUID, N04765_b> map = aVa;
        synchronized (map) {
            N04765_b n04765_b = aVa.get(uUID);
            if (n04765_b != null) {
                C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
                C02374_UQ c02374_UQ = this.r(uUID);
                double d5 = C02898_aEJ.a(d3, c02749_aBT, c02374_UQ);
                n04765_b.G(d2, d5, d4);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(UUID uUID, String string, C03071_aHX c03071_aHX) {
        if (uUID.equals(Launch.BADLION_UUID)) {
            return;
        }
        Map<UUID, N04765_b> map = aVa;
        synchronized (map) {
            N04764_a n04764_a;
            try {
                n04764_a = (N04764_a)C05125_db.iR.fromJson(string, N04764_a.class);
            }
            catch (Exception exception) {
                LOGGER.info("Party member version mismatch!");
                LOGGER.catching((Throwable)exception);
                return;
            }
            uUID = n04764_a.aVh;
            N04765_b n04765_b = aVa.get(uUID);
            Vector3d vector3d = n04764_a.aVi;
            if (n04765_b == null) {
                aVa.put(uUID, new N04765_b(uUID, vector3d, new C06908_U(c03071_aHX.getColor())));
                aVb.put(uUID, System.currentTimeMillis());
            } else {
                n04765_b.b(vector3d);
            }
        }
    }

    public static void ase() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C02046_OG c02046_OG = C05125_db.getInstance().fl();
        Vector3d vector3d = c02374_UQ.Zq();
        vector3d.add(0.0, 2.5, 0.0);
        N04764_a n04764_a = new N04764_a(c02374_UQ.WM(), vector3d);
        c02046_OG.Ry().a(c02046_OG.Rw(), new C03073_aHZ("team-marker-position", C05125_db.iR.toJson((Object)n04764_a)));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void h(JsonObject jsonObject) {
        JsonElement jsonElement = jsonObject.get("locations");
        if (jsonElement == null) {
            return;
        }
        List list = (List)C05125_db.iR.fromJson(jsonElement, new C03685_abS(this).getType());
        Map<UUID, N04765_b> map = aVa;
        synchronized (map) {
            aVa.clear();
            for (C07006_bm.N08592_b n08592_b : list) {
                aVa.put(n08592_b.getUuid(), new N04765_b(n08592_b.getUuid(), n08592_b.getX(), n08592_b.getY(), n08592_b.lg(), new C06908_U(n08592_b.getColor())));
                aVb.put(n08592_b.getUuid(), System.currentTimeMillis());
            }
        }
    }

    @Override
    public void anE() {
        this.aqW();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aqW() {
        Map<UUID, N04765_b> map = aVa;
        synchronized (map) {
            aVa.clear();
            aqj.clear();
            aVb.clear();
            aVc.clear();
        }
    }

    private double a(N04765_b n04765_b) {
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        double d2 = n04765_b.getX() - c02460_Vx.act();
        double d3 = n04765_b.getY() - c02460_Vx.acu();
        double d4 = n04765_b.lg() - c02460_Vx.acv();
        return Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
    }

    private double b(N04765_b n04765_b) {
        double d2;
        C02374_UQ c02374_UQ = this.r(n04765_b.asf());
        if (c02374_UQ == null) {
            return 0.0;
        }
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        C02514_Wy c02514_Wy = c02374_UQ.Zc().dr(2);
        if (c02514_Wy != null && (d2 = c02749_aBT.is1_14AndUp() ? C05125_db.minecraft.getRenderManager().g(c02374_UQ) : c02374_UQ.f(C05125_db.minecraft.Vk())) < 100.0) {
            return 0.27;
        }
        return 0.0;
    }

    public float s(UUID uUID) {
        float f2 = 1.0f;
        long l = (long)(this.animationFadeSpeedSeconds.doubleValue() * 1000.0);
        boolean bl = true;
        Long l2 = aVc.get(uUID);
        if (l2 != null) {
            bl = false;
            if (l2 == -1L) {
                f2 = 0.0f;
            }
        } else {
            l2 = aVb.get(uUID);
            if (l2 == null || l2 > l) {
                aVb.remove(uUID);
                return f2;
            }
        }
        if (!this.showFadeAnimation.booleanValue()) {
            return !bl ? 0.0f : f2;
        }
        long l3 = System.currentTimeMillis();
        long l4 = l3 - l2;
        if (l4 < l) {
            f2 = (float)l4 / (float)l;
            if (!bl) {
                f2 = 1.0f - f2;
            }
        } else if (!bl) {
            aVc.remove(uUID);
            aVa.remove(uUID);
        }
        return f2;
    }

    static /* synthetic */ double a(C03683_abQ c03683_abQ, N04765_b n04765_b) {
        return c03683_abQ.a(n04765_b);
    }

    static /* synthetic */ MutableDouble a(C03683_abQ c03683_abQ) {
        return c03683_abQ.iconSize;
    }

    private class N04765_b
    extends C03054_aHG {
        private final UUID aVj;
        private long tL;
        private float opacity;

        public N04765_b(UUID uUID, Vector3d vector3d, C06908_U c06908_U) {
            this(uUID, vector3d.x, vector3d.y, vector3d.z, c06908_U);
        }

        public N04765_b(UUID uUID, double d2, double d3, double d4, C06908_U c06908_U) {
            super(d2, d3, d4, c06908_U);
            this.tL = System.currentTimeMillis();
            this.opacity = 1.0f;
            this.aVj = uUID;
        }

        public UUID asf() {
            return this.aVj;
        }

        @Override
        public void cM(float f2) {
            super.cM(this.opacity);
        }

        @Override
        public String getTexture() {
            if (C03683_abQ.this.textureKey == null) {
                C03683_abQ.this.textureKey = C05125_db.jl.ad("team-view-icon", "blc/textures/mod/marker/teammate.png");
            }
            return C03683_abQ.this.textureKey;
        }

        @Override
        public void b(Vector3d vector3d) {
            super.b(vector3d);
            this.tL = System.currentTimeMillis();
        }

        @Override
        public void G(double d2, double d3, double d4) {
            super.G(d2, d3, d4);
            this.tL = System.currentTimeMillis();
        }

        public boolean asg() {
            return System.currentTimeMillis() - this.tL < 5000L;
        }

        public void setOpacity(float f2) {
            this.opacity = f2;
        }

        public float getOpacity() {
            return this.opacity;
        }
    }

    private static class N04764_a {
        public final UUID aVh;
        public final Vector3d aVi;

        public N04764_a(UUID uUID, Vector3d vector3d) {
            this.aVh = uUID;
            this.aVi = vector3d;
        }
    }
}

