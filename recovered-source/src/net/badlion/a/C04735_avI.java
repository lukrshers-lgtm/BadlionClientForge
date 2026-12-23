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

public class C04735_avI
implements C06815_e {
    @Override
    public void a(C04768_avp c04768_avp, float f2, C02797_aCO c02797_aCO) {
        float f3;
        C05203_f c05203_f = c04768_avp.mz();
        float f4 = c05203_f.getWidth();
        boolean bl = (double)f4 / 1.5 > (double)(f3 = c05203_f.getHeight());
        float f5 = bl ? f4 : f3;
        float f6 = 0.0f;
        float f7 = 0.0f;
        int n = (int)(8.0f + (bl ? f4 / f3 : f3 / f4));
        float f8 = f5 / (float)n;
        float f9 = 1.0f / (float)n;
        for (int i = 0; i < n; ++i) {
            float f10;
            float f11;
            float f12;
            if (bl) {
                f12 = f9 * (float)(i + 1);
                f11 = C02524_XH.v(f2 / f12, 0.0f, 1.0f);
                f10 = f3 * f11 / 2.0f;
                C05265_gI.a(f6, f7, Math.min(f8, f5), f10, c02797_aCO);
                C05265_gI.a(f6, c05203_f.getHeight() - f10, Math.min(f8, f5), f10, c02797_aCO);
                f6 += f8;
                f5 -= f8;
                continue;
            }
            f12 = f9 * (float)(i + 1);
            f11 = C02524_XH.v(f2 / f12, 0.0f, 1.0f);
            f10 = f4 * f11 / 2.0f;
            C05265_gI.a(f6, f7, f10, Math.min(f8, f5), c02797_aCO);
            C05265_gI.a(c05203_f.getWidth() - f10, f7, f10, Math.min(f8, f5), c02797_aCO);
            f7 += f8;
            f5 -= f8;
        }
    }
}

