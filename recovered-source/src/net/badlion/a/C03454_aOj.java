/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;

@C03376_aNK
public class C03454_aOj {
    private final int red;
    private final int green;
    private final int blue;

    public C03454_aOj(int n, int n2, int n3) {
        this.red = n;
        this.green = n2;
        this.blue = n3;
    }

    public int getRed() {
        return this.red;
    }

    public int getGreen() {
        return this.green;
    }

    public int getBlue() {
        return this.blue;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03454_aOj)) {
            return false;
        }
        C03454_aOj c03454_aOj = (C03454_aOj)object;
        if (!c03454_aOj.G(this)) {
            return false;
        }
        if (this.getRed() != c03454_aOj.getRed()) {
            return false;
        }
        if (this.getGreen() != c03454_aOj.getGreen()) {
            return false;
        }
        return this.getBlue() == c03454_aOj.getBlue();
    }

    protected boolean G(Object object) {
        return object instanceof C03454_aOj;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.getRed();
        n2 = n2 * 59 + this.getGreen();
        n2 = n2 * 59 + this.getBlue();
        return n2;
    }

    public String toString() {
        return "ParticleColor(red=" + this.getRed() + ", green=" + this.getGreen() + ", blue=" + this.getBlue() + ")";
    }
}

