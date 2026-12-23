/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02368_UK;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05249_ft
extends Event {
    private final double rc;
    private final double rd;
    private final double re;
    private final double xOffset;
    private final double yOffset;
    private final double rf;
    private final C02368_UK rg;

    public C05249_ft(double d2, double d3, double d4, double d5, double d6, double d7, C02368_UK c02368_UK) {
        super(C06391_a.PARTICLE_EVENT);
        this.rc = d2;
        this.rd = d3;
        this.re = d4;
        this.xOffset = d5;
        this.yOffset = d6;
        this.rf = d7;
        this.rg = c02368_UK;
    }

    public double lk() {
        return this.rc;
    }

    public double ll() {
        return this.rd;
    }

    public double lm() {
        return this.re;
    }

    public double ln() {
        return this.xOffset;
    }

    public double lo() {
        return this.yOffset;
    }

    public double lp() {
        return this.rf;
    }

    public C02368_UK lq() {
        return this.rg;
    }
}

