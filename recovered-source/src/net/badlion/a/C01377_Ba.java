/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.Color;
import net.badlion.a.C01323_AZ;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07049_cx;

class C01377_Ba
implements C07049_cx<String> {
    final /* synthetic */ C01323_AZ Zz;

    C01377_Ba(C01323_AZ c01323_AZ) {
        this.Zz = c01323_AZ;
    }

    public void av(String string) {
        if (string.length() < C01323_AZ.a(this.Zz).getMaxLength()) {
            if (!C01323_AZ.a(this.Zz).getClasses().contains("color-picker-popup-effect-input-max")) {
                C01323_AZ.a(this.Zz).bT("color-picker-popup-effect-input-max");
            }
        } else {
            Color color = C06910_W.mo(string);
            float[] fArray = new float[3];
            float[] fArray2 = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), fArray);
            C01323_AZ.a(this.Zz, fArray2[0]);
            C01323_AZ.b(this.Zz, fArray2[1]);
            C01323_AZ.c(this.Zz, fArray2[2]);
            this.Zz.Cp();
            C01323_AZ.b(this.Zz);
            if (C01323_AZ.a(this.Zz).getClasses().contains("color-picker-popup-effect-input-max")) {
                C01323_AZ.a(this.Zz).bU("color-picker-popup-effect-input-max");
            }
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

