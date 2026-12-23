/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C04768_avp;
import net.badlion.a.C05203_f;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06815_e;
import net.badlion.clientcommon.util.C06920_aF;

public class C04732_avF
implements C06815_e {
    @Override
    public void a(C04768_avp c04768_avp, float f2, C02797_aCO c02797_aCO) {
        C05203_f c05203_f = c04768_avp.mz();
        C06920_aF.glPushMatrix();
        C06920_aF.glTranslatef(c05203_f.getWidth() / 2.0f, c05203_f.getHeight() / 2.0f, 0.0f);
        C05265_gI.e(0.0f, 0.0f, 0.0f, -c05203_f.getHeight() / 2.0f, -c05203_f.getWidth() / 2.0f, -c05203_f.getHeight() / 2.0f, c02797_aCO);
        if (f2 > 0.125f) {
            C05265_gI.e(0.0f, 0.0f, c05203_f.getWidth() / 2.0f, -c05203_f.getHeight() / 2.0f, 0.0f, -c05203_f.getHeight() / 2.0f, c02797_aCO);
        }
        if (f2 > 0.25f) {
            C05265_gI.e(0.0f, 0.0f, c05203_f.getWidth() / 2.0f, 0.0f, c05203_f.getWidth() / 2.0f, -c05203_f.getHeight() / 2.0f, c02797_aCO);
        }
        if (f2 > 0.375f) {
            C05265_gI.e(0.0f, 0.0f, c05203_f.getWidth() / 2.0f, c05203_f.getHeight() / 2.0f, c05203_f.getWidth() / 2.0f, 0.0f, c02797_aCO);
        }
        if (f2 > 0.5f) {
            C05265_gI.e(0.0f, 0.0f, 0.0f, c05203_f.getHeight() / 2.0f, c05203_f.getWidth() / 2.0f, c05203_f.getHeight() / 2.0f, c02797_aCO);
        }
        if (f2 > 0.675f) {
            C05265_gI.e(0.0f, 0.0f, -c05203_f.getWidth() / 2.0f, c05203_f.getHeight() / 2.0f, 0.0f, c05203_f.getHeight() / 2.0f, c02797_aCO);
        }
        if (f2 > 0.75f) {
            C05265_gI.e(0.0f, 0.0f, -c05203_f.getWidth() / 2.0f, 0.0f, -c05203_f.getWidth() / 2.0f, c05203_f.getHeight() / 2.0f, c02797_aCO);
        }
        if (f2 > 0.875f) {
            C05265_gI.e(0.0f, 0.0f, -c05203_f.getWidth() / 2.0f, -c05203_f.getHeight() / 2.0f, -c05203_f.getWidth() / 2.0f, 0.0f, c02797_aCO);
        }
        C06920_aF.glPopMatrix();
    }
}

