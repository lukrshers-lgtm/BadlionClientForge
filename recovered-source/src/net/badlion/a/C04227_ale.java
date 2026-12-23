/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02607_Yl;
import net.badlion.a.C04166_akW;
import net.badlion.a.C04168_akY;
import net.badlion.a.C04233_alk;
import net.badlion.a.C04246_alx;
import net.badlion.a.C05125_db;

public class C04227_ale
extends C04168_akY {
    public C04227_ale(C04166_akW c04166_akW) {
        super("Score", c04166_akW);
    }

    @Override
    public void h(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
        if (C05125_db.minecraft.UQ() == null) {
            return;
        }
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YN().cJ(8);
        if (c02444_Vh.isEmpty() || !c02444_Vh.kC().aav() || !c02444_Vh.aaH()) {
            return;
        }
        if (!c04246_alx.aKY()) {
            return;
        }
        C02607_Yl c02607_Yl = c02444_Vh.abb();
        if (c02607_Yl == null) {
            return;
        }
        this.a(c02607_Yl, d2 + c04233_alk.aKA(), d3 + c04233_alk.aKA(), 100.0 - c04233_alk.aKA() * 2.0, 100.0 - c04233_alk.aKA() * 2.0);
    }

    @Override
    public void c(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
    }

    @Override
    public boolean b(C04233_alk c04233_alk, C04246_alx c04246_alx) {
        if (C05125_db.minecraft.UQ() == null) {
            return false;
        }
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YN().cJ(8);
        if (c02444_Vh.isEmpty() || !c02444_Vh.kC().aav() || !c02444_Vh.aaH()) {
            return false;
        }
        if (this.bsD.aKq()) {
            return false;
        }
        return c04246_alx.aKY();
    }

    private void a(C02607_Yl c02607_Yl, double d2, double d3, double d4, double d5) {
        C02474_WK c02474_WK = c02607_Yl.getResourceLocation();
        if (c02474_WK == null) {
            return;
        }
        C05125_db.minecraft.UN().q(c02474_WK);
        this.bsD.a(d2, d3, (float)d4, (float)d5, 0.0f, 0.0f, (float)d4, (float)d5, (float)d4, (float)d5);
    }
}

