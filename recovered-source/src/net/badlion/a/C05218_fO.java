/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02524_XH;
import net.badlion.a.C04602_asi;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05218_fO
extends Event {
    private final C04602_asi.N05844_a ry;
    private final double rz;

    public C05218_fO(C04602_asi.N05844_a n05844_a, double d2) {
        super(C06391_a.SKYBLOCK_EXPERIENCE_UPDATE);
        this.ry = n05844_a;
        this.rz = d2;
    }

    public C04602_asi.N05844_a lI() {
        return this.ry;
    }

    public double lJ() {
        return this.rz;
    }

    public boolean lH() {
        return !C02524_XH.F(this.lJ(), 0.0, 0.1);
    }
}

