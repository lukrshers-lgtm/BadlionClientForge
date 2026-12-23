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

public class C04769_avq
implements C06815_e {
    @Override
    public void a(C04768_avp c04768_avp, float f2, C02797_aCO c02797_aCO) {
        float f3;
        C05203_f c05203_f = c04768_avp.mz();
        C06920_aF.glPushMatrix();
        float f4 = c05203_f.getWidth() / 2.0f;
        float f5 = c05203_f.getHeight() / 2.0f;
        float f6 = C02524_XH.v(c05203_f.getWidth() * f2 * 4.0f, 0.0f, c05203_f.getWidth());
        C05265_gI.e(f4, f5, f6, 0.0f, 0.0f, 0.0f, c02797_aCO);
        if (f2 > 0.25f) {
            f3 = C02524_XH.v(c05203_f.getHeight() * (f2 - 0.25f) * 4.0f, 0.0f, c05203_f.getHeight());
            C05265_gI.e(f4, f5, c05203_f.getWidth(), f3, c05203_f.getWidth(), 0.0f, c02797_aCO);
        }
        if (f2 > 0.5f) {
            f3 = c05203_f.getWidth() - C02524_XH.v(c05203_f.getWidth() * (f2 - 0.5f) * 4.0f, 0.0f, c05203_f.getWidth());
            C05265_gI.e(f4, f5, f3, c05203_f.getHeight(), c05203_f.getWidth(), c05203_f.getHeight(), c02797_aCO);
        }
        if (f2 > 0.75f) {
            f3 = c05203_f.getHeight() - C02524_XH.v(c05203_f.getHeight() * (f2 - 0.75f) * 4.0f, 0.0f, c05203_f.getHeight());
            C05265_gI.e(f4, f5, 0.0f, f3, 0.0f, c05203_f.getHeight(), c02797_aCO);
        }
        C06920_aF.glPopMatrix();
    }
}

