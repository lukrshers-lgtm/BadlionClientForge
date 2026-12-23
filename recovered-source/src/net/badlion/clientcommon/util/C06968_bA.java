/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.regex.Pattern;
import net.badlion.a.C02404_Uu;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06910_W;

public class C06968_bA {
    public static final int cHm = 0x373737;
    public static final int cHn = 14860458;
    public static final int cHo = 5225112;
    public static final int cHp = 0xFF0000;
    public static final int cHq = 1060021;
    public static final int cHr = 1564002;
    public static final int cHs = 16576075;
    public static final int cHt = 6155509;
    public static final int cHu = 0xE5DED5;
    public static final int cHv = 0xFE0000;
    public static final int cHw = 14863038;
    public static final boolean cHx = !C05125_db.getInstance().fr().is1_19_3AndUp();
    public static final Pattern cHy = Pattern.compile("coal_ore" + (cHx ? "\\d*\\.png$" : "$"));
    public static final Pattern cHz = Pattern.compile("iron_ore" + (cHx ? "\\d*\\.png$" : "$"));
    public static final Pattern cHA = Pattern.compile("copper_ore" + (cHx ? "\\d*\\.png$" : "$"));
    public static final Pattern cHB = Pattern.compile("redstone_ore" + (cHx ? "\\d*\\.png$" : "$"));
    public static final Pattern cHC = Pattern.compile("lapis_ore" + (cHx ? "\\d*\\.png$" : "$"));
    public static final Pattern cHD = Pattern.compile("emerald_ore" + (cHx ? "\\d*\\.png$" : "$"));
    public static final Pattern cHE = Pattern.compile("gold_ore" + (cHx ? "\\d*\\.png$" : "$"));
    public static final Pattern cHF = Pattern.compile("diamond_ore" + (cHx ? "\\d*\\.png$" : "$"));
    public static final Pattern cHG = Pattern.compile((C05125_db.getInstance().fr().is1_14AndUp() ? "nether_quartz_ore" : "quartz_ore") + (cHx ? "\\d*\\.png$" : "$"));
    public static final Pattern cHH = Pattern.compile((C05125_db.getInstance().fr().is1_14AndUp() ? "tripwire" : "trip_wire") + (cHx ? "\\d*\\.png$" : "$"));
    public static final Pattern cHI = Pattern.compile("((ancient_debris_side)|(ancient_debris_top))\\d*\\.png$");

    public static int y(C02474_WK c02474_WK) {
        String string = c02474_WK.ait();
        if (cHy.matcher(string).find()) {
            return 0x373737;
        }
        if (cHz.matcher(string).find()) {
            return 14860458;
        }
        if (cHA.matcher(string).find()) {
            return 5225112;
        }
        if (cHB.matcher(string).find()) {
            return 0xFF0000;
        }
        if (cHC.matcher(string).find()) {
            return 1060021;
        }
        if (cHD.matcher(string).find()) {
            return 1564002;
        }
        if (cHE.matcher(string).find()) {
            return 16576075;
        }
        if (cHF.matcher(string).find()) {
            return 6155509;
        }
        if (cHG.matcher(string).find()) {
            return 0xE5DED5;
        }
        if (cHH.matcher(string).find()) {
            return 0xFE0000;
        }
        if (cHI.matcher(string).find()) {
            return 14863038;
        }
        return -1;
    }

    @C02746_aBQ
    public static void process(C02474_WK c02474_WK, BufferedImage[] bufferedImageArray) {
        block5: {
            C02608_Ym c02608_Ym;
            int n;
            block4: {
                n = C06968_bA.y(c02474_WK);
                c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
                if (n != 0xFE0000) break block4;
                if (!c02608_Ym.getPackTweaks().are()) {
                    return;
                }
                n = C06910_W.c(c02608_Ym.getPackTweaks().arq().Ay());
                for (BufferedImage bufferedImage : bufferedImageArray) {
                    if (bufferedImage == null) continue;
                    C06968_bA.a(bufferedImage, n);
                }
                break block5;
            }
            if (!c02608_Ym.getPackTweaks().arj()) {
                return;
            }
            if (n == -1) break block5;
            for (BufferedImage bufferedImage : bufferedImageArray) {
                if (bufferedImage == null) continue;
                C06968_bA.b(bufferedImage, n | 0xFF000000);
            }
        }
    }

    private static void a(BufferedImage bufferedImage, int n) {
        int n2 = bufferedImage.getWidth();
        int n3 = bufferedImage.getHeight();
        Graphics2D graphics2D = bufferedImage.createGraphics();
        graphics2D.setColor(new Color(n, bufferedImage.getColorModel().hasAlpha()));
        graphics2D.fillRect(0, 0, n2, n3);
        graphics2D.dispose();
    }

    private static void b(C02404_Uu c02404_Uu, int n) {
        int n2 = c02404_Uu.getWidth();
        int n3 = c02404_Uu.getHeight();
        for (int i = 0; i < n2; ++i) {
            for (int j = 0; j < n3; ++j) {
                c02404_Uu.J(i, j, n);
            }
        }
    }

    private static void b(BufferedImage bufferedImage, int n) {
        int n2 = bufferedImage.getWidth();
        int n3 = bufferedImage.getHeight();
        int n4 = n2 / 16;
        if (n4 <= 0) {
            n4 = 1;
        }
        int n5 = 0;
        int n6 = n2;
        Graphics2D graphics2D = bufferedImage.createGraphics();
        graphics2D.setColor(new Color(n, bufferedImage.getColorModel().hasAlpha()));
        for (int i = 0; i < n3 / n2; ++i) {
            graphics2D.fillRect(0, n5, n2, n4);
            int n7 = n6 - n4;
            int n8 = n6;
            graphics2D.fillRect(0, n7, n2, n8 - n7);
            graphics2D.fillRect(0, n5, n4, n6 - n5);
            int n9 = n2 - n4;
            int n10 = n2;
            graphics2D.fillRect(n9, n5, n10 - n9, n6 - n5);
            n6 = (n5 += n2) + n2;
        }
        graphics2D.dispose();
    }

    @C02746_aBQ
    public static void process(C02474_WK c02474_WK, C02404_Uu c02404_Uu) {
        int n = C06968_bA.y(c02474_WK);
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        if (c02608_Ym == null) {
            return;
        }
        if (n == 0xFE0000) {
            if (!c02608_Ym.getPackTweaks().are()) {
                return;
            }
            n = C06910_W.c(c02608_Ym.getPackTweaks().arq().Ay());
            if (n != -1) {
                int n2 = n >> 16 & 0xFF;
                int n3 = n >> 8 & 0xFF;
                int n4 = n & 0xFF;
                if (c02404_Uu != null) {
                    n = C05125_db.getInstance().fr().is1_21_2AndUp() ? n & 0xFF000000 | n4 | n3 << 8 | n2 << 16 : n2 | n3 << 8 | n4 << 16 | (n >> 24 & 0xFF) << 24;
                    C06968_bA.b(c02404_Uu, n);
                }
            }
        } else {
            if (!c02608_Ym.getPackTweaks().arj()) {
                return;
            }
            if (n != -1) {
                int n5 = n >> 16 & 0xFF;
                int n6 = n >> 8 & 0xFF;
                int n7 = n & 0xFF;
                if (c02404_Uu != null) {
                    n = C05125_db.getInstance().fr().is1_21_2AndUp() ? 0xFF000000 | n7 | n6 << 8 | n5 << 16 : n5 | n6 << 8 | n7 << 16 | 0xFF000000;
                    C06968_bA.c(c02404_Uu, n);
                }
            }
        }
    }

    private static void c(C02404_Uu c02404_Uu, int n) {
        int n2 = c02404_Uu.getWidth();
        int n3 = c02404_Uu.getHeight();
        int n4 = n2 / 16;
        if (n4 <= 0) {
            n4 = 1;
        }
        int n5 = 0;
        int n6 = n2;
        for (int i = 0; i < n3 / n2; ++i) {
            c02404_Uu.e(0, n5, n2, n4, n);
            int n7 = n6 - n4;
            int n8 = n6;
            c02404_Uu.e(0, n7, n2, n8 - n7, n);
            c02404_Uu.e(0, n5, n4, n6 - n5, n);
            int n9 = n2 - n4;
            int n10 = n2;
            c02404_Uu.e(n9, n5, n10 - n9, n6 - n5, n);
            n6 = (n5 += n2) + n2;
        }
    }
}

