/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01327_Ad;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01600_Fl;
import net.badlion.a.C06310_zu;

public class C01326_Ac<T extends C01326_Ac<?>>
extends C01325_Ab<T> {
    private final C01299_AB<?> Xu;
    private boolean GO = false;

    public C01326_Ac() {
        this(null);
    }

    public C01326_Ac(String string) {
        ((C01326_Ac)this.bT("full-screen-menu-header-container")).d(new C06310_zu[]{new C01600_Fl("full-screen-menu-logo")});
        if (string != null) {
            this.d(new C06310_zu[]{new C01427_CX().bT("full-screen-menu-header-divider"), new C01331_Ah(string).bT("full-screen-menu-header-title")});
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.Xu = (C01299_AB)new C01299_AB("full-screen-menu").f(new C01327_Ad(this));
        c06310_zuArray[0] = this.Xu;
        this.d(c06310_zuArray);
    }

    public T e(C01343_At.N02094_a n02094_a) {
        this.Xu.f(n02094_a);
        return (T)this;
    }

    public T BV() {
        this.GO = true;
        return (T)this;
    }

    static /* synthetic */ boolean a(C01326_Ac c01326_Ac) {
        return c01326_Ac.GO;
    }
}

