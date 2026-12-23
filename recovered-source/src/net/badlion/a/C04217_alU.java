/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04205_alI;
import net.badlion.a.C04214_alR;

public class C04217_alU
extends C04214_alR {
    private final int bwE;
    private final int bwF;
    private final int bwG;
    private final int bwH;

    public C04217_alU(int n, int n2, int n3, int n4) {
        this.bwE = n;
        this.bwF = n2;
        this.bwG = n3;
        this.bwH = n4;
    }

    @Override
    public void g(C04205_alI c04205_alI) {
        c04205_alI.fB(this.bwF);
        c04205_alI.fC(this.bwH);
    }

    @Override
    public void h(C04205_alI c04205_alI) {
        c04205_alI.fB(this.bwE);
        c04205_alI.fC(this.bwG);
    }
}

