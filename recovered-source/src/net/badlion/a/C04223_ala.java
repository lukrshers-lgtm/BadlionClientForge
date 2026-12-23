/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4dc
 */
package net.badlion.a;

import net.badlion.a.C02524_XH;
import net.badlion.a.C04166_akW;
import net.badlion.a.C04168_akY;
import net.badlion.a.C04169_akZ;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04233_alk;
import net.badlion.a.C04246_alx;
import net.badlion.a.C05125_db;
import org.joml.Vector4dc;

public class C04223_ala
extends C04168_akY {
    private long buk = -1L;
    private C04169_akZ bul = null;

    public C04223_ala(C04166_akW c04166_akW) {
        super("Boss", c04166_akW);
    }

    @Override
    public void h(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
        double d6;
        double d7;
        double d8;
        C04169_akZ c04169_akZ = this.d(c04233_alk, c04246_alx);
        if (c04169_akZ == null) {
            return;
        }
        C04199_alC c04199_alC = c04246_alx.aKW();
        if (c04199_alC == null) {
            return;
        }
        double d9 = Math.min(c04169_akZ.widthInWorld, c04169_akZ.heightInWorld);
        if (c04169_akZ.renderSize != null) {
            d9 = Math.min(d9, c04169_akZ.renderSize);
        }
        double d10 = c04169_akZ.renderSize == null ? (double)c04169_akZ.widthInWorld : c04169_akZ.renderSize;
        double d11 = (double)c04169_akZ.getTextureWidth() / (double)c04169_akZ.widthInWorld * d10;
        double d12 = (double)c04169_akZ.getTextureHeight() / (double)c04169_akZ.heightInWorld * d10;
        double d13 = Math.min(d11, d12);
        double d14 = (100.0 - 2.0 * c04233_alk.aKA()) / d13;
        double d15 = (c04199_alC.aLn().aMb() - (double)c04169_akZ.topLeft.x()) / d9 * (100.0 - 2.0 * c04233_alk.aKA()) - (100.0 - 2.0 * c04233_alk.aKA()) / 2.0;
        double d16 = (c04199_alC.aLn().aMc() - (double)c04169_akZ.topLeft.y()) / d9 * (100.0 - 2.0 * c04233_alk.aKA()) - (100.0 - 2.0 * c04233_alk.aKA()) / 2.0;
        d15 = C02524_XH.E(d15, 0.0, Math.max(0.0, (double)c04169_akZ.getTextureWidth() * d14 - (100.0 - 2.0 * c04233_alk.aKA())));
        d16 = C02524_XH.E(d16, 0.0, Math.max(0.0, (double)c04169_akZ.getTextureHeight() * d14 - (100.0 - 2.0 * c04233_alk.aKA())));
        C05125_db.iW.aet();
        double d17 = (c04199_alC.aLn().aMb() - (double)c04169_akZ.topLeft.x()) / d9 * (100.0 - 2.0 * c04233_alk.aKA()) - d15;
        double d18 = (c04199_alC.aLn().aMc() - (double)c04169_akZ.topLeft.y()) / d9 * (100.0 - 2.0 * c04233_alk.aKA()) - d16;
        Vector4dc vector4dc = this.a(c04233_alk, c04246_alx, d2, d3, d4, d5, d17, d18);
        d2 = vector4dc.x();
        d3 = vector4dc.y();
        d4 = vector4dc.z();
        d5 = vector4dc.w();
        C05125_db.minecraft.UN().q(c04169_akZ.getImage());
        this.bsD.a(d2 + c04233_alk.aKA() - d15, d3 + c04233_alk.aKA() - d16, (float)((double)c04169_akZ.getTextureWidth() * d14), (float)((double)c04169_akZ.getTextureHeight() * d14), 0.0f, 0.0f, c04169_akZ.getTextureWidth(), c04169_akZ.getTextureHeight(), (float)c04169_akZ.getTextureWidth(), (float)c04169_akZ.getTextureHeight());
        double d19 = Double.POSITIVE_INFINITY;
        this.bsD.a((C04199_alC)null);
        if (c04233_alk.aKF()) {
            for (C04199_alC c04199_alC2 : c04246_alx.aKP()) {
                if (c04199_alC2.lb()) continue;
                d8 = (c04199_alC2.aLn().aMb() - (double)c04169_akZ.topLeft.x()) / d9 * (100.0 - 2.0 * c04233_alk.aKA()) - d15;
                d7 = (c04199_alC2.aLn().aMc() - (double)c04169_akZ.topLeft.y()) / d9 * (100.0 - 2.0 * c04233_alk.aKA()) - d16;
                d6 = Math.pow(d8 + d2 - d4, 2.0) + Math.pow(d7 + d3 - d5, 2.0);
                if (!(d6 < d19)) continue;
                d19 = d6;
                this.bsD.a(c04199_alC2);
            }
        }
        for (C04199_alC c04199_alC2 : c04246_alx.aKP()) {
            d8 = (c04199_alC2.aLn().aMb() - (double)c04169_akZ.topLeft.x()) / d9 * (100.0 - 2.0 * c04233_alk.aKA()) - d15;
            d7 = (c04199_alC2.aLn().aMc() - (double)c04169_akZ.topLeft.y()) / d9 * (100.0 - 2.0 * c04233_alk.aKA()) - d16;
            c04199_alC2.a(c04233_alk, d8 + d2, d7 + d3, this.bsD, true);
            d6 = Math.pow(d17 - d4 + d2, 2.0) + Math.pow(d18 - d5 + d3, 2.0);
            if (!(d6 < c04199_alC.aLs())) continue;
            this.bsD.ad(c04199_alC.aKm());
        }
        C04199_alC c04199_alC3 = this.bsD.aKp();
        if (c04199_alC3 != null) {
            double d20 = (c04199_alC3.aLn().aMb() - (double)c04169_akZ.topLeft.x()) / d9 * (100.0 - 2.0 * c04233_alk.aKA()) - d15;
            double d21 = (c04199_alC3.aLn().aMc() - (double)c04169_akZ.topLeft.y()) / d9 * (100.0 - 2.0 * c04233_alk.aKA()) - d16;
            c04199_alC3.a(c04233_alk, d20 + d2, d21 + d3, this.bsD, true, true);
        }
        C05125_db.iW.aeu();
    }

    @Override
    public void c(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
    }

    @Override
    public boolean b(C04233_alk c04233_alk, C04246_alx c04246_alx) {
        return this.d(c04233_alk, c04246_alx) != null;
    }

    public C04169_akZ d(C04233_alk c04233_alk, C04246_alx c04246_alx) {
        long l = System.currentTimeMillis();
        if (l - this.buk < 100L) {
            return this.bul;
        }
        this.buk = l;
        C04199_alC c04199_alC = c04246_alx.aKW();
        if (c04199_alC == null) {
            this.bul = null;
            return null;
        }
        for (C04169_akZ c04169_akZ : C04169_akZ.values()) {
            if (c04169_akZ.dungeonFloor != c04246_alx.aLa() || !((double)c04169_akZ.topLeftBound.x() <= c04199_alC.aLn().aMb()) || !((double)c04169_akZ.topLeftBound.y() <= c04199_alC.aLp()) || !((double)c04169_akZ.topLeftBound.z() <= c04199_alC.aLn().aMc()) || !((double)c04169_akZ.bottomRightBound.x() >= c04199_alC.aLn().aMb()) || !((double)c04169_akZ.bottomRightBound.y() >= c04199_alC.aLp()) || !((double)c04169_akZ.bottomRightBound.z() >= c04199_alC.aLn().aMc())) continue;
            this.bul = c04169_akZ;
            return c04169_akZ;
        }
        this.bul = null;
        return null;
    }
}

