/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04579_asL;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05221_fR
extends Event {
    private final String rC;
    private final double rD;
    private final double rE;
    private final double rF;
    private float rG;
    private final float rH;

    public C05221_fR(String string, double d2, double d3, double d4, float f2, float f3) {
        super(C06391_a.SOUND_EVENT);
        this.rC = string;
        this.rD = d2;
        this.rE = d3;
        this.rF = d4;
        this.rG = f2;
        this.rH = f3;
    }

    public String lM() {
        return this.rC;
    }

    public String lN() {
        return C04579_asL.getUniversalNameForSound(this.rC);
    }

    public double lO() {
        return this.rD;
    }

    public double lP() {
        return this.rE;
    }

    public double lQ() {
        return this.rF;
    }

    public float lR() {
        return this.rG;
    }

    public void w(float f2) {
        this.rG = f2;
    }

    public float lS() {
        return this.rH;
    }
}

