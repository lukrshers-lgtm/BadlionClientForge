/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05657_nd;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;

public class C01606_Fr
extends C06309_zt {
    private final float agb;

    public C01606_Fr(float f2) {
        this.bT("mod-option-container-compact" + (C05125_db.getInstance().fu().hl() != C05657_nd.CENTER ? "-side" : ""));
        this.M(f2);
        this.r(1.0f, Float.MAX_VALUE);
        this.agb = f2;
    }

    public void G(C06310_zu<?> c06310_zu) {
        ((C06310_zu)((C06310_zu)c06310_zu.Q(6.0f)).S(0.0f)).q(this.agb - 16.0f, this.agb - 16.0f);
        for (C06310_zu<?> c06310_zu2 : c06310_zu.getChildren()) {
            c06310_zu2.a(C06312_zw.N07715_a.INLINE);
        }
        this.y(c06310_zu);
    }
}

