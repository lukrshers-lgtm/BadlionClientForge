/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02478_WO;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02869_aDh;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C02889_aEA;
import net.badlion.a.C02933_aEs;
import net.badlion.a.C02934_aEt;
import net.badlion.a.C02935_aEu;
import net.badlion.a.C02936_aEv;
import net.badlion.a.C02938_aEx;
import net.badlion.a.C02939_aEy;
import net.badlion.a.C02940_aEz;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.ModelBatchRenderer;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06936_aV;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class C02932_aEr {
    private static final Logger LOGGER = LogManager.getLogger(C02932_aEr.class);
    @C02746_aBQ
    public static UUID uuid;
    private static C06936_aV cxG;
    public static final Map<C02806_aCX, C02933_aEs> cxH;
    public static final List<C02935_aEu> cxI;
    private static final C02474_WK cxJ;

    public static void a(C02807_aCY c02807_aCY) {
        for (C03379_aNN c03379_aNN : c02807_aCY.bsE().values()) {
            if (!c03379_aNN.buJ().isItemType()) continue;
            C02933_aEs c02933_aEs = null;
            Map<String, C02874_aDm> map = c02807_aCY.bsC().btU().get((Object)c03379_aNN.buJ());
            if (map == null) {
                LOGGER.error("Could not find models for type: {}", (Object)c03379_aNN.buJ());
                continue;
            }
            C02874_aDm c02874_aDm = map.get(c03379_aNN.bHJ());
            if (c02874_aDm == null) {
                LOGGER.error("Could not find model for type: {} id: {} model: '{}'", (Object)c03379_aNN.buJ(), (Object)c03379_aNN.brv(), (Object)c03379_aNN.bHJ());
                continue;
            }
            if (c03379_aNN.buJ() == C03374_aNI.SWORD) {
                if (c03379_aNN.bHI() != null) {
                    c02933_aEs = new C02938_aEx(c03379_aNN, c02874_aDm);
                } else {
                    C02889_aEA c02889_aEA;
                    if (!c03379_aNN.bHB().bHZ()) {
                        c02889_aEA = new C02889_aEA(c03379_aNN, c02874_aDm);
                        if (c03379_aNN.bHB().bHV()) {
                            c02889_aEA.bvB();
                        }
                    } else {
                        c02889_aEA = new C02939_aEy(c03379_aNN, c02874_aDm);
                    }
                    c02933_aEs = c02889_aEA;
                }
            } else if (c03379_aNN.buJ() == C03374_aNI.BOW) {
                c02933_aEs = c03379_aNN.bHI() != null ? new C02934_aEt(c03379_aNN, c02874_aDm) : new C02936_aEv(c03379_aNN, c02874_aDm);
            } else if (C05125_db.getInstance().fr().is1_12AndUp() && c03379_aNN.buJ() == C03374_aNI.SHIELD) {
                c02933_aEs = new C02940_aEz(c03379_aNN, c02874_aDm);
            }
            if (c02933_aEs == null) continue;
            cxH.put(new C02806_aCX(c03379_aNN.brv(), c03379_aNN.buJ()), c02933_aEs);
        }
    }

    @C02746_aBQ
    public static C06936_aV getTransform() {
        return cxG;
    }

    @C02746_aBQ
    public static void setTransform(C06936_aV c06936_aV) {
        cxG = c06936_aV;
    }

    public static boolean as(C02444_Vh c02444_Vh) {
        C02804_aCV c02804_aCV;
        C02933_aEs c02933_aEs;
        List<C02804_aCV> list;
        C02374_UQ c02374_UQ;
        boolean bl;
        if (cxG == null) {
            return false;
        }
        if (cxG == C06936_aV.GUI && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getGuiItemCosmetics().isFalse()) {
            cxG = null;
            return false;
        }
        boolean bl2 = bl = cxG.isFirstPerson() || cxG == C06936_aV.GUI;
        if (uuid == null && !bl) {
            return false;
        }
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return false;
        }
        C02374_UQ c02374_UQ2 = C05125_db.minecraft.UQ();
        bl = bl || c02374_UQ2.WM().equals(uuid);
        C02374_UQ c02374_UQ3 = c02374_UQ = bl ? c02374_UQ2 : c02599_Yd.q(uuid);
        if (c02374_UQ == null) {
            return false;
        }
        if (c02374_UQ.cB() && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideCosmeticsInEmotes().isTrue() && cxG.isThirdPerson()) {
            return false;
        }
        C03374_aNI c03374_aNI = C02932_aEr.av(c02444_Vh);
        if (c03374_aNI == null) {
            return C02932_aEr.hn(false);
        }
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        List<C02804_aCV> list2 = list = bl ? c02807_aCY.a(c03374_aNI) : c02807_aCY.a(uuid, c03374_aNI);
        if (list != null && !list.isEmpty() && (c02933_aEs = cxH.get((c02804_aCV = list.get(0)).brL())) != null) {
            C06920_aF.N08490_b n08490_b = null;
            if (C06920_aF.cFS) {
                C06920_aF.cFS = false;
                n08490_b = ModelBatchRenderer.Ok().Of();
            }
            boolean bl3 = C02932_aEr.a(c02933_aEs, c02374_UQ, c02444_Vh, cxG, c02804_aCV);
            if (n08490_b != null) {
                n08490_b.close();
                C06920_aF.cFS = true;
            }
            return C02932_aEr.hn(bl3);
        }
        return C02932_aEr.hn(false);
    }

    public static boolean at(C02444_Vh c02444_Vh) {
        C02804_aCV c02804_aCV;
        C02933_aEs c02933_aEs;
        List<C02804_aCV> list;
        C02374_UQ c02374_UQ;
        boolean bl;
        if (cxG == null) {
            return false;
        }
        if (cxG == C06936_aV.GUI && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getGuiItemCosmetics().isFalse()) {
            cxG = null;
            return false;
        }
        boolean bl2 = bl = cxG.isFirstPerson() || cxG == C06936_aV.GUI;
        if (uuid == null && !bl) {
            return false;
        }
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return false;
        }
        C02374_UQ c02374_UQ2 = C05125_db.minecraft.UQ();
        bl = bl || c02374_UQ2.WM().equals(uuid);
        C02374_UQ c02374_UQ3 = c02374_UQ = bl ? c02374_UQ2 : c02599_Yd.q(uuid);
        if (c02374_UQ == null) {
            return false;
        }
        if (c02374_UQ.cB() && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideCosmeticsInEmotes().isTrue() && cxG.isThirdPerson()) {
            return false;
        }
        C03374_aNI c03374_aNI = C02932_aEr.av(c02444_Vh);
        if (c03374_aNI == null) {
            return C02932_aEr.hn(false);
        }
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        List<C02804_aCV> list2 = list = bl ? c02807_aCY.a(c03374_aNI) : c02807_aCY.a(uuid, c03374_aNI);
        if (list != null && !list.isEmpty() && (c02933_aEs = cxH.get((c02804_aCV = list.get(0)).brL())) != null) {
            boolean bl3 = C02932_aEr.b(c02933_aEs, c02374_UQ, c02444_Vh, cxG, c02804_aCV);
            return C02932_aEr.hn(bl3);
        }
        return C02932_aEr.hn(false);
    }

    public static boolean au(C02444_Vh c02444_Vh) {
        return C02932_aEr.d(c02444_Vh, true);
    }

    public static boolean d(C02444_Vh c02444_Vh, boolean bl) {
        List<C02804_aCV> list;
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        if (betterFramesConfig.getGuiItemCosmetics().isFalse() || betterFramesConfig.getShowItemCosmetics().isFalse()) {
            return false;
        }
        C03374_aNI c03374_aNI = C02932_aEr.av(c02444_Vh);
        if (c03374_aNI == null) {
            return false;
        }
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        List<C02804_aCV> list2 = list = bl ? c02807_aCY.a(c03374_aNI) : c02807_aCY.a(uuid, c03374_aNI);
        if (list != null && !list.isEmpty()) {
            return cxH.get(list.get(0).brL()) != null;
        }
        return false;
    }

    private static C03374_aNI av(C02444_Vh c02444_Vh) {
        if (c02444_Vh.kC() == null) {
            return null;
        }
        C03374_aNI c03374_aNI = null;
        C02442_Vf c02442_Vf = c02444_Vh.kC();
        if (c02442_Vf.aak()) {
            c03374_aNI = C03374_aNI.SWORD;
        } else if (c02442_Vf.aab()) {
            c03374_aNI = C03374_aNI.BOW;
        } else if (c02442_Vf.aal()) {
            c03374_aNI = C03374_aNI.SHIELD;
        }
        return c03374_aNI;
    }

    public static boolean a(C02933_aEs c02933_aEs, C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, C02804_aCV c02804_aCV) {
        boolean bl;
        if (c02444_Vh.kC().aab() && C02869_aDh.fromGlobalData(c02804_aCV.brz()) == C02869_aDh.BACK && (c06936_aV.isThirdPerson() || c06936_aV.isFirstPerson() || c06936_aV == C06936_aV.NONE)) {
            return false;
        }
        c02933_aEs.bvM();
        C05125_db.iW.aea();
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C05125_db.iW.aek();
        C05125_db.iW.dg(7425);
        C05125_db.iW.aet();
        int n = C05125_db.getInstance().fr().ordinal();
        boolean bl2 = bl = c06936_aV.isFirstPerson() || c06936_aV.isThirdPerson();
        if (c06936_aV == C06936_aV.NONE) {
            C05125_db.iW.r(0.4f, 0.4f, 0.4f);
        } else if (n >= C02749_aBT.v1_12.ordinal() && bl) {
            if (c06936_aV == C06936_aV.THIRD_PERSON_LEFT_HAND) {
                C05125_db.iW.r(-0.5f, 0.5f, 0.5f);
            } else {
                C05125_db.iW.r(0.5f, 0.5f, 0.5f);
            }
            C05125_db.iW.s(1.0f, 1.0f, 1.0f);
        } else if (n == C02749_aBT.v1_7.ordinal() && bl) {
            C05125_db.iW.r(0.4375f, 0.4375f, 0.4375f);
            C05125_db.iW.s(1.0f, 1.0f, 0.0f);
            C05125_db.iW.A(90.0f, 0.0f, 0.0f, 1.0f);
        } else {
            C05125_db.iW.r(0.25f, 0.25f, 0.25f);
        }
        if (c06936_aV.isFirstPerson()) {
            double d2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getItemCosmeticsScale().doubleValue();
            C05125_db.iW.y(d2, d2, d2);
            if (d2 < 1.0) {
                C05125_db.iW.z(0.0, -Math.pow(1.0 - d2, 3.0) * 2.0, 0.0);
            }
        }
        boolean bl3 = false;
        if (c02933_aEs.a(c02374_UQ, c02444_Vh, c06936_aV, false, c02804_aCV)) {
            bl3 = true;
            if (c02444_Vh.aaS() && C05125_db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().isEnabled()) {
                if (c06936_aV != C06936_aV.GUI) {
                    C02932_aEr.c(c02933_aEs, c02374_UQ, c02444_Vh, c06936_aV, c02804_aCV);
                } else {
                    C02932_aEr.aw(c02444_Vh);
                }
                if (C05125_db.getInstance().fr().is1_16AndUp()) {
                    C05125_db.iW.adX();
                }
            }
        }
        C05125_db.iW.aeu();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aea();
        C05125_db.iW.aej();
        C05125_db.iW.dg(7424);
        return bl3;
    }

    public static boolean b(C02933_aEs c02933_aEs, C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, C02804_aCV c02804_aCV) {
        if (c02444_Vh.kC().aab() && C02869_aDh.fromGlobalData(c02804_aCV.brz()) == C02869_aDh.BACK && (c06936_aV.isThirdPerson() || c06936_aV.isFirstPerson() || c06936_aV == C06936_aV.NONE)) {
            return false;
        }
        return c02933_aEs.b(c02374_UQ, c02444_Vh, c06936_aV, false, c02804_aCV);
    }

    private static void c(C02933_aEs c02933_aEs, C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, C02804_aCV c02804_aCV) {
        float f2 = 0.5f;
        float f3 = (float)(C05125_db.minecraft.Ve() % 3000L) / 3000.0f / f2;
        float f4 = (float)(C05125_db.minecraft.Ve() % 4873L) / 4873.0f / f2;
        int n = C05125_db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().getGlintColor(c02444_Vh.kC()).brd();
        float f5 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f6 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f7 = (float)(n & 0xFF) / 255.0f;
        C05125_db.iW.color(f5, f6, f7, 1.0f);
        C05125_db.minecraft.UN().q(C02478_WO.aMA);
        C05125_db.iW.dM(false);
        C05125_db.iW.dd(514);
        C05125_db.iW.adX();
        C05125_db.iW.aW(768, 1);
        C05125_db.iW.matrixMode(5890);
        C05125_db.iW.aet();
        C05125_db.iW.A(-45.0f, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.r(f2, f2, f2);
        C05125_db.iW.s(f3, 0.0f, 0.0f);
        C05125_db.iW.A(-50.0f, 0.0f, 0.0f, 1.0f);
        C02839_aDD.cvw = true;
        C02839_aDD.cH = f3;
        C02839_aDD.cI = 0.0f;
        C02839_aDD.cvx = n;
        c02933_aEs.a(c02374_UQ, c02444_Vh, c06936_aV, true, c02804_aCV);
        C05125_db.iW.aeu();
        C05125_db.iW.aet();
        C05125_db.iW.r(f2, f2, f2);
        C05125_db.iW.s(-f4, 0.0f, 0.0f);
        C05125_db.iW.A(10.0f, 0.0f, 0.0f, 1.0f);
        C02839_aDD.cH = -f4;
        C02839_aDD.cI = 0.0f;
        c02933_aEs.a(c02374_UQ, c02444_Vh, c06936_aV, true, c02804_aCV);
        C02839_aDD.cvw = false;
        if (C04083_ait.bho.shouldRenderGreenBow(c02444_Vh, c06936_aV, true)) {
            C02932_aEr.d(c02933_aEs, c02374_UQ, c02444_Vh, c06936_aV, c02804_aCV);
        }
        C05125_db.iW.aeu();
        C05125_db.iW.matrixMode(5888);
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.adW();
        C05125_db.iW.dd(515);
        C05125_db.iW.dM(true);
    }

    private static void aw(C02444_Vh c02444_Vh) {
        int n = C05125_db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().getGlintColor(c02444_Vh.isEmpty() ? null : c02444_Vh.kC()).brd();
        C05125_db.iW.adU();
        C05125_db.iW.adZ();
        C05125_db.iW.dM(false);
        C05125_db.iW.dd(514);
        C05125_db.iW.adX();
        C05125_db.iW.aW(768, 1);
        C05125_db.minecraft.UN().q(C02478_WO.aMA);
        C05125_db.iW.matrixMode(5890);
        C05125_db.iW.aet();
        C05125_db.iW.r(0.25f, 0.25f, 0.25f);
        float f2 = (float)(C05125_db.minecraft.Ve() % 3000L) / 3000.0f * 4.0f;
        C05125_db.iW.s(f2, 0.0f, 0.0f);
        C05125_db.iW.A(-50.0f, 0.0f, 0.0f, 1.0f);
        C06910_W.bindHexColorRGBA(n);
        boolean bl = C05125_db.getInstance().fr().is1_17AndUp();
        if (C05125_db.getInstance().fr().is1_12AndUp()) {
            C05125_db.iW.r(2.0f, 2.0f, 1.0f);
        }
        C05265_gI.b(-1.0f, -1.0f, bl ? f2 : 0.0f, 0.0f, 2.0f, 2.0f);
        C05125_db.iW.aeu();
        C05125_db.iW.aet();
        C05125_db.iW.r(0.25f, 0.25f, 0.25f);
        float f3 = (float)(C05125_db.minecraft.Ve() % 4873L) / 4873.0f * 4.0f;
        C05125_db.iW.s(-f3, 0.0f, 0.0f);
        C05125_db.iW.A(10.0f, 0.0f, 0.0f, 1.0f);
        C06910_W.bindHexColorRGBA(n);
        if (C05125_db.getInstance().fr().is1_12AndUp()) {
            C05125_db.iW.r(2.0f, 2.0f, 1.0f);
        }
        C05265_gI.b(-1.0f, -1.0f, bl ? -f3 : 0.0f, 0.0f, 2.0f, 2.0f);
        C05125_db.iW.aeu();
        C05125_db.iW.matrixMode(5888);
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.adW();
        C05125_db.iW.dd(515);
        C05125_db.iW.dM(true);
        C06910_W.aer();
    }

    private static void d(C02933_aEs c02933_aEs, C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, C02804_aCV c02804_aCV) {
        C05125_db.minecraft.UN().q(cxJ);
        int n = -16711936;
        float f2 = (float)(n >> 8 & 0xFF) / 255.0f;
        C05125_db.iW.color(0.0f, f2, 0.0f, 1.0f);
        float f3 = 0.5f;
        C05125_db.iW.dM(false);
        C05125_db.iW.dd(514);
        C05125_db.iW.adX();
        C05125_db.iW.aW(768, 1);
        C05125_db.iW.aet();
        C05125_db.iW.r(f3, f3, f3);
        c02933_aEs.a(c02374_UQ, c02444_Vh, c06936_aV, true, c02804_aCV);
        C05125_db.iW.aeu();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.adW();
        C05125_db.iW.dd(515);
        C05125_db.iW.dM(true);
    }

    public static void bvH() {
        C05125_db.iW.aeo();
        C05125_db.iW.adY();
        C05125_db.iW.adX();
        GL11.glLineWidth((float)7.0f);
        C05125_db.ja.a(1, C02496_Wg.N03373_a.POSITION_COLOR);
        C05125_db.ja.A(0.0, 0.0, 0.0).p(1, 0, 0, 1).endVertex();
        C05125_db.ja.A(1.0, 0.0, 0.0).p(1, 0, 0, 1).endVertex();
        C05125_db.ja.A(0.0, 0.0, 0.0).p(0, 1, 0, 1).endVertex();
        C05125_db.ja.A(0.0, 1.0, 0.0).p(0, 1, 0, 1).endVertex();
        C05125_db.ja.A(0.0, 0.0, 0.0).p(0, 0, 1, 1).endVertex();
        C05125_db.ja.A(0.0, 0.0, 1.0).p(0, 0, 1, 1).endVertex();
        C05125_db.ja.RI();
        GL11.glLineWidth((float)1.0f);
        C05125_db.iW.adW();
        C05125_db.iW.adZ();
        C05125_db.iW.aen();
    }

    public static boolean hn(boolean bl) {
        cxG = C06936_aV.NONE;
        uuid = null;
        return bl;
    }

    static {
        cxG = C06936_aV.NONE;
        cxH = new HashMap<C02806_aCX, C02933_aEs>();
        cxI = new ArrayList<C02935_aEu>();
        cxJ = C05125_db.jd.n("skyblockaddons", "blank.png");
    }
}

