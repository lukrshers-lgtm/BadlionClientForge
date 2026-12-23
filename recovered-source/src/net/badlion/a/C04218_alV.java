/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C04209_alM;

@C02744_aBO
public class C04218_alV {
    private final C04209_alM type;
    private final int x1;
    private final int y1;
    private final int x2;
    private final int y2;

    public C04218_alV(C04209_alM c04209_alM, int n, int n2, int n3, int n4) {
        this.type = c04209_alM;
        this.x1 = n;
        this.y1 = n2;
        this.x2 = n3;
        this.y2 = n4;
    }

    public C04209_alM aLB() {
        return this.type;
    }

    public int aLU() {
        return this.x1;
    }

    public int aLV() {
        return this.y1;
    }

    public int aLW() {
        return this.x2;
    }

    public int aLX() {
        return this.y2;
    }
}

