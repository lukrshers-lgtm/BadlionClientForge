/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02952_aFK;
import net.badlion.a.C02953_aFL;
import net.badlion.a.C02955_aFN;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;

public abstract class C02950_aFI {
    public abstract C02953_aFL cZ();

    public abstract List<C02554_Xl> a(C02554_Xl var1, C02554_Xl var2);

    public boolean a(C02953_aFL c02953_aFL, C02952_aFK c02952_aFK, int n) {
        if (c02953_aFL.bwq() == null) {
            C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T(c02953_aFL.bwv(), c02953_aFL.bww(), c02953_aFL.bwx());
            c02953_aFL.L(c02554_Xl);
        }
        return this.a(c02953_aFL.bwr(), c02953_aFL.bws(), c02953_aFL.bwt(), c02953_aFL.bwu(), c02953_aFL.bwq(), c02952_aFK, n, false);
    }

    public boolean a(double d2, double d3, double d4, RenderDirection renderDirection, C02554_Xl c02554_Xl, C02952_aFK c02952_aFK, int n, boolean bl) {
        float f2 = (float)c02952_aFK.bwl();
        float f3 = (float)c02952_aFK.bwm();
        double d5 = d2;
        double d6 = d3;
        double d7 = d4;
        double d8 = d5;
        double d9 = d6;
        double d10 = d7;
        C02554_Xl c02554_Xl2 = null;
        C02554_Xl c02554_Xl3 = null;
        int n2 = (int)Math.ceil(Math.max(f2, f3) / 2.0f);
        int n3 = 0;
        if (n3 == 1 || n3 == 3) {
            float f4 = f3;
            f3 = f2;
            f2 = f4;
        }
        switch (renderDirection) {
            case DOWN: 
            case UP: {
                d8 = (d5 -= (double)(f2 / 2.0f)) + (double)f2;
                d10 = (d7 -= (double)(f3 / 2.0f)) + (double)f3;
                c02554_Xl2 = c02554_Xl.M(-n2, 0, -n2);
                c02554_Xl3 = c02554_Xl.M(n2, 0, n2);
                break;
            }
            case WEST: 
            case EAST: {
                d9 = (d6 -= (double)(f3 / 2.0f)) + (double)f3;
                d10 = (d7 -= (double)(f2 / 2.0f)) + (double)f2;
                c02554_Xl2 = c02554_Xl.M(0, -n2, -n2);
                c02554_Xl3 = c02554_Xl.M(0, n2, n2);
                break;
            }
            case NORTH: 
            case SOUTH: {
                d8 = (d5 -= (double)(f2 / 2.0f)) + (double)f2;
                d9 = (d6 -= (double)(f3 / 2.0f)) + (double)f3;
                c02554_Xl2 = c02554_Xl.M(-n2, -n2, 0);
                c02554_Xl3 = c02554_Xl.M(n2, n2, 0);
            }
        }
        C02496_Wg c02496_Wg = C05125_db.ja;
        List<C02554_Xl> list = this.a(c02554_Xl2, c02554_Xl3);
        if (list.isEmpty()) {
            return false;
        }
        C05125_db.iW.aen();
        C05125_db.iW.adU();
        float f5 = 1.0f;
        if (bl) {
            f5 = 0.25f;
        }
        boolean bl2 = false;
        if (C05125_db.getInstance().eY().Q(new C02804_aCV(c02952_aFK.brv(), C03374_aNI.SPRAY, null))) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, f5);
            C05125_db.iW.aea();
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
            for (C02554_Xl c02554_Xl4 : list) {
                boolean bl3 = this.a(c02496_Wg, c02554_Xl4, d5, d6, d7, d8, d9, d10, f2, f3, renderDirection, n % 100, n3);
                if (!bl3) continue;
                bl2 = true;
            }
            c02496_Wg.RI();
            C05125_db.iW.aea();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        return bl2;
    }

    private boolean a(C02496_Wg c02496_Wg, C02554_Xl c02554_Xl, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, RenderDirection renderDirection, int n, int n2) {
        boolean bl;
        double d10 = c02554_Xl.getX();
        double d11 = c02554_Xl.getY();
        double d12 = c02554_Xl.getZ();
        double d13 = (double)c02554_Xl.getX() + 1.0;
        double d14 = (double)c02554_Xl.getY() + 1.0;
        double d15 = (double)c02554_Xl.getZ() + 1.0;
        if (d10 > d5 || d13 < d2) {
            return false;
        }
        if (d11 > d6 || d14 < d3) {
            return false;
        }
        if (d12 > d7 || d15 < d4) {
            return false;
        }
        double d16 = Math.max(d10, d2);
        double d17 = Math.min(d13, d5);
        double d18 = Math.max(d11, d3);
        double d19 = Math.min(d14, d6);
        double d20 = Math.max(d12, d4);
        double d21 = Math.min(d15, d7);
        double d22 = Math.abs(d16 - d2);
        double d23 = Math.abs(d20 - d4);
        double d24 = Math.abs(d18 - d3);
        double d25 = Math.abs(d17 - d2);
        double d26 = Math.abs(d21 - d4);
        double d27 = Math.abs(d19 - d3);
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        boolean bl2 = bl = renderDirection.equals((Object)RenderDirection.NORTH) || renderDirection.equals((Object)RenderDirection.UP) || renderDirection.equals((Object)RenderDirection.EAST);
        if (renderDirection.equals((Object)RenderDirection.WEST) || renderDirection.equals((Object)RenderDirection.EAST)) {
            f2 = (float)(d23 / d8);
            f3 = (float)(d24 / d9);
            f4 = (float)(d26 / d8);
            f5 = (float)(d27 / d9);
        } else if (renderDirection.equals((Object)RenderDirection.UP) || renderDirection.equals((Object)RenderDirection.DOWN)) {
            f2 = (float)(d22 / d8);
            f3 = (float)(d23 / d9);
            f4 = (float)(d25 / d8);
            f5 = (float)(d26 / d9);
        } else if (renderDirection.equals((Object)RenderDirection.NORTH) || renderDirection.equals((Object)RenderDirection.SOUTH)) {
            if (n2 == 0 || n2 == 2) {
                f2 = (float)(d22 / d8);
                f3 = (float)(d24 / d9);
                f4 = (float)(d25 / d8);
                f5 = (float)(d27 / d9);
            } else if (n2 == 1) {
                f2 = (float)(d24 / d9);
                f3 = 1.0f - (float)(d25 / d8);
                f4 = (float)(d27 / d9);
                f5 = 1.0f - (float)(d22 / d8);
            } else if (n2 == 3) {
                f2 = (float)(d24 / d9);
                f3 = 1.0f - (float)(d22 / d8);
                f4 = (float)(d27 / d9);
                f5 = 1.0f - (float)(d22 / d8);
            }
        }
        if (n2 == 2) {
            f2 = 1.0f - f2;
            f4 = 1.0f - f4;
            f3 = 1.0f - f3;
            f5 = 1.0f - f5;
        }
        f3 = 1.0f - f3;
        f5 = 1.0f - f5;
        if (bl) {
            f2 = 1.0f - f2;
            f4 = 1.0f - f4;
        }
        C02955_aFN c02955_aFN = new C02955_aFN(d16 -= C05125_db.minecraft.getRenderManager().act(), d17 -= C05125_db.minecraft.getRenderManager().act(), d18 -= C05125_db.minecraft.getRenderManager().acu(), d19 -= C05125_db.minecraft.getRenderManager().acu(), d20 -= C05125_db.minecraft.getRenderManager().acv(), d21 -= C05125_db.minecraft.getRenderManager().acv(), renderDirection, f2, f3, f4, f5, n2, n);
        c02955_aFN.a(c02496_Wg);
        return true;
    }
}

