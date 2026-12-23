/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.function.Consumer;
import net.badlion.a.C03852_aea;
import net.badlion.a.C03858_aeg;
import net.badlion.a.C03862_aek;
import net.badlion.a.C03865_aen;

public class C03854_aec {
    private final short y;
    private final int width;
    private final int aYb;
    private final C03865_aen aYc = new C03865_aen(0);
    private final C03858_aeg aYd = new C03858_aeg();
    private final C03865_aen aYe;
    private int aYf;

    public C03854_aec(int n, short s) {
        this.y = s;
        this.width = 64 / n;
        this.aYb = 31 - Integer.numberOfLeadingZeros(this.width);
        int n2 = this.width * this.width;
        this.aYe = new C03865_aen(n2).auZ();
    }

    private int a(byte by, byte by2) {
        return (by & this.width - 1) + (by2 << this.aYb);
    }

    public void a(byte by, byte by2, byte by3, int n) {
        int n2 = this.a(by, by2);
        int n3 = this.a(by3, n);
        this.aYe.put(n2, n3);
    }

    public boolean b(byte by, byte by2) {
        return this.aYe.get(this.a(by, by2)) != 0;
    }

    public void c(Consumer<C03852_aea.N04956_a> consumer) {
        C03852_aea.N04956_a n04956_a = new C03852_aea.N04956_a();
        n04956_a.y = this.y;
        for (byte by = 0; by < this.width; by = (byte)((byte)(by + 1))) {
            for (byte by2 = 0; by2 < this.width; by2 = (byte)(by2 + 1)) {
                int n = this.aYe.get(this.a(by2, by));
                if (n == 0) continue;
                n04956_a.aXW = by2;
                n04956_a.aXX = by;
                n04956_a.colorIndex = this.aYc.get(n - 1);
                n04956_a.aXY = this.aYd.get(n - 1);
                consumer.accept(n04956_a);
            }
        }
    }

    private int a(byte by, int n) {
        for (int i = 0; i < this.aYf; ++i) {
            if (this.aYd.get(i) != by || this.aYc.get(i) != n) continue;
            return i + 1;
        }
        this.aYd.c(by);
        this.aYc.push(n);
        return ++this.aYf;
    }

    public void a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeShort(this.y);
        dataOutputStream.writeInt(this.aYf);
        C03862_aek c03862_aek = this.aYc.auY();
        c03862_aek.write(dataOutputStream);
        for (int i = 0; i < this.aYf; ++i) {
            dataOutputStream.writeByte(this.aYd.get(i));
            c03862_aek.writeTo(this.aYc.eA(i), dataOutputStream);
        }
        C03862_aek c03862_aek2 = this.aYe.auY();
        c03862_aek2.write(dataOutputStream);
        int n = this.width * this.width;
        for (int i = 0; i < n; ++i) {
            int n2;
            int n3 = this.aYe.get(i);
            c03862_aek2.writeToUnsigned(n3, dataOutputStream);
            if (n3 != 0) continue;
            for (n2 = 1; i + 1 < n && this.aYe.get(i + 1) == 0 && n2 < 126; ++n2) {
                ++i;
            }
            dataOutputStream.writeByte(n2);
        }
    }

    public static C03854_aec a(DataInputStream dataInputStream, int n) {
        int n2;
        short s = dataInputStream.readShort();
        C03854_aec c03854_aec = new C03854_aec(n, s);
        c03854_aec.aYf = dataInputStream.readInt();
        C03862_aek c03862_aek = C03862_aek.read(dataInputStream);
        c03854_aec.aYc.a(c03862_aek, c03854_aec.aYf);
        for (int i = 0; i < c03854_aec.aYf; ++i) {
            c03854_aec.aYd.put(i, dataInputStream.readByte());
            c03854_aec.aYc.bi(i, c03862_aek.readFrom(dataInputStream));
        }
        C03862_aek c03862_aek2 = C03862_aek.read(dataInputStream);
        int n3 = c03854_aec.width * c03854_aec.width;
        c03854_aec.aYe.a(c03862_aek2, n3);
        for (int i = 0; i < n3; i += n2) {
            int n4 = c03862_aek2.readFromUnsigned(dataInputStream);
            n2 = 1;
            if (n4 == 0) {
                n2 = dataInputStream.readByte();
            }
            for (int j = 0; j < n2; ++j) {
                c03854_aec.aYe.put(i + j, n4);
            }
        }
        return c03854_aec;
    }
}

