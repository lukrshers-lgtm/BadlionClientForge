/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.clientcommon.hooks;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.UUID;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import net.badlion.a.C01787_JM;
import net.badlion.a.C01803_Jc;
import net.badlion.a.C01888_LH;
import net.badlion.a.C01917_Lk;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02404_Uu;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02897_aEI;
import net.badlion.a.C02932_aEr;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C03906_afb;
import net.badlion.a.C03919_afo;
import net.badlion.a.C04009_ahY;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04572_asE;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06434_F;
import net.badlion.clientcommon.mods.render.C06604_I;
import net.badlion.clientcommon.mods.render.C06634_aL;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06909_V;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06978_bK;
import net.badlion.clientcommon.util.C07027_cb;
import org.jetbrains.annotations.Nullable;

public class C06405_m {
    public static int apc = -1;
    public static boolean apd = false;

    @C02746_aBQ
    public static boolean GuiIngameRenderGameOverlayPre(float f2) {
        if (C05125_db.getInstance().fC().ayw()) {
            if (!C05125_db.getInstance().fr().is1_17AndUp()) {
                C05125_db.minecraft.Vb().adK();
            }
            return true;
        }
        C06920_aF.identity(false);
        if (C05125_db.getInstance().fr().is1_21_6AndUp()) {
            C06920_aF.glTranslatef(0.0f, 0.0f, -11000.0f);
        }
        return false;
    }

    @C02746_aBQ
    public static void GuiIngameRenderGameOverlayPost(float f2) {
    }

    @C02746_aBQ
    public static boolean EntityRendererShouldRenderHand() {
        if (C05125_db.getInstance().fC().ayw()) {
            C04009_ahY c04009_ahY = C05125_db.getInstance().fC().wr().aBM();
            return c04009_ahY != null && c04009_ahY.dP();
        }
        return true;
    }

    @C02746_aBQ
    public static boolean EntityRendererEnableLightMapBindTextureHook() {
        C06634_aL c06634_aL = C05125_db.getInstance().getWrapper().getActiveModProfile().getFullbright();
        if (c06634_aL.useFullbright()) {
            C05125_db.minecraft.UN().q(c06634_aL.getFullbrightLightmapTexture());
            return false;
        }
        return true;
    }

    @C02746_aBQ
    public static boolean ItemRendererRenderItem(C02444_Vh c02444_Vh) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().isFalse() || c02444_Vh == null || c02444_Vh.isEmpty()) {
            return false;
        }
        return C02932_aEr.as(c02444_Vh);
    }

    @C02746_aBQ
    public static boolean shouldItemRendererRenderItem(C02444_Vh c02444_Vh) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().isFalse() || c02444_Vh == null || c02444_Vh.isEmpty()) {
            return false;
        }
        return C02932_aEr.at(c02444_Vh);
    }

    @C02746_aBQ
    public static boolean shouldRenderMountHealth() {
        return C06434_F.shouldRenderMountHealth();
    }

    public static void KX() {
        C05125_db.jt.bwc();
        C01917_Lk c01917_Lk = C05125_db.getInstance().eY().bsi();
        c01917_Lk.LN();
        c01917_Lk.G(8.0f, 3.0f);
    }

    public static void KY() {
        C05125_db.jv.G(8.0f, 3.0f);
    }

    public static BufferedImage g(BufferedImage bufferedImage) {
        int n = bufferedImage.getHeight();
        n = n >= 64 ? (n /= 2) : Math.min(32, n);
        BufferedImage bufferedImage2 = new BufferedImage(n, n, 2);
        Graphics graphics = bufferedImage2.getGraphics();
        graphics.drawImage(bufferedImage, 0, 0, n, n, null);
        graphics.dispose();
        return bufferedImage2;
    }

    public static C02404_Uu d(InputStream inputStream) {
        try {
            BufferedImage bufferedImage = C06405_m.g(ImageIO.read(inputStream));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ImageIO.write((RenderedImage)bufferedImage, "png", byteArrayOutputStream);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
            return C05125_db.jd.e(byteArrayInputStream);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }

    public static boolean e(C02555_Xm c02555_Xm) {
        return C06405_m.a(null, c02555_Xm, null, true);
    }

    public static boolean a(UUID uUID, C02555_Xm c02555_Xm) {
        return C06405_m.a(uUID, c02555_Xm, null, true);
    }

    public static boolean a(C02555_Xm c02555_Xm, Runnable runnable, boolean bl) {
        return C06405_m.a(null, c02555_Xm, runnable, bl, false, true);
    }

    public static boolean a(UUID uUID, C02555_Xm c02555_Xm, Runnable runnable, boolean bl) {
        return C06405_m.a(uUID, c02555_Xm, runnable, bl, false, true);
    }

    public static boolean a(UUID uUID, C02555_Xm c02555_Xm, Runnable runnable, boolean bl, boolean bl2, boolean bl3) {
        return C06405_m.a(uUID, uUID != null, c02555_Xm, runnable, bl, bl2, bl3, 0xF000F0);
    }

    public static boolean a(UUID uUID, boolean bl, C02555_Xm c02555_Xm, Runnable runnable, boolean bl2, boolean bl3, boolean bl4, int n) {
        C03906_afb c03906_afb = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        if (!c03906_afb.isBadlionFont() && !bl3) {
            return false;
        }
        c02555_Xm = C03919_afo.nickManager.apply(c02555_Xm);
        float f2 = 10.0f;
        float f3 = 8.0f * f2;
        boolean bl5 = false;
        if (uUID != null && bl) {
            C02374_UQ c02374_UQ = C05125_db.minecraft.kA().q(uUID);
            bl5 = c02374_UQ != null && C03919_afo.nickManager.apply(c02374_UQ.Zb().ajq()).equals(c02555_Xm.ajq());
        }
        boolean bl6 = bl5 && c03906_afb.awK().isEnabled();
        boolean bl7 = c03906_afb.awI();
        float f4 = bl4 ? C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f3, c02555_Xm) / f2 : (float)C05125_db.minecraft.UP().g(c02555_Xm);
        int n2 = 0;
        if (uUID != null && bl) {
            n2 = C02897_aEI.a(uUID, true, bl5);
        }
        float f5 = (f4 += (float)n2) + 2.0f;
        float f6 = f4 / 2.0f;
        float f7 = f5 / 2.0f;
        float f8 = (f5 - (float)((int)f5)) / 2.0f;
        C05125_db.iW.aet();
        if (runnable != null) {
            runnable.run();
        }
        C05125_db.iW.s(f8 - f7 - 1.0f, -1.0f, 0.0f);
        C05125_db.iW.adX();
        C05125_db.iW.dM(false);
        if (bl2) {
            C05125_db.iW.adY();
        }
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.i(516, 0.0f);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C02797_aCO c02797_aCO = c03906_afb.Ic();
        if (c03906_afb.awR()) {
            C05265_gI.b(0.0f, 0.0f, f5, 9.0f, 1.0f, c02797_aCO);
        } else if (C05125_db.getInstance().fr().is1_16AndUp()) {
            C06405_m.f(0, 0, (int)f5, 9, c02797_aCO.brd(), n);
        } else {
            C05125_db.iY.a(0, 0, (int)f5, 9, c02797_aCO);
        }
        C05125_db.iW.aet();
        float f9 = f7 - f6;
        C05125_db.iW.s(f9 - f8, 0.0f, 0.0f);
        C05125_db.iW.r(1.0f / f2, 1.0f / f2, 1.0f);
        int n3 = apc;
        Color color = new Color(255, 255, 255, 32);
        if (bl6) {
            C06908_U c06908_U = c03906_afb.awK().Ay();
            n3 = c03906_afb.awK().brd();
            color = new Color(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), 36);
        }
        if (bl4) {
            C05125_db.customFontManager.rendering3D = true;
            if (!bl6 || C05125_db.getInstance().fr().is1_16AndUp() || !C06405_m.a(c02555_Xm.ajr(), (float)n2 * 8.7f, 0, bl7, n3, -1, !bl2, true)) {
                boolean bl8;
                boolean bl9 = bl8 = !C05125_db.getInstance().fr().is1_16AndUp();
                if (bl8) {
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)n2 * 8.7f, -f2, f3, c02555_Xm, color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha(), bl7);
                } else {
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)n2 * 8.7f, -f2, f3, c02555_Xm, color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha(), bl7, n);
                }
                C05125_db.iW.adZ();
                C05125_db.iW.dM(true);
                if (bl2) {
                    if (bl8) {
                        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)n2 * 8.7f, -f2, f3, c02555_Xm, new C02797_aCO(n3), bl7);
                    } else {
                        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)n2 * 8.7f, -f2, f3, c02555_Xm, new C02797_aCO(n3), bl7, n);
                    }
                }
            }
            C05125_db.customFontManager.rendering3D = false;
        } else {
            C05125_db.iW.s(f2 / 2.0f, f2 / 2.0f, 0.0f);
            C05125_db.iW.r(f2, f2, 1.0f);
            if (C05125_db.getInstance().fr().is1_16AndUp()) {
                C05125_db.minecraft.UP().a(c02555_Xm, 0.0f, 0.0f, apc, c03906_afb.awI(), n);
            } else {
                C05125_db.minecraft.UP().a(c02555_Xm, 0, 0, C06909_V.ARGB.replaceAlpha(apc, 32), c03906_afb.awI());
                C05125_db.iW.adZ();
                C05125_db.iW.dM(true);
                C05125_db.minecraft.UP().a(c02555_Xm, 0, 0, apc, c03906_afb.awI());
            }
        }
        C05125_db.iW.aeu();
        if (C01888_LH.g(uUID)) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.s(0.0f, 0.0f, 0.02f);
            if (bl2) {
                C05125_db.iW.adY();
            }
            C05125_db.iW.aea();
            C01888_LH.bC(0.125f);
            C01888_LH.a(uUID, 0, (int)f5, 0, 9);
            C01888_LH.Mo();
            C05125_db.iW.adZ();
            if (bl2) {
                C01888_LH.a(uUID, 0, (int)f5, 0, 9);
            }
            C05125_db.iW.aen();
        }
        C05125_db.iW.i(516, 0.1f);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.adW();
        C05125_db.iW.aeu();
        return true;
    }

    public static String[] cH(String string) {
        String string2 = C03906_afb.getSelfName();
        String[] stringArray = string.split(Pattern.quote(string2));
        if (stringArray.length == 0 || stringArray.length == 1 && !string.contains(string2)) {
            return null;
        }
        String string3 = stringArray[0];
        String string4 = C02489_WZ.getLastColors(string3);
        String string5 = stringArray.length == 1 ? null : stringArray[1] + string4;
        String string6 = C02489_WZ.getTextOnlyWithFormatting(string4) + string2;
        return new String[]{string3, string6, string5};
    }

    public static boolean a(String string, float f2, int n, boolean bl, int n2, int n3, boolean bl2, boolean bl3) {
        String[] stringArray = C06405_m.cH(string);
        if (stringArray == null) {
            return false;
        }
        String string2 = stringArray[0];
        String string3 = stringArray[1];
        String string4 = stringArray[2];
        int n4 = 0;
        if (bl2) {
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
        } else {
            C05125_db.iW.adY();
            C05125_db.iW.dM(false);
        }
        if (bl3) {
            C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2, (float)n, 80.0f, string2, new C02797_aCO(n3 & 0xFFFFFF | 0x20000000), bl);
        } else {
            C05125_db.minecraft.UP().c(string2, f2, n, n3 & 0xFFFFFF | 0x20000000, bl);
        }
        if (!bl2) {
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
            if (bl3) {
                C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2, (float)n, 80.0f, string2, new C02797_aCO(n3), bl);
            } else {
                C05125_db.minecraft.UP().c(string2, f2, n, n3, bl);
            }
        }
        n4 = (int)((float)n4 + (bl3 ? C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 80.0f, string2) : (float)C05125_db.minecraft.UP().cq(string2)));
        if (!bl2) {
            C05125_db.iW.adY();
            C05125_db.iW.dM(false);
        }
        if (bl3) {
            C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2 + (float)n4, (float)n, 80.0f, string3, new C02797_aCO(n2 & 0xFFFFFF | 0x20000000), bl);
        } else {
            C05125_db.minecraft.UP().c(string3, f2 + (float)n4, n, n2 & 0xFFFFFF | 0x20000000, bl);
        }
        if (!bl2) {
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
            if (bl3) {
                C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2 + (float)n4, (float)n, 80.0f, string3, new C02797_aCO(n2), bl);
            } else {
                C05125_db.minecraft.UP().c(string3, f2 + (float)n4, n, n2, bl);
            }
        }
        if (string4 != null) {
            n4 = (int)((float)n4 + (bl3 ? C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 80.0f, string3) : (float)C05125_db.minecraft.UP().cq(string3)));
            if (!bl2) {
                C05125_db.iW.adY();
                C05125_db.iW.dM(false);
            }
            if (bl3) {
                C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2 + (float)n4, (float)n, 80.0f, string4, new C02797_aCO(n3 & 0xFFFFFF | 0x20000000), bl);
            } else {
                C05125_db.minecraft.UP().c(string4, f2 + (float)n4, n, n3 & 0xFFFFFF | 0x20000000, bl);
            }
            if (!bl2) {
                C05125_db.iW.adZ();
                C05125_db.iW.dM(true);
                if (bl3) {
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2 + (float)n4, (float)n, 80.0f, string4, new C02797_aCO(n3), bl);
                } else {
                    C05125_db.minecraft.UP().c(string4, f2 + (float)n4, n, n3, bl);
                }
            }
        }
        return true;
    }

    public static boolean a(String string, float f2, int n, boolean bl, int n2, int n3, boolean bl2) {
        return C06405_m.a(string, f2, n, bl, n2, n3, bl2, false);
    }

    public static boolean KZ() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.isEnabled() || !C04617_asx.isOnSkyblock()) {
            return false;
        }
        if (c04083_ait.voidgloomBeaconRedScreen.isTrue() && C04083_ait.bhG.aGN()) {
            return true;
        }
        if (c04083_ait.firePillarRedScreen.isTrue() && C04083_ait.bhG.aGP()) {
            return true;
        }
        return c04083_ait.firePitRedScreen.isTrue() && C04083_ait.bhG.aGQ();
    }

    public static boolean La() {
        return C05125_db.getInstance().fC().ayw() && !C05125_db.getInstance().fC().wr().aBM().dK();
    }

    public static void a(C02367_UJ c02367_UJ) {
        C06978_bK c06978_bK = c02367_UJ.XM();
        if (c06978_bK != null) {
            c02367_UJ.a((C06978_bK)null);
            c06978_bK.delete();
        }
    }

    public static void b(C02367_UJ c02367_UJ) {
        C02862_aDa c02862_aDa;
        if (c02367_UJ instanceof C02374_UQ && (c02862_aDa = ((C02374_UQ)c02367_UJ).WB()) != null) {
            c02862_aDa.free();
        }
    }

    private static void f(int n, int n2, int n3, int n4, int n5, int n6) {
        int n7;
        if (n < n3) {
            n7 = n;
            n = n3;
            n3 = n7;
        }
        if (n2 < n4) {
            n7 = n2;
            n2 = n4;
            n4 = n7;
        }
        float f2 = (float)(n5 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n5 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n5 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n5 & 0xFF) / 255.0f;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR_LIGHTMAP);
        c02496_Wg.A(n, n4, 0.0).B(f3, f4, f5, f2).dk(n6).endVertex();
        c02496_Wg.A(n3, n4, 0.0).B(f3, f4, f5, f2).dk(n6).endVertex();
        c02496_Wg.A(n3, n2, 0.0).B(f3, f4, f5, f2).dk(n6).endVertex();
        c02496_Wg.A(n, n2, 0.0).B(f3, f4, f5, f2).dk(n6).endVertex();
        c02496_Wg.RI();
    }

    public static String[] a(String[] stringArray, String string) {
        stringArray = C06604_I.a(stringArray, string);
        stringArray = C03919_afo.nickManager.a(stringArray, string);
        stringArray = C04572_asE.a(stringArray, string);
        return stringArray;
    }

    public static void a(Collection<String> collection, @Nullable String string) {
        collection.addAll(Arrays.asList(C04572_asE.a(collection.toArray(new String[0]), string)));
    }

    public static boolean Lb() {
        if (!C03210_aKD.bEz()) {
            return true;
        }
        return C05125_db.getInstance().fK().q("ofStars", true);
    }

    public static void a(C01803_Jc c01803_Jc, int n, int n2, int n3, int n4) {
        C06920_aF.matrixMode(5889);
        C06920_aF.glPushMatrix();
        C06920_aF.identity();
        C06920_aF.glOrtho(0.0f, C07027_cb.bCV(), C07027_cb.bCX(), 0.0f, 1000.0f, 3500.0f);
        C01787_JM.ano.a(c01803_Jc.If());
        C01787_JM.ano.bf(c01803_Jc.Ig());
        C01787_JM.ano.bg(4.0f);
        C01787_JM.ano.r(n, n2, n3, n4);
        C06920_aF.glPopMatrix();
        C06920_aF.matrixMode(5888);
    }
}

