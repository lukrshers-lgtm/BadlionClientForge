/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02642_ZT;
import net.badlion.a.C05203_f;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.clientcommon.mods.render.C06681_bF;

public class C03644_aae
implements C02642_ZT {
    private final String aST;
    private final Function<C02608_Ym, C06681_bF> aSU;
    private double width;

    public C03644_aae(String string) {
        this.aST = string;
        this.aSU = null;
    }

    public C03644_aae(Function<C02608_Ym, C06681_bF> function) {
        this.aST = null;
        this.aSU = function;
    }

    public C03644_aae y(double d2) {
        this.width = d2;
        return this;
    }

    @Override
    public C02608_Ym r(C02608_Ym c02608_Ym) {
        double d2;
        C06681_bF c06681_bF;
        if (this.aST != null) {
            c06681_bF = (C06681_bF)c02608_Ym.getModFromName(this.aST);
        } else if (this.aSU != null) {
            c06681_bF = (C06681_bF)this.aSU.apply((Object)c02608_Ym);
        } else {
            throw new IllegalStateException("migration must have a mod name or function");
        }
        if (c06681_bF == null) {
            return c02608_Ym;
        }
        C05203_f c05203_f = c02608_Ym.getBoxForName(c06681_bF.getBoxId());
        if (c05203_f == null) {
            return c02608_Ym;
        }
        if (c05203_f instanceof C05362_i) {
            C05307_gy.a((C05362_i)c05203_f, c02608_Ym);
            c05203_f = c02608_Ym.getBoxForName(c06681_bF.getBoxId());
        }
        if (this.width <= 0.0) {
            this.width = c06681_bF.aDT().getWidth();
        }
        if ((d2 = (double)c05203_f.getWidth() / this.width) == 0.0) {
            d2 = 1.0;
        }
        c05203_f.setSize((int)((double)c06681_bF.ayh() * d2), (int)((double)c06681_bF.ayg() * d2));
        return c02608_Ym;
    }
}

