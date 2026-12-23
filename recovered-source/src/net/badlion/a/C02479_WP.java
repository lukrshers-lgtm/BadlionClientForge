/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02477_WN;

public class C02479_WP
implements C02477_WN {
    float aMO;
    float aMP;
    float aMQ;
    float aMR;
    float aMS;

    public C02479_WP(float f2, float f3, float f4, float f5, float f6) {
        this.aMO = f2;
        this.aMP = f3;
        this.aMQ = f4;
        this.aMR = f5;
        this.aMS = f6;
    }

    @Override
    public float aiD() {
        return this.aMO;
    }

    @Override
    public float aiE() {
        return this.aMP;
    }

    @Override
    public float aiF() {
        return this.aMQ;
    }

    @Override
    public float aiG() {
        return this.aMR;
    }

    @Override
    public float getWidth() {
        return this.aMS;
    }
}

