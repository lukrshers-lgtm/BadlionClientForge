/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C02015_Nc;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C04511_aqx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07027_cb;

public class C04512_aqy {
    private final C02016_Nd bOF;
    private final C04511_aqx bOG;
    public String bOH;
    public int w;
    public int h;
    private double bOI = 0.0;
    private int bOJ = 0;
    private int bOK = 0;
    public boolean bOL = true;

    public C04512_aqy(String string, int n, int n2, C04511_aqx c04511_aqx) {
        this.bOH = string;
        this.w = n;
        this.h = n2;
        this.bOG = c04511_aqx;
        this.bOF = C05125_db.jm.a((int)((double)n * this.getScaleX()), (int)((double)n2 * this.getScaleY()), (Function<C02016_Nd, C02016_Nd>)((Function)c02016_Nd -> {
            C05125_db.jm.a((C02016_Nd)c02016_Nd, C02015_Nc.N02856_b.TEXTURE, C02015_Nc.N02857_c.COLOR, new C02015_Nc.N02855_a(), 0);
            C05125_db.jm.a((C02016_Nd)c02016_Nd, C02015_Nc.N02856_b.TEXTURE, C02015_Nc.N02857_c.DEPTH_16, new C02015_Nc.N02855_a(), 0);
            return c02016_Nd;
        }));
    }

    public void F(int n, int n2, int n3, int n4) {
        this.bOJ = n;
        this.bOK = n2;
        if (this.w != n3 || this.h != n4 || this.getScaleX() != this.bOI) {
            this.bOI = this.getScaleX();
            this.bOL = true;
        }
        this.w = n3;
        this.h = n4;
        this.bOF.as((int)((double)n3 * this.getScaleX()), (int)((double)n4 * this.getScaleY()));
    }

    public void aWE() {
        C05125_db.iW.aet();
        C05125_db.jm.b(this.bOF);
        C06920_aF.cGh = true;
        double d2 = (double)C05125_db.minecraft.UI() / this.getScaleX() / (double)this.w;
        double d3 = (double)C05125_db.minecraft.UJ() / this.getScaleY() / (double)this.h;
        if (C05125_db.getInstance().fr().is1_17AndUp()) {
            C05125_db.iW.r(1.0f, -1.0f, 1.0f);
            C05125_db.iW.z(-this.bOJ, (double)(-this.h) * d3 - (double)this.bOK, 0.0);
        } else {
            C05125_db.iW.y(d2, -d3, 1.0);
            C05125_db.iW.s(-this.bOJ, -this.h - this.bOK, 0.0f);
        }
        C05125_db.iW.de(1028);
    }

    public void aWF() {
        C05125_db.iW.de(1029);
        C06920_aF.cGh = false;
        C05125_db.jm.dl(true);
        C05125_db.iW.aeu();
    }

    public void render() {
        C05125_db.iW.cw(this.bOF.cd(0).getId());
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aW(1, 0);
        C05125_db.iY.c(this.bOJ, this.bOK, 0.0f, 0.0f, this.w, this.h, this.w, this.h);
    }

    public void delete() {
        C05125_db.jm.c(this.bOF);
        this.bOF.Qd();
    }

    private double getScaleX() {
        return (double)C07027_cb.bCT() * this.bOG.aWD().bOb;
    }

    private double getScaleY() {
        return (double)C07027_cb.bCT() * this.bOG.aWD().bOc;
    }
}

