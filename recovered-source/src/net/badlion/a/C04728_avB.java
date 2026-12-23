/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C04768_avp;
import net.badlion.a.C05203_f;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06815_e;
import net.badlion.clientcommon.util.C07028_cc;

public class C04728_avB
implements C06815_e {
    @Override
    public void a(C04768_avp c04768_avp, float f2, C02797_aCO c02797_aCO) {
        C05203_f c05203_f = c04768_avp.mz();
        float f3 = c05203_f.getWidth() * f2 * 1.5f;
        float f4 = c05203_f.getHeight() * f2 * 1.5f;
        float f5 = Math.min(f3, f4) / 2.0f;
        float f6 = (c05203_f.getWidth() - f3) / 2.0f;
        float f7 = (c05203_f.getHeight() - f4) / 2.0f;
        int n = Math.round(c05203_f.getX());
        int n2 = Math.round(c05203_f.getY());
        int n3 = Math.round(c05203_f.getX() + c05203_f.getWidth());
        int n4 = Math.round(c05203_f.getY() + c05203_f.getHeight());
        C07028_cc.V(n, n2, n3 - n, n4 - n2);
        C05265_gI.b(f6, f7, f3, f4, f5, c02797_aCO);
        C05265_gI.c(f6, f7, f3, f4, f5, 2.0f, c02797_aCO);
        C07028_cc.bCZ();
    }
}

