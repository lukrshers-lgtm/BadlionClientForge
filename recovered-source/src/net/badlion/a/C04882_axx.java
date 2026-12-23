/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C04838_axF;
import net.badlion.a.C04880_axv;
import net.badlion.a.C04881_axw;
import net.badlion.a.C04883_axy;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07058_j;

class C04882_axx
implements Runnable {
    final /* synthetic */ C04881_axw cmy;

    C04882_axx(C04881_axw c04881_axw) {
        this.cmy = c04881_axw;
    }

    @Override
    public void run() {
        String string = C05125_db.getInstance().getWrapper().getPendingSpotifyUpdate();
        C04881_axw.a(this.cmy, false);
        if (string != null && !string.isEmpty()) {
            C04838_axF c04838_axF = (C04838_axF)C05125_db.iR.fromJson(string, C04838_axF.class);
            if (!c04838_axF.error.equals("NO_ERROR")) {
                return;
            }
            long l = c04838_axF.timestamp;
            if (C04881_axw.a(this.cmy) > l) {
                return;
            }
            if (C04881_axw.b(this.cmy).bls().blC() != c04838_axF.cmJ) {
                return;
            }
            C04881_axw.a(this.cmy, l);
            if (c04838_axF.cmK == null) {
                C04880_axv c04880_axv = C04881_axw.b(this.cmy).blr();
                c04880_axv.name = "";
                c04880_axv.artist = "";
                c04880_axv.cmq = 0.0;
                c04880_axv.image = "";
                C04881_axw.b(this.cmy).k(null);
                c04880_axv.cmr = 0.0;
                c04880_axv.cms = false;
                C04883_axy c04883_axy = C04881_axw.b(this.cmy).blq();
                c04883_axy.cmC = true;
                c04883_axy.premium = c04838_axF.cmL.premium;
                c04883_axy.cmA = false;
                c04883_axy.volume = 0;
                c04883_axy.cmz = "off";
                return;
            }
            C04880_axv c04880_axv = C04881_axw.b(this.cmy).blr();
            c04880_axv.name = c04838_axF.cmK.name;
            c04880_axv.artist = c04838_axF.cmK.artist;
            c04880_axv.cmq = c04838_axF.cmK.cmq;
            if (!C04881_axw.b(this.cmy).blu()) {
                long l2 = 0L;
                c04880_axv.cmr = c04838_axF.cmK.cmr + (double)l2;
                C04881_axw.b(this.cmy, System.currentTimeMillis());
            }
            c04880_axv.cms = c04838_axF.cmK.cms;
            C04883_axy c04883_axy = C04881_axw.b(this.cmy).blq();
            c04883_axy.cmC = true;
            c04883_axy.premium = c04838_axF.cmL.premium;
            c04883_axy.cmz = c04838_axF.cmL.cmz;
            if (!C04881_axw.b(this.cmy).blt()) {
                c04883_axy.volume = c04838_axF.cmL.volume;
            }
            c04883_axy.cmA = c04838_axF.cmL.cmA;
            if (c04880_axv.image == null || !c04880_axv.image.equals(c04838_axF.cmK.image)) {
                c04880_axv.image = c04838_axF.cmK.image;
                if (c04880_axv.image.equals("")) {
                    C04881_axw.b(this.cmy).k(null);
                } else {
                    BufferedImage bufferedImage = C07058_j.kK(c04880_axv.image);
                    C04881_axw.b(this.cmy).k(bufferedImage);
                }
            }
        }
    }
}

