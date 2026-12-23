/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02471_WH;
import net.badlion.a.C02473_WJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02506_Wq;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04831_awz;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06407_o;
import net.badlion.clientcommon.util.C06910_W;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04782_awC {
    private static final Logger LOGGER = LogManager.getLogger(C04782_awC.class);
    private static final C02474_WK ckS = C05125_db.jd.dY("textures/gui/sprites/hud/food_empty.png");
    private static C02471_WH ckT;
    private final C04831_awz ckR;

    C04782_awC(C04831_awz c04831_awz) {
        this.ckR = c04831_awz;
    }

    void b(C02585_YP c02585_YP) {
        c02585_YP.fg(C01883_LC.b("Options", new Object[0])).a(new C02668_Zt(C01883_LC.b("Hunger Bar Overlay", new Object[0]), C01883_LC.b("Draw an overlay around the hunger bar to represent current food saturation value.", new Object[0]), this.ckR.hungerBarOverlayColor).aoL(), new C02657_Zi(C01883_LC.b("Food Item Hover Info", new Object[0]), C01883_LC.b("Show a visual representation of the food value when hovering a food item.", new Object[0]), this.ckR.itemHoverStat));
    }

    void reset() {
        this.ckR.hungerBarOverlayColor.setColor(-1192156);
        this.ckR.hungerBarOverlayColor.d(C02797_aCO.N03726_a.STATIC);
        this.ckR.hungerBarOverlayColor.setEnabled(true);
        this.ckR.itemHoverStat.setValue(true);
    }

    public boolean dC(float f2) {
        return this.isActive() && this.ckR.hungerBarOverlayColor.isEnabled() && f2 > 0.0f;
    }

    public boolean bkL() {
        return this.isActive() && this.ckR.itemHoverStat.isTrue();
    }

    private boolean isActive() {
        return this.ckR.isEnabled() && this.ckR.mode == C04831_awz.N06132_a.MODERN;
    }

    public int dD(float f2) {
        return (int)Math.round(Math.ceil(f2) / 2.0);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(int n, int n2, int n3, int n4, int n5, int n6, float f2, int n7, float f3) {
        int n8 = this.dD(f3);
        if (n7 >= n8) {
            return;
        }
        if (!this.jI()) {
            return;
        }
        try {
            float f4;
            float f5;
            float f6;
            float f7;
            C02797_aCO c02797_aCO = this.ckR.hungerBarOverlayColor;
            c02797_aCO.awr();
            float f8 = c02797_aCO.bra();
            float f9 = c02797_aCO.brb();
            float f10 = c02797_aCO.brc();
            float f11 = c02797_aCO.getAlpha();
            C05125_db.iW.adU();
            C05125_db.iW.aea();
            float f12 = 0.00390625f;
            if (C05125_db.getInstance().fr().is1_20_2AndUp()) {
                f7 = 0.0f;
                f6 = 0.0f;
                f5 = 1.0f;
                f4 = 1.0f;
            } else {
                f6 = (float)n3 * f12;
                f7 = (float)n4 * f12;
                f4 = (float)(n3 + n5) * f12;
                f5 = (float)(n4 + n6) * f12;
            }
            if (c02797_aCO.bqV() != C02797_aCO.N03726_a.RAINBOW) {
                int n9 = n6;
                float f13 = f5;
                f5 = C05125_db.getInstance().fr().is1_20_2AndUp() ? (float)n6 / (float)n9 : (float)(n4 + (n6 /= 2)) * f12;
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, f11);
                C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
                C05125_db.ja.A(n, n2 + n6, f2).b(f6, f5).endVertex();
                C05125_db.ja.A(n + n5, n2 + n6, f2).b(f4, f5).endVertex();
                C05125_db.ja.A(n + n5, n2, f2).b(f4, f7).endVertex();
                C05125_db.ja.A(n, n2, f2).b(f6, f7).endVertex();
                C05125_db.ja.RI();
                f5 = f13;
                n6 = n9;
            }
            C05125_db.iW.color(f8, f9, f10, f11 * 0.8f);
            C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
            C05125_db.ja.A(n, n2 + n6, f2).b(f6, f5).endVertex();
            C05125_db.ja.A(n + n5, n2 + n6, f2).b(f4, f5).endVertex();
            C05125_db.ja.A(n + n5, n2, f2).b(f4, f7).endVertex();
            C05125_db.ja.A(n, n2, f2).b(f6, f7).endVertex();
            C05125_db.ja.RI();
        }
        finally {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            if (!C05125_db.getInstance().fr().is1_20_2AndUp()) {
                C05125_db.minecraft.UN().q(C05125_db.iY.afq());
            }
        }
    }

    public void a(int n, int n2, int n3, float f2) {
        int n4;
        C02506_Wq c02506_Wq;
        C02506_Wq c02506_Wq2;
        C05125_db.iW.aen();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (!C05125_db.getInstance().fr().is1_20_2AndUp()) {
            C05125_db.minecraft.UN().q(C05125_db.iY.afq());
        }
        boolean bl = n3 % 2 != 0;
        n3 /= 2;
        int n5 = 0;
        if (bl) {
            if (C05125_db.getInstance().fr().is1_20_2AndUp()) {
                c02506_Wq2 = C05125_db.iY.afs();
                c02506_Wq = C05125_db.iY.afr();
                C05125_db.minecraft.UN().q(c02506_Wq2.afD());
                C05125_db.iY.a((double)n, (double)n2, c02506_Wq2.x(), c02506_Wq2.y(), c02506_Wq2.afE(), c02506_Wq2.afF(), c02506_Wq2.afG(), c02506_Wq2.afH());
                C05125_db.minecraft.UN().q(c02506_Wq.afD());
                C05125_db.iY.a((double)n, (double)n2, c02506_Wq.x(), c02506_Wq.y(), c02506_Wq.afE(), c02506_Wq.afF(), c02506_Wq.afG(), c02506_Wq.afH());
            } else {
                C05125_db.iY.c(n, n2, 16.0f, 27.0f, 9, 9, 256.0f, 256.0f);
                C05125_db.iY.c(n, n2, 61.0f, 27.0f, 9, 9, 256.0f, 256.0f);
            }
            ++n5;
        }
        while (n5 < n3) {
            if (C05125_db.getInstance().fr().is1_20_2AndUp()) {
                c02506_Wq2 = C05125_db.iY.afs();
                c02506_Wq = C05125_db.iY.afr();
                C05125_db.minecraft.UN().q(c02506_Wq2.afD());
                C05125_db.iY.a((double)(n + 8 * n5), (double)n2, c02506_Wq2.x(), c02506_Wq2.y(), c02506_Wq2.afE(), c02506_Wq2.afF(), c02506_Wq2.afG(), c02506_Wq2.afH());
                C05125_db.minecraft.UN().q(c02506_Wq.afD());
                C05125_db.iY.a((double)(n + 8 * n5), (double)n2, c02506_Wq.x(), c02506_Wq.y(), c02506_Wq.afE(), c02506_Wq.afF(), c02506_Wq.afG(), c02506_Wq.afH());
            } else {
                C05125_db.iY.c(n + 8 * n5, n2, 16.0f, 27.0f, 9, 9, 256.0f, 256.0f);
                C05125_db.iY.c(n + 8 * n5, n2, 52.0f, 27.0f, 9, 9, 256.0f, 256.0f);
            }
            ++n5;
        }
        n2 += 9;
        int n6 = this.dD(f2);
        for (n4 = 0; n4 < n6; ++n4) {
            this.a(n + 8 * n4, n2, 16, 27, 9, 9, 0.0f, n4, f2);
        }
        if (C05125_db.getInstance().fr().is1_20_2AndUp()) {
            C02506_Wq c02506_Wq3 = C05125_db.iY.afr();
            C05125_db.minecraft.UN().q(c02506_Wq3.afD());
            for (int i = 0; i < n6; ++i) {
                C05125_db.iY.a((double)(n + 8 * i), (double)n2, c02506_Wq3.x(), c02506_Wq3.y(), c02506_Wq3.afE(), c02506_Wq3.afF(), c02506_Wq3.afG(), c02506_Wq3.afH());
            }
        } else {
            for (n4 = 0; n4 < n6; ++n4) {
                C05125_db.iY.c(n + 8 * n4, n2, 52.0f, 27.0f, 9, 9, 256.0f, 256.0f);
            }
        }
        C05125_db.iW.aeo();
    }

    private boolean jI() {
        if (ckT == null) {
            try {
                C02473_WJ c02473_WJ = C05125_db.minecraft.UO().o(C05125_db.getInstance().fr().is1_20_2AndUp() ? ckS : C05125_db.iY.afq());
                BufferedImage bufferedImage = ImageIO.read(c02473_WJ.getInputStream());
                for (int i = 0; i < bufferedImage.getWidth(); ++i) {
                    for (int j = 0; j < bufferedImage.getHeight(); ++j) {
                        int n = bufferedImage.getRGB(i, j);
                        if (C06910_W.getAlpha(n) <= 0) continue;
                        bufferedImage.setRGB(i, j, -1);
                    }
                }
                ckT = C05125_db.minecraft.UN().aS(bufferedImage.getWidth(), bufferedImage.getHeight());
                int[] nArray = ckT.aip();
                System.arraycopy(C06407_o.getPixelData(bufferedImage), 0, nArray, 0, bufferedImage.getWidth() * bufferedImage.getHeight());
                ckT.aiq();
            }
            catch (IOException iOException) {
                LOGGER.throwing((Throwable)iOException);
                return false;
            }
        }
        C05125_db.iW.cw(ckT.Da());
        return true;
    }

    public static void reloadTextures() {
        if (ckT != null) {
            C05125_db.iW.df(ckT.Da());
            ckT = null;
        }
    }
}

