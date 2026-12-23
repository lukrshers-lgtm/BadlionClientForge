/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import java.util.Random;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.Emote;

@C02746_aBQ
public class LightningEmote
extends Emote {
    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n > 70 && n < 90) {
            LightningEmote.renderLightning(-0.3f, 0.0, -0.5);
        }
    }

    public static void renderLightning(double d2, double d3, double d4) {
        int n;
        C02496_Wg c02496_Wg = C05125_db.ja;
        C05125_db.iW.aeo();
        C05125_db.iW.adX();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 1);
        long l = Emote.rand.nextLong();
        double[] dArray = new double[8];
        double[] dArray2 = new double[8];
        double d5 = 0.0;
        double d6 = 0.0;
        Random random = new Random(l);
        for (n = 7; n >= 0; --n) {
            dArray[n] = d5;
            dArray2[n] = d6;
            d5 += (double)(random.nextInt(7) - 3);
            d6 += (double)(random.nextInt(7) - 3);
        }
        for (n = 0; n < 2; ++n) {
            Random random2 = new Random(l);
            for (int i = 0; i < 3; ++i) {
                int n2 = 7;
                int n3 = 0;
                if (i > 0) {
                    n2 = 7 - i;
                }
                if (i > 0) {
                    n3 = n2 - 2;
                }
                double d7 = dArray[n2] - d5;
                double d8 = dArray2[n2] - d6;
                for (int j = n2; j >= n3; --j) {
                    double d9 = d7;
                    double d10 = d8;
                    if (i == 0) {
                        d7 += (double)(random2.nextInt(7) - 3);
                        d8 += (double)(random2.nextInt(7) - 3);
                    } else {
                        d7 += (double)(random2.nextInt(17) - 8);
                        d8 += (double)(random2.nextInt(17) - 8);
                    }
                    c02496_Wg.a(5, C02496_Wg.N03373_a.POSITION_COLOR);
                    double d11 = 0.1 + (double)n * 0.2;
                    if (i == 0) {
                        d11 *= (double)j * 0.1 + 1.0;
                    }
                    double d12 = 0.1 + (double)n * 0.2;
                    if (i == 0) {
                        d12 *= (double)(j - 1) * 0.1 + 1.0;
                    }
                    for (int k = 0; k < 5; ++k) {
                        double d13 = d2 + 0.5 - d11;
                        double d14 = d4 + 0.5 - d11;
                        if (k == 1 || k == 2) {
                            d13 += d11 * 2.0;
                        }
                        if (k == 2 || k == 3) {
                            d14 += d11 * 2.0;
                        }
                        double d15 = d2 + 0.5 - d12;
                        double d16 = d4 + 0.5 - d12;
                        if (k == 1 || k == 2) {
                            d15 += d12 * 2.0;
                        }
                        if (k == 2 || k == 3) {
                            d16 += d12 * 2.0;
                        }
                        c02496_Wg.A(d15 + d7, d3 + (double)(j * 6), d16 + d8).B(0.45f, 0.45f, 0.5f, 0.3f).endVertex();
                        c02496_Wg.A(d13 + d9, d3 + (double)((j + 1) * 6), d14 + d10).B(0.45f, 0.45f, 0.5f, 0.3f).endVertex();
                    }
                    c02496_Wg.RI();
                }
            }
        }
        C05125_db.iW.aeb();
        C05125_db.iW.adW();
        C05125_db.iW.aen();
    }
}

