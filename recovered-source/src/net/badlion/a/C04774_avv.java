/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C04768_avp;
import net.badlion.a.C05203_f;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06815_e;

public class C04774_avv
implements C06815_e {
    @Override
    public void a(C04768_avp c04768_avp, float f2, C02797_aCO c02797_aCO) {
        C05203_f c05203_f = c04768_avp.mz();
        float f3 = (1.0f - f2) * c05203_f.getWidth();
        float f4 = (1.0f - f2) * c05203_f.getHeight();
        C05265_gI.e(f3, 0.0f, c05203_f.getWidth(), c05203_f.getHeight() - f4, c05203_f.getWidth(), 0.0f, c02797_aCO);
        C05265_gI.e(0.0f, c05203_f.getHeight(), c05203_f.getWidth() - f3, c05203_f.getHeight(), 0.0f, f4, c02797_aCO);
        if (f2 != 1.0f) {
            C05265_gI.e(f3, 0.0f, 0.0f, f4, c05203_f.getWidth(), c05203_f.getHeight() - f4, c02797_aCO);
            C05265_gI.e(0.0f, f4, c05203_f.getWidth() - f3, c05203_f.getHeight(), c05203_f.getWidth(), c05203_f.getHeight() - f4, c02797_aCO);
        }
    }
}

