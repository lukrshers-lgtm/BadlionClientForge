/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public final class C04078_aio
implements Cloneable {
    private final long time;
    private byte[] bgN;

    public C04078_aio(long l, byte[] byArray) {
        this.time = l;
        this.bgN = byArray;
    }

    public long getTime() {
        return this.time;
    }

    public byte[] getPacketData() {
        return this.bgN;
    }

    public void d(byte[] byArray) {
        this.bgN = byArray;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C04078_aio)) {
            return false;
        }
        C04078_aio c04078_aio = (C04078_aio)object;
        if (this.time != c04078_aio.time) {
            return false;
        }
        return c04078_aio.getPacketData().length == this.bgN.length;
    }

    public int hashCode() {
        int n = 1;
        n = n * 59 + (int)(this.time >>> 32 ^ this.time);
        n = n * 59 + this.bgN.length;
        return n;
    }

    public String toString() {
        return "PacketData(time=" + this.time + ", packetData=" + this.bgN.length + ")";
    }
}

