/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C01994_NH;
import net.badlion.a.C01995_NI;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02003_NQ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C05125_db;
import net.badlion.a.C06203_xt;

public class C02943_aFB {
    private final List<C01994_NH> particles = new ArrayList<C01994_NH>();

    public void dV(float f2) {
        float f3 = C05125_db.minecraft.US().akf();
        if (this.particles.isEmpty() || C06203_xt.Sb && !C06203_xt.Sc) {
            return;
        }
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.A(180.0f, 0.0f, 0.0f, 1.0f);
        C05125_db.iW.s(0.0f, -1.4f, 0.0f);
        C05125_db.iW.A(180.0f + f2, 0.0f, 1.0f, 0.0f);
        C06203_xt c06203_xt = null;
        if (C06203_xt.Sb) {
            C05125_db.iW.aek();
            c06203_xt = C05125_db.getInstance().fI().r(C06203_xt.class);
        }
        C05125_db.iW.aek();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
        Iterator<C01994_NH> iterator = this.particles.iterator();
        boolean bl = C01995_NI.QX().isSupported();
        while (iterator.hasNext()) {
            C01994_NH c01994_NH = iterator.next();
            if (c01994_NH.isDead()) {
                iterator.remove();
                continue;
            }
            c01994_NH.bL(1.0f);
            if (c01994_NH instanceof C02003_NQ) {
                C05125_db.minecraft.UN().q(C01996_NJ.aCC);
            } else {
                C01996_NJ.QZ().QY().Tj();
            }
            c01994_NH.e(f3, false);
            if (!bl) continue;
            c01994_NH.a(f3, false, true);
        }
        C05125_db.ja.RI();
    }

    public void tick() {
        for (C01994_NH c01994_NH : this.particles) {
            c01994_NH.tick();
        }
    }

    public void c(C01994_NH c01994_NH) {
        this.particles.add(c01994_NH);
    }

    public void clear() {
        this.particles.clear();
    }
}

