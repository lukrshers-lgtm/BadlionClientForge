/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C06121_wQ;
import net.badlion.a.C06125_wU;
import net.badlion.a.C06127_wW;

class C06126_wV
implements Runnable {
    final /* synthetic */ C06125_wU RH;

    C06126_wV(C06125_wU c06125_wU) {
        this.RH = c06125_wU;
    }

    @Override
    public void run() {
        try {
            File file = new File(C06121_wQ.a(this.RH.RF).DD().Eg().DU());
            BufferedImage bufferedImage = C05125_db.getInstance().fa().l(ImageIO.read(file));
            C05125_db.minecraft.q(new C06127_wW(this, bufferedImage));
        }
        catch (Exception exception) {
            C06121_wQ.access$000().error("Something went wrong trying to preview a skin!");
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Could not preview the skin file.", new Object[0])).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
        }
    }
}

