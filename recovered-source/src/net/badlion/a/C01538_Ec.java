/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01539_Ed;
import net.badlion.a.C01544_Ei;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06947_ag;

public class C01538_Ec<T extends C01538_Ec<?>>
extends C01325_Ab<T> {
    private final List<C01544_Ei<?>> Ea = new ArrayList();
    private String CU = "";

    public C01538_Ec(boolean bl) {
        this.c(new C06234_yX(C06292_zc.TOP, 50L));
        this.bj(true);
        C05125_db.jp.a(new C06947_ag<Object>(Executors.callable(new C01539_Ed(this))));
        if (bl) {
            float f2 = (float)C05125_db.minecraft.UI() / (float)C05125_db.minecraft.UK();
            float f3 = (float)C05125_db.minecraft.UJ() / (float)C05125_db.minecraft.UL();
            float f4 = 167.5f * f2;
            float f5 = 194.0f * f3;
            float f6 = C05125_db.minecraft.UJ();
            f4 = Math.min(460.0f, Math.max(300.0f, f4));
            f5 = Math.min(f6 * 0.58f, Math.max(388.0f, f5));
            this.p(f4, f5);
            this.Q((float)Math.ceil(26.0f * f3));
            this.P(4.0f * f2);
        }
    }

    public void aK(String string) {
        if (this.CU.equalsIgnoreCase(string = string.toLowerCase(Locale.ROOT))) {
            return;
        }
        this.CU = string;
        for (C06310_zu<?> c06310_zu : this.getChildren()) {
            c06310_zu.rE();
        }
        this.getChildren().clear();
        if (!string.isEmpty()) {
            for (C01544_Ei c01544_Ei : this.Ea) {
                if (!c01544_Ei.getText().toLowerCase(Locale.ROOT).contains(string)) continue;
                this.y(c01544_Ei);
            }
        }
        for (C06310_zu<?> c06310_zu : this.getChildren()) {
            c06310_zu.k(this.Hv);
        }
        this.Bl();
    }

    public String qT() {
        return this.CU;
    }

    static /* synthetic */ List a(C01538_Ec c01538_Ec) {
        return c01538_Ec.Ea;
    }

    static /* synthetic */ C06223_yM b(C01538_Ec c01538_Ec) {
        return c01538_Ec.Hv;
    }
}

