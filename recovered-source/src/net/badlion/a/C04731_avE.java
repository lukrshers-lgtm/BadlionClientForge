/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04768_avp;
import net.badlion.a.C05203_f;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06815_e;
import net.badlion.clientcommon.util.C06920_aF;

public class C04731_avE
implements C06815_e {
    @Override
    public void a(C04768_avp c04768_avp, float f2, C02797_aCO c02797_aCO) {
        int n;
        C05203_f c05203_f = c04768_avp.mz();
        C06920_aF.glPushMatrix();
        float f3 = 5 * Math.round(c05203_f.getWidth() / c05203_f.getHeight());
        float f4 = 5.0f;
        C06920_aF.glScalef(c05203_f.getWidth() / f3, c05203_f.getHeight() / f4, 1.0f);
        int n2 = (int)f3;
        int n3 = (int)f4;
        int n4 = n2 * n3;
        int n5 = n = C02524_XH.ceil((float)n4 * f2);
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        while (n > 0) {
            int n9 = n5 - n;
            switch (n8 % 4) {
                case 0: {
                    float f5 = (float)n2 / (float)n4;
                    float f6 = (float)n9 / (float)n4;
                    float f7 = C02524_XH.v((f2 - f6) / f5, 0.0f, 1.0f);
                    C05265_gI.a((float)n7, (float)n6, (float)n2 * f7, 1.0f, c02797_aCO);
                    ++n6;
                    --n3;
                    n -= n2;
                    break;
                }
                case 1: {
                    float f5 = (float)n3 / (float)n4;
                    float f6 = (float)n9 / (float)n4;
                    float f7 = C02524_XH.v((f2 - f6) / f5, 0.0f, 1.0f);
                    C05265_gI.a((float)(n7 + n2 - 1), (float)n6, 1.0f, (float)n3 * f7, c02797_aCO);
                    --n2;
                    n -= n3;
                    break;
                }
                case 2: {
                    float f5 = (float)n2 / (float)n4;
                    float f6 = (float)n9 / (float)n4;
                    float f7 = C02524_XH.v((f2 - f6) / f5, 0.0f, 1.0f);
                    C05265_gI.a((float)n7, (float)(n6 + n3 - 1), (float)n2 * f7, 1.0f, c02797_aCO);
                    --n3;
                    n -= n2;
                    break;
                }
                case 3: {
                    float f5 = (float)n3 / (float)n4;
                    float f6 = (float)n9 / (float)n4;
                    float f7 = C02524_XH.v((f2 - f6) / f5, 0.0f, 1.0f);
                    C05265_gI.a((float)n7, (float)n6, 1.0f, (float)n3 * f7, c02797_aCO);
                    ++n7;
                    --n2;
                    n -= n3;
                    break;
                }
            }
            ++n8;
        }
        C06920_aF.glPopMatrix();
    }
}

