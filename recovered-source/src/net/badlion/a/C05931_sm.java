/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Date;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03955_agX;
import net.badlion.a.C04079_aip;
import net.badlion.a.C04082_ais;
import net.badlion.a.C05125_db;
import net.badlion.a.C05925_sg;
import net.badlion.a.C05932_sn;
import net.badlion.a.C05933_so;

class C05931_sm
implements Runnable {
    final /* synthetic */ C05925_sg MT;

    C05931_sm(C05925_sg c05925_sg) {
        this.MT = c05925_sg;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        File[] fileArray = C05925_sg.e(this.MT).listFiles(new C05932_sn(this));
        if (fileArray != null && fileArray.length != 0) {
            for (File file : fileArray) {
                C03955_agX c03955_agX;
                String string = file.getName();
                if (C03897_afS.bch.equals(string)) {
                    while (C03897_afS.bci) {
                    }
                }
                try {
                    c03955_agX = new C03955_agX(file);
                }
                catch (Exception exception) {
                    C05925_sg.qI().warn("Replay file " + string + " failed to load: " + exception.getMessage(), (Throwable)exception);
                    c03955_agX = null;
                }
                C05925_sg.N07312_a n07312_a = new C05925_sg.N07312_a(file, c03955_agX, string);
                if (!n07312_a.Ne) {
                    C04082_ais c04082_ais = C04082_ais.currentVersion();
                    try {
                        C04079_aip c04079_aip;
                        BufferedImage bufferedImage = n07312_a.MX.aAF().aAL();
                        if (bufferedImage != null) {
                            n07312_a.MY = bufferedImage;
                        }
                        if ((c04079_aip = n07312_a.Na).getFileFormatVersion() != c04082_ais.getFileFormatVersion() || c04079_aip.getProtocolVersion() != C05125_db.minecraft.getProtocolVersion()) {
                            n07312_a.Nf = c04079_aip.getProtocolVersion() != C05125_db.minecraft.getProtocolVersion();
                            n07312_a.Ng = C01883_LC.b("(File version: {0}, expected {1}, MC version: {2}, expected {3})", new Object[]{c04079_aip.getFileFormatVersion(), c04082_ais.getFileFormatVersion(), c04079_aip.aCp(), C05125_db.getInstance().fr()});
                        }
                        int n = c04079_aip.ke() / 1000;
                        int n2 = n / 3600;
                        int n3 = n / 60 % 60;
                        int n4 = n % 60;
                        n07312_a.Nb = (n2 > 0 ? n2 + ":" : "") + (n3 < 10 ? "0" : "") + n3 + ":" + (n4 < 10 ? "0" : "") + n4;
                        n07312_a.Nc = C05925_sg.wm().format(new Date(c04079_aip.getDate()));
                        C05925_sg.d(this.MT).add(n07312_a);
                    }
                    catch (Exception exception) {
                        n07312_a.Ne = true;
                    }
                    finally {
                        n07312_a.MX.close();
                    }
                } else {
                    n07312_a.Nb = "";
                    C05925_sg.d(this.MT).add(n07312_a);
                }
                n07312_a.Nd = false;
            }
            C05125_db.minecraft.q(new C05933_so(this));
        }
    }
}

