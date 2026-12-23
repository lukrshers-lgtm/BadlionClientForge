/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04878_axt;
import net.badlion.a.C04880_axv;
import net.badlion.a.C04881_axw;
import net.badlion.a.C04883_axy;
import net.badlion.a.C04884_axz;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C06966_az;

public class C04877_axs
extends C06681_bF {
    private transient int clM = C06910_W.S(255, 95, 99, 110);
    private transient int clN = C06910_W.S(255, 255, 255, 255);
    private transient int clO = C06910_W.S(255, 30, 215, 96);
    private transient C04878_axt clP;
    private transient BufferedImage clQ;
    private transient C04708_aui aUG = new C04708_aui(this);
    private transient boolean clR = false;
    private transient boolean clS = false;
    private static boolean eP = false;
    private transient C04881_axw clT;
    private transient C04884_axz clU;
    private transient C04880_axv clV;
    private transient C04883_axy clW;
    @C02746_aBQ
    private C02797_aCO backgroundColor = new C02797_aCO(C06910_W.S(159, 29, 29, 29));
    @C02746_aBQ
    private C06966_az fancyFont = new C06966_az(true);

    public C04877_axs() {
        super(C01883_LC.cW("Music"), C01883_LC.cW("Play your music through the Badlion Client!"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(51, 60);
        this.clV = new C04880_axv();
        this.clW = new C04883_axy();
        this.clT = new C04881_axw(this);
        this.clU = new C04884_axz();
    }

    @Override
    public void init() {
        this.setShowInModslist(false);
    }

    @Override
    public void reset() {
        this.backgroundColor = new C02797_aCO(C06910_W.S(159, 29, 29, 29));
        this.fancyFont.setValue(true);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
    }

    public C04883_axy blq() {
        return this.clW;
    }

    public C04880_axv blr() {
        return this.clV;
    }

    public C04884_axz bls() {
        return this.clU;
    }

    public boolean blt() {
        return this.clR;
    }

    public boolean blu() {
        return this.clS;
    }

    public void k(BufferedImage bufferedImage) {
        if (bufferedImage == null) {
            this.clP = null;
            this.clQ = null;
        } else {
            this.clQ = bufferedImage;
        }
    }

    private String aw(double d2) {
        int n = (int)d2;
        int n2 = (n /= 1000) % 60;
        int n3 = (n /= 60) % 60;
        if ((n /= 60) == 0) {
            return n3 + ":" + (n2 < 10 ? "0" + n2 : Integer.valueOf(n2));
        }
        int n4 = n % 60;
        return n4 + ":" + (n3 < 10 ? "0" + n3 : Integer.valueOf(n3)) + ":" + (n2 < 10 ? "0" + n2 : Integer.valueOf(n2));
    }

    private String B(String string, int n) {
        int n2;
        if (string == null) {
            return "";
        }
        String string2 = string.substring(0, n);
        if (string.charAt(n) != ' ' && (n2 = string2.lastIndexOf(" ")) != -1) {
            string2 = string2.substring(0, n2);
        }
        if (string.length() != string2.length()) {
            string2 = string2 + "...";
        }
        return string2;
    }

    private boolean l(int n, int n2, int n3, int n4, int n5, int n6) {
        n3 = (int)((double)n3 * this.getScaleX());
        n4 = (int)((double)n4 * this.getScaleY());
        n5 = (int)((double)n5 * this.getScaleX());
        n6 = (int)((double)n6 * this.getScaleY());
        return C06956_ap.l(n, n2, n3 += this.getX(), n4 += this.getY(), n5, n6);
    }

    private boolean bL(int n, int n2) {
        return C06956_ap.l(n, n2, this.getX(), this.getY(), (int)(457.0 * this.getScaleX()), (int)(80.0 * this.getScaleY()));
    }

    private boolean blv() {
        return this.clW.premium && this.clW.cmC;
    }

    public static void a(C02474_WK c02474_WK, int n, int n2, int n3, int n4) {
        C05125_db.minecraft.UN().q(c02474_WK);
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iY.b(n, n2, n3, n4, n3, n4, n3, n4);
    }

    public static void a(C02474_WK c02474_WK, int n, int n2, int n3, int n4, int n5, int n6) {
        C05125_db.jl.a(c02474_WK);
        C05125_db.iW.aea();
        C05125_db.iW.aW(776, 1);
        C05125_db.iY.c(n, n2, 0.0f, 0.0f, n5, n6, n3, n4, n5, n6);
    }

    public static boolean isDragging() {
        return eP;
    }
}

