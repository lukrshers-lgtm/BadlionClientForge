/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C04768_avp;
import net.badlion.a.C05203_f;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06815_e;

public class C04770_avr
implements C06815_e {
    @Override
    public void a(C04768_avp c04768_avp, float f2, C02797_aCO c02797_aCO) {
        C05203_f c05203_f = c04768_avp.mz();
        float f3 = c05203_f.getWidth() * f2;
        float f4 = c05203_f.getHeight() * f2;
        C05265_gI.a(0.0f, 0.0f, f3 / 2.0f, c05203_f.getHeight(), c02797_aCO);
        C05265_gI.a(c05203_f.getWidth() - f3 / 2.0f, 0.0f, f3 / 2.0f, c05203_f.getHeight(), c02797_aCO);
        C05265_gI.a(f3 / 2.0f, 0.0f, c05203_f.getWidth() - f3, f4 / 2.0f, c02797_aCO);
        C05265_gI.a(f3 / 2.0f, c05203_f.getHeight() - f4 / 2.0f, c05203_f.getWidth() - f3, f4 / 2.0f, c02797_aCO);
    }
}

