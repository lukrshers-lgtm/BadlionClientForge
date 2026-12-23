/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.Sets
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02415_VE;
import net.badlion.a.C02490_Wa;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02552_Xj;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C06310_zu;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.hooks.C06394_b;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class C03648_aai
extends C02615_Yt {
    @C02754_aBY(bpX="3.12")
    @C02746_aBQ
    private final MutableBoolean outline = new MutableBoolean(true);
    @C02746_aBQ
    private final C02797_aCO outlineColor = new C02797_aCO(-1);
    @C02754_aBY(bpX="3.12")
    @C02746_aBQ
    private final MutableBoolean fill = new MutableBoolean(true);
    @C02746_aBQ
    private final C02797_aCO fillColor = new C02797_aCO(619640052);
    @C02746_aBQ
    private final MutableDouble thickness = new MutableDouble(2.0);
    @C02746_aBQ
    private final MutableBoolean oneSideOnly = new MutableBoolean(false);
    @C02746_aBQ
    private final C06966_az useBlockModels = new C06966_az(true);
    private final transient Cache<Object, List<N04722_a>> modelToProcessedLinesCache = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
    private final transient Cache<Object, List<C02415_VE>> quadCache = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
    private final transient List<C02415_VE> cubeQuads = N04723_b.apr();
    private final transient List<N04722_a> cubeLines = this.calculateLines(null, new ArrayList<N04722_a>(), this.cubeQuads);

    public C03648_aai() {
        super(C01883_LC.cW("Block Overlay"), C01883_LC.cW("Change colors when hovering on a block"), false, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(128, 128);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931820-Block-Overlay-Mod");
        this.names.add("Border");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME);
        if (C05125_db.getInstance().fr() == C02749_aBT.v1_7) {
            this.useBlockModels.a(false, "Accurate block models are not available on Minecraft 1.7.");
        } else {
            this.useBlockModels.Z(null);
        }
        if (!this.fillColor.isEnabled() || !this.outlineColor.isEnabled()) {
            this.outlineColor.setEnabled(true);
            this.fillColor.setEnabled(true);
        }
        super.init();
    }

    @Override
    public void reset() {
        this.outline.setValue(true);
        this.outlineColor.setColor(-1);
        this.outlineColor.d(C02797_aCO.N03726_a.STATIC);
        this.fill.setValue(true);
        this.fillColor.setColor(619640052);
        this.fillColor.d(C02797_aCO.N03726_a.STATIC);
        this.thickness.setValue(2.0);
        this.oneSideOnly.setValue(false);
        this.useBlockModels.setValue(true);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02659_Zk(C01883_LC.b("Outline", new Object[0]), this.outlineColor).O(this.outline).aoL(), new C02659_Zk(C01883_LC.b("Fill", new Object[0]), this.fillColor).O(this.fill).aoL(), new C02657_Zi(C01883_LC.b("Focused Side Only", new Object[0]), this.oneSideOnly), new C02657_Zi(C01883_LC.b("Accurate Block Model", new Object[0]), this.useBlockModels), new C02661_Zm(C01883_LC.b("Thickness", new Object[0]), this.thickness, 1.0f, 10.0f, 0.1f));
        this.outlineColor.init();
        this.fillColor.init();
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.fillColor.awr();
            this.outlineColor.awr();
        }
        super.onEvent(event);
    }

    protected void finishRendering(boolean bl) {
        GL11.glDepthRange((double)0.0, (double)0.9999f);
        GL11.glEnable((int)2848);
        boolean bl2 = C05125_db.getInstance().fr().legacyGL();
        if (bl2) {
            C05125_db.iW.dg(7425);
        }
        if (bl) {
            C05125_db.jb.RI();
        } else {
            C05125_db.ja.RI();
        }
        if (bl2) {
            C05125_db.iW.dg(7424);
        }
        GL11.glDisable((int)2848);
        GL11.glDepthRange((double)0.0, (double)1.0);
    }

    private void addEdge(double d2, double d3, double d4, double d5, double d6, double d7, C02797_aCO c02797_aCO) {
        C06908_U c06908_U = this.getColorAtPosition(d2, d3, d4, c02797_aCO);
        C06908_U c06908_U2 = this.getColorAtPosition(d5, d6, d7, c02797_aCO);
        C05125_db.ja.A(d2, d3, d4).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        C05125_db.ja.A(d5, d6, d7).p(c06908_U2.getRed(), c06908_U2.getGreen(), c06908_U2.getBlue(), c06908_U2.getAlpha()).endVertex();
    }

    private C06908_U getColorAtPosition(double d2, double d3, double d4, C02797_aCO c02797_aCO) {
        if (c02797_aCO.brk()) {
            int n = c02797_aCO == this.fillColor ? 25 : 100;
            C06908_U c06908_U = new C06908_U(C06910_W.getChromaColor(c02797_aCO.bre(), d2 * (double)n, d3 * (double)n, d4 * (double)n));
            c06908_U.setAlpha((int)(c02797_aCO.getAlpha() * 255.0f));
            return c06908_U;
        }
        return c02797_aCO.Ay();
    }

    public MutableBoolean getOneSideOnly() {
        return this.oneSideOnly;
    }

    private boolean isCustomModel(C02541_XY c02541_XY) {
        return c02541_XY.alX().akS() || c02541_XY.alX().ald() || c02541_XY.alX().aas() || c02541_XY.alX().alg() || c02541_XY.alX().alf() || c02541_XY.alX().ale() || c02541_XY.alX().akv() || c02541_XY.alX().akP() || c02541_XY.alX().all() || c02541_XY.alX().alR() || c02541_XY.alX().alS() || c02541_XY.alX().alT() || c02541_XY.alX().alU() || c02541_XY.alX().alh();
    }

    public boolean renderBlockOverlay(C02541_XY c02541_XY, C02554_Xl c02554_Xl, C02552_Xj c02552_Xj) {
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        C05125_db.iW.i(516, 0.0f);
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.aeo();
        C05125_db.iW.aek();
        C05125_db.iW.dM(false);
        if (C05125_db.iV.isPresent()) {
            C05125_db.iV.get().Wc();
        }
        double d2 = C05125_db.minecraft.getRenderManager().act();
        double d3 = C05125_db.minecraft.getRenderManager().acu();
        double d4 = C05125_db.minecraft.getRenderManager().acv();
        if (this.isEnabled()) {
            C05125_db.jb.p(this.thickness.floatValue());
            Vector3dc vector3dc = C05125_db.minecraft.UV().ajX();
            if (this.fill.booleanValue()) {
                if (this.oneSideOnly.isFalse()) {
                    this.drawBoxFromBlockModel(c02541_XY, c02554_Xl, d2, d3, d4, false, c02552_Xj);
                } else {
                    this.renderUsingHitVec(vector3dc, c02554_Xl, c02541_XY, (float)d2, (float)d3, (float)d4, false, c02552_Xj);
                }
            }
            if (this.outline.booleanValue()) {
                if (this.oneSideOnly.isFalse()) {
                    this.drawBoxFromBlockModel(c02541_XY, c02554_Xl, d2, d3, d4, true, c02552_Xj);
                } else {
                    this.renderUsingHitVec(vector3dc, c02554_Xl, c02541_XY, (float)d2, (float)d3, (float)d4, true, c02552_Xj);
                }
            }
            C05125_db.jb.p(1.0);
        }
        C06394_b.a(c02541_XY, c02554_Xl, d2, d3, d4);
        C05125_db.iW.aej();
        C05125_db.iW.dM(true);
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
        C05125_db.iW.i(516, 0.1f);
        if (C05125_db.iV.isPresent()) {
            C05125_db.iV.get().Wd();
        }
        return this.isEnabled();
    }

    public void drawBoxFromBlockModel(C02541_XY c02541_XY, C02554_Xl c02554_Xl, double d2, double d3, double d4, boolean bl, C02552_Xj c02552_Xj) {
        List list;
        List<Object> list2;
        boolean bl2;
        boolean bl3 = this.useBlockModels.isTrue() && this.isCustomModel(c02541_XY);
        boolean bl4 = bl2 = c02552_Xj != null || bl3;
        if (bl3) {
            c02552_Xj = null;
        }
        C02552_Xj c02552_Xj2 = c02552_Xj == null ? C05125_db.minecraft.a(c02541_XY, C05125_db.minecraft.kA(), c02554_Xl).getModel() : c02552_Xj;
        boolean bl5 = false;
        if (bl && bl2) {
            list2 = new ArrayList<N04722_a>();
            list = (List)this.modelToProcessedLinesCache.getIfPresent((Object)c02552_Xj2);
            if (list != null) {
                bl5 = true;
                list2 = list;
            }
        } else {
            list2 = this.cubeLines;
        }
        if (bl2) {
            list = (List)this.quadCache.getIfPresent((Object)c02552_Xj2);
            if (list == null) {
                list = this.buildQuadList(c02541_XY, c02554_Xl, c02552_Xj);
                this.quadCache.put((Object)c02552_Xj2, list);
            }
        } else {
            list = this.cubeQuads;
        }
        C02496_Wg c02496_Wg = C05125_db.ja;
        if (bl) {
            C05125_db.jb.m(1, true);
            if (!bl5 && bl2) {
                list2 = this.calculateLines(c02541_XY, list2, list);
                this.modelToProcessedLinesCache.put((Object)c02552_Xj2, list2);
            }
            for (N04722_a n04722_a : list2) {
                float f2 = n04722_a.x1;
                float f3 = n04722_a.x2;
                float f4 = n04722_a.y1;
                float f5 = n04722_a.y2;
                float f6 = n04722_a.avh;
                float f7 = n04722_a.aSV;
                f2 = (float)((double)f2 + ((double)c02554_Xl.getX() - d2));
                f4 = (float)((double)f4 + ((double)c02554_Xl.getY() - d3));
                f6 = (float)((double)f6 + ((double)c02554_Xl.getZ() - d4));
                f3 = (float)((double)f3 + ((double)c02554_Xl.getX() - d2));
                f5 = (float)((double)f5 + ((double)c02554_Xl.getY() - d3));
                f7 = (float)((double)f7 + ((double)c02554_Xl.getZ() - d4));
                C06908_U c06908_U = this.getColorAtPosition(f2, f4, f6, this.outlineColor);
                C06908_U c06908_U2 = this.getColorAtPosition(f3, f5, f7, this.outlineColor);
                C05125_db.jb.a(f2, f4, f6, f3, f5, f7, c06908_U, c06908_U2);
            }
        } else {
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
            for (C02415_VE c02415_VE : list) {
                int[] nArray = c02415_VE.acP();
                int n = nArray.length / 4;
                int n2 = 0;
                float f8 = Float.intBitsToFloat(nArray[n2]);
                float f9 = Float.intBitsToFloat(nArray[n2 + 1]);
                float f10 = Float.intBitsToFloat(nArray[n2 + 2]);
                n2 = n;
                float f11 = Float.intBitsToFloat(nArray[n2]);
                float f12 = Float.intBitsToFloat(nArray[n2 + 1]);
                float f13 = Float.intBitsToFloat(nArray[n2 + 2]);
                n2 = n * 2;
                float f14 = Float.intBitsToFloat(nArray[n2]);
                float f15 = Float.intBitsToFloat(nArray[n2 + 1]);
                float f16 = Float.intBitsToFloat(nArray[n2 + 2]);
                n2 = n * 3;
                float f17 = Float.intBitsToFloat(nArray[n2]);
                float f18 = Float.intBitsToFloat(nArray[n2 + 1]);
                float f19 = Float.intBitsToFloat(nArray[n2 + 2]);
                f8 = (float)((double)f8 + ((double)c02554_Xl.getX() - d2));
                f9 = (float)((double)f9 + ((double)c02554_Xl.getY() - d3));
                f10 = (float)((double)f10 + ((double)c02554_Xl.getZ() - d4));
                f11 = (float)((double)f11 + ((double)c02554_Xl.getX() - d2));
                f12 = (float)((double)f12 + ((double)c02554_Xl.getY() - d3));
                f13 = (float)((double)f13 + ((double)c02554_Xl.getZ() - d4));
                f14 = (float)((double)f14 + ((double)c02554_Xl.getX() - d2));
                f15 = (float)((double)f15 + ((double)c02554_Xl.getY() - d3));
                f16 = (float)((double)f16 + ((double)c02554_Xl.getZ() - d4));
                f17 = (float)((double)f17 + ((double)c02554_Xl.getX() - d2));
                f18 = (float)((double)f18 + ((double)c02554_Xl.getY() - d3));
                f19 = (float)((double)f19 + ((double)c02554_Xl.getZ() - d4));
                this.addEdge(f8, f9, f10, f11, f12, f13, this.fillColor);
                this.addEdge(f14, f15, f16, f17, f18, f19, this.fillColor);
            }
        }
        this.finishRendering(bl);
    }

    /*
     * WARNING - void declaration
     */
    public List<N04722_a> calculateLines(C02541_XY c02541_XY, List<N04722_a> list, List<C02415_VE> list2) {
        float f2;
        float f3;
        Object object;
        int n;
        Object object2;
        for (C02415_VE object32 : list2) {
            object2 = object32.acP();
            n = ((int[])object2).length / 4;
            object = object32.acQ();
            int n2 = 0;
            float f4 = Float.intBitsToFloat(object2[n2]);
            float f5 = Float.intBitsToFloat((int)object2[n2 + 1]);
            float f6 = Float.intBitsToFloat((int)object2[n2 + 2]);
            n2 = n;
            float f7 = Float.intBitsToFloat((int)object2[n2]);
            float f8 = Float.intBitsToFloat((int)object2[n2 + 1]);
            float f9 = Float.intBitsToFloat((int)object2[n2 + 2]);
            n2 = n * 2;
            float f10 = Float.intBitsToFloat((int)object2[n2]);
            float f11 = Float.intBitsToFloat((int)object2[n2 + 1]);
            float f12 = Float.intBitsToFloat((int)object2[n2 + 2]);
            n2 = n * 3;
            float f13 = Float.intBitsToFloat((int)object2[n2]);
            f3 = Float.intBitsToFloat((int)object2[n2 + 1]);
            f2 = Float.intBitsToFloat((int)object2[n2 + 2]);
            C03648_aai.subDivideAndAddLines(list, (RenderDirection)((Object)object), f4, f5, f6, f7, f8, f9);
            C03648_aai.subDivideAndAddLines(list, (RenderDirection)((Object)object), f7, f8, f9, f10, f11, f12);
            C03648_aai.subDivideAndAddLines(list, (RenderDirection)((Object)object), f10, f11, f12, f13, f3, f2);
            C03648_aai.subDivideAndAddLines(list, (RenderDirection)((Object)object), f13, f3, f2, f4, f5, f6);
        }
        HashSet hashSet = Sets.newHashSet();
        if (c02541_XY != null && c02541_XY.alX().aku()) {
            void var5_8;
            RenderDirection renderDirection = c02541_XY.kD();
            if (c02541_XY.alX().akv() && c02541_XY.amb()) {
                RenderDirection renderDirection2 = renderDirection.getClockWise();
            }
            hashSet.add(var5_8);
            hashSet.add(var5_8.getOpposite());
        }
        Iterator<N04722_a> iterator = list.iterator();
        while (iterator.hasNext()) {
            object2 = iterator.next();
            n = 0;
            for (N04722_a n04722_a : list) {
                if (object2 == n04722_a || !((N04722_a)object2).a(n04722_a)) continue;
                ++n;
            }
            if (n <= 0) continue;
            if (hashSet.size() > 0) {
                if (hashSet.contains((Object)((N04722_a)object2).kJ())) continue;
                iterator.remove();
                continue;
            }
            iterator.remove();
        }
        Iterator<N04722_a> iterator2 = list.iterator();
        while (iterator2.hasNext()) {
            object2 = iterator2.next();
            RenderDirection.N03429_a n03429_a = ((N04722_a)object2).api();
            object = ((N04722_a)object2).kJ();
            boolean bl = false;
            boolean bl2 = false;
            boolean bl3 = n03429_a == RenderDirection.N03429_a.Y;
            boolean bl4 = !bl3 && ((RenderDirection)((Object)object)).getAxis() != RenderDirection.N03429_a.Y;
            boolean bl5 = !bl3 && ((RenderDirection)((Object)object)).getAxis() == RenderDirection.N03429_a.Y;
            for (C02415_VE c02415_VE : list2) {
                float f14;
                if (object != c02415_VE.acQ()) continue;
                RenderDirection.N03429_a n03429_a2 = c02415_VE.acQ().getAxis();
                int[] nArray = c02415_VE.acP();
                int n3 = nArray.length / 4;
                int n4 = 0;
                f3 = Float.intBitsToFloat(nArray[n4]);
                f2 = Float.intBitsToFloat(nArray[n4 + 1]);
                float f15 = Float.intBitsToFloat(nArray[n4 + 2]);
                n4 = n3 * 2;
                float f16 = Float.intBitsToFloat(nArray[n4]);
                float f17 = Float.intBitsToFloat(nArray[n4 + 1]);
                float f18 = Float.intBitsToFloat(nArray[n4 + 2]);
                if (bl3) {
                    if (n03429_a2 == RenderDirection.N03429_a.X) {
                        if (!C03648_aai.isFloatAlmostEqual(((N04722_a)object2).x1, f3) || !((f14 = ((N04722_a)object2).apl() + (((N04722_a)object2).apo() - ((N04722_a)object2).apl()) / 2.0f) >= Math.min(f2, f17)) || !(f14 <= Math.max(f2, f17))) continue;
                        if (C03648_aai.isFloatAlmostEqual(((N04722_a)object2).avh, f15)) {
                            bl2 = true;
                        }
                        if (!C03648_aai.isFloatAlmostEqual(((N04722_a)object2).avh, f18)) continue;
                        bl = true;
                        continue;
                    }
                    if (n03429_a2 != RenderDirection.N03429_a.Z || !C03648_aai.isFloatAlmostEqual(((N04722_a)object2).avh, f15) || !((f14 = ((N04722_a)object2).apl() + (((N04722_a)object2).apo() - ((N04722_a)object2).apl()) / 2.0f) >= Math.min(f2, f17)) || !(f14 <= Math.max(f2, f17))) continue;
                    if (C03648_aai.isFloatAlmostEqual(((N04722_a)object2).x1, f3)) {
                        bl2 = true;
                    }
                    if (!C03648_aai.isFloatAlmostEqual(((N04722_a)object2).x1, f16)) continue;
                    bl = true;
                    continue;
                }
                if (bl4) {
                    if (n03429_a2 == RenderDirection.N03429_a.X) {
                        if (!C03648_aai.isFloatAlmostEqual(((N04722_a)object2).x1, f3) || !((f14 = ((N04722_a)object2).apm() + (((N04722_a)object2).app() - ((N04722_a)object2).apm()) / 2.0f) >= Math.min(f15, f18)) || !(f14 <= Math.max(f15, f18))) continue;
                        if (C03648_aai.isFloatAlmostEqual(((N04722_a)object2).y1, f2)) {
                            bl2 = true;
                        }
                        if (!C03648_aai.isFloatAlmostEqual(((N04722_a)object2).y1, f17)) continue;
                        bl = true;
                        continue;
                    }
                    if (n03429_a2 != RenderDirection.N03429_a.Z || !C03648_aai.isFloatAlmostEqual(((N04722_a)object2).avh, f15) || !((f14 = ((N04722_a)object2).apk() + (((N04722_a)object2).apn() - ((N04722_a)object2).apk()) / 2.0f) >= Math.min(f3, f16)) || !(f14 <= Math.max(f3, f16))) continue;
                    if (C03648_aai.isFloatAlmostEqual(((N04722_a)object2).y1, f2)) {
                        bl2 = true;
                    }
                    if (!C03648_aai.isFloatAlmostEqual(((N04722_a)object2).y1, f17)) continue;
                    bl = true;
                    continue;
                }
                if (!bl5) continue;
                if (n03429_a == RenderDirection.N03429_a.X) {
                    if (!C03648_aai.isFloatAlmostEqual(((N04722_a)object2).y1, f2) || !((f14 = ((N04722_a)object2).apk() + (((N04722_a)object2).apn() - ((N04722_a)object2).apk()) / 2.0f) >= Math.min(f3, f16)) || !(f14 <= Math.max(f3, f16))) continue;
                    if (C03648_aai.isFloatAlmostEqual(((N04722_a)object2).avh, f15)) {
                        bl2 = true;
                    }
                    if (!C03648_aai.isFloatAlmostEqual(((N04722_a)object2).avh, f18)) continue;
                    bl = true;
                    continue;
                }
                if (n03429_a != RenderDirection.N03429_a.Z || !C03648_aai.isFloatAlmostEqual(((N04722_a)object2).y1, f2) || !((f14 = ((N04722_a)object2).apm() + (((N04722_a)object2).app() - ((N04722_a)object2).apm()) / 2.0f) >= Math.min(f15, f18)) || !(f14 <= Math.max(f15, f18))) continue;
                if (C03648_aai.isFloatAlmostEqual(((N04722_a)object2).x1, f3)) {
                    bl2 = true;
                }
                if (!C03648_aai.isFloatAlmostEqual(((N04722_a)object2).x1, f16)) continue;
                bl = true;
            }
            if (!bl || !bl2) continue;
            iterator2.remove();
        }
        return list;
    }

    public static void subDivideAndAddLines(List<N04722_a> list, RenderDirection renderDirection, float f2, float f3, float f4, float f5, float f6, float f7) {
        boolean bl;
        float f8 = 0.0625f;
        boolean bl2 = false;
        float f9 = 0.0f;
        boolean bl3 = !C03648_aai.isFloatAlmostEqual(f2, f5);
        boolean bl4 = !C03648_aai.isFloatAlmostEqual(f3, f6);
        boolean bl5 = bl = !C03648_aai.isFloatAlmostEqual(f4, f7);
        if (bl3 && bl4 || bl3 && bl || bl4 && bl) {
            list.add(new N04722_a(renderDirection, f2, f3, f4, f5, f6, f7));
            return;
        }
        if (bl3) {
            if (!C03648_aai.isFloatAlmostEqual(f2 * 16.0f % 1.0f, 0.0f, 1.0f)) {
                list.add(new N04722_a(renderDirection, f2, f3, f4, f5, f6, f7));
                return;
            }
        } else if (bl4) {
            if (!C03648_aai.isFloatAlmostEqual(f3 * 16.0f % 1.0f, 0.0f, 1.0f)) {
                list.add(new N04722_a(renderDirection, f2, f3, f4, f5, f6, f7));
                return;
            }
        } else if (bl && !C03648_aai.isFloatAlmostEqual(f4 * 16.0f % 1.0f, 0.0f, 1.0f)) {
            list.add(new N04722_a(renderDirection, f2, f3, f4, f5, f6, f7));
            return;
        }
        RenderDirection.N03429_a n03429_a = null;
        if (bl3) {
            n03429_a = RenderDirection.N03429_a.X;
            bl2 = f2 > f5;
            f9 = bl2 ? f2 - f5 : f5 - f2;
        } else if (bl4) {
            n03429_a = RenderDirection.N03429_a.Y;
            bl2 = f3 > f6;
            f9 = bl2 ? f3 - f6 : f6 - f3;
        } else if (bl) {
            n03429_a = RenderDirection.N03429_a.Z;
            bl2 = f4 > f7;
            float f10 = f9 = bl2 ? f4 - f7 : f7 - f4;
        }
        if (n03429_a == null) {
            return;
        }
        int n = (int)(f9 / f8);
        for (int i = 0; i < n; ++i) {
            float f11;
            float f12;
            if (n03429_a == RenderDirection.N03429_a.X) {
                f12 = bl2 ? f2 - (float)i * f8 : f2 + (float)i * f8;
                f11 = bl2 ? f12 - f8 : f12 + f8;
                list.add(new N04722_a(renderDirection, f12, f3, f4, f11, f6, f7));
                continue;
            }
            if (n03429_a == RenderDirection.N03429_a.Y) {
                f12 = bl2 ? f3 - (float)i * f8 : f3 + (float)i * f8;
                f11 = bl2 ? f12 - f8 : f12 + f8;
                list.add(new N04722_a(renderDirection, f2, f12, f4, f5, f11, f7));
                continue;
            }
            f12 = bl2 ? f4 - (float)i * f8 : f4 + (float)i * f8;
            f11 = bl2 ? f12 - f8 : f12 + f8;
            list.add(new N04722_a(renderDirection, f2, f3, f12, f5, f6, f11));
        }
    }

    private static boolean isFloatAlmostEqual(float f2, float f3) {
        return Math.abs(f2 - f3) < 1.0E-4f;
    }

    private static boolean isFloatAlmostEqual(float f2, float ... fArray) {
        for (float f3 : fArray) {
            if (!(Math.abs(f2 - f3) < 1.0E-4f)) continue;
            return true;
        }
        return false;
    }

    public void renderUsingHitVec(Vector3dc vector3dc, C02554_Xl c02554_Xl, C02541_XY c02541_XY, float f2, float f3, float f4, boolean bl, C02552_Xj c02552_Xj) {
        List<C02415_VE> list;
        C02552_Xj c02552_Xj2;
        boolean bl2;
        boolean bl3 = this.useBlockModels.isTrue() && this.isCustomModel(c02541_XY);
        boolean bl4 = bl2 = c02552_Xj != null || bl3;
        if (bl3) {
            c02552_Xj = null;
        }
        C02552_Xj c02552_Xj3 = c02552_Xj2 = c02552_Xj == null ? C05125_db.minecraft.a(c02541_XY, C05125_db.minecraft.kA(), c02554_Xl).getModel() : c02552_Xj;
        if (bl2) {
            list = (List<C02415_VE>)this.quadCache.getIfPresent((Object)c02552_Xj2);
            if (list == null) {
                list = this.buildQuadList(c02541_XY, c02554_Xl, c02552_Xj);
                this.quadCache.put((Object)c02552_Xj2, list);
            }
        } else {
            list = this.cubeQuads;
        }
        C02490_Wa c02490_Wa = C05125_db.jb;
        if (bl) {
            List<N04722_a> list2;
            c02490_Wa.m(1, true);
            if (bl2) {
                list2 = (List<N04722_a>)this.modelToProcessedLinesCache.getIfPresent((Object)c02552_Xj2);
                if (list2 == null) {
                    list2 = this.calculateLines(c02541_XY, new ArrayList<N04722_a>(), list);
                    this.modelToProcessedLinesCache.put((Object)c02552_Xj2, list2);
                }
            } else {
                list2 = this.cubeLines;
            }
            for (N04722_a n04722_a : list2) {
                boolean bl5;
                float f5 = n04722_a.x1;
                float f6 = n04722_a.x2;
                float f7 = n04722_a.y1;
                float f8 = n04722_a.y2;
                float f9 = n04722_a.avh;
                float f10 = n04722_a.aSV;
                boolean bl6 = C03648_aai.isFloatAlmostEqual(f5 += (float)c02554_Xl.getX(), (float)vector3dc.x()) && C03648_aai.isFloatAlmostEqual(f6 += (float)c02554_Xl.getX(), (float)vector3dc.x());
                boolean bl7 = C03648_aai.isFloatAlmostEqual(f7 += (float)c02554_Xl.getY(), (float)vector3dc.y()) && C03648_aai.isFloatAlmostEqual(f8 += (float)c02554_Xl.getY(), (float)vector3dc.y());
                boolean bl8 = bl5 = C03648_aai.isFloatAlmostEqual(f9 += (float)c02554_Xl.getZ(), (float)vector3dc.z()) && C03648_aai.isFloatAlmostEqual(f10 += (float)c02554_Xl.getZ(), (float)vector3dc.z());
                if (!bl6 && !bl7 && !bl5) continue;
                RenderDirection renderDirection = n04722_a.kJ();
                float f11 = 0.002f;
                if (renderDirection == RenderDirection.DOWN) {
                    f7 -= f11;
                    f8 -= f11;
                } else if (renderDirection == RenderDirection.UP) {
                    f7 += f11;
                    f8 += f11;
                } else if (renderDirection == RenderDirection.NORTH) {
                    f9 -= f11;
                    f10 -= f11;
                } else if (renderDirection == RenderDirection.SOUTH) {
                    f9 += f11;
                    f10 += f11;
                } else if (renderDirection == RenderDirection.EAST) {
                    f5 += f11;
                    f6 += f11;
                } else if (renderDirection == RenderDirection.WEST) {
                    f5 -= f11;
                    f6 -= f11;
                }
                C06908_U c06908_U = this.getColorAtPosition(f5 -= f2, f7 -= f3, f9 -= f4, this.outlineColor);
                C06908_U c06908_U2 = this.getColorAtPosition(f6 -= f2, f8 -= f3, f10 -= f4, this.outlineColor);
                c02490_Wa.a(f5, f7, f9, f6, f8, f10, c06908_U, c06908_U2);
            }
        } else {
            C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
            for (C02415_VE c02415_VE : list) {
                boolean bl9;
                int[] nArray = c02415_VE.acP();
                RenderDirection renderDirection = c02415_VE.acQ();
                int n = nArray.length / 4;
                int n2 = 0;
                float f12 = Float.intBitsToFloat(nArray[n2]);
                float f13 = Float.intBitsToFloat(nArray[n2 + 1]);
                float f14 = Float.intBitsToFloat(nArray[n2 + 2]);
                n2 = n;
                float f15 = Float.intBitsToFloat(nArray[n2]);
                float f16 = Float.intBitsToFloat(nArray[n2 + 1]);
                float f17 = Float.intBitsToFloat(nArray[n2 + 2]);
                n2 = n * 2;
                float f18 = Float.intBitsToFloat(nArray[n2]);
                float f19 = Float.intBitsToFloat(nArray[n2 + 1]);
                float f20 = Float.intBitsToFloat(nArray[n2 + 2]);
                n2 = n * 3;
                float f21 = Float.intBitsToFloat(nArray[n2]);
                float f22 = Float.intBitsToFloat(nArray[n2 + 1]);
                float f23 = Float.intBitsToFloat(nArray[n2 + 2]);
                f12 += (float)c02554_Xl.getX();
                f13 += (float)c02554_Xl.getY();
                f14 += (float)c02554_Xl.getZ();
                f15 += (float)c02554_Xl.getX();
                boolean bl10 = C03648_aai.isFloatAlmostEqual(f12, (float)vector3dc.x()) && C03648_aai.isFloatAlmostEqual(f15, (float)vector3dc.x()) && C03648_aai.isFloatAlmostEqual(f18 += (float)c02554_Xl.getX(), (float)vector3dc.x()) && C03648_aai.isFloatAlmostEqual(f21 += (float)c02554_Xl.getX(), (float)vector3dc.x());
                boolean bl11 = C03648_aai.isFloatAlmostEqual(f13, (float)vector3dc.y()) && C03648_aai.isFloatAlmostEqual(f16 += (float)c02554_Xl.getY(), (float)vector3dc.y()) && C03648_aai.isFloatAlmostEqual(f19 += (float)c02554_Xl.getY(), (float)vector3dc.y()) && C03648_aai.isFloatAlmostEqual(f22 += (float)c02554_Xl.getY(), (float)vector3dc.y());
                boolean bl12 = bl9 = C03648_aai.isFloatAlmostEqual(f14, (float)vector3dc.z()) && C03648_aai.isFloatAlmostEqual(f17 += (float)c02554_Xl.getZ(), (float)vector3dc.z()) && C03648_aai.isFloatAlmostEqual(f20 += (float)c02554_Xl.getZ(), (float)vector3dc.z()) && C03648_aai.isFloatAlmostEqual(f23 += (float)c02554_Xl.getZ(), (float)vector3dc.z());
                if (!bl10 && !bl11 && !bl9) continue;
                float f24 = 1.0E-4f;
                if (renderDirection == RenderDirection.DOWN) {
                    f13 -= f24;
                    f16 -= f24;
                    f19 -= f24;
                    f22 -= f24;
                } else if (renderDirection == RenderDirection.UP) {
                    f13 += f24;
                    f16 += f24;
                    f19 += f24;
                    f22 += f24;
                } else if (renderDirection == RenderDirection.NORTH) {
                    f14 -= f24;
                    f17 -= f24;
                    f20 -= f24;
                    f23 -= f24;
                } else if (renderDirection == RenderDirection.SOUTH) {
                    f14 += f24;
                    f17 += f24;
                    f20 += f24;
                    f23 += f24;
                } else if (renderDirection == RenderDirection.EAST) {
                    f12 += f24;
                    f15 += f24;
                    f18 += f24;
                    f21 += f24;
                } else if (renderDirection == RenderDirection.WEST) {
                    f12 -= f24;
                    f15 -= f24;
                    f18 -= f24;
                    f21 -= f24;
                }
                this.addEdge(f12 - f2, f13 - f3, f14 - f4, f15 - f2, f16 - f3, f17 - f4, this.fillColor);
                this.addEdge(f18 - f2, f19 - f3, f20 - f4, f21 - f2, f22 - f3, f23 - f4, this.fillColor);
            }
        }
        this.finishRendering(bl);
    }

    private List<C02415_VE> buildQuadList(C02541_XY c02541_XY, C02554_Xl c02554_Xl, C02552_Xj c02552_Xj) {
        List<C02415_VE> list;
        Object object;
        if (c02552_Xj == null) {
            object = C05125_db.minecraft.a(c02541_XY, C05125_db.minecraft.kA(), c02554_Xl);
            list = new ArrayList<C02415_VE>(object.a(c02541_XY, null, 0L));
            for (RenderDirection object2 : RenderDirection.values()) {
                list.addAll(object.a(c02541_XY, object2, 0L));
            }
        } else {
            list = N04723_b.d(c02552_Xj);
        }
        object = list.iterator();
        while (object.hasNext()) {
            RenderDirection[] renderDirectionArray = (RenderDirection[])object.next();
            int n = 0;
            for (C02415_VE c02415_VE : list) {
                if (renderDirectionArray == c02415_VE || !Arrays.equals(renderDirectionArray.acP(), c02415_VE.acP())) continue;
                n = 1;
                break;
            }
            if (n == 0) continue;
            object.remove();
        }
        return list;
    }

    private static class N04723_b
    implements C02415_VE {
        private final RenderDirection aSW;
        private final int[] aSX;

        public N04723_b(RenderDirection renderDirection) {
            this.aSW = renderDirection;
            this.aSX = this.apq();
        }

        public N04723_b(RenderDirection renderDirection, C02552_Xj c02552_Xj) {
            this.aSW = renderDirection;
            this.aSX = this.c(c02552_Xj);
        }

        private int[] apq() {
            int n = 0;
            int[] nArray = new int[12];
            switch (this.aSW) {
                default: {
                    n += this.a(nArray, 0.0f, 0.0f, 1.0f, n);
                    n += this.a(nArray, 0.0f, 0.0f, 0.0f, n);
                    n += this.a(nArray, 1.0f, 0.0f, 0.0f, n);
                    this.a(nArray, 1.0f, 0.0f, 1.0f, n);
                    break;
                }
                case UP: {
                    n += this.a(nArray, 0.0f, 1.0f, 0.0f, n);
                    n += this.a(nArray, 0.0f, 1.0f, 1.0f, n);
                    n += this.a(nArray, 1.0f, 1.0f, 1.0f, n);
                    this.a(nArray, 1.0f, 1.0f, 0.0f, n);
                    break;
                }
                case EAST: {
                    n += this.a(nArray, 1.0f, 1.0f, 1.0f, n);
                    n += this.a(nArray, 1.0f, 0.0f, 1.0f, n);
                    n += this.a(nArray, 1.0f, 0.0f, 0.0f, n);
                    this.a(nArray, 1.0f, 1.0f, 0.0f, n);
                    break;
                }
                case WEST: {
                    n += this.a(nArray, 0.0f, 1.0f, 0.0f, n);
                    n += this.a(nArray, 0.0f, 0.0f, 0.0f, n);
                    n += this.a(nArray, 0.0f, 0.0f, 1.0f, n);
                    this.a(nArray, 0.0f, 1.0f, 1.0f, n);
                    break;
                }
                case NORTH: {
                    n += this.a(nArray, 1.0f, 1.0f, 0.0f, n);
                    n += this.a(nArray, 1.0f, 0.0f, 0.0f, n);
                    n += this.a(nArray, 0.0f, 0.0f, 0.0f, n);
                    this.a(nArray, 0.0f, 1.0f, 0.0f, n);
                    break;
                }
                case SOUTH: {
                    n += this.a(nArray, 0.0f, 1.0f, 1.0f, n);
                    n += this.a(nArray, 0.0f, 0.0f, 1.0f, n);
                    n += this.a(nArray, 1.0f, 0.0f, 1.0f, n);
                    this.a(nArray, 1.0f, 1.0f, 1.0f, n);
                }
            }
            return nArray;
        }

        private int[] c(C02552_Xj c02552_Xj) {
            int n = 0;
            int[] nArray = new int[12];
            float f2 = (float)c02552_Xj.ajf();
            float f3 = (float)c02552_Xj.ajg();
            float f4 = (float)c02552_Xj.ajh();
            float f5 = (float)c02552_Xj.aji();
            float f6 = (float)c02552_Xj.ajj();
            float f7 = (float)c02552_Xj.ajk();
            switch (this.aSW) {
                default: {
                    n += this.a(nArray, f2, f3, f7, n);
                    n += this.a(nArray, f2, f3, f4, n);
                    n += this.a(nArray, f5, f3, f4, n);
                    this.a(nArray, f5, f3, f7, n);
                    break;
                }
                case UP: {
                    n += this.a(nArray, f2, f6, f4, n);
                    n += this.a(nArray, f2, f6, f7, n);
                    n += this.a(nArray, f5, f6, f7, n);
                    this.a(nArray, f5, f6, f4, n);
                    break;
                }
                case EAST: {
                    n += this.a(nArray, f5, f6, f7, n);
                    n += this.a(nArray, f5, f3, f7, n);
                    n += this.a(nArray, f5, f3, f4, n);
                    this.a(nArray, f5, f6, f4, n);
                    break;
                }
                case WEST: {
                    n += this.a(nArray, f2, f6, f4, n);
                    n += this.a(nArray, f2, f3, f4, n);
                    n += this.a(nArray, f2, f3, f7, n);
                    this.a(nArray, f2, f6, f7, n);
                    break;
                }
                case NORTH: {
                    n += this.a(nArray, f5, f6, f4, n);
                    n += this.a(nArray, f5, f3, f4, n);
                    n += this.a(nArray, f2, f3, f4, n);
                    this.a(nArray, f2, f6, f4, n);
                    break;
                }
                case SOUTH: {
                    n += this.a(nArray, f2, f6, f7, n);
                    n += this.a(nArray, f2, f3, f7, n);
                    n += this.a(nArray, f5, f3, f7, n);
                    this.a(nArray, f5, f6, f7, n);
                }
            }
            return nArray;
        }

        private int a(int[] nArray, float f2, float f3, float f4, int n) {
            nArray[n] = Float.floatToRawIntBits(f2);
            nArray[n + 1] = Float.floatToRawIntBits(f3);
            nArray[n + 2] = Float.floatToRawIntBits(f4);
            return 3;
        }

        @Override
        public int[] acP() {
            return this.aSX;
        }

        @Override
        public RenderDirection acQ() {
            return this.aSW;
        }

        @Override
        public String acR() {
            return null;
        }

        @Override
        public Object acS() {
            return null;
        }

        public static List<C02415_VE> apr() {
            return Arrays.asList(new N04723_b(RenderDirection.DOWN), new N04723_b(RenderDirection.UP), new N04723_b(RenderDirection.NORTH), new N04723_b(RenderDirection.SOUTH), new N04723_b(RenderDirection.WEST), new N04723_b(RenderDirection.EAST));
        }

        public static List<C02415_VE> d(C02552_Xj c02552_Xj) {
            return Arrays.asList(new N04723_b(RenderDirection.DOWN, c02552_Xj), new N04723_b(RenderDirection.UP, c02552_Xj), new N04723_b(RenderDirection.NORTH, c02552_Xj), new N04723_b(RenderDirection.SOUTH, c02552_Xj), new N04723_b(RenderDirection.WEST, c02552_Xj), new N04723_b(RenderDirection.EAST, c02552_Xj));
        }
    }

    private static class N04722_a {
        private final RenderDirection facing;
        private final float x1;
        private final float y1;
        private final float avh;
        private final float x2;
        private final float y2;
        private final float aSV;

        public N04722_a(RenderDirection renderDirection, float f2, float f3, float f4, float f5, float f6, float f7) {
            this.facing = renderDirection;
            this.x1 = f2;
            this.y1 = f3;
            this.avh = f4;
            this.x2 = f5;
            this.y2 = f6;
            this.aSV = f7;
        }

        public RenderDirection kJ() {
            return this.facing;
        }

        public boolean apf() {
            return C03648_aai.isFloatAlmostEqual(this.y1, this.y2);
        }

        public boolean apg() {
            return C03648_aai.isFloatAlmostEqual(this.x1, this.x2);
        }

        public boolean aph() {
            return C03648_aai.isFloatAlmostEqual(this.avh, this.aSV);
        }

        public RenderDirection.N03429_a api() {
            if (!this.apg()) {
                return RenderDirection.N03429_a.X;
            }
            if (!this.apf()) {
                return RenderDirection.N03429_a.Y;
            }
            if (!this.aph()) {
                return RenderDirection.N03429_a.Z;
            }
            return null;
        }

        public float apj() {
            return Math.max(this.x1 - this.x2, Math.max(Math.abs(this.y1 - this.y2), Math.abs(this.avh - this.aSV)));
        }

        public float apk() {
            return Math.min(this.x1, this.x2);
        }

        public float apl() {
            return Math.min(this.y1, this.y2);
        }

        public float apm() {
            return Math.min(this.avh, this.aSV);
        }

        public float apn() {
            return Math.max(this.x1, this.x2);
        }

        public float apo() {
            return Math.max(this.y1, this.y2);
        }

        public float app() {
            return Math.max(this.avh, this.aSV);
        }

        public boolean a(N04722_a n04722_a) {
            return C03648_aai.isFloatAlmostEqual(this.apk(), n04722_a.apk()) && C03648_aai.isFloatAlmostEqual(this.apn(), n04722_a.apn()) && C03648_aai.isFloatAlmostEqual(this.apl(), n04722_a.apl()) && C03648_aai.isFloatAlmostEqual(this.apo(), n04722_a.apo()) && C03648_aai.isFloatAlmostEqual(this.apm(), n04722_a.apm()) && C03648_aai.isFloatAlmostEqual(this.app(), n04722_a.app());
        }
    }
}

