/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C01994_NH;
import net.badlion.a.C01995_NI;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02003_NQ;
import net.badlion.a.C02119_Pa;
import net.badlion.a.C02433_VW;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C05125_db;
import org.lwjgl.opengl.GL30;

public class C02977_aFj {
    private final List<C01994_NH> particles = new ArrayList<C01994_NH>();
    private final List<C01994_NH> cya = new ArrayList<C01994_NH>();
    private final List<C01994_NH> cyb = new ArrayList<C01994_NH>();

    public void bwc() {
        if (this.particles.isEmpty() && this.cya.isEmpty()) {
            return;
        }
        float f2 = C05125_db.minecraft.US().akf();
        this.Qt();
        C01995_NI.QX().LK();
        C05125_db.iW.adZ();
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        C05125_db.iW.i(516, 0.0f);
        C05125_db.iW.dM(false);
        C05125_db.iW.aek();
        boolean bl = C05125_db.minecraft.Vb().adN();
        C05125_db.minecraft.Vb().dK(true);
        if (!this.particles.isEmpty()) {
            C01996_NJ.QZ().QY().Tj();
            this.a(this.particles, f2, true);
        }
        if (!this.cya.isEmpty()) {
            C05125_db.iW.aen();
            C05125_db.minecraft.UN().q(C01996_NJ.aCC);
            this.a(this.cya, f2, true);
        }
        this.dT(f2);
        C05125_db.minecraft.Vb().dK(bl);
        C05125_db.iW.dM(true);
        C05125_db.iW.i(516, 0.1f);
        C01995_NI.QX().LN();
    }

    private void a(List<? extends C01994_NH> list, float f2, boolean bl) {
        C02496_Wg.N03373_a n03373_a = bl ? C02496_Wg.N03373_a.POSITION_TEX_COLOR_LIGHTMAP : C02496_Wg.N03373_a.POSITION_TEX_COLOR;
        C05125_db.ja.a(7, n03373_a);
        Iterator<? extends C01994_NH> iterator = list.iterator();
        while (iterator.hasNext()) {
            C01994_NH c01994_NH = iterator.next();
            if (!c01994_NH.isDead()) {
                if (c01994_NH.QK()) continue;
                c01994_NH.bL(f2);
                if (c01994_NH.QS()) {
                    c01994_NH.f(f2, bl);
                }
                c01994_NH.d(f2, bl);
                continue;
            }
            iterator.remove();
        }
        C05125_db.ja.RI();
    }

    public void tick() {
        int n;
        for (n = 0; n < this.particles.size(); ++n) {
            this.particles.get(n).tick();
        }
        for (n = 0; n < this.cya.size(); ++n) {
            this.cya.get(n).tick();
        }
    }

    public void b(C01994_NH c01994_NH) {
        C02119_Pa c02119_Pa = C05125_db.jA;
        if (c02119_Pa != null && c02119_Pa.ei()) {
            return;
        }
        if (C05125_db.iV.isPresent() && C05125_db.iV.get().Wb()) {
            return;
        }
        if (c01994_NH instanceof C02003_NQ) {
            this.cya.add(c01994_NH);
        } else {
            this.particles.add(c01994_NH);
            if (c01994_NH instanceof C02000_NN && c01994_NH.QS()) {
                this.cyb.add(c01994_NH);
            }
        }
    }

    private void Qt() {
        if (!C05125_db.minecraft.getGameSettings().agv() || C05125_db.iX == null) {
            return;
        }
        C02433_VW c02433_VW = C05125_db.iX.afe();
        if (c02433_VW != null) {
            C02433_VW c02433_VW2 = C05125_db.minecraft.Vw();
            C05125_db.iX.a(c02433_VW, c02433_VW2);
            GL30.glBindFramebuffer((int)36008, (int)C05125_db.minecraft.Vw().getId());
        }
    }

    private void dT(float f2) {
        if (!this.QS()) {
            return;
        }
        C01996_NJ.QZ().QY().Tj();
        C01995_NI.QX().LL();
        this.a(this.cyb, f2, false);
        C01995_NI.QX().LM();
    }

    public boolean QS() {
        return !this.cyb.isEmpty();
    }
}

