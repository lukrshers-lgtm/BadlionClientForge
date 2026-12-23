/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public final class C03947_agP {
    private String name = "";
    private int time;
    private double x;
    private double y;
    private double z;
    private float dQ;
    private float pitch;
    private float bek;
    private float anP;

    public String getName() {
        return this.name;
    }

    public void setName(String string) {
        this.name = string;
    }

    public int getTime() {
        return this.time;
    }

    public void eW(int n) {
        this.time = n;
    }

    public double getX() {
        return this.x;
    }

    public void B(double d2) {
        this.x = d2;
    }

    public double getY() {
        return this.y;
    }

    public void C(double d2) {
        this.y = d2;
    }

    public double lg() {
        return this.z;
    }

    public void D(double d2) {
        this.z = d2;
    }

    public float getYaw() {
        return this.dQ;
    }

    public void cQ(float f2) {
        this.dQ = f2;
    }

    public float getPitch() {
        return this.pitch;
    }

    public void setPitch(float f2) {
        this.pitch = f2;
    }

    public float aAA() {
        return this.bek;
    }

    public void cR(float f2) {
        this.bek = f2;
    }

    public float aAB() {
        return this.anP;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof C03947_agP)) {
            return false;
        }
        C03947_agP c03947_agP = (C03947_agP)object;
        if (this.time != c03947_agP.time) {
            return false;
        }
        if (Double.compare(c03947_agP.x, this.x) != 0) {
            return false;
        }
        if (Double.compare(c03947_agP.y, this.y) != 0) {
            return false;
        }
        if (Double.compare(c03947_agP.z, this.z) != 0) {
            return false;
        }
        if (Float.compare(c03947_agP.dQ, this.dQ) != 0) {
            return false;
        }
        if (Float.compare(c03947_agP.pitch, this.pitch) != 0) {
            return false;
        }
        if (Float.compare(c03947_agP.bek, this.bek) != 0) {
            return false;
        }
        return !(this.name == null ? c03947_agP.name != null : !this.name.equals(c03947_agP.name));
    }

    public int hashCode() {
        int n = this.name != null ? this.name.hashCode() : 0;
        n = 31 * n + this.time;
        long l = Double.doubleToLongBits(this.x);
        n = 31 * n + (int)(l ^ l >>> 32);
        l = Double.doubleToLongBits(this.y);
        n = 31 * n + (int)(l ^ l >>> 32);
        l = Double.doubleToLongBits(this.z);
        n = 31 * n + (int)(l ^ l >>> 32);
        n = 31 * n + (this.dQ != 0.0f ? Float.floatToIntBits(this.dQ) : 0);
        n = 31 * n + (this.pitch != 0.0f ? Float.floatToIntBits(this.pitch) : 0);
        n = 31 * n + (this.bek != 0.0f ? Float.floatToIntBits(this.bek) : 0);
        return n;
    }

    public String toString() {
        return "Marker{name='" + this.name + '\'' + ", time=" + this.time + ", x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", yaw=" + this.dQ + ", pitch=" + this.pitch + ", roll=" + this.bek + '}';
    }
}

