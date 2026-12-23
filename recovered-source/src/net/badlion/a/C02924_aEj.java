/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.UUID;
import javax.imageio.ImageIO;
import net.badlion.a.C02923_aEi;
import net.badlion.a.C02925_aEk;
import net.badlion.a.C05125_db;

class C02924_aEj
implements Runnable {
    final /* synthetic */ String cxs;
    final /* synthetic */ UUID eD;
    final /* synthetic */ C02923_aEi cxt;

    C02924_aEj(C02923_aEi c02923_aEi, String string, UUID uUID) {
        this.cxt = c02923_aEi;
        this.cxs = string;
        this.eD = uUID;
    }

    @Override
    public void run() {
        String string = this.cxs.substring(6);
        String string2 = string.substring(0, 2);
        String string3 = C05125_db.minecraft.Vo().getAbsolutePath() + "/skins/" + string2 + "/" + string;
        try {
            BufferedImage bufferedImage = ImageIO.read(new File(string3));
            C02923_aEi.N03865_a n03865_a = new C02923_aEi.N03865_a();
            n03865_a.cxv = C02923_aEi.a(this.cxt, bufferedImage);
            n03865_a.cxw = C02923_aEi.b(this.cxt, bufferedImage);
            C02923_aEi.a(this.cxt).put(this.eD, n03865_a);
            C02923_aEi.b(this.cxt).remove(this.eD);
        }
        catch (Exception exception) {
            C05125_db.jp.a((Runnable)new C02925_aEk(this), 1000L);
        }
    }
}

