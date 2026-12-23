/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C05201_ey {
    public String pz;
    public float x;
    public float y;
    public float z;
    public float dK = 1.0f;
    public float dL = 1.0f;
    public float dM = 1.0f;
    public float pA;
    public float pB;
    public float pC;

    public C05201_ey(String string) {
        this.pz = string;
    }

    public C05201_ey kd() {
        C05201_ey c05201_ey = new C05201_ey(this.pz);
        c05201_ey.x = this.x;
        c05201_ey.y = this.y;
        c05201_ey.z = this.z;
        c05201_ey.dK = this.dK;
        c05201_ey.dL = this.dL;
        c05201_ey.dM = this.dM;
        c05201_ey.pA = this.pA;
        c05201_ey.pB = this.pB;
        c05201_ey.pC = this.pC;
        return c05201_ey;
    }

    public /* synthetic */ Object clone() {
        return this.kd();
    }
}

