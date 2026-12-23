/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02489_WZ;
import net.badlion.a.C04145_akB;

public class C04149_akF {
    private String name;
    private C04145_akB btk;
    private C02489_WZ btm;
    private int bjU;

    public C04149_akF(String string) {
        this.name = string;
    }

    public C04149_akF(String string, C04145_akB c04145_akB, C02489_WZ c02489_WZ, int n) {
        this.name = string;
        this.btk = c04145_akB;
        this.btm = c02489_WZ;
        this.bjU = n;
    }

    public boolean aJF() {
        return this.btm == C02489_WZ.YELLOW;
    }

    public boolean isCritical() {
        return this.btm == C02489_WZ.RED && this.bjU > 0;
    }

    public boolean aJG() {
        return this.bjU == 0;
    }

    public String getName() {
        return this.name;
    }

    public C04145_akB aJE() {
        return this.btk;
    }

    public void I(C02489_WZ c02489_WZ) {
        this.btm = c02489_WZ;
    }

    public int aEx() {
        return this.bjU;
    }

    public void fv(int n) {
        this.bjU = n;
    }
}

