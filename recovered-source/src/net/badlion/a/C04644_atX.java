/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.util.Locale;
import net.badlion.a.C04643_atW;
import net.badlion.a.C04643_atW$N05908_b;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.Pair;

class C04644_atX
implements Runnable {
    final /* synthetic */ String cgy;
    final /* synthetic */ C04643_atW.N05908_b cgz;

    C04644_atX(C04643_atW.N05908_b n05908_b, String string) {
        this.cgz = n05908_b;
        this.cgy = string;
    }

    @Override
    public void run() {
        int n = 0;
        boolean bl = false;
        while (!bl) {
            BufferedImage bufferedImage = C04643_atW.kK(String.format(Locale.ROOT, C04643_atW.a(C05125_db.getInstance().getWrapper().getActiveModProfile().getChooseMap()).bhd(), this.cgy));
            if (bufferedImage == null) {
                --n;
                try {
                    Thread.sleep(n * 1000);
                }
                catch (Exception exception) {}
                continue;
            }
            if (n >= 10) break;
            bl = true;
            C04643_atW.bhA().offer(new Pair<C04643_atW.N05908_b, BufferedImage>(this.cgz, bufferedImage));
        }
    }
}

