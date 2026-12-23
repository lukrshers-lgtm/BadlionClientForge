/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04768_avp;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06815_e;

public class C04776_avx
implements C06815_e {
    @Override
    public void a(C04768_avp c04768_avp, float f2, C02797_aCO c02797_aCO) {
        C05203_f c05203_f = c04768_avp.mz();
        float f3 = c05203_f.getWidth() * f2;
        float f4 = c05203_f.getHeight() * f2;
        float f5 = (c05203_f.getWidth() - f3) / 2.0f;
        float f6 = (c05203_f.getHeight() - f4) / 2.0f;
        C02474_WK c02474_WK = C05125_db.getInstance().fo().Q(C05125_db.minecraft.lT().getPlayerUUID());
        C05125_db.iW.aea();
        C05265_gI.a(f5, f6, f3, f4, 10.0f, 10.0f, 10.0f, 10.0f, C02489_WZ.WHITE.getModColor(), true, true, c02474_WK, null, 0.125f, 0.125f, 0.25f, 0.25f);
        C05265_gI.a(f5, f6, f3, f4, 10.0f, 10.0f, 10.0f, 10.0f, C02489_WZ.WHITE.getModColor(), true, true, c02474_WK, null, 0.625f, 0.125f, 0.75f, 0.25f);
    }
}

