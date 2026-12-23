/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05246_fq
extends Event {
    private double x;
    private double y;
    private double z;
    private double qY;
    private float dQ;
    private float pitch;
    private boolean qZ;

    public C05246_fq(double d2, double d3, double d4, double d5, float f2, float f3, boolean bl) {
        super(C06391_a.MOTION_UPDATE);
        this.x = d2;
        this.y = d4;
        this.z = d5;
        this.qY = d3;
        this.dQ = f2;
        this.pitch = f3;
        this.qZ = bl;
    }

    public double lf() {
        return this.qY;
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

    public float getYaw() {
        return this.dQ;
    }

    public float getPitch() {
        return this.pitch;
    }

    public boolean lh() {
        return this.qZ;
    }
}

