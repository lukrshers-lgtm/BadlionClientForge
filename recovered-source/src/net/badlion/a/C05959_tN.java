/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05954_tI;
import net.badlion.a.C05960_tO;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;

public abstract class C05959_tN
extends C06223_yM {
    protected C06310_zu<?> EY;

    protected C05959_tN() {
        this.aK(false);
        this.aG(false);
        this.aH(false);
        this.aM(false);
        this.aI(false);
        this.aJ(false);
        this.aP(true);
    }

    protected abstract C06310_zu<?> wH();

    @Override
    public void close(boolean bl) {
        super.close(bl);
        if (!(this instanceof C05960_tO) && !C05125_db.getInstance().fI().q(C05954_tI.class)) {
            C05125_db.getInstance().fI().k(C05960_tO.class);
        }
    }
}

