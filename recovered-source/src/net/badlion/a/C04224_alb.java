/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4dc
 */
package net.badlion.a;

import net.badlion.a.C04165_akV;
import net.badlion.a.C04166_akW;
import net.badlion.a.C04168_akY;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04204_alH;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04225_alc;
import net.badlion.a.C04226_ald;
import net.badlion.a.C04228_alf;
import net.badlion.a.C04233_alk;
import net.badlion.a.C04246_alx;
import net.badlion.a.C05125_db;
import org.joml.Vector4dc;

public class C04224_alb
extends C04168_akY {
    private final C04226_ald bum;
    private final C04225_alc bun;
    public C04165_akV buo = null;

    public C04224_alb(C04166_akW c04166_akW) {
        super("Dungeon", c04166_akW);
        this.bum = new C04226_ald(c04166_akW, this);
        this.bun = new C04225_alc(c04166_akW);
    }

    @Override
    public void h(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
        C05125_db.iW.aet();
        C04199_alC c04199_alC = c04246_alx.aKW();
        if (c04199_alC != null) {
            double d6 = c04199_alC.aLn().b(c04233_alk) + c04233_alk.aKA();
            double d7 = c04199_alC.aLn().c(c04233_alk) + c04233_alk.aKA();
            Vector4dc vector4dc = this.a(c04233_alk, c04246_alx, d2, d3, d4, d5, d6, d7);
            d2 = vector4dc.x();
            d3 = vector4dc.y();
            d4 = vector4dc.z();
            d5 = vector4dc.w();
        }
        for (C04205_alI object : c04246_alx.aKS()) {
            this.bum.a(c04233_alk, c04246_alx, object, d2, d3, d4, d5);
        }
        for (C04204_alH c04204_alH : c04246_alx.aKT()) {
            this.bun.a(c04233_alk, c04246_alx, c04204_alH, d2, d3, d4, d5);
        }
        this.i(c04233_alk, c04246_alx, d2, d3, d4, d5);
        if (this.buo != null) {
            this.bsD.ad(this.buo.aKm());
        }
        C05125_db.iW.aeu();
    }

    @Override
    public void c(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
        if (c04233_alk.centeredMap.isTrue() || c04233_alk.spinnyMap.isTrue()) {
            C04228_alf.aKw();
            C05125_db.iW.aet();
            this.bsD.f(d2 + c04233_alk.aKA(), d3 + c04233_alk.aKA(), 100.0 - c04233_alk.aKA() * 2.0, 100.0 - c04233_alk.aKA() * 2.0);
            C04199_alC c04199_alC = c04246_alx.aKW();
            if (c04199_alC != null) {
                double d6 = c04199_alC.aLn().b(c04233_alk) + c04233_alk.aKA();
                double d7 = c04199_alC.aLn().c(c04233_alk) + c04233_alk.aKA();
                Vector4dc vector4dc = this.a(c04233_alk, c04246_alx, d2, d3, d4, d5, d6, d7);
                d2 = vector4dc.x();
                d3 = vector4dc.y();
                d4 = vector4dc.z();
                d5 = vector4dc.w();
            }
            C04228_alf.aKv();
        }
        this.buo = null;
        for (C04204_alH c04204_alH : c04246_alx.aKT()) {
            this.bun.b(c04233_alk, c04246_alx, c04204_alH, d2, d3, d4, d5);
        }
        for (C04205_alI c04205_alI : c04246_alx.aKS()) {
            this.bum.b(c04233_alk, c04246_alx, c04205_alI, d2, d3, d4, d5);
        }
        if (c04233_alk.centeredMap.isTrue() || c04233_alk.spinnyMap.isTrue()) {
            C04228_alf.aKw();
            this.bsD.aKn();
            C05125_db.iW.aeu();
            C04228_alf.aKv();
        }
    }

    private void i(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
        double d6;
        double d7;
        double d8;
        double d9 = Double.POSITIVE_INFINITY;
        this.bsD.a((C04199_alC)null);
        for (C04199_alC c04199_alC : c04246_alx.aKP()) {
            if (c04199_alC.lb()) continue;
            d8 = d2 + c04199_alC.aLn().b(c04233_alk) + c04233_alk.aKA();
            d7 = d3 + c04199_alC.aLn().c(c04233_alk) + c04233_alk.aKA();
            d6 = Math.pow(d8 - d4, 2.0) + Math.pow(d7 - d5, 2.0);
            if (!(d6 < d9) || !c04233_alk.aKF()) continue;
            d9 = d6;
            this.bsD.a(c04199_alC);
        }
        for (C04199_alC c04199_alC : c04246_alx.aKP()) {
            d8 = d2 + c04199_alC.aLn().b(c04233_alk) + c04233_alk.aKA();
            d7 = d3 + c04199_alC.aLn().c(c04233_alk) + c04233_alk.aKA();
            c04199_alC.a(c04233_alk, d8, d7, this.bsD, d8 > d2 && d8 < d2 + 100.0 && d7 > d3 && d7 < d3 + 100.0);
            d6 = Math.pow(d8 - d4, 2.0) + Math.pow(d7 - d5, 2.0);
            if (!(d6 < c04199_alC.aLs())) continue;
            this.buo = c04199_alC;
        }
        C04199_alC c04199_alC = this.bsD.aKp();
        if (c04199_alC == null) {
            return;
        }
        double d10 = d2 + c04199_alC.aLn().b(c04233_alk) + c04233_alk.aKA();
        double d11 = d3 + c04199_alC.aLn().c(c04233_alk) + c04233_alk.aKA();
        c04199_alC.a(c04233_alk, d10, d11, this.bsD, d10 > d2 && d10 < d2 + 100.0 && d11 > d3 && d11 < d3 + 100.0, true);
    }

    @Override
    public boolean b(C04233_alk c04233_alk, C04246_alx c04246_alx) {
        return true;
    }
}

