/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05209_fF
extends Event {
    private final C02374_UQ rq;
    private final double x;
    private final double y;
    private final double z;

    public C05209_fF(C02374_UQ c02374_UQ, double d2, double d3, double d4) {
        super(C06391_a.PLAYER_RENDER);
        this.rq = c02374_UQ;
        this.x = d2;
        this.y = d3;
        this.z = d4;
    }

    public C02374_UQ lx() {
        return this.rq;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double lg() {
        return this.z;
    }
}

