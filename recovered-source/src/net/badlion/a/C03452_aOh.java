/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;
import net.badlion.a.C03451_aOg;
import org.joml.Vector3f;

@C03376_aNK
public class C03452_aOh {
    public static C03452_aOh DEFAULT = new C03452_aOh();
    private double armScale = 0.125;
    private double backScale = 0.125;
    private C03451_aOg firstPerson = new C03451_aOg();
    private C03451_aOg thirdPerson = new C03451_aOg(new Vector3f(-1.0f, -1.0f, -0.95f));
    private float rotationDegreesOffset = 10.0f;
    private float translationDegreesOffset = -0.05f;
    private boolean inverted = false;
    private boolean flush = false;

    public double bIL() {
        return this.armScale;
    }

    public double bIM() {
        return this.backScale;
    }

    public C03451_aOg bIN() {
        return this.firstPerson;
    }

    public C03451_aOg bIO() {
        return this.thirdPerson;
    }

    public float bIP() {
        return this.rotationDegreesOffset;
    }

    public float bIQ() {
        return this.translationDegreesOffset;
    }

    public boolean bIR() {
        return this.inverted;
    }

    public boolean bIS() {
        return this.flush;
    }

    public void aA(double d2) {
        this.armScale = d2;
    }

    public void aB(double d2) {
        this.backScale = d2;
    }

    public void a(C03451_aOg c03451_aOg) {
        this.firstPerson = c03451_aOg;
    }

    public void b(C03451_aOg c03451_aOg) {
        this.thirdPerson = c03451_aOg;
    }

    public void ey(float f2) {
        this.rotationDegreesOffset = f2;
    }

    public void ez(float f2) {
        this.translationDegreesOffset = f2;
    }

    public void setInverted(boolean bl) {
        this.inverted = bl;
    }

    public void ic(boolean bl) {
        this.flush = bl;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03452_aOh)) {
            return false;
        }
        C03452_aOh c03452_aOh = (C03452_aOh)object;
        if (!c03452_aOh.G(this)) {
            return false;
        }
        if (Double.compare(this.bIL(), c03452_aOh.bIL()) != 0) {
            return false;
        }
        if (Double.compare(this.bIM(), c03452_aOh.bIM()) != 0) {
            return false;
        }
        if (Float.compare(this.bIP(), c03452_aOh.bIP()) != 0) {
            return false;
        }
        if (Float.compare(this.bIQ(), c03452_aOh.bIQ()) != 0) {
            return false;
        }
        if (this.bIR() != c03452_aOh.bIR()) {
            return false;
        }
        if (this.bIS() != c03452_aOh.bIS()) {
            return false;
        }
        C03451_aOg c03451_aOg = this.bIN();
        C03451_aOg c03451_aOg2 = c03452_aOh.bIN();
        if (c03451_aOg == null ? c03451_aOg2 != null : !((Object)c03451_aOg).equals(c03451_aOg2)) {
            return false;
        }
        C03451_aOg c03451_aOg3 = this.bIO();
        C03451_aOg c03451_aOg4 = c03452_aOh.bIO();
        return !(c03451_aOg3 == null ? c03451_aOg4 != null : !((Object)c03451_aOg3).equals(c03451_aOg4));
    }

    protected boolean G(Object object) {
        return object instanceof C03452_aOh;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        long l = Double.doubleToLongBits(this.bIL());
        n2 = n2 * 59 + (int)(l >>> 32 ^ l);
        long l2 = Double.doubleToLongBits(this.bIM());
        n2 = n2 * 59 + (int)(l2 >>> 32 ^ l2);
        n2 = n2 * 59 + Float.floatToIntBits(this.bIP());
        n2 = n2 * 59 + Float.floatToIntBits(this.bIQ());
        n2 = n2 * 59 + (this.bIR() ? 79 : 97);
        n2 = n2 * 59 + (this.bIS() ? 79 : 97);
        C03451_aOg c03451_aOg = this.bIN();
        n2 = n2 * 59 + (c03451_aOg == null ? 43 : ((Object)c03451_aOg).hashCode());
        C03451_aOg c03451_aOg2 = this.bIO();
        n2 = n2 * 59 + (c03451_aOg2 == null ? 43 : ((Object)c03451_aOg2).hashCode());
        return n2;
    }

    public String toString() {
        return "ShieldModelData(armScale=" + this.bIL() + ", backScale=" + this.bIM() + ", firstPerson=" + this.bIN() + ", thirdPerson=" + this.bIO() + ", rotationDegreesOffset=" + this.bIP() + ", translationDegreesOffset=" + this.bIQ() + ", inverted=" + this.bIR() + ", flush=" + this.bIS() + ")";
    }
}

