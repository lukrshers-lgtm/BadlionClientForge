/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01788_JN;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01811_Jk;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06310_zu;

public class C01325_Ab<T extends C01325_Ab<?>>
extends C06310_zu<T> {
    private final List<C01788_JN> Xt = new ArrayList<C01788_JN>();

    public C01325_Ab() {
        this.c(C01856_Kc.RENDER);
        for (C06310_zu<?> c06310_zu : this.getChildren()) {
            this.y(c06310_zu);
        }
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        List<C01811_Jk> list;
        C05269_gM<?> c05269_gM = this.nv();
        C02797_aCO c02797_aCO = this.d(c05269_gM);
        C01809_Ji c01809_Ji = c05269_gM.oe();
        if (c01809_Ji != null && c01809_Ji.IA()) {
            C05265_gI.c(this.x, this.y, this.width, this.height, c01809_Ji.IC() ? c01809_Ji.IG() : 0.0f, c01809_Ji.IE() ? c01809_Ji.II() : 0.0f, c01809_Ji.ID() ? c01809_Ji.IH() : 0.0f, c01809_Ji.IF() ? c01809_Ji.IJ() : 0.0f, c02797_aCO);
        } else {
            C05265_gI.a(this.x, this.y, this.width, this.height, c02797_aCO);
        }
        for (C01788_JN object2 : this.Xt) {
            object2.r(this.x, this.y, this.width, this.height);
        }
        this.a(c05269_gM.op(), c01809_Ji);
        C05125_db.iW.dd(513);
        C01811_Jk c01811_Jk = c05269_gM.og();
        if (c01811_Jk != null && c01811_Jk.IT()) {
            C05265_gI.a(this.x, this.y, this.width, this.height, c01811_Jk);
        }
        if ((list = c05269_gM.of()) != null) {
            for (C01811_Jk c01811_Jk2 : list) {
                if (!c01811_Jk2.IT()) continue;
                C05265_gI.a(this.x, this.y, this.width, this.height, c01811_Jk2);
            }
        }
        C05125_db.iW.dd(515);
        super.a(c01739_IR);
    }

    protected C02797_aCO d(C05269_gM<?> c05269_gM) {
        return c05269_gM.getColor();
    }

    public C01325_Ab<?> a(C01788_JN c01788_JN) {
        this.Xt.add(c01788_JN);
        return this;
    }
}

