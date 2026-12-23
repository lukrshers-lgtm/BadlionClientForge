/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05248_fs
extends Event {
    private final double ra;
    private final double rb;

    public C05248_fs(double d2, double d3) {
        super(C06391_a.MOUSE_MOVE_POLL);
        this.ra = d2;
        this.rb = d3;
    }

    public double li() {
        return this.ra;
    }

    public double lj() {
        return this.rb;
    }
}

