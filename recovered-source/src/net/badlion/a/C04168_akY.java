/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4d
 *  org.joml.Vector4dc
 */
package net.badlion.a;

import net.badlion.a.C04166_akW;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04233_alk;
import net.badlion.a.C04246_alx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07064_p;
import org.joml.Vector4d;
import org.joml.Vector4dc;

public abstract class C04168_akY {
    private final String bug;
    protected final C04166_akW bsD;
    private final C07064_p buh;
    private boolean bui;
    private int buj = 0;

    public C04168_akY(String string, C04166_akW c04166_akW) {
        this.bug = string;
        this.bsD = c04166_akW;
        this.buh = new C07064_p(0.0, C07064_p.N08660_a.SIN_IN_OUT);
        this.bui = false;
    }

    public abstract void h(C04233_alk var1, C04246_alx var2, double var3, double var5, double var7, double var9);

    public abstract void c(C04233_alk var1, C04246_alx var2, double var3, double var5, double var7, double var9);

    public abstract boolean b(C04233_alk var1, C04246_alx var2);

    public boolean aKs() {
        return this.bui;
    }

    public double aKt() {
        return this.buh.getValue();
    }

    public double aKu() {
        if (this.buj == 0) {
            this.buj = C05125_db.minecraft.UP().cq(this.bug);
        }
        return (double)this.buj * 0.75 + 5.0;
    }

    public String getName() {
        return this.bug;
    }

    public void c(C04233_alk c04233_alk, C04246_alx c04246_alx) {
        if (this.b(c04233_alk, c04246_alx)) {
            this.buh.d(10.0, 500L);
            if (!this.bui) {
                this.bui = true;
                this.bsD.a(this);
            }
        } else {
            this.buh.d(0.0, 500L);
            if (this.bui) {
                this.bui = false;
                this.bsD.aKo();
            }
        }
    }

    protected Vector4dc a(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5, double d6, double d7) {
        C04199_alC c04199_alC = c04246_alx.aKW();
        if (c04199_alC == null) {
            return new Vector4d(d2, d3, d4, d5);
        }
        if (c04233_alk.centeredMap.isTrue() && c04233_alk.spinnyMap.isFalse()) {
            C05125_db.iW.z((50.0 - d6) * this.bsD.btZ, (50.0 - d7) * this.bsD.btZ, 0.0);
            d4 += d6 - 50.0;
            d5 += d7 - 50.0;
        }
        if (c04233_alk.spinnyMap.isFalse()) {
            return new Vector4d(d2, d3, d4, d5);
        }
        C05125_db.iW.z((d2 + 50.0) * this.bsD.btZ, (d3 + 50.0) * this.bsD.btZ, 0.0);
        C05125_db.iW.A(-c04199_alC.aLq(), 0.0f, 0.0f, 1.0f);
        double d8 = d4 -= d2 + 50.0;
        double d9 = d5 -= d3 + 50.0;
        double d10 = Math.sin((double)(c04199_alC.aLq() / 180.0f) * Math.PI);
        double d11 = Math.cos((double)(c04199_alC.aLq() / 180.0f) * Math.PI);
        d4 = d11 * d8 - d10 * d9;
        d5 = d10 * d8 + d11 * d9;
        if (c04233_alk.centeredMap.isTrue()) {
            C05125_db.iW.z((50.0 - d6) * this.bsD.btZ, (50.0 - d7) * this.bsD.btZ, 0.0);
            d4 += d6 - 50.0;
            d5 += d7 - 50.0;
        }
        return new Vector4d(-50.0, -50.0, d4, d5);
    }
}

