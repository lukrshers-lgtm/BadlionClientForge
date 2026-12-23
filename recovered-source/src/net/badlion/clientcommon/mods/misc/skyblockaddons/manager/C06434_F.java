/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.Lists
 *  org.jetbrains.annotations.NotNull
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3i
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02932_aEr;
import net.badlion.a.C02933_aEs;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04147_akD;
import net.badlion.a.C04149_akF;
import net.badlion.a.C04610_asq;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05234_fe;
import net.badlion.a.C05265_gI;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06484_z;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06936_aV;
import net.badlion.clientcommon.util.C07002_bi;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.C07034_ci;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL11;

public class C06434_F
extends C04054_aiQ {
    private static final C02474_WK bnG = C05125_db.jd.n("skyblockaddons", "toxicrainslime.png");
    private static final C02474_WK bnH = C05125_db.jd.n("skyblockaddons", "blankenderman.png");
    private static final C02474_WK bnI = C05125_db.jd.n("skyblockaddons", "blankenderchest.png");
    private static final C02474_WK bnJ = C05125_db.jd.n("skyblockaddons", "critical.png");
    private static final C02474_WK bnK = C05125_db.jd.dY("textures/entity/beacon_beam.png");
    private static final C02797_aCO bnL = new C02797_aCO(-1);
    private static final C02797_aCO bnM = new C02797_aCO(0x68000000);
    private static final C02797_aCO bnN = new C02797_aCO(C02489_WZ.DARK_RED.getModColor().Ay());
    public static final C02797_aCO bnO = new C02797_aCO(0.10980392f, 0.7294118f, 0.25490198f, 1.0f);
    private final Cache<Integer, List<List<C02554_Xl>>> bnP = Caffeine.newBuilder().expireAfterWrite(5L, TimeUnit.SECONDS).build();
    private int bnQ = 0;

    public boolean aGs() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && C04617_asx.isOnSkyblock() && C05125_db.minecraft.UT() == null && c04083_ait.greenEnderChests.isTrue() && C04617_asx.getCurrentLocation() == C04617_asx.DRAGONS_NEST;
    }

    public boolean aGt() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && C04617_asx.isOnSkyblock() && c04083_ait.changeZealotColor.isTrue() && C04617_asx.getCurrentLocation() == C04617_asx.DRAGONS_NEST;
    }

    public C02474_WK aGu() {
        return bnH;
    }

    public C02474_WK aGv() {
        return bnG;
    }

    public void aGw() {
        C05125_db.minecraft.UN().q(bnI);
    }

    public void aGx() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        C06908_U c06908_U = c04083_ait.changeZealotColorColor.Ay();
        C05125_db.iW.q((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f);
    }

    public C02797_aCO aGy() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.changeZealotColorColor;
    }

    public void aGz() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        C06908_U c06908_U = c04083_ait.changeEnderchestColor.Ay();
        C05125_db.iW.q((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f);
    }

    public C06908_U aGA() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.changeEnderchestColor.Ay();
    }

    @C02746_aBQ
    public boolean shouldOverrideNightVisionBrightness() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && C04617_asx.isOnSkyblock() && c04083_ait.avoidBlinkingNightVision.isTrue();
    }

    public boolean aGB() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && C04617_asx.isOnSkyblock() && c04083_ait.disableMinionLocationWarning.isTrue();
    }

    @C02746_aBQ
    public static boolean shouldRenderMountHealth() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.isEnabled()) {
            return true;
        }
        if (!C04617_asx.isOnSkyblock()) {
            return true;
        }
        return c04083_ait.hidePetHealthBar.getValue() == false;
    }

    @C02746_aBQ
    public boolean shouldRenderGreenBow(@NotNull C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || !c02374_UQ.YL().l(c02444_Vh)) {
            return false;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.isEnabled() || !C04617_asx.isOnSkyblock() || c04083_ait.turnBowGreenToxicArrowPoison.isFalse() || !C04083_ait.bhc.aFX() || c02444_Vh.isEmpty() || !c02444_Vh.kC().aab()) {
            return false;
        }
        if (bl && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().isTrue()) {
            List<C02804_aCV> list = C05125_db.getInstance().eY().a(C03374_aNI.BOW);
            if (list == null || list.isEmpty()) {
                return false;
            }
            C02804_aCV c02804_aCV = list.get(0);
            C02933_aEs c02933_aEs = C02932_aEr.cxH.get(c02804_aCV.brL());
            return c02933_aEs != null && c02804_aCV.isActive() && (c06936_aV.isFirstPerson() || c06936_aV == C06936_aV.GUI);
        }
        return true;
    }

    public List<C02554_Xl> a(C02554_Xl c02554_Xl, RenderDirection renderDirection) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.isEnabled() || !C04617_asx.isOnSkyblock() || c04083_ait.showBuildersWandOverlay.isFalse()) {
            return Collections.emptyList();
        }
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
        String string = C04610_asq.ad(c02444_Vh);
        if (string == null || !string.equals("BUILDERS_WAND")) {
            return Collections.emptyList();
        }
        C02540_XX c02540_XX = C05125_db.minecraft.kA().k(c02554_Xl).alX();
        if (c02540_XX.akL() || c02540_XX.afO()) {
            return Collections.emptyList();
        }
        c02554_Xl = c02554_Xl.M(renderDirection.getVector().x(), renderDirection.getVector().y(), renderDirection.getVector().z());
        if (!C05125_db.minecraft.kA().k(c02554_Xl).alX().akL()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = Lists.newArrayList((Object[])new C02554_Xl[]{c02554_Xl});
        ArrayList<C02554_Xl> arrayList2 = Lists.newArrayList((Object[])new C02554_Xl[]{c02554_Xl});
        ArrayList arrayList3 = Lists.newArrayList((Object[])new C02554_Xl[]{c02554_Xl});
        while (!arrayList2.isEmpty()) {
            ArrayList<C02554_Xl> arrayList4 = new ArrayList<C02554_Xl>();
            for (C02554_Xl c02554_Xl2 : arrayList2) {
                List<C02554_Xl> list = this.a(c02554_Xl2, c02540_XX, renderDirection, arrayList3);
                for (C02554_Xl c02554_Xl3 : list) {
                    arrayList.add(c02554_Xl3);
                    if (arrayList.size() > 164) {
                        return Collections.emptyList();
                    }
                    arrayList4.add(c02554_Xl3);
                }
            }
            arrayList2 = arrayList4;
        }
        return arrayList;
    }

    public List<C02554_Xl> b(C02554_Xl c02554_Xl, RenderDirection renderDirection) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.isEnabled() || !C04617_asx.isOnSkyblock() || c04083_ait.showBuildersRulerOverlay.isFalse()) {
            return Collections.emptyList();
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02444_Vh c02444_Vh = c02374_UQ.YL();
        String string = C04610_asq.ad(c02444_Vh);
        if (string == null || !string.equals("BUILDERS_RULER")) {
            return Collections.emptyList();
        }
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        C02541_XY c02541_XY = c02599_Yd.k(c02554_Xl);
        C02540_XX c02540_XX = c02541_XY.alX();
        if (c02540_XX.akL() || c02540_XX.afO()) {
            return Collections.emptyList();
        }
        if (c02541_XY.amp() || c02541_XY.amq()) {
            return Collections.emptyList();
        }
        boolean bl = c02374_UQ.lL();
        if (!bl) {
            c02554_Xl = c02554_Xl.M(0, 1, 0);
            c02541_XY = c02599_Yd.k(c02554_Xl);
            c02540_XX = c02541_XY.alX();
        }
        if (!c02541_XY.alX().akL() && !bl) {
            return Collections.emptyList();
        }
        if (!bl && (c02541_XY.amp() || c02541_XY.amq())) {
            return Collections.emptyList();
        }
        ArrayList arrayList = Lists.newArrayList((Object[])new C02554_Xl[]{c02554_Xl});
        for (int i = 0; i < 239; ++i) {
            C02554_Xl c02554_Xl2 = c02554_Xl.a(renderDirection, i + 1);
            C02541_XY c02541_XY2 = c02599_Yd.k(c02554_Xl2);
            C02541_XY c02541_XY3 = c02599_Yd.k(c02554_Xl2.M(0, 1, 0));
            C02540_XX c02540_XX2 = c02541_XY2.alX();
            if (!c02540_XX.equals(c02540_XX2) || c02540_XX2.akL() && bl || bl && c02541_XY3.amp() || bl && (c02541_XY2.amp() || c02541_XY2.amq()) || !c02540_XX2.akL() && !bl) break;
            arrayList.add(c02554_Xl2);
        }
        return arrayList;
    }

    public List<List<C02554_Xl>> b(C02541_XY c02541_XY, C02554_Xl c02554_Xl) {
        List list;
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.isEnabled() || !C04617_asx.isOnSkyblock() || c04083_ait.jungleAxeTreecapitatorIndicator.isFalse() || c02541_XY == null || !c02541_XY.alX().akq()) {
            return null;
        }
        String string = C04610_asq.ad(C05125_db.minecraft.UQ().YL());
        int n = 0;
        if ("TREECAPITATOR_AXE".equals(string)) {
            n = 35;
        } else if ("JUNGLE_AXE".equals(string)) {
            n = 10;
        }
        if (n == 0) {
            return null;
        }
        if (this.bnQ != n) {
            this.bnP.invalidateAll();
            this.bnQ = n;
        }
        if ((list = (List)this.bnP.getIfPresent((Object)c02554_Xl.ajn())) != null) {
            return list;
        }
        ArrayList<C02554_Xl> arrayList = new ArrayList<C02554_Xl>();
        ArrayList<C02554_Xl> arrayList2 = new ArrayList<C02554_Xl>();
        ArrayList arrayList3 = new ArrayList();
        ArrayList<List<C02554_Xl>> arrayList4 = new ArrayList<List<C02554_Xl>>();
        arrayList2.add(c02554_Xl);
        arrayList.add(c02554_Xl);
        ArrayList<C02554_Xl> arrayList5 = Lists.newArrayList((Object[])new C02554_Xl[]{c02554_Xl});
        while (arrayList5 != null && !arrayList5.isEmpty()) {
            ArrayList<C02554_Xl> arrayList6 = new ArrayList<C02554_Xl>();
            for (C02554_Xl c02554_Xl2 : arrayList5) {
                arrayList6.addAll(this.a(c02554_Xl2, arrayList));
            }
            if (arrayList2.size() + arrayList6.size() <= n) {
                arrayList2.addAll(arrayList6);
                arrayList5 = arrayList6;
                continue;
            }
            arrayList3.addAll(arrayList6);
            arrayList5 = null;
        }
        arrayList4.add(arrayList2);
        arrayList4.add(arrayList3);
        this.bnP.put((Object)c02554_Xl.ajn(), arrayList4);
        return arrayList4;
    }

    public List<C02554_Xl> a(C02554_Xl c02554_Xl, List<C02554_Xl> list) {
        int[] nArray;
        ArrayList<C02554_Xl> arrayList = new ArrayList<C02554_Xl>();
        for (int n : nArray = new int[]{-1, 0, 1}) {
            for (int n2 : nArray) {
                for (int n3 : nArray) {
                    C02554_Xl c02554_Xl2;
                    if (n == 0 && n2 == 0 && n3 == 0 || this.a(list, c02554_Xl2 = c02554_Xl.M(n, n2, n3))) continue;
                    list.add(c02554_Xl2);
                    C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl2);
                    if (!c02541_XY.alX().akq()) continue;
                    arrayList.add(c02554_Xl2);
                }
            }
        }
        return arrayList;
    }

    private boolean a(List<C02554_Xl> list, C02554_Xl c02554_Xl) {
        for (C02554_Xl c02554_Xl2 : list) {
            if (c02554_Xl2.ajn() != c02554_Xl.ajn()) continue;
            return true;
        }
        return false;
    }

    public List<C02554_Xl> a(C02554_Xl c02554_Xl, C02540_XX c02540_XX, RenderDirection renderDirection, List<C02554_Xl> list) {
        int[] nArray;
        ArrayList<C02554_Xl> arrayList = new ArrayList<C02554_Xl>();
        for (int n : nArray = new int[]{-1, 0, 1}) {
            for (int n2 : nArray) {
                for (int n3 : nArray) {
                    C02554_Xl c02554_Xl2;
                    if (renderDirection.getAxis() == RenderDirection.N03429_a.X && n != 0 || renderDirection.getAxis() == RenderDirection.N03429_a.Y && n2 != 0 || renderDirection.getAxis() == RenderDirection.N03429_a.Z && n3 != 0) continue;
                    int n4 = 0;
                    if (n == 0) {
                        ++n4;
                    }
                    if (n2 == 0) {
                        ++n4;
                    }
                    if (n3 == 0) {
                        ++n4;
                    }
                    if (n4 != 2 || this.a(list, c02554_Xl2 = c02554_Xl.M(n, n2, n3))) continue;
                    list.add(c02554_Xl2);
                    C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl2);
                    if (!c02541_XY.alX().akL()) continue;
                    C02554_Xl c02554_Xl3 = c02554_Xl2.M(-renderDirection.getVector().x(), -renderDirection.getVector().y(), -renderDirection.getVector().z());
                    C02541_XY c02541_XY2 = C05125_db.minecraft.kA().k(c02554_Xl3);
                    if (!c02540_XX.equals(c02541_XY2.alX())) continue;
                    arrayList.add(c02554_Xl2);
                }
            }
        }
        return arrayList;
    }

    public boolean aGC() {
        int n = C05125_db.minecraft.getGameSettings().agQ().getKeyCode();
        boolean bl = false;
        try {
            bl = n < 0 ? C05125_db.minecraft.cG(n + 100) : C05125_db.minecraft.isKeyDown(n);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return bl;
    }

    public int a(C02367_UJ c02367_UJ, int n) {
        C04149_akF c04149_akF;
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        Integer n2 = this.u(c02367_UJ);
        if (n2 != null) {
            return n2;
        }
        if (c02367_UJ instanceof C02374_UQ && c04083_ait.isEnabled() && c04083_ait.criticalDungeonTeammates.isTrue() && C04617_asx.isInDungeon() && (c04149_akF = C04083_ait.bhE.aIR().get(((C02374_UQ)c02367_UJ).getName())) != null) {
            if (c04149_akF.isCritical()) {
                return C02489_WZ.RED.getColor();
            }
            if (c04149_akF.aJF()) {
                return C02489_WZ.YELLOW.getColor();
            }
        }
        return n;
    }

    public void cX(float f2) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.aCR().cM(f2);
        C04083_ait.bhA.db(f2);
        if (C04617_asx.isOnSkyblock()) {
            double d2;
            double d3;
            Object object;
            double d4;
            double d5;
            double d6;
            Set<Vector3i> set;
            if (c04083_ait.radiusShowcase.isTrue()) {
                C04083_ait.bhP.aEF();
            }
            if (C04617_asx.isInDungeon() && c04083_ait.criticalDungeonTeammates.isTrue()) {
                set = C05125_db.minecraft.Vk();
                double d7 = set.Xy() + (set.lO() - set.Xy()) * (double)f2;
                double d8 = set.Xz() + (set.lP() - set.Xz()) * (double)f2;
                double d9 = set.XA() + (set.lQ() - set.XA()) * (double)f2;
                int n = 25;
                for (Map.Entry<String, C04149_akF> entry : C04083_ait.bhE.aIR().entrySet()) {
                    double vector3d2;
                    C04149_akF c04149_akF = entry.getValue();
                    C02374_UQ c02374_UQ = C05125_db.minecraft.kA().eU(entry.getKey());
                    if (c02374_UQ == null) continue;
                    d6 = c02374_UQ.Xy() + (c02374_UQ.lO() - c02374_UQ.Xy()) * (double)f2;
                    d5 = c02374_UQ.Xz() + (c02374_UQ.lP() - c02374_UQ.Xz()) * (double)f2;
                    d4 = c02374_UQ.XA() + (c02374_UQ.lQ() - c02374_UQ.XA()) * (double)f2;
                    d6 -= d7;
                    d5 -= d8;
                    d4 -= d9;
                    if (c02374_UQ.lL()) {
                        d5 -= (double)0.65f;
                    }
                    d5 += (double)(c02374_UQ.getHeight() / 2.0f + 0.25f);
                    float f3 = 1.6f;
                    float f4 = 0.016666668f * f3;
                    C05125_db.iW.aet();
                    List<C02804_aCV> list = C05125_db.getInstance().eY().H(c02374_UQ.WM());
                    boolean bl = false;
                    if (list != null) {
                        for (C02804_aCV f9 : list) {
                            if (f9.brw() != C03374_aNI.INSIDER_NAMETAG_MESSAGE) continue;
                            bl = true;
                            break;
                        }
                    }
                    boolean bl2 = true;
                    C02374_UQ object32 = C05125_db.minecraft.UQ();
                    double f10 = c02374_UQ.lO() - object32.lO();
                    if (f10 * f10 + (bl = c02374_UQ.lP() - object32.lP()) * bl + (vector3d2 = c02374_UQ.lQ() - object32.lQ()) * vector3d2 > 100.0) {
                        bl2 = false;
                    }
                    C05125_db.iW.z(d6, d5 + (bl ? 2.4 : 2.1) + (bl2 ? 0.0 : -0.3), d4);
                    if (!C05125_db.getInstance().fr().is1_17AndUp()) {
                        GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
                    }
                    object = C05125_db.minecraft.getRenderManager();
                    float d18 = -object.getPlayerViewY();
                    float f5 = object.getPlayerViewX();
                    C05125_db.iW.A(d18, 0.0f, 1.0f, 0.0f);
                    C05125_db.iW.A(f5, 1.0f, 0.0f, 0.0f);
                    C05125_db.iW.r(-f4, -f4, f4);
                    C05125_db.iW.adX();
                    C05125_db.iW.dM(false);
                    C05125_db.iW.adY();
                    C05125_db.iW.aea();
                    C05125_db.iW.n(770, 771, 1, 0);
                    C05125_db.iW.aen();
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    C05125_db.iW.adU();
                    if (c04083_ait.criticalDungeonTeammates.isTrue() && !c04149_akF.aJG() && (c04149_akF.isCritical() || c04149_akF.aJF())) {
                        C02496_Wg d19 = C05125_db.ja;
                        C05125_db.minecraft.UN().q(bnJ);
                        d19.a(7, C02496_Wg.N03373_a.POSITION_TEX);
                        d19.A((float)(-n) / 2.0f, (float)(-n) / 2.0f, 0.0).b(0.0, 0.0).endVertex();
                        d19.A((float)(-n) / 2.0f, (float)n / 2.0f, 0.0).b(0.0, 1.0).endVertex();
                        d19.A((float)n / 2.0f, (float)n / 2.0f, 0.0).b(1.0, 1.0).endVertex();
                        d19.A((float)n / 2.0f, (float)(-n) / 2.0f, 0.0).b(1.0, 0.0).endVertex();
                        d19.RI();
                        String string = "";
                        if (c04149_akF.aJF()) {
                            string = "LOW";
                        } else if (c04149_akF.isCritical()) {
                            string = "CRITICAL";
                        }
                        C05125_db.minecraft.UP().c(string, (float)(-C05125_db.minecraft.UP().cq(string)) / 2.0f, (float)n / 2.0f + 2.0f, -1, true);
                    }
                    C05125_db.iW.adZ();
                    C05125_db.iW.dM(true);
                    C05125_db.iW.aeb();
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    C05125_db.iW.aeu();
                }
            } else if (C04617_asx.isInDungeon() && C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDf()) {
                this.aGD();
            }
            if (C04617_asx.isInDungeon() && c04083_ait.dungeonTeamNameHighlight.isTrue()) {
                set = C04083_ait.bhE.aIR().entrySet().iterator();
                while (set.hasNext()) {
                    Map.Entry entry = (Map.Entry)set.next();
                    C04149_akF c04149_akF = (C04149_akF)entry.getValue();
                    C02374_UQ c02374_UQ = C05125_db.minecraft.kA().eU((String)entry.getKey());
                    if (c02374_UQ == null) continue;
                    d3 = c02374_UQ.Xy() + (c02374_UQ.lO() - c02374_UQ.Xy()) * (double)f2;
                    d2 = c02374_UQ.Xz() + (c02374_UQ.lP() - c02374_UQ.Xz()) * (double)f2;
                    double d13 = c02374_UQ.XA() + (c02374_UQ.lQ() - c02374_UQ.XA()) * (double)f2;
                    if (C05125_db.getInstance().getWrapper().getActiveModProfile().getLevelHead().isEnabled()) {
                        d2 += 0.15;
                    }
                    float f7 = 1.0f;
                    if (C04083_ait.s(c02374_UQ)) {
                        f7 = C04083_ait.t(c02374_UQ);
                    }
                    C07034_ci.a(d3, d2 + (double)(2.0f * f7) + 1.0, d13, (Object)((Object)C02489_WZ.YELLOW) + "[" + c04149_akF.aJE().getFirstLetter() + "] " + (Object)((Object)C02489_WZ.GREEN) + c04149_akF.getName(), false, true, false, true, f2);
                }
            }
            if (C04617_asx.getCurrentLocation() == C04617_asx.DWARVEN_MINES && c04083_ait.puzzlerSolver.isTrue() && (set = C04083_ait.bhm.aFN()) != null) {
                C05125_db.iW.aeo();
                C05125_db.iW.adU();
                C05125_db.iW.aea();
                C05125_db.iW.n(770, 771, 1, 0);
                C06910_W.a(c04083_ait.puzzlerSolverColor.Ay());
                C05125_db.iW.aet();
                Vector3d vector3d = C07002_bi.l(C05125_db.ja.aff());
                C05125_db.iW.b((Vector3dc)vector3d.negate());
                C02496_Wg c02496_Wg = C05125_db.ja;
                c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
                c02496_Wg.A((double)((Vector3i)set).x + 1.01, (double)((Vector3i)set).y + 1.01, (double)((Vector3i)set).z + 1.01).endVertex();
                c02496_Wg.A((double)((Vector3i)set).x + 1.01, (double)((Vector3i)set).y + 1.01, (double)((Vector3i)set).z - 0.01).endVertex();
                c02496_Wg.A((double)((Vector3i)set).x - 0.01, (double)((Vector3i)set).y + 1.01, (double)((Vector3i)set).z - 0.01).endVertex();
                c02496_Wg.A((double)((Vector3i)set).x - 0.01, (double)((Vector3i)set).y + 1.01, (double)((Vector3i)set).z + 1.01).endVertex();
                c02496_Wg.RI();
                C05125_db.iW.aeu();
                GL11.glLineWidth((float)1.0f);
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                C05125_db.iW.aeb();
                C05125_db.iW.adU();
                C05125_db.iW.aen();
            }
            if (c04083_ait.minesOfDivanMetalDetectorHelper.isTrue() && C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation() == C04617_asx.MINES_OF_DIVAN && (set = C04083_ait.bhu.aEe()).size() == 1) {
                for (Vector3i vector3i : set) {
                    double d7;
                    C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
                    d3 = (double)vector3i.x + 0.5;
                    d2 = (double)vector3i.y + 1.5;
                    double d15 = (double)vector3i.z + 0.5;
                    double d16 = d3 - c02460_Vx.act();
                    d6 = d2 - c02460_Vx.acu();
                    d5 = d15 - c02460_Vx.acv();
                    d4 = Math.sqrt(d16 * d16 + d6 * d6 + d5 * d5);
                    String string = (int)d4 + "m\u00a7r";
                    double d17 = (double)C05125_db.minecraft.getGameSettings().agr() * 12.0;
                    if (d4 > d17) {
                        d16 = d16 / d4 * d17;
                        d6 = d6 / d4 * d17;
                        d5 = d5 / d4 * d17;
                        d4 = d17;
                    }
                    float f8 = ((float)d4 * 0.1f + 1.0f) * 0.0266f;
                    String string2 = "Metal";
                    float f6 = -c02460_Vx.getPlayerViewY();
                    float f7 = c02460_Vx.getPlayerViewX();
                    float f9 = 180.0f;
                    Vector3d vector3d = C05125_db.minecraft.UQ().Zq();
                    Vector3d vector3d2 = C05125_db.minecraft.UQ().WN().normalize(C07002_bi.bBT());
                    Vector3d vector3d3 = C07002_bi.Z(d3, d2, d15).sub((Vector3dc)vector3d);
                    object = vector3d2.mul(vector3d3.dot((Vector3dc)vector3d2), C07002_bi.bBT());
                    double d8 = vector3d3.length();
                    double d9 = vector3d3.sub((Vector3dc)object, C07002_bi.bBT()).lengthSquared();
                    boolean bl = d9 <= (d7 = C02524_XH.sin(10.0) * d8 / C02524_XH.cos(10.0));
                    String string3 = (bl ? string2 + " " : "") + "[" + string + "]";
                    C02797_aCO c02797_aCO = bnL;
                    C02797_aCO c02797_aCO2 = bnM;
                    int n = (int)(C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 10.0f, string3) / 2.0f);
                    C05125_db.iW.aet();
                    C05125_db.iW.s((float)d16, (float)d6 + 1.5f, (float)d5);
                    if (!C05125_db.getInstance().fr().is1_17AndUp()) {
                        GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
                    }
                    C05125_db.iW.A(f6, 0.0f, 1.0f, 0.0f);
                    C05125_db.iW.A(f7, 1.0f, 0.0f, 0.0f);
                    C05125_db.iW.A(f9, 0.0f, 0.0f, 1.0f);
                    C05125_db.iW.r(f8, f8, f8);
                    C05125_db.iW.aea();
                    C05125_db.iW.n(770, 771, 1, 0);
                    C05125_db.iW.aeo();
                    C05125_db.iW.dM(false);
                    C05125_db.iW.adY();
                    C05125_db.iW.ael();
                    C05125_db.iW.L(1.0f, 3.0f);
                    int n2 = 0;
                    if (!bl) {
                        n2 += 4;
                    }
                    if (c02797_aCO2.isEnabled()) {
                        C05125_db.iY.a(-n - 2, -2, n + n2, 9, c02797_aCO2);
                    }
                    C05125_db.iW.L(1.0f, 1.0f);
                    if (c02797_aCO2.isEnabled()) {
                        C05125_db.iY.f(-n - 1, -1, n + n2 - 1, 8, C06910_W.S(38, 0, 0, 0));
                    }
                    C05125_db.iW.L(1.0f, 7.0f);
                    if (c02797_aCO2.isEnabled()) {
                        C05125_db.iY.f(-n - 2, -2, n + n2, 9, C06910_W.S(40, c02797_aCO2.Ay().getRed(), c02797_aCO2.Ay().getGreen(), c02797_aCO2.Ay().getBlue()));
                    }
                    C05125_db.iW.L(1.0f, 5.0f);
                    if (c02797_aCO2.isEnabled()) {
                        C05125_db.iY.f(-n - 1, -1, n + n2 - 1, 8, C06910_W.S(38, 0, 0, 0));
                    }
                    C05125_db.iW.aem();
                    C05125_db.iW.aen();
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    n = this.a((bl ? string2 + " " : "") + "[", c02797_aCO, -n) - 1;
                    n = this.a(C02489_WZ.getTextWithoutFormattingCodes(string), c02797_aCO, n) - 1;
                    this.a("]", c02797_aCO, n);
                    C05125_db.iW.aeb();
                    C05125_db.iW.adZ();
                    C05125_db.iW.dM(true);
                    C05125_db.iW.aeu();
                }
            }
        }
    }

    @C04045_aiH
    private void b(C05234_fe c05234_fe) {
        List<C06484_z.N07955_a> list = C04083_ait.bhc.aFY();
        if (list.size() > 0) {
            this.V(list);
        }
    }

    private int a(String string, C02797_aCO c02797_aCO, int n) {
        float f2 = 2.0f * (float)C07027_cb.bCU();
        C06920_aF.glPushMatrix();
        C06920_aF.glScalef(1.0f / f2, 1.0f / f2, 1.0f);
        int n2 = (int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)n * f2, -2.0f * f2, 10.0f * f2, string, c02797_aCO, false);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)n * f2, -2.0f * f2, 10.0f * f2, string, c02797_aCO, false);
        C06920_aF.glPopMatrix();
        n2 = (int)((float)n2 / f2) + 2;
        return n2;
    }

    public Integer u(C02367_UJ c02367_UJ) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.isEnabled()) {
            return null;
        }
        if (c02367_UJ.WD()) {
            int n;
            if (!C04617_asx.isInDungeon() || c02367_UJ.lb()) {
                return null;
            }
            if (c04083_ait.realLividTracker.isTrue() && (n = C04083_ait.bhE.aIF()) != -1 && c02367_UJ.WC() == n) {
                return C04083_ait.bhE.aIG();
            }
        }
        return null;
    }

    public void aGD() {
        if (C04147_akD.bsm.isEmpty()) {
            return;
        }
        C05125_db.iW.aet();
        C05125_db.iW.aeo();
        C05125_db.iW.dM(false);
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        Vector3d vector3d = C07002_bi.l(C05125_db.ja.aff());
        C05125_db.iW.b((Vector3dc)vector3d.negate());
        C05125_db.iW.ci(4.0f);
        C02496_Wg c02496_Wg = C05125_db.ja;
        C06908_U c06908_U = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().tripwireColor.Ay();
        for (Map.Entry<Long, C02541_XY> entry : C04147_akD.bsm.entrySet()) {
            C02541_XY c02541_XY;
            RenderDirection renderDirection;
            C02554_Xl c02554_Xl = C05125_db.jd.n(entry.getKey());
            if (c02554_Xl == null || (renderDirection = (c02541_XY = entry.getValue()).g(c02554_Xl)) == null) continue;
            c02496_Wg.a(3, C02496_Wg.N03373_a.POSITION_COLOR);
            if (renderDirection.getAxis() == RenderDirection.N03429_a.X) {
                c02496_Wg.A((double)c02554_Xl.getX() - 0.5, (double)c02554_Xl.getY() + 0.2, (double)c02554_Xl.getZ() + 0.5).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
                c02496_Wg.A((double)c02554_Xl.getX() + 1.5, (double)c02554_Xl.getY() + 0.2, (double)c02554_Xl.getZ() + 0.5).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
            } else if (renderDirection.getAxis() == RenderDirection.N03429_a.Z) {
                c02496_Wg.A((double)c02554_Xl.getX() + 0.5, (double)c02554_Xl.getY() + 0.2, (double)c02554_Xl.getZ() - 0.5).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
                c02496_Wg.A((double)c02554_Xl.getX() + 0.5, (double)c02554_Xl.getY() + 0.2, (double)c02554_Xl.getZ() + 1.5).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
            }
            c02496_Wg.RI();
        }
        C05125_db.iW.ci(1.0f);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
        C05125_db.iW.dM(true);
        C05125_db.iW.adZ();
        C05125_db.iW.aeu();
    }

    private void V(List<C06484_z.N07955_a> list) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        if (C05125_db.minecraft.UT() == null || c02374_UQ.Zi() == null) {
            list.clear();
            return;
        }
        Iterator<C06484_z.N07955_a> iterator = list.iterator();
        while (iterator.hasNext()) {
            C06484_z.N07955_a n07955_a = iterator.next();
            if (System.currentTimeMillis() >= n07955_a.getTime() + 7000L) {
                iterator.remove();
                continue;
            }
            boolean bl = false;
            List<C02444_Vh> list2 = c02374_UQ.YN().getContents();
            for (int i = 0; i < list2.size(); ++i) {
                C02448_Vl c02448_Vl;
                C02444_Vh c02444_Vh = c02374_UQ.YN().cJ(i);
                if (c02444_Vh.isEmpty() || !n07955_a.sW().getInternalName().startsWith(C04083_ait.bhy.K(c02444_Vh))) continue;
                bl = true;
                int n = i;
                if (n < 9) {
                    n += 36;
                }
                C02438_Vb c02438_Vb = c02374_UQ.Zi();
                int n2 = n;
                if (c02438_Vb.ZV() <= 0) {
                    n2 += Math.abs(c02438_Vb.ZV());
                }
                if ((c02448_Vl = c02374_UQ.Zi().cK(n2)) == null) continue;
                this.b(c02448_Vl);
            }
            if (bl) continue;
            iterator.remove();
        }
    }

    private void b(C02448_Vl c02448_Vl) {
        int n = C05125_db.minecraft.UT().getGuiLeft();
        int n2 = C05125_db.minecraft.UT().afU();
        C05125_db.iW.aet();
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        C05265_gI.c(c02448_Vl.getX() + n, c02448_Vl.getY() + n2, 16.0f, 16.0f, 1.8f, bnN);
        C05125_db.iW.adT();
        C05125_db.iW.aeb();
        C05125_db.iW.aeu();
    }

    public Object aGE() {
        return bnI.getResourceLocation();
    }
}

