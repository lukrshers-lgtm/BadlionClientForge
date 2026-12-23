/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03002_aGH;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05882_rq;
import net.badlion.a.C05889_rx;

class C05888_rw
implements Runnable {
    final /* synthetic */ C05882_rq Mm;

    C05888_rw(C05882_rq c05882_rq) {
        this.Mm = c05882_rq;
    }

    @Override
    public void run() {
        try {
            String string = C05125_db.getInstance().getWrapper().openFileSelector(0);
            C03002_aGH c03002_aGH = (C03002_aGH)C05125_db.iR.fromJson(string, C03002_aGH.class);
            String string2 = c03002_aGH.getError();
            if (string2 != null && (string2.equalsIgnoreCase("failed") || string2.equalsIgnoreCase("declined"))) {
                C05882_rq.vV().warn("Something went wrong trying to select a file: " + string2);
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Error selecting file: {0}", string2)).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
                return;
            }
            File file = new File(c03002_aGH.getFile());
            BufferedImage bufferedImage = ImageIO.read(file);
            if (bufferedImage == null) {
                throw new Exception("ImageIO#read() returned null");
            }
            C05125_db.getInstance().getModProfileManager().a(C05882_rq.d(this.Mm), bufferedImage);
            C05125_db.minecraft.q(new C05889_rx(this, bufferedImage));
        }
        catch (Exception exception) {
            C05882_rq.vV().warn("Something went wrong selecting a mod profile icon!", (Throwable)exception);
        }
    }
}

