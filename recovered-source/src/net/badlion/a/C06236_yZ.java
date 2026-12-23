/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06233_yW;
import net.badlion.a.C06293_zd;
import net.badlion.a.C06310_zu;

public class C06236_yZ
extends C06233_yW {
    public C06236_yZ(long l) {
        this(l, 0L);
    }

    public C06236_yZ(long l, long l2) {
        super(l, l2);
    }

    @Override
    public boolean r(C06310_zu<?> c06310_zu) {
        this.a(c06310_zu, this.Ar());
        return super.r(c06310_zu);
    }

    private void a(C06310_zu<?> c06310_zu, float f2) {
        if (c06310_zu instanceof C06293_zd) {
            ((C06293_zd)((Object)c06310_zu)).setOpacity(f2);
        }
        for (C06310_zu<?> c06310_zu2 : c06310_zu.getChildren()) {
            this.a(c06310_zu2, f2);
        }
    }

    @Override
    public void s(C06310_zu<?> c06310_zu) {
        this.u(c06310_zu);
        super.s(c06310_zu);
    }

    private void u(C06310_zu<?> c06310_zu) {
        if (c06310_zu instanceof C06293_zd) {
            ((C06293_zd)((Object)c06310_zu)).As();
        }
        for (C06310_zu<?> c06310_zu2 : c06310_zu.getChildren()) {
            this.u(c06310_zu2);
        }
    }
}

